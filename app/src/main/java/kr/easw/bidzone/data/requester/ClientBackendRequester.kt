package kr.easw.bidzone.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.bidzone.data.Authenticator
import kr.easw.bidzone.data.Requester
import kr.easw.bidzone.data.enumeration.NetworkCommunicationState
import kr.easw.bidzone.data.requests.CompleteContractRequest
import kr.easw.bidzone.data.requests.CreateRecruitmentRequest
import kr.easw.bidzone.data.requests.EstateBidDetail
import kr.easw.bidzone.data.requests.EstateDetail
import kr.easw.bidzone.data.requests.EstateListFetchRequest
import kr.easw.bidzone.data.requests.EstateSearchRequest
import kr.easw.bidzone.data.requests.EstateSummary
import kr.easw.bidzone.util.ScopeTaskManager
import kr.easw.bidzone.util.WrappedNetworkResult
import kr.easw.bidzone.util.wrapHttpStatus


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

    fun requestEstateTo(
        context: Context,
        caseNumber: String,
        court: String,
        address: String,
        type: String,
        coordinateX: Double = 0.0,
        coordinateY: Double = 0.0,
        photos: List<String>,
        standardDate: String,
        appraisalValue: Long,
        minimumSellValue: Long,
        droppedCount: Int,
        note: String,
        unit: (WrappedNetworkResult<Boolean>) -> Unit
    ) {
        taskManager.runAtIo {
            requester.request(
                context,
                HttpMethod.Put,
                "/api/v1/user/estate",
                EstateSearchRequest(
                    estate = EstateDetail(
                        summary = EstateSummary(
                            id = 0,
                            caseNumber = caseNumber,
                            court = court,
                            address = address,
                            appraisalValue = appraisalValue,
                            type = type,
                            coordinateX = coordinateX,
                            coordinateY = coordinateY,
                            photos = photos,
                            standardDate = standardDate,
                        ),
                        bid = EstateBidDetail(
                            appraisalValue = appraisalValue,
                            minimumSellValue = minimumSellValue,
                            droppedCount = droppedCount
                        ),
                        note = note
                    )
                ),
                authenticator
            ).onLeft {
                taskManager.runAtUI { unit(it.wrapHttpStatus().left()) }
            }.onRight { response ->
                if (!response.isSuccess) {
                    taskManager.runAtUI { unit(NetworkCommunicationState.BAD_REQUEST.left()) }
                }
            }
        }
    }

    fun requestItemsBySearcher(
        context: Context,
        onComplete: (WrappedNetworkResult<Map<Long, EstateSummary>>) -> Unit = {}
    ) {
        taskManager.runAtIo {
            requester.request(
                context,
                HttpMethod.Get,
                "/api/v1/user/estate/list",
                EstateListFetchRequest,
                authenticator
            ).onLeft {
                taskManager.runAtUI {
                    onComplete(it.wrapHttpStatus().left())
                }
            }.onRight { response ->
                taskManager.runAtUI {
                    onComplete(response.list.associateBy { it.id }.right())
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