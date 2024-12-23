package kr.easw.bidzone.activity.newui.anchors

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.outlined.ManageAccounts
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
private fun BottomAnchor() {
    HorizontalDivider(thickness = 1.dp, color = Color.Gray)
    Row(
        Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButton(
            onClick = { /*TODO*/ }, Modifier.size(50.dp)
        ) {
            Icon(Icons.Default.Home, "Menu")
        }
        IconButton(
            onClick = { /*TODO*/ }, Modifier.size(50.dp)
        ) {
            Icon(Icons.Default.Map, "Menu")
        }
        IconButton(
            onClick = { /*TODO*/ }, Modifier.size(50.dp)
        ) {
            Icon(Icons.Outlined.ManageAccounts, "Menu")
        }
    }
}
