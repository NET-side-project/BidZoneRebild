package kr.easw.bidzone.util

import arrow.core.Either
import kr.easw.bidzone.data.enumeration.NetworkCommunicationState
import kr.easw.estrader.common.requests.EstateFetchResponse

typealias WrappedNetworkResult<T> = Either<NetworkCommunicationState, T>
typealias DetailedEstateResponse = WrappedNetworkResult<EstateFetchResponse.DetailedEstateData>
typealias UserScreenNavigator = (String, Boolean) -> Unit
typealias LoadingPanelToggle = (Boolean) -> Unit