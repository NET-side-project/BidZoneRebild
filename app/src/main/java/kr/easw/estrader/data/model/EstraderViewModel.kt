package kr.easw.estrader.data.model

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
        viewModelScope.launch(Dispatchers.IO) {
            requester.post("/api/v1/auth/login", PlainAuthRequest(username, password)).onLeft {
                session.postValue(null)
            }.onRight {
                session.postValue(SessionData(it.token, it.refreshToken))
            }
        }
    }

    val isMessageReceived = MutableLiveData<Boolean>(false)

    fun onMessageReceived() {
        isMessageReceived.postValue(true)
    }
}