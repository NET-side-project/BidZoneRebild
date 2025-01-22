package kr.easw.bidgaza.util

import arrow.core.Either
import kr.easw.bidgaza.data.enumeration.NetworkCommunicationState
import kr.easw.bidgaza.data.requests.EstateDetail

typealias WrappedNetworkResult<T> = Either<NetworkCommunicationState, T>
typealias DetailedEstateResponse = WrappedNetworkResult<EstateDetail>
typealias UserScreenNavigator = (String, Boolean) -> Unit
typealias LoadingPanelToggle = (Boolean) -> Unit