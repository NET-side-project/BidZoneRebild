package kr.easw.estrader.data

import android.content.Context
import android.provider.Settings
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import arrow.core.Either
import arrow.core.left
import arrow.core.right
import com.google.firebase.messaging.FirebaseMessaging
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kr.easw.estrader.common.requests.AndroidAuthRequest
import kr.easw.estrader.common.requests.CheckIdExistsRequest
import kr.easw.estrader.common.requests.GenericStatusResponse
import kr.easw.estrader.common.requests.GenericSuccessResponse
import kr.easw.estrader.common.requests.PlainAuthResponse
import kr.easw.estrader.common.requests.RegisterRequest
import kr.easw.estrader.data.enumeration.NetworkCommunicationState
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.data.model.dataStore
import kr.easw.estrader.util.wrapHttpStatus

class Authenticator(private val requester: Requester, private val viewModel: EstraderViewModel) :
    ConnectionInterceptor {

    private val tokenKey = stringPreferencesKey("token")

    private val refreshTokenKey = stringPreferencesKey("refreshToken")

    fun processLogin(
        context: Context,
        userName: String,
        password: String,
        onResult: (Either<NetworkCommunicationState, PlainAuthResponse>) -> Unit
    ) {
        FirebaseMessaging.getInstance().token.addOnSuccessListener {
            viewModel.taskManager.runAtIo {
                println("Posting login request")
                requester.request(
                    context,
                    HttpMethod.Post,
                    "/api/v1/auth/android/login",
                    AndroidAuthRequest(userName, password, Settings.Secure.ANDROID_ID, it)
                ).onLeft {
                    viewModel.taskManager.runAtUI {
                        onResult(it.wrapHttpStatus().left())
                    }
                }.onRight {
                    val data = SessionData(it.token, it.refreshToken)
                    updateAuthenticationData(context, data)
                    viewModel.taskManager.runAtUI {
                        onResult(it.right())
                    }
                }
            }
        }.addOnFailureListener {
            it.printStackTrace()
            viewModel.taskManager.runAtUI { onResult(NetworkCommunicationState.UNKNOWN_ERROR.left()) }
        }
    }

    fun register(
        context: Context,
        registerRequest: RegisterRequest,
        onResult: (Either<NetworkCommunicationState, Boolean>) -> Unit
    ) {
        viewModel.taskManager.runAtIo {
            requester.request<GenericSuccessResponse>(
                context, HttpMethod.Post,
                "/api/v1/auth/register",
                registerRequest
            ).onLeft {
                viewModel.taskManager.runAtUI { onResult(it.wrapHttpStatus().left()) }
            }.onRight {
                viewModel.taskManager.runAtUI { onResult(true.right()) }
            }
        }
    }

    fun checkDuplication(
        context: Context, id: String, onResult: (Either<NetworkCommunicationState, Boolean>) -> Unit
    ) {
        viewModel.taskManager.runAtIo {
            requester.request<GenericStatusResponse>(
                context, HttpMethod.Get, "/api/v1/auth/exists", CheckIdExistsRequest(id)
            ).onLeft {
                viewModel.taskManager.runAtUI { onResult(it.wrapHttpStatus().left()) }
            }.onRight {
                viewModel.taskManager.runAtUI { onResult(it.result.right()) }
            }
        }
    }

    suspend fun acquireAuthenticationData(context: Context): SessionData? {
        val key = context.dataStore.data.map { it[tokenKey] to it[refreshTokenKey] }.first()
        if (key.first == null || key.second == null) return null
        return SessionData(key.first!!, key.second!!)
    }

    suspend fun updateAuthenticationData(context: Context, sessionData: SessionData) {
        context.dataStore.edit {
            it[tokenKey] = sessionData.token
            it[refreshTokenKey] = sessionData.refreshToken
        }
    }

    override suspend fun intercept(
        context: Context,
        body: Any,
        header: MutableMap<String, String>
    ) {
        header["Authorization"] =
            viewModel.authenticator.acquireAuthenticationData(context)?.token ?: ""
        println("Intercepted; ${header["Authorization"]}")
    }

    override suspend fun handleFailure(
        code: HttpStatusCode,
        retryRequester: suspend () -> Either<HttpStatusCode, Any>
    ): Either<HttpStatusCode, Any> {
        println("Error: $code")
        return code.left()
    }
}