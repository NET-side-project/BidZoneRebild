package kr.easw.estrader.data

import android.content.Context
import androidx.lifecycle.MutableLiveData
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.estrader.common.requests.CompleteContractRequest
import kr.easw.estrader.common.requests.CreateRecruitmentRequest
import kr.easw.estrader.common.requests.EstateFetchRequest
import kr.easw.estrader.common.requests.EstateListFetchRequest
import kr.easw.estrader.common.requests.EstateListFetchResponse
import kr.easw.estrader.common.requests.JoinRecruitmentRequest
import kr.easw.estrader.common.requests.MemberHeartbeatRequest
import kr.easw.estrader.common.requests.RecruitmentDataRequest
import kr.easw.estrader.common.requests.RecruitmentDataResponse
import kr.easw.estrader.data.enumeration.NetworkCommunicationState
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.DetailedEstateResponse
import kr.easw.estrader.util.WrappedNetworkResult
import kr.easw.estrader.util.WrappedRequesterResponse
import kr.easw.estrader.util.wrapHttpStatus


class ItemDataRequester(
    private val viewModel: EstraderViewModel, private val requester: Requester
) {
    val estateData = MutableLiveData<Map<Long, EstateListFetchResponse.SimpleEstateData>>()

    val recruitmentData = MutableLiveData<RecruitmentDataResponse.RecruitmentDetail>()

    fun requestItemData(
        context: Context, onComplete: (WrappedRequesterResponse) -> Unit = {}
    ) {
        estateData.value = emptyMap()
        viewModel.runAtIo {
            requester.request(
                context,
                HttpMethod.Get,
                "/api/v1/estate/list",
                EstateListFetchRequest,
                viewModel.authenticator
            ).onLeft {
                onComplete(it.wrapHttpStatus().left())
                viewModel.runAtUI {
                    estateData.postValue(emptyMap())
                    onComplete(it.wrapHttpStatus().left())
                }
            }.onRight { response ->
                viewModel.runAtUI {
                    estateData.postValue(response.list.associateBy { it.itemId })
                    onComplete(this.right())
                }
            }
        }
    }

    fun requestRecruitmentData(
        context: Context, recruitmentId: Long, onComplete: (WrappedNetworkResult<RecruitmentDataResponse>) -> Unit = {}
    ) {
        estateData.postValue(emptyMap())
        viewModel.runAtIo {
            requester.request(
                context,
                HttpMethod.Get,
                "/api/v1/estate/recruitments/data/${recruitmentId}",
                RecruitmentDataRequest,
                viewModel.authenticator
            ).onLeft {
                onComplete(it.wrapHttpStatus().left())
                viewModel.runAtUI {
                    estateData.postValue(emptyMap())
                    onComplete(it.wrapHttpStatus().left())
                }
            }.onRight { response ->
                viewModel.runAtUI {
                    recruitmentData.postValue(response.detail)
                    onComplete(response.right())
                }
            }
        }
    }


    fun requestDataById(
        context: Context, itemId: Long, unit: (DetailedEstateResponse) -> Unit
    ) {
        viewModel.runAtIo {
            viewModel.requester.request(
                context,
                HttpMethod.Get,
                "/api/v1/estate/data/${itemId}",
                EstateFetchRequest,
                viewModel.authenticator
            ).onLeft {
                viewModel.runAtUI { unit(it.wrapHttpStatus().left()) }
            }.onRight { response ->
                viewModel.runAtUI { unit(response.estate.right()) }
            }
        }
    }

    fun requestRecruitmentTo(
        context: Context,
        itemId: Long,
        offeringPrice: Long,
        unit: (WrappedNetworkResult<Long>) -> Unit
    ) {
        viewModel.runAtIo {
            viewModel.requester.request(
                context,
                HttpMethod.Post,
                "/api/v1/user/create",
                CreateRecruitmentRequest(itemId, offeringPrice),
                viewModel.authenticator
            ).onLeft {
                viewModel.runAtUI { unit(it.wrapHttpStatus().left()) }
            }.onRight { response ->
                if(response.isSuccess) {
                    viewModel.runAtUI { unit(response.recruitmentId.right()) }
                } else {
                    viewModel.runAtUI { unit(NetworkCommunicationState.BAD_REQUEST.left()) }
                }
            }
        }
    }

    fun applyRecruitment(
        context: Context,
        recruitmentId: Long,
        offeringPrice: Long,
        unit: (WrappedNetworkResult<Boolean>) -> Unit
    ) {
        viewModel.runAtIo {
            viewModel.requester.request(
                context,
                HttpMethod.Post,
                "/api/v1/dealer/join",
                JoinRecruitmentRequest(recruitmentId, offeringPrice),
                viewModel.authenticator
            ).onLeft {
                viewModel.runAtUI { unit(it.wrapHttpStatus().left()) }
            }.onRight { response ->
                viewModel.runAtUI { unit(response.result.right()) }
            }
        }
    }

    fun requestContractComplete(
        context: Context,
        recruitmentId: Long,
        applicantId: Long,
        unit: (WrappedNetworkResult<Boolean>) -> Unit
    ) {
        viewModel.runAtIo {
            viewModel.requester.request(
                context,
                HttpMethod.Post,
                "/api/v1/user/complete",
                CompleteContractRequest(recruitmentId, applicantId),
                viewModel.authenticator
            ).onLeft {
                viewModel.runAtUI { unit(it.wrapHttpStatus().left()) }
            }.onRight { response ->
                viewModel.runAtUI { unit(response.result.right()) }
            }
        }
    }

    fun heartBeat(context: Context) {
        viewModel.runAtIo {
            viewModel.requester.request(
                context,
                HttpMethod.Post,
                "/api/v1/dealer/heartbeat",
                MemberHeartbeatRequest,
                viewModel.authenticator
            )
        }
    }

}