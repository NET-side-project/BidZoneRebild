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
import kr.easw.estrader.common.requests.JoinRecruitmentRequest
import kr.easw.estrader.common.requests.MemberHeartbeatRequest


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