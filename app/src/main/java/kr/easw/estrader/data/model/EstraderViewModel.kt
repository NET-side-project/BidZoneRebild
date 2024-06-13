package kr.easw.estrader.data.model

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kr.easw.estrader.data.Authenticator
import kr.easw.estrader.data.ContractStorage
import kr.easw.estrader.data.DealerData
import kr.easw.estrader.data.LoginState
import kr.easw.estrader.data.requester.BackendRequester
import kr.easw.estrader.data.PersistentDataProvider
import kr.easw.estrader.data.RecruitmentStorage
import kr.easw.estrader.data.Requester
import kr.easw.estrader.util.ScopeTaskManager

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class EstraderViewModel : ViewModel() {


//    val dealerData = DealerData()

//    val contractData = ContractStorage()

//    val recruitmentData = RecruitmentStorage()


    val dealerData = PersistentDataProvider.create<DealerData.RecruitmentData>()

    val contractData = PersistentDataProvider.create<ContractStorage.ContractData>()

    val recruitmentData = PersistentDataProvider.create<RecruitmentStorage.RecruitmentData>()

    val sessionData = PersistentDataProvider.create<LoginState>()

    val isLoggedIn = mutableStateOf(false)


    //    val requester = Requester("https://estrader.easw.trinarywolf.net/")
    val requester = Requester("http://fixed.trinarywolf.net:1883/")

    val taskManager = ScopeTaskManager(viewModelScope)

    val authenticator = Authenticator(requester, taskManager, sessionData)

    val backend = BackendRequester(requester, authenticator, taskManager)


    fun logout() {
        isLoggedIn.value = false
    }
}