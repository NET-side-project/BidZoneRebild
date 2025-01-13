package kr.easw.bidzone.data

import android.content.Context
import android.provider.Settings
import androidx.lifecycle.LiveData
import arrow.core.Either
import arrow.core.left
import arrow.core.right
import com.google.firebase.messaging.FirebaseMessaging
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.sentry.Sentry
import kr.easw.bidzone.data.enumeration.NetworkCommunicationState
import kr.easw.bidzone.data.requests.AndroidAuthRequest
import kr.easw.bidzone.data.requests.CheckIdExistsRequest
import kr.easw.bidzone.data.requests.GenericStatusResponse
import kr.easw.bidzone.data.requests.GenericSuccessResponse
import kr.easw.bidzone.data.requests.PlainAuthResponse
import kr.easw.bidzone.data.requests.RegisterRequest
import kr.easw.bidzone.util.ScopeTaskManager
import kr.easw.bidzone.util.wrapHttpStatus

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
                    val data = LoginState(it.token, it.refreshToken, true)
                    updateAuthenticationData(context, data)
                    taskManager.runAtUI {
                        onResult(it.right())
                    }
                }
            }
        }.addOnFailureListener {
            Sentry.captureException(it)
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

    fun acquireAuthenticationLastData(context: Context): LiveData<LoginState?> {
        return sessionData.fromPreference(context)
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