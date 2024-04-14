package kr.easw.estrader.activity.user

import android.widget.LinearLayout
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.naver.maps.geometry.LatLng
import com.naver.maps.map.CameraUpdate
import com.naver.maps.map.MapView
import com.naver.maps.map.NaverMap
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.util.UserScreenNavigator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun UserMapScreenInternal(navigator: UserScreenNavigator = { _, _ -> }) {
    val context = LocalContext.current
    val coffeeDrinks = arrayOf("전체", "아파트")
    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf(coffeeDrinks[0]) }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { context ->
                MapView(context).apply {
                    getMapAsync {
                        it.mapType = NaverMap.MapType.Basic
                        it.moveCamera(CameraUpdate.scrollTo(LatLng(36.6300312, 127.455085)))
                        it.uiSettings.isLocationButtonEnabled = true
                    }
                }
                LinearLayout(context)
            }, modifier = Modifier
                .fillMaxSize()
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(top = 10.dp)
                    .background(Color.Transparent),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Spacer(modifier = Modifier.widthIn(50.dp))
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = {
                        expanded = !expanded
                    },
                    modifier = Modifier
                        .weight(1f)
                        .wrapContentHeight()
                ) {
                    TextField(
                        value = selectedText,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                            .wrapContentHeight()
                            .background(Color.White),

                        colors = TextFieldDefaults.colors(unfocusedContainerColor = Color.Transparent),
                    )

                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        coffeeDrinks.forEach { item ->
                            DropdownMenuItem(
                                text = { Text(text = item) },
                                onClick = {
                                    selectedText = item
                                    expanded = false
                                    Toast.makeText(context, item, Toast.LENGTH_SHORT).show()
                                }
                            )
                        }
                    }
                }


                IconButton(onClick = { /*TODO*/ }, content = {
                    Icon(
                        Icons.Outlined.Menu,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp)
                    )
                }, modifier = Modifier.padding(horizontal = 10.dp))
            }



            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(30.dp)
                    .align(Alignment.CenterHorizontally)
                    .background(Color.White)
            ) {
                Text(
                    text = "여기에 텍스트 입력",
                    modifier = Modifier
                        .align(Alignment.CenterVertically)
                        .fillMaxWidth()
                )
            }
        }
    }
}


@Composable
fun EstraderScreen.Companion.UserMapScreen(navigator: UserScreenNavigator) =
    UserMapScreenInternal(navigator)