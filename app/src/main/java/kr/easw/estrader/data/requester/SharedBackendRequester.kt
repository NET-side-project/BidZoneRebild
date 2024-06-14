package kr.easw.estrader.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.estrader.common.requests.RecruitmentDataRequest
import kr.easw.estrader.common.requests.RecruitmentDataResponse
import kr.easw.estrader.data.Authenticator
import kr.easw.estrader.data.Requester
import kr.easw.estrader.util.ScopeTaskManager
import kr.easw.estrader.util.WrappedNetworkResult
import kr.easw.estrader.util.wrapHttpStatus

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