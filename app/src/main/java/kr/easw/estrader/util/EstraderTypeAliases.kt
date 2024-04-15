package kr.easw.estrader.util

import arrow.core.Either
import kr.easw.estrader.common.requests.EstateFetchResponse
import kr.easw.estrader.common.requests.EstateListFetchResponse
import kr.easw.estrader.data.ItemDataRequester
import kr.easw.estrader.data.enumeration.NetworkCommunicationState

typealias WrappedNetworkResult<T> = Either<NetworkCommunicationState, T>
typealias WrappedRequesterResponse = WrappedNetworkResult<ItemDataRequester>
typealias EstateResponse = WrappedNetworkResult<EstateListFetchResponse.SimpleEstateData>
typealias DetailedEstateResponse = WrappedNetworkResult<EstateFetchResponse.DetailedEstateData>
typealias UserScreenNavigator = (String, Boolean) -> Unit
typealias LoadingPanelToggle = (Boolean) -> Unit