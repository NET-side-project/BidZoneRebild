package kr.easw.bidgaza.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.bidgaza.data.Authenticator
import kr.easw.bidgaza.data.Requester
import kr.easw.bidgaza.data.requests.JoinRecruitmentRequest
import kr.easw.bidgaza.data.requests.MemberHeartbeatRequest
import kr.easw.bidgaza.util.ScopeTaskManager
import kr.easw.bidgaza.util.WrappedNetworkResult
import kr.easw.bidgaza.util.wrapHttpStatus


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


    suspend fun heartBeat(context: Context) {
        requester.request(
            context,
            HttpMethod.Post,
            "/api/v1/dealer/heartbeat",
            MemberHeartbeatRequest,
            authenticator
        )
    }

}