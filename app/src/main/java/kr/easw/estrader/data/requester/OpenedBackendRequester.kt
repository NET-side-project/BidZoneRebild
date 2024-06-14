package kr.easw.estrader.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.estrader.common.requests.EstateFetchRequest
import kr.easw.estrader.common.requests.EstateListFetchRequest
import kr.easw.estrader.common.requests.EstateListFetchResponse
import kr.easw.estrader.data.Requester
import kr.easw.estrader.util.DetailedEstateResponse
import kr.easw.estrader.util.ScopeTaskManager
import kr.easw.estrader.util.WrappedNetworkResult
import kr.easw.estrader.util.wrapHttpStatus

class OpenedBackendRequester(private val taskManager: ScopeTaskManager, private val requester: Requester) {
    fun requestItemData(
        context: Context,
        onComplete: (WrappedNetworkResult<Map<Long, EstateListFetchResponse.SimpleEstateData>>) -> Unit = {}
    ) {
        taskManager.runAtIo {
            requester.request(
                context,
                HttpMethod.Get,
                "/api/v1/public/estate/list",
                EstateListFetchRequest,
            ).onLeft {
                taskManager.runAtUI {
                    onComplete(it.wrapHttpStatus().left())
                }
            }.onRight { response ->
                taskManager.runAtUI {
                    onComplete(response.list.associateBy { it.itemId }.right())
                }
            }
        }
    }


    fun requestDataById(
        context: Context, itemId: Long, unit: (DetailedEstateResponse) -> Unit
    ) {
        taskManager.runAtIo {
            requester.request(
                context,
                HttpMethod.Get,
                "/api/v1/public/estate/data/${itemId}",
                EstateFetchRequest,
            ).onLeft {
                taskManager.runAtUI { unit(it.wrapHttpStatus().left()) }
            }.onRight { response ->
                taskManager.runAtUI { unit(response.estate.right()) }
            }
        }
    }
}