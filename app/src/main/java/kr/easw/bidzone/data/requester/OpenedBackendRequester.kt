package kr.easw.bidzone.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.bidzone.data.Requester
import kr.easw.bidzone.data.requests.EstateFetchRequest
import kr.easw.bidzone.data.requests.EstateListFetchRequest
import kr.easw.bidzone.data.requests.EstateSummary
import kr.easw.bidzone.util.DetailedEstateResponse
import kr.easw.bidzone.util.ScopeTaskManager
import kr.easw.bidzone.util.WrappedNetworkResult
import kr.easw.bidzone.util.wrapHttpStatus


class OpenedBackendRequester(private val taskManager: ScopeTaskManager, private val requester: Requester) {
    fun requestItemData(
        context: Context,
        onComplete: (WrappedNetworkResult<Map<Long, EstateSummary>>) -> Unit = {}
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
                    onComplete(response.list.associateBy { it.id }.right())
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