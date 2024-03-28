package kr.easw.estrader.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import kr.easw.estrader.util.EmptyHandlerWrapperImpl
import kr.easw.estrader.util.HandlerWrapper

class HandlerWrapperProvider : PreviewParameterProvider<HandlerWrapper> {
    override val values: Sequence<HandlerWrapper>
        get() = sequenceOf(EmptyHandlerWrapperImpl())
}