package kr.easw.bidzone.activity.newui.anchors

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.PinDrop
import androidx.compose.material.icons.outlined.Web
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TopAnchor(
    redirector: (String) -> Unit,
    onMenuToggle: () -> Unit
) {
    Box(
        Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(horizontal = 15.dp, vertical = 10.dp)
    ) {
//        IconButton(
//            onClick = { onMenuToggle() },
//            Modifier
//                .align(Alignment.CenterStart)
//                .size(50.dp)
//        ) {
            Icon(
                Icons.Outlined.Home,
                "Home",
                Modifier
                    .align(Alignment.CenterStart)
                    .size(30.dp)
            )
//        }
        Row(Modifier.align(Alignment.CenterEnd)) {
            IconButton(
                onClick = { redirector("webview?url=https://oncorp.kamco.or.kr:9449/program/courtauction-link.jsp") },
                Modifier.size(50.dp)
            ) {
                Icon(Icons.Outlined.Web, "WebView")
            }

            IconButton(
                onClick = { redirector("map") }, Modifier.size(50.dp)
            ) {
                Icon(Icons.Outlined.PinDrop, "Contract")
            }
//            IconButton(
//                onClick = { }, Modifier.size(50.dp)
//            ) {
//                Icon(Icons.Outlined.ShoppingBag, "Contract")
//            }
            IconButton(
                onClick = { redirector("profile") }, Modifier.size(50.dp)
            ) {
                Icon(Icons.Outlined.Notifications, "Contract")
            }
        }
    }
}