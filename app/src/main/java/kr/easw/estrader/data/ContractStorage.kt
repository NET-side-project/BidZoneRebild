package kr.easw.estrader.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import kotlinx.coroutines.flow.map
import kr.easw.estrader.data.model.dataStore


private val KEY_ID = longPreferencesKey("contract_id")

class ContractStorage {

    suspend fun update(context: Context, data: ContractData) {
        println("Updating contract data")
        context.dataStore.edit { settings ->
            settings[KEY_ID] = data.id
        }
    }

    fun acquireLastData(context: Context): LiveData<ContractData?> {
        return context.dataStore.data.map {
            if (it[KEY_ID] == null) {
                return@map null
            } else {
                ContractData(
                    it[KEY_ID] ?: 0L
                )
            }
        }.asLiveData()
    }

    suspend fun eraseLastData(context: Context) {
        context.dataStore.edit {
            it.remove(KEY_ID)
        }
    }

    data class ContractData(
        val id: Long
    )
}