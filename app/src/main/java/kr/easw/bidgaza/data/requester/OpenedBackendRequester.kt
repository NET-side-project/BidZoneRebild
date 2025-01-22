package kr.easw.bidgaza.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.bidgaza.data.Requester
import kr.easw.bidgaza.data.requests.EstateFetchRequest
import kr.easw.bidgaza.data.requests.EstateListFetchRequest
import kr.easw.bidgaza.data.requests.EstateSummary
import kr.easw.bidgaza.util.DetailedEstateResponse
import kr.easw.bidgaza.util.ScopeTaskManager
import kr.easw.bidgaza.util.WrappedNetworkResult
import kr.easw.bidgaza.util.wrapHttpStatus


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