package kr.easw.bidgaza.data.requests

import kotlinx.serialization.Serializable

@Serializable
data class EstateFetchResponse(
    val estate: EstateDetail
): Response

@Serializable
data class EstateDetail(
    val summary: EstateSummary,
    val bid: EstateBidDetail,
    val note: String
)

@Serializable
data class EstateBidDetail(
    val appraisalValue: Long,
    val minimumSellValue: Long,
    val droppedCount: Int,
    val saleDate: String,
)