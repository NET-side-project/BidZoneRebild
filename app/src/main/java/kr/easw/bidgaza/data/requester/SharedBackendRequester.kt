package kr.easw.bidgaza.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.bidgaza.data.Authenticator
import kr.easw.bidgaza.data.Requester
import kr.easw.bidgaza.data.requests.RecruitmentDataRequest
import kr.easw.bidgaza.data.requests.RecruitmentDataResponse
import kr.easw.bidgaza.util.ScopeTaskManager
import kr.easw.bidgaza.util.WrappedNetworkResult
import kr.easw.bidgaza.util.wrapHttpStatus


class SharedBackendRequester (
    private val requester: Requester,
    private val authenticator: Authenticator,
    private val taskManager: ScopeTaskManager
){
    fun requestRecruitmentData(
        context: Context,
        recruitmentId: Long,
        onComplete: (WrappedNetworkResult<RecruitmentDataResponse>) -> Unit = {}
    ) {
        taskManager.runAtIo {
            requester.request(
                context,
                HttpMethod.Get,
                "/api/v1/estate/recruitments/data/${recruitmentId}",
                RecruitmentDataRequest,
                authenticator
            ).onLeft {
                onComplete(it.wrapHttpStatus().left())
                taskManager.runAtUI {
                    onComplete(it.wrapHttpStatus().left())
                }
            }.onRight { response ->
                taskManager.runAtUI {
                    onComplete(response.right())
                }
            }
        }
    }

}