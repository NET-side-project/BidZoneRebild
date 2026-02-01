package kr.easw.bidgaza.data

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
import kr.easw.bidgaza.data.enumeration.NetworkCommunicationState
import kr.easw.bidgaza.data.requests.AndroidAuthRequest
import kr.easw.bidgaza.data.requests.CheckIdExistsRequest
import kr.easw.bidgaza.data.requests.GenericStatusResponse
import kr.easw.bidgaza.data.requests.GenericSuccessResponse
import kr.easw.bidgaza.data.requests.PlainAuthResponse
import kr.easw.bidgaza.data.requests.RegisterRequest
import kr.easw.bidgaza.util.ScopeTaskManager
import kr.easw.bidgaza.util.wrapHttpStatus

class Authenticator(
    private val requester: Requester,
    private val taskManager: ScopeTaskManager,
    private val sessionData: PersistentDataProvider<LoginState>
) : ConnectionInterceptor {

    companion object {
        // ⚠️ TODO: 서버 안되서 임시로 해둔거라 서버 작동하면 Mock다 삭제 해야댐
        const val MOCK_MODE = true
        
        // Mock 테스트용 계정
        const val MOCK_USER_ID = "testuser"
        const val MOCK_PASSWORD = "test1234"
        const val MOCK_TOKEN = "mock-jwt-token-for-testing"
        const val MOCK_REFRESH_TOKEN = "mock-refresh-token"
        const val MOCK_IS_REALTOR = false  // true: 부동산 중개인, false: 일반 사용자
    }

    fun processLogin(
        context: Context,
        userName: String,
        password: String,
        onResult: (Either<NetworkCommunicationState, PlainAuthResponse>) -> Unit
    ) {
        // 🧪 Mock 모드: 서버 호출 없이 테스트
        if (MOCK_MODE) {
            taskManager.runAtIo {
                println("[MOCK] Login attempt - user: $userName")
                // 간단한 검증 (원하면 제거 가능)
                if (userName == MOCK_USER_ID && password == MOCK_PASSWORD) {
                    val mockResponse = PlainAuthResponse(MOCK_TOKEN, MOCK_REFRESH_TOKEN, MOCK_IS_REALTOR)
                    val data = LoginState(mockResponse.token, mockResponse.refreshToken, true)
                    updateAuthenticationData(context, data)
                    taskManager.runAtUI {
                        println("[MOCK] Login SUCCESS")
                        onResult(mockResponse.right())
                    }
                } else {
                    // 아무 계정이나 허용하려면 아래 주석 해제
                    val mockResponse = PlainAuthResponse(MOCK_TOKEN, MOCK_REFRESH_TOKEN, MOCK_IS_REALTOR)
                    val data = LoginState(mockResponse.token, mockResponse.refreshToken, true)
                    updateAuthenticationData(context, data)
                    taskManager.runAtUI {
                        println("[MOCK] Login SUCCESS (any credentials allowed)")
                        onResult(mockResponse.right())
                    }
                    // 틀린 계정 거부하려면 위 코드 삭제하고 아래 주석 해제
                    // taskManager.runAtUI {
                    //     println("[MOCK] Login FAILED - invalid credentials")
                    //     onResult(NetworkCommunicationState.UNAUTHORIZED.left())
                    // }
                }
            }
            return
        }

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
        // 🧪 Mock 모드
        if (MOCK_MODE) {
            taskManager.runAtIo {
                println("[MOCK] Register attempt")
                taskManager.runAtUI {
                    println("[MOCK] Register SUCCESS")
                    onResult(true.right())
                }
            }
            return
        }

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
        // 🧪 Mock 모드
        if (MOCK_MODE) {
            taskManager.runAtIo {
                println("[MOCK] Check duplication for: $id")
                taskManager.runAtUI {
                    // false = 중복 없음 (사용 가능)
                    println("[MOCK] ID available")
                    onResult(false.right())
                }
            }
            return
        }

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