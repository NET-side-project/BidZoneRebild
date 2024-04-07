package kr.easw.estrader.data.model

import android.provider.Settings
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kr.easw.estrader.common.requests.PlainAuthRequest
import kr.easw.estrader.data.ItemCache
import kr.easw.estrader.data.Registrar
import kr.easw.estrader.data.Requester
import kr.easw.estrader.data.SessionData
import kr.easw.estrader.data.UserListCache

class EstraderViewModel : ViewModel() {
    val requester = Requester("https://estrader.easw.trinarywolf.net/")

    val registrar = Registrar(requester)

    val cache = ItemCache()

    val listcache = UserListCache()
    val session = MutableLiveData<SessionData?>()

    fun processLogin(username: String, password: String) {
        println("processLogin")
        FirebaseMessaging.getInstance().token.addOnSuccessListener {
            println("Success: $it")
            viewModelScope.launch(Dispatchers.IO) {
                println("Posting login request")
                requester.post(
                    "/api/v1/auth/android/login",
                    AndroidAuthRequest(username, password, Settings.Secure.ANDROID_ID, it)
                ).onLeft {
                    println("Error: $it")
                    session.postValue(null)
                }.onRight {
                    println("Success login: $it")
                    session.postValue(SessionData(it.token, it.refreshToken))
                }
            }
        }.addOnFailureListener {
            it.printStackTrace()
            session.postValue(null)
        }
    }

    val isMessageReceived = MutableLiveData<Boolean>(false)

    fun onMessageReceived() {
        isMessageReceived.postValue(true)
    }
}