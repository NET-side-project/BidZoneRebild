package kr.easw.bidgaza.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import io.sentry.Sentry
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kr.easw.bidgaza.data.model.dataStore

private val KEY_ID = longPreferencesKey("dealear_recruitment_id")
private val KEY_CASE_ID = stringPreferencesKey("dealer_case_id")
private val KEY_ITEM_ID = longPreferencesKey("dealer_item_id")
private val KEY_IMAGE_URL = stringPreferencesKey("dealer_image_url")
private val KEY_OFFERING_PRICE = longPreferencesKey("dealer_offering_price")

class DealerData {

    suspend fun update(context: Context, data: RecruitmentData) {
        context.dataStore.edit { settings ->
            settings[KEY_ID] = data.recruitmentId
            settings[KEY_CASE_ID] = data.caseId
            settings[KEY_ITEM_ID] = data.itemId
            settings[KEY_IMAGE_URL] = data.imageUrl
            settings[KEY_OFFERING_PRICE] = data.offeringPrice
        }
    }

    fun acquireLastData(context: Context): LiveData<RecruitmentData?> {
        return context.dataStore.data.map {
            if (it[KEY_ID] == null) {
                return@map null
            } else {
                RecruitmentData(
                    it[KEY_ID] ?: 0L,
                    it[KEY_ITEM_ID] ?: 0L,
                    it[KEY_CASE_ID] ?: "",
                    it[KEY_IMAGE_URL] ?: "",
                    it[KEY_OFFERING_PRICE] ?: 0L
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
            it.remove(KEY_CASE_ID)
            it.remove(KEY_ITEM_ID)
            it.remove(KEY_IMAGE_URL)
            it.remove(KEY_OFFERING_PRICE)
        }
    }

    data class RecruitmentData(
        val recruitmentId: Long,
        val itemId: Long,
        val caseId: String,
        val imageUrl: String,
        val offeringPrice: Long
    )
}