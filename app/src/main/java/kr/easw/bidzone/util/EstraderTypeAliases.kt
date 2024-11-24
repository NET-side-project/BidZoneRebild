package kr.easw.bidzone.util

import arrow.core.Either
import kr.easw.bidzone.data.enumeration.NetworkCommunicationState
import kr.easw.bidzone.data.requests.EstateDetail

typealias WrappedNetworkResult<T> = Either<NetworkCommunicationState, T>
typealias DetailedEstateResponse = WrappedNetworkResult<EstateDetail>
typealias UserScreenNavigator = (String, Boolean) -> Unit
typealias LoadingPanelToggle = (Boolean) -> Unit