package kr.easw.bidzone.data.model

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kr.easw.bidzone.activity.newui.calculateWeeklyIncrease
import kr.easw.bidzone.data.Authenticator
import kr.easw.bidzone.data.ContractStorage
import kr.easw.bidzone.data.DealerData
import kr.easw.bidzone.data.ItemData
import kr.easw.bidzone.data.ItemSearchData
import kr.easw.bidzone.data.LoginState
import kr.easw.bidzone.data.PersistentDataProvider
import kr.easw.bidzone.data.RecruitmentStorage
import kr.easw.bidzone.data.Requester
import kr.easw.bidzone.data.requester.BackendRequester
import kr.easw.bidzone.data.requests.RecruitmentDetail
import kr.easw.bidzone.util.ScopeTaskManager


val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class EstraderViewModel : ViewModel() {


    val dealerDataForContract = DealerData()

    val recruitmentDataForContract = RecruitmentStorage()

//    val contractData = ContractStorage()

//    val recruitmentData = RecruitmentStorage()

    // Backing property to avoid direct modification
    private val _showDialog = MutableStateFlow(false)
    val showDialog: StateFlow<Boolean> = _showDialog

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

    // Update dialog visibility
    fun setShowDialog(value: Boolean) {
        _showDialog.value = value
    }

    private val _weeklyIncrease = MutableStateFlow(0)

    val weeklyIncrease: StateFlow<Int> = _weeklyIncrease

    init {
        calculateWeeklyIncrease()
    }

    private fun calculateWeeklyIncrease() {
        viewModelScope.launch {
            val recruitmentDetails = getRecruitmentDetails()

            val increase = calculateWeeklyIncrease(recruitmentDetails)
            _weeklyIncrease.value = increase
        }
    }

    var itemData by mutableStateOf<ItemData?>(null)
        private set

    var itemSearchData by mutableStateOf<ItemSearchData?>(null)
        private set

    fun saveItemData(data: ItemData) {
        itemData = data
    }

    fun saveItemSearchData(data: ItemSearchData) {
        itemSearchData = data
    }

    var extractedData by mutableStateOf<Map<String, String>>(emptyMap())
        private set

    fun saveExtractedData(data: Map<String, String>) {
        extractedData = data
    }


    private fun getRecruitmentDetails(): List<RecruitmentDetail> {
        return listOf(
            RecruitmentDetail(
                recruitmentId = 20241120,
                itemId = 101,
                offeringPrice = 30000L,
                member = emptyList()
            ),
            RecruitmentDetail(
                recruitmentId = 20241127,
                itemId = 102,
                offeringPrice = 50000L,
                member = emptyList()
            )
        )
    }
}