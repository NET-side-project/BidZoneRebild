package kr.easw.estrader.activity.newui

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.naver.maps.geometry.LatLng
import com.naver.maps.map.CameraPosition
import com.naver.maps.map.compose.CameraPositionState
import com.naver.maps.map.compose.ExperimentalNaverMapApi
import com.naver.maps.map.compose.MapProperties
import com.naver.maps.map.compose.MapType
import com.naver.maps.map.compose.MapUiSettings
import com.naver.maps.map.compose.NaverMap
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.VerticalSpacer

@OptIn(ExperimentalNaverMapApi::class)
@Composable
fun NewMapScreen(redirector: (String) -> Unit, id: Long, model: EstraderViewModel = viewModel()) {
    Box(modifier = Modifier.fillMaxSize()) {
//        AndroidView(
//            factory = { context ->
//                MapView(context).apply {
//                    println("Mapview initializing")
//                    getMapAsync {
//                        println("Getmap Async.")
//                        it.mapType = NaverMap.MapType.Basic
//                        it.moveCamera(CameraUpdate.scrollTo(LatLng(36.6300312, 127.455085)))
//                        it.uiSettings.isLocationButtonEnabled = false
//                    }
//                }
//                LinearLayout(context)
//            }, modifier = Modifier
//                .fillMaxSize()
//                .align(Alignment.TopCenter)
//        )

        NaverMap(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.TopCenter),
            properties = MapProperties(
                MapType.Basic,
            ),
            cameraPositionState = remember {
                CameraPositionState(
                    position = CameraPosition(
                        LatLng(36.6300312, 127.455085), 15.0
                    )
                )
            },
            uiSettings = MapUiSettings(
                isLocationButtonEnabled = false
            )
        )

        var height by remember {
            mutableStateOf(200.dp)
        }
        if (height > 0.dp) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(height)
                    .clip(RoundedCornerShape(topStart = 15.dp, topEnd = 15.dp))
                    .background(Color.White)
                    .align(Alignment.BottomCenter)
                    .shadow(1.dp)
            ) {
                Column {
                    VerticalSpacer(10.dp)
                    Column(
                        Modifier
                            .width(30.dp)
                            .height(5.dp)
                            .background(Color.Gray)
                            .clip(RoundedCornerShape(25.dp))
                            .draggable(
                                orientation = Orientation.Vertical,
                                state = rememberDraggableState {
                                    height -= it.dp / 2
                                })
                    ) {}
                    VerticalSpacer(10.dp)

                }
            }
        }
    }
}