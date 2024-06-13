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
import kr.easw.estrader.data.model.dataStore
import kr.easw.estrader.util.ScopeTaskManager
import kr.easw.estrader.util.wrapHttpStatus

class Authenticator(
    private val requester: Requester,
    private val taskManager: ScopeTaskManager,
    private val sessionData: PersistentDataProvider<LoginState>
) : ConnectionInterceptor {

    fun processLogin(
        context: Context,
        userName: String,
        password: String,
        onResult: (Either<NetworkCommunicationState, PlainAuthResponse>) -> Unit
    ) {
        FirebaseMessaging.getInstance().token.addOnSuccessListener {
            taskManager.runAtIo {
                println("Posting login request")
                requester.request(
                    context,
                    HttpMethod.Post,
                    "/api/v1/auth/android/login",
                    AndroidAuthRequest(userName, password, Settings.Secure.ANDROID_ID, it)
                ).onLeft {
                    taskManager.runAtUI {
                        onResult(it.wrapHttpStatus().left())
                    }
                }.onRight {
                    val data = LoginState(it.token, it.refreshToken)
                    updateAuthenticationData(context, data)
                    taskManager.runAtUI {
                        onResult(it.right())
                    }
                }
            }
        }.addOnFailureListener {
            it.printStackTrace()
            taskManager.runAtUI { onResult(NetworkCommunicationState.UNKNOWN_ERROR.left()) }
        }
    }

    fun register(
        context: Context,
        registerRequest: RegisterRequest,
        onResult: (Either<NetworkCommunicationState, Boolean>) -> Unit
    ) {
        taskManager.runAtIo {
            requester.request<GenericSuccessResponse>(
                context, HttpMethod.Post,
                "/api/v1/auth/register",
                registerRequest
            ).onLeft {
                taskManager.runAtUI { onResult(it.wrapHttpStatus().left()) }
            }.onRight {
                taskManager.runAtUI { onResult(true.right()) }
            }
        }
    }

    fun checkDuplication(
        context: Context, id: String, onResult: (Either<NetworkCommunicationState, Boolean>) -> Unit
    ) {
        taskManager.runAtIo {
            requester.request<GenericStatusResponse>(
                context, HttpMethod.Get, "/api/v1/auth/exists", CheckIdExistsRequest(id)
            ).onLeft {
                taskManager.runAtUI { onResult(it.wrapHttpStatus().left()) }
            }.onRight {
                taskManager.runAtUI { onResult(it.result.right()) }
            }
        }
    }

    suspend fun acquireAuthenticationData(context: Context): LoginState? {
        if (!sessionData.exists(context)) {
            return null
        }
        return sessionData.extractFromPreference(context)
    }

    suspend fun updateAuthenticationData(context: Context, sessionData: LoginState) {
        this.sessionData.toPreference(context, sessionData)
    }

    override suspend fun intercept(
        context: Context,
        body: Any,
        header: MutableMap<String, String>
    ) {
        val session = acquireAuthenticationData(context) ?: return
        header["Authorization"] = session.token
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