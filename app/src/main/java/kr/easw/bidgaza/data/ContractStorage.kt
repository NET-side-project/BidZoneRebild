package kr.easw.bidgaza.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import io.sentry.Sentry
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kr.easw.bidgaza.data.model.dataStore


private val KEY_ID = longPreferencesKey("contract_id")
private val KEY_CONTRACT_SUCCEED = booleanPreferencesKey("contract_succeed")

class ContractStorage {

    suspend fun update(context: Context, data: ContractData) {
        println("Updating contract data")
        context.dataStore.edit { settings ->
            settings[KEY_ID] = data.id
            settings[KEY_CONTRACT_SUCCEED] = data.isSuccess
        }
    }

    fun acquireLastData(context: Context): LiveData<ContractData?> {
        return context.dataStore.data.map {
            if (it[KEY_ID] == null) {
                return@map null
            } else {
                ContractData(
                    it[KEY_ID] ?: 0L,
                    it[KEY_CONTRACT_SUCCEED] ?: false
                )
            }
        }.catch { exception ->
            Sentry.captureException(exception)
            emit(null) // Emit a default value or handle accordingly
        }.asLiveData()
    }

    suspend fun eraseLastData(context: Context) {
        context.dataStore.edit {
            it.remove(KEY_ID)
            it.remove(KEY_CONTRACT_SUCCEED)
        }
    }

    data class ContractData(
        val id: Long,
        val isSuccess: Boolean
    )
}