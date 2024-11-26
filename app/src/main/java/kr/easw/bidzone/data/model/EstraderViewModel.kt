package kr.easw.bidzone.data.model

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kr.easw.bidzone.data.Authenticator
import kr.easw.bidzone.data.ContractStorage
import kr.easw.bidzone.data.DealerData
import kr.easw.bidzone.data.LoginState
import kr.easw.bidzone.data.PersistentDataProvider
import kr.easw.bidzone.data.RecruitmentStorage
import kr.easw.bidzone.data.Requester
import kr.easw.bidzone.data.requester.BackendRequester
import kr.easw.bidzone.util.ScopeTaskManager


val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class EstraderViewModel : ViewModel() {


    val dealerDataForContract = DealerData()

//    val contractData = ContractStorage()

//    val recruitmentData = RecruitmentStorage()


    val dealerData = PersistentDataProvider.create<DealerData.RecruitmentData>()

    val contractData = PersistentDataProvider.create<ContractStorage.ContractData>()

    val recruitmentData = PersistentDataProvider.create<RecruitmentStorage.RecruitmentData>()

    val sessionData = PersistentDataProvider.create<LoginState>()

    val isLoggedIn = mutableStateOf(false)


    //    val requester = Requester("https://estrader.easw.trinarywolf.net/")
    val requester = Requester("https://b0b2-203-255-92-112.ngrok-free.app/")

    val taskManager = ScopeTaskManager(viewModelScope)

    val authenticator = Authenticator(requester, taskManager, sessionData)

    val backend = BackendRequester(requester, authenticator, taskManager)


    fun logout() {
        isLoggedIn.value = false
    }
}