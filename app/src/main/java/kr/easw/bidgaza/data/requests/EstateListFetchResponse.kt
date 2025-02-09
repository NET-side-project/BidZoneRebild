package kr.easw.bidgaza.data.requests

import kotlinx.serialization.Serializable

@Serializable
data class EstateListFetchResponse(
    val list: List<EstateSummary>
): Response

/**
 * 경매 물건에 대한 요약된 정보를 담고 있는 데이터 클래스입니다.
 */
@Serializable
data class EstateSummary(
    /**
     * 물건의 고유 식별자입니다.
     * API에서의 모든 매물 데이터는 이 식별자로만 구분됩니다.
     */
    val id: Long,

    /**
     * 물건의 사건번호입니다.
     * [<년도>타경<순번>] 형태를 띕니다.
     */
    val caseNumber: String,

    /**
     * 경매가 이루어질 법원의 이름입니다.
     */
    val court: String,

    /**
     * 경매 매물의 주소입니다.
     */
    val address: String,

    /**
     * 경매 매물의 감정가입니다.
     */
    val appraisalValue: Long,

    /**
     * 경매 매물의 최저매각가격입니다.
     */
    val minimumSellValue: Long,

    /**
     * 경매 매물의 매각기일입니다.
     */
    val saleDate: String,

    /**
     * 경매 매물의 형태입니다.
     * 이 매물이 어떠한 매물인지를 나타냅니다. 아파트와 토지와 같은 데이터가 있습니다.
     */
    val type: String,

    /**
     * 경매 매물의 위도 좌표입니다.
     */
    val coordinateX: Double,

    /**
     * 경매 매물의 경도 좌표입니다.
     */
    val coordinateY: Double,

    /**
     * 경매 매물의 사진 URL입니다.
     * 이 값은 데이터가 비어있거나 여러 개의 URL을 가질 수 있습니다.
     */
    val photos: List<String>,
)