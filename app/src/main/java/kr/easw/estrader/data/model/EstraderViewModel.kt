package kr.easw.estrader.data.model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kr.easw.estrader.data.ItemCache
import kr.easw.estrader.data.Registrar
import kr.easw.estrader.data.Requester
import kr.easw.estrader.data.SessionData

class EstraderViewModel : ViewModel() {
    private val _session = MutableStateFlow<SessionData?>(null)

    val requester = Requester("https://estrader.easw.trinarywolf.net/api/rest")

    val registrar = Registrar(requester)

    val session = _session.asStateFlow()

    val cache = ItemCache()


    suspend fun loginWith(username: String, password: String) {

    }


}