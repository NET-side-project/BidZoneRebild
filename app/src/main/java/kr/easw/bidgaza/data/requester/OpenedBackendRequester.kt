package kr.easw.bidgaza.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.bidgaza.data.Requester
import kr.easw.bidgaza.data.requests.EstateBidDetail
import kr.easw.bidgaza.data.requests.EstateDetail
import kr.easw.bidgaza.data.requests.EstateFetchRequest
import kr.easw.bidgaza.data.requests.EstateListFetchRequest
import kr.easw.bidgaza.data.requests.EstateSummary
import kr.easw.bidgaza.util.DetailedEstateResponse
import kr.easw.bidgaza.util.ScopeTaskManager
import kr.easw.bidgaza.util.WrappedNetworkResult
import kr.easw.bidgaza.util.wrapHttpStatus


class OpenedBackendRequester(private val taskManager: ScopeTaskManager, private val requester: Requester) {
    
    companion object {
        // ⚠️ TODO: 서버 잘 대면 flase로 하거나 Mock  부분 삭제
        const val MOCK_MODE = true
        
        // Mock 매물 데이터 생성
        private fun createMockEstateList(): List<EstateSummary> = listOf(
            EstateSummary(
                id = 1,
                caseNumber = "2025타경12345",
                court = "서울중앙지방법원",
                address = "서울특별시 강남구 테헤란로 123",
                appraisalValue = 850000000,
                minimumSellValue = 680000000,
                saleDate = "2026-02-15",
                type = "아파트",
                coordinateX = 37.5012,
                coordinateY = 127.0396,
                photos = listOf(
                    "https://images.unsplash.com/photo-1545324418-cc1a3fa10c00?w=400",
                    "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?w=400"
                )
            ),
            EstateSummary(
                id = 2,
                caseNumber = "2025타경23456",
                court = "서울동부지방법원",
                address = "서울특별시 송파구 올림픽로 456",
                appraisalValue = 1200000000,
                minimumSellValue = 960000000,
                saleDate = "2026-02-20",
                type = "아파트",
                coordinateX = 37.5145,
                coordinateY = 127.1050,
                photos = listOf(
                    "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?w=400",
                    "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?w=400"
                )
            ),
            EstateSummary(
                id = 3,
                caseNumber = "2025타경34567",
                court = "수원지방법원",
                address = "경기도 수원시 영통구 광교로 789",
                appraisalValue = 650000000,
                minimumSellValue = 520000000,
                saleDate = "2026-02-25",
                type = "오피스텔",
                coordinateX = 37.2911,
                coordinateY = 127.0469,
                photos = listOf(
                    "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=400",
                    "https://images.unsplash.com/photo-1497366216548-37526070297c?w=400"
                )
            ),
            EstateSummary(
                id = 4,
                caseNumber = "2025타경45678",
                court = "인천지방법원",
                address = "인천광역시 연수구 송도동 100",
                appraisalValue = 450000000,
                minimumSellValue = 360000000,
                saleDate = "2026-03-01",
                type = "상가",
                coordinateX = 37.3830,
                coordinateY = 126.6564,
                photos = listOf(
                    "https://images.unsplash.com/photo-1441986300917-64674bd600d8?w=400",
                    "https://images.unsplash.com/photo-1604719312566-8912e9227c6a?w=400"
                )
            ),
            EstateSummary(
                id = 5,
                caseNumber = "2025타경56789",
                court = "대전지방법원",
                address = "대전광역시 유성구 대학로 200",
                appraisalValue = 320000000,
                minimumSellValue = 256000000,
                saleDate = "2026-03-05",
                type = "토지",
                coordinateX = 36.3623,
                coordinateY = 127.3562,
                photos = listOf(
                    "https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=400",
                    "https://images.unsplash.com/photo-1628624747186-a941c476b7ef?w=400"
                )
            )
        )
        
        private fun createMockEstateDetail(id: Long): EstateDetail {
            val summary = createMockEstateList().find { it.id == id } ?: createMockEstateList().first()
            return EstateDetail(
                summary = summary,
                bid = EstateBidDetail(
                    appraisalValue = summary.appraisalValue,
                    minimumSellValue = summary.minimumSellValue,
                    droppedCount = 1,
                    saleDate = summary.saleDate
                ),
                note = "Mock 테스트용 매물입니다. 실제 데이터가 아닙니다."
            )
        }
    }

    fun requestItemData(
        context: Context,
        onComplete: (WrappedNetworkResult<Map<Long, EstateSummary>>) -> Unit = {}
    ) {
        // 🧪 Mock 모드
        if (MOCK_MODE) {
            taskManager.runAtIo {
                println("[MOCK] Fetching estate list")
                val mockList = createMockEstateList()
                taskManager.runAtUI {
                    println("[MOCK] Returning ${mockList.size} mock estates")
                    onComplete(mockList.associateBy { it.id }.right())
                }
            }
            return
        }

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
        // 🧪 Mock 모드
        if (MOCK_MODE) {
            taskManager.runAtIo {
                println("[MOCK] Fetching estate detail for id: $itemId")
                val mockDetail = createMockEstateDetail(itemId)
                taskManager.runAtUI {
                    println("[MOCK] Returning mock estate detail")
                    unit(mockDetail.right())
                }
            }
            return
        }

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