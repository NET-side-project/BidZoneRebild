package kr.easw.estrader.activity.user.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material.icons.outlined.Cottage
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.util.topBorder

@Composable
fun TitleFooterComponentInternal(
    destinationProvider: () -> String = { "" },
    navigator: (String) -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(40.dp)
            .topBorder(1.dp, Color.Gray),
        horizontalArrangement = Arrangement.Center
    ) {
        NavigationIconButton(
            icon = Icons.Outlined.Cottage,
            label = "홈",
            isSelected = destinationProvider() == "home",
            onClick = { navigator("home") }
        )

        NavigationIconButton(
            icon = Icons.AutoMirrored.Outlined.List,
            label = "리스트",
            isSelected = destinationProvider() == "list" || destinationProvider() == "itemDetail/{itemId}" ,
            onClick = { navigator("list") }
        )

        NavigationIconButton(
            icon = Icons.Outlined.Map,
            label = "지도",
            isSelected = destinationProvider() == "map",
            onClick = { navigator("map") }
        )

        NavigationIconButton(
            icon = Icons.Outlined.AccountBox,
            label = "내정보",
            isSelected = destinationProvider() == "profile",
            onClick = { navigator("profile") }
        )
    }
}

@Composable
fun NavigationIconButton(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        modifier = Modifier
            .padding(horizontal = 15.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(20.dp),
                tint = if (isSelected) Color(49, 108, 228) else Color(170, 170, 170)
            )
            Text(
                label,
                fontSize = 15.sp,
                color = if (isSelected) Color(49, 108, 228) else Color(170, 170, 170)
            )
        }
    }
}


@Composable
fun EstraderScreen.Component.Companion.TitleFooterComponent(
    destinationProvider: () -> String,
    navigator: (String) -> Unit
) = TitleFooterComponentInternal(destinationProvider, navigator)
