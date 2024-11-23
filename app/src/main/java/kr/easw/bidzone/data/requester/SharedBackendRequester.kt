package kr.easw.bidzone.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.bidzone.data.Authenticator
import kr.easw.bidzone.data.Requester
import kr.easw.bidzone.util.ScopeTaskManager
import kr.easw.bidzone.util.WrappedNetworkResult
import kr.easw.bidzone.util.wrapHttpStatus
import kr.easw.estrader.common.requests.RecruitmentDataRequest
import kr.easw.estrader.common.requests.RecruitmentDataResponse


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