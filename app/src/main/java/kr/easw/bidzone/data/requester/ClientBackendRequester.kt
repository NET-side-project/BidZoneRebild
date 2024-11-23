package kr.easw.bidzone.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.bidzone.data.Authenticator
import kr.easw.bidzone.data.Requester
import kr.easw.bidzone.data.enumeration.NetworkCommunicationState
import kr.easw.bidzone.util.ScopeTaskManager
import kr.easw.bidzone.util.WrappedNetworkResult
import kr.easw.bidzone.util.wrapHttpStatus
import kr.easw.estrader.common.requests.CompleteContractRequest
import kr.easw.estrader.common.requests.CreateRecruitmentRequest


class ClientBackendRequester(
    private val requester: Requester, private val authenticator: Authenticator, private val taskManager: ScopeTaskManager
) {
    fun requestRecruitmentTo(
        context: Context,
        itemId: Long,
        offeringPrice: Long,
        unit: (WrappedNetworkResult<Long>) -> Unit
    ) {
        taskManager.runAtIo {
            requester.request(
                context,
                HttpMethod.Post,
                "/api/v1/user/create",
                CreateRecruitmentRequest(itemId, offeringPrice),
                authenticator
            ).onLeft {
                taskManager.runAtUI { unit(it.wrapHttpStatus().left()) }
            }.onRight { response ->
                if (response.isSuccess) {
                    taskManager.runAtUI { unit(response.recruitmentId.right()) }
                } else {
                    taskManager.runAtUI { unit(NetworkCommunicationState.BAD_REQUEST.left()) }
                }
            }
        }
    }

    fun requestContractComplete(
        context: Context,
        recruitmentId: Long,
        applicantId: Long,
        unit: (WrappedNetworkResult<Boolean>) -> Unit
    ) {
        taskManager.runAtIo {
            requester.request(
                context,
                HttpMethod.Post,
                "/api/v1/user/complete",
                CompleteContractRequest(recruitmentId, applicantId),
                authenticator
            ).onLeft {
                taskManager.runAtUI { unit(it.wrapHttpStatus().left()) }
            }.onRight { response ->
                taskManager.runAtUI { unit(response.result.right()) }
            }
        }
    }
}