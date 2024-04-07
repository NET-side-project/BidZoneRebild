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


    fun processLogin(username: String, password: String) {
        FirebaseMessaging.getInstance().token.addOnSuccessListener {
            viewModelScope.launch(Dispatchers.IO) {
                println("Posting login request")
                requester.post(
                    "/api/v1/auth/android/login",
                    AndroidAuthRequest(username, password, Settings.Secure.ANDROID_ID, it)
                ).onLeft {
                    session.postValue(it.wrapHttpStatus().left())
                }.onRight {
                    session.postValue(SessionData(it.token, it.refreshToken).right())
                }
            }
        }.addOnFailureListener {
            it.printStackTrace()
            session.postValue(NetworkCommunicationState.UNKNOWN_ERROR.left())
        }
    }

    suspend fun register(registerRequest: RegisterRequest): Either<Int, GenericSuccessResponse> {
        return requester.post<GenericSuccessResponse>("/api/v1/auth/register", registerRequest)
    }

    suspend fun checkDuplication(id: String): Either<Int, Boolean> {
        return requester.get<GenericStatusResponse>("/api/v1/auth/exists", CheckIdExistsRequest(id))
            .map { it.result }
    }
}