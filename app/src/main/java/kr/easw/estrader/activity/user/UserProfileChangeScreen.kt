package kr.easw.estrader.activity.user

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
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.InsertEmoticon
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.rememberAsyncImagePainter
import coil.compose.rememberImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.UserScreenNavigator
import kr.easw.estrader.util.WrappedText
import kr.easw.estrader.util.containerContents

@Composable
@Preview
fun UserProfileChangeScreenInternal(navigator: UserScreenNavigator = { _, _ -> }) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        val changeAvatar = remember { mutableStateOf(false) }
        if (changeAvatar.value){
            AvatarPickerDialog(onDismiss = { changeAvatar.value = false })
        }
        // Back button
        IconButton(onClick = {
            navigator("profile", true)
        }) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Profile Section
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .wrapContentWidth()
                    .clickable {
                        changeAvatar.value = true
                    }
            ){
                Image(
                    painter = rememberAsyncImagePainter(
                        model = "https://i.pinimg.com/474x/22/19/f2/2219f2ca90f8caf07f24771d5e2ec0a4.jpg", placeholder = rememberVectorPainter(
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
            value = "Example",
            onValueChange = {},
            label = { Text("User Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = "010-xxxx-xxxx",
            onValueChange = {},
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = "example@example.com",
            onValueChange = {},
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = "충청북도 청주시 서원구",
            onValueChange = {},
            label = { Text("관심 지역") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
        Divider(color = AppColors.LINE_COLOR, thickness = 1.dp)
        Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))

        // Save Button
        Button(
            onClick = { /* Handle logout */ },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(AppColors.MAIN_COLOR),
            shape = RoundedCornerShape(10.dp)
        ) {
            WrappedText(
                Modifier.containerContents(), "Save", 14.sp, Color.White, align = TextAlign.Center
            )
        }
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
