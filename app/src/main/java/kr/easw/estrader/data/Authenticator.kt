package kr.easw.estrader.data

import android.provider.Settings
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import arrow.core.Either
import arrow.core.left
import arrow.core.right
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kr.easw.estrader.common.requests.AndroidAuthRequest
import kr.easw.estrader.common.requests.CheckIdExistsRequest
import kr.easw.estrader.common.requests.GenericStatusResponse
import kr.easw.estrader.common.requests.GenericSuccessResponse
import kr.easw.estrader.common.requests.RegisterRequest
import kr.easw.estrader.data.enumeration.NetworkCommunicationState
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.wrapHttpStatus

class Authenticator(private val requester: Requester, private val viewModel: EstraderViewModel) {

    val session = MutableLiveData<Either<NetworkCommunicationState, SessionData>>()

    fun processLogin(username: String, password: String, onResult: (Either<NetworkCommunicationState, SessionData>) -> Unit) {
        FirebaseMessaging.getInstance().token.addOnSuccessListener {
            viewModel.runAtIo {
                println("Posting login request")
                requester.post(
                    "/api/v1/auth/android/login",
                    AndroidAuthRequest(username, password, Settings.Secure.ANDROID_ID, it)
                ).onLeft {
                    session.postValue(it.wrapHttpStatus().left())
                    onResult(it.wrapHttpStatus().left())
                }.onRight {
                    session.postValue(SessionData(it.token, it.refreshToken).right())
                    onResult(SessionData(it.token, it.refreshToken).right())
                }
            }
        }.addOnFailureListener {
            it.printStackTrace()
            session.postValue(NetworkCommunicationState.UNKNOWN_ERROR.left())
            onResult(NetworkCommunicationState.UNKNOWN_ERROR.left())
        }
    }

    fun register(
        registerRequest: RegisterRequest,
        onResult: (Either<NetworkCommunicationState, Boolean>) -> Unit
    ) {
        viewModel.runAtIo {
            requester.get<GenericSuccessResponse>("/api/v1/auth/register", registerRequest)
                .onLeft {
                    onResult(it.wrapHttpStatus().left())
                }.onRight {
                    onResult(true.right())
                }
        }
    }
    fun checkDuplication(
        id: String,
        onResult: (Either<NetworkCommunicationState, Boolean>) -> Unit
    ) {
        viewModel.runAtIo {
            requester.get<GenericStatusResponse>(
                "/api/v1/auth/exists",
                CheckIdExistsRequest(id)
            )
                .onLeft {
                    onResult(it.wrapHttpStatus().left())
                }.onRight {
                    onResult(it.result.right())
                }
        }
    }
}