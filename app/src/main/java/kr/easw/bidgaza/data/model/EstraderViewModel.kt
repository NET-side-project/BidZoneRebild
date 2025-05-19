package kr.easw.bidgaza.data.model

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kr.easw.bidgaza.data.Authenticator
import kr.easw.bidgaza.data.ContractStorage
import kr.easw.bidgaza.data.DealerData
import kr.easw.bidgaza.data.ItemSearchData
import kr.easw.bidgaza.data.LoginState
import kr.easw.bidgaza.data.PersistentDataProvider
import kr.easw.bidgaza.data.RecruitmentStorage
import kr.easw.bidgaza.data.Requester
import kr.easw.bidgaza.data.requester.BackendRequester
import kr.easw.bidgaza.util.ScopeTaskManager

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class EstraderViewModel : ViewModel() {

    val dealerDataForContract = DealerData()

    val recruitmentDataForContract = RecruitmentStorage()

    val contractDataForContract = ContractStorage()

//    val dealerData = PersistentDataProvider.create<DealerData.RecruitmentData>()
//
//    val contractData = PersistentDataProvider.create<ContractStorage.ContractData>()
//
//    val recruitmentData = PersistentDataProvider.create<RecruitmentStorage.RecruitmentData>()

    val sessionData = PersistentDataProvider.create<LoginState>()

    val isLoggedIn = mutableStateOf(false)

    //    val requester = Requester("https://estrader.easw.trinarywolf.net/")
    val requester = Requester("https://easwc409.cbnu.ac.kr")

    val taskManager = ScopeTaskManager(viewModelScope)

    val authenticator = Authenticator(requester, taskManager, sessionData)

    val backend = BackendRequester(requester, authenticator, taskManager)

    fun logout() {
        isLoggedIn.value = false
    }

    var itemSearchData by mutableStateOf<ItemSearchData?>(null)
        private set

    fun saveItemSearchData(data: ItemSearchData) {
        itemSearchData = data
    }
}