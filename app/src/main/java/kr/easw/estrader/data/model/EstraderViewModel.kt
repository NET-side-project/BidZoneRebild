package kr.easw.estrader.data.model

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kr.easw.estrader.data.Authenticator
import kr.easw.estrader.data.ContractStorage
import kr.easw.estrader.data.DealerData
import kr.easw.estrader.data.ItemDataRequester
import kr.easw.estrader.data.RecruitmentStorage
import kr.easw.estrader.data.Requester

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class EstraderViewModel : ViewModel() {
    private val mainScope = MainScope()

    //    val requester = Requester("https://estrader.easw.trinarywolf.net/")
    val requester = Requester("http://fixed.trinarywolf.net:1883/")

    val authenticator = Authenticator(requester, this)

    val data = ItemDataRequester(this, requester)

    val dealerData = DealerData()

    val contractData = ContractStorage()

    val recruitmentData = RecruitmentStorage()

    val isLoggedIn = mutableStateOf(false)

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
    fun loginstate(){
        isLoggedIn.value = true
    }
    fun logout() {
        isLoggedIn.value = false
    }
}