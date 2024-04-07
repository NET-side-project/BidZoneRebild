package kr.easw.estrader.data.model

import android.provider.Settings
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import arrow.core.Either
import arrow.core.left
import arrow.core.right
import com.google.firebase.messaging.FirebaseMessaging
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kr.easw.estrader.common.requests.AndroidAuthRequest
import kr.easw.estrader.data.ItemCache
import kr.easw.estrader.data.Authenticator
import kr.easw.estrader.data.Requester
import kr.easw.estrader.data.SessionData
import kr.easw.estrader.data.UserListCache
import kr.easw.estrader.data.enumeration.NetworkCommunicationState

class EstraderViewModel : ViewModel() {
    private val mainScope = MainScope()

    //    val requester = Requester("https://estrader.easw.trinarywolf.net/")
    val requester = Requester("http://10.0.2.2:8080")

    val authenticator = Authenticator(requester, this)

    val cache = ItemCache()

    val listcache = UserListCache()


    fun runAtIo(block: suspend () -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            block()
        }
    }

    fun runAtMain(block: suspend () -> Unit) {
        viewModelScope.launch(Dispatchers.Main) {
            block()
        }
    }

    fun runAtUI(block: suspend () -> Unit) {
        mainScope.launch {
            block()
        }
    }

}