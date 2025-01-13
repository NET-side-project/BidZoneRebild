package kr.easw.bidzone.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import io.sentry.Sentry
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kr.easw.bidzone.data.model.dataStore


private val KEY_ID = longPreferencesKey("recruitment_id")
private val KEY_CASE_ID = stringPreferencesKey("recruitment_case_id")
private val KEY_APPLICANT_NAME = stringPreferencesKey("recruitment_applicant_name")
private val KEY_OFFERING_PRICE = longPreferencesKey("recruitment_offering_price")

class RecruitmentStorage {

    suspend fun update(context: Context, data: RecruitmentData) {
        println("Updating recruitment data")
        context.dataStore.edit { settings ->
            settings[KEY_ID] = data.id
            settings[KEY_CASE_ID] = data.caseId
            settings[KEY_APPLICANT_NAME] = data.applicantName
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
                    it[KEY_CASE_ID] ?: "",
                    it[KEY_APPLICANT_NAME] ?: "",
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
            it.remove(KEY_APPLICANT_NAME)
            it.remove(KEY_OFFERING_PRICE)
        }
    }

    data class RecruitmentData(
        val id: Long,
        val caseId: String,
        val applicantName: String,
        val offeringPrice: Long
    )
}