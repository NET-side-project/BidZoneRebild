package kr.easw.bidgaza.activity.user

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.InsertEmoticon
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kr.easw.bidgaza.activity.EstraderScreen
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.data.model.EstraderViewModel
import kr.easw.bidgaza.util.UserScreenNavigator


@Composable
@Preview
fun UserProfileChangeScreenInternal(navigator: UserScreenNavigator = { _, _ -> }, state: EstraderViewModel = viewModel()) {
    val context = LocalContext.current
    val authData by state.authenticator.acquireAuthenticationLastData(context).observeAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Back button
        IconButton(onClick = {
            navigator("back", true)
        }) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (authData?.isLoggedIn == true) {
            ProfileComponent(navigator)
        } else {
            LoginComponent(navigator)
        }
    }

}

@Composable
private fun ProfileComponent(
    navigator: UserScreenNavigator = { _, _ -> }
) {

//    val changeAvatar = remember { mutableStateOf(false) }
//    if (changeAvatar.value){
//        AvatarPickerDialog(onDismiss = { changeAvatar.value = false })
//    }
    // Profile Section
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .wrapContentWidth()
//                .clickable {
//                    changeAvatar.value = true
//                }
        ){
            Image(
                painter = rememberAsyncImagePainter(
                    model = "https://png.pngtree.com/png-clipart/20240109/ourlarge/pngtree-cute-handsome-boy-character-cartoon-black-hair-png-image_11405582.png", placeholder = rememberVectorPainter(
                        image = Icons.Outlined.Image
                    )
                ),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .background(AppColors.SUB_COLOR, CircleShape)
                    .size(30.dp),
            ) {
                Icon(
                    Icons.Default.CameraAlt,
                    contentDescription = "Edit Profile",
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // User Information Form
    TextField(
        value = "test",
        onValueChange = {},
        label = { Text("User Name") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(16.dp))

//    TextField(
//        value = "010-xxxx-xxxx",
//        onValueChange = {},
//        label = { Text("Phone Number") },
//        modifier = Modifier.fillMaxWidth()
//    )
//
//    Spacer(modifier = Modifier.height(16.dp))

//    TextField(
//        value = "example@example.com",
//        onValueChange = {},
//        label = { Text("Email") },
//        modifier = Modifier.fillMaxWidth()
//    )
//
//    Spacer(modifier = Modifier.height(16.dp))

//    TextField(
//        value = "충청북도 청주시 서원구",
//        onValueChange = {},
//        label = { Text("관심 지역") },
//        modifier = Modifier.fillMaxWidth()
//    )
//
//    Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
//    Divider(color = AppColors.LINE_COLOR, thickness = 1.dp)
//    Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
//
//    // Save Button
//    Button(
//        onClick = { /* Handle logout */ },
//        modifier = Modifier.fillMaxWidth(),
//        colors = ButtonDefaults.buttonColors(AppColors.MAIN_COLOR),
//        shape = RoundedCornerShape(10.dp)
//    ) {
//        WrappedText(
//            Modifier.containerContents(), "Save", 14.sp, Color.White, align = TextAlign.Center
//        )
//    }
}

@Composable
private fun LoginComponent(
    navigator: UserScreenNavigator = { _, _ -> }
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable {
                navigator("signin", true)
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "로그인 및 회원 가입", fontSize = 18.sp, color = AppColors.BLACK, fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.width(16.dp))

        IconButton(
            onClick = { }, modifier = Modifier
                .size(16.dp)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, "Forward")
        }
    }

    Column(
        Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        HorizontalDivider(color = AppColors.Gray300)
    }
}

@Composable
fun AvatarPickerDialog(onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Choose Avatar")
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AvatarOption(Icons.Default.CameraAlt, "Camera")
                    AvatarOption(Icons.Default.Person, "Profile")
                    AvatarOption(Icons.Default.Face, "Face")
                    AvatarOption(Icons.Default.Pets, "Pets")
                    AvatarOption(Icons.Default.InsertEmoticon, "Emoji")
                }
            }
        }
    }
}

@Composable
fun AvatarOption(icon: ImageVector, contentDescription: String) {
    IconButton(onClick = { /* Handle avatar selection */ }) {
        Icon(icon, contentDescription = contentDescription, modifier = Modifier.size(50.dp))
    }
}

@Composable
fun EstraderScreen.Companion.UserProfileChangeScreen(navigator: UserScreenNavigator) =
    UserProfileChangeScreenInternal(navigator)
