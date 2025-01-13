package kr.easw.bidzone.activity.component

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun CustomAlertDialog(
    onClickConfirm: () -> Unit,
    onClickCancel: () -> Unit
) {
    AlertDialog(
        onDismissRequest = {
            // Dismiss the dialog when the user touches outside or presses the back button again.
            onClickCancel()
        },
        title = { Text("Exit") },
        text = { Text("Are you sure you want to exit the app?") },
        confirmButton = {
            TextButton(
                onClick = {
                    // Finish the Activity if "Yes" is pressed.
                    onClickConfirm()
                }
            ) {
                Text("Yes")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    // Dismiss the dialog if "No" is pressed.
                    onClickCancel()
                }
            ) {
                Text("No")
            }
        }
    )
}