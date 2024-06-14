package kr.easw.estrader.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.estrader.common.requests.JoinRecruitmentRequest
import kr.easw.estrader.common.requests.MemberHeartbeatRequest
import kr.easw.estrader.data.Authenticator
import kr.easw.estrader.data.Requester
import kr.easw.estrader.util.ScopeTaskManager
import kr.easw.estrader.util.WrappedNetworkResult
import kr.easw.estrader.util.wrapHttpStatus

class RealtorBackendRequester (
    private val requester: Requester,
    private val authenticator: Authenticator,
    private val taskManager: ScopeTaskManager
){
    fun applyRecruitment(
        context: Context,
        recruitmentId: Long,
        offeringPrice: Long,
        unit: (WrappedNetworkResult<Boolean>) -> Unit
    ) {
        taskManager.runAtIo {
            requester.request(
                context,
                HttpMethod.Post,
                "/api/v1/dealer/join",
                JoinRecruitmentRequest(recruitmentId, offeringPrice),
                authenticator
            ).onLeft {
                taskManager.runAtUI { unit(it.wrapHttpStatus().left()) }
            }.onRight { response ->
                taskManager.runAtUI { unit(response.result.right()) }
            }
        }
    }


    fun heartBeat(context: Context) {
        taskManager.runAtIo {
            requester.request(
                context,
                HttpMethod.Post,
                "/api/v1/dealer/heartbeat",
                MemberHeartbeatRequest,
                authenticator
            )
        }
    }

}