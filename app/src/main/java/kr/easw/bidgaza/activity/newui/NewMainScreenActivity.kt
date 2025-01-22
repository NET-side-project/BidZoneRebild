package kr.easw.bidgaza.activity.newui

import ItemDetailScreen
import WebViewScreen
import android.Manifest
import android.app.AlertDialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings.ACTION_APP_NOTIFICATION_SETTINGS
import android.provider.Settings.EXTRA_APP_PACKAGE
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import io.sentry.Sentry
import kr.easw.bidgaza.activity.ErrorScreen
import kr.easw.bidgaza.activity.EstraderScreen
import kr.easw.bidgaza.activity.user.UserProfileChangeScreen
import kr.easw.bidgaza.activity.user.UserProfileScreen
import kr.easw.bidgaza.data.model.EstraderViewModel
import kr.easw.bidgaza.util.UserScreenNavigator


class NewMainScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current
            val model = viewModel<EstraderViewModel>()
            LaunchedEffect(Unit) {
                model.contractDataForContract.eraseLastData(context)
                model.dealerDataForContract.eraseLastData(context)
                model.recruitmentDataForContract.eraseLastData(context)
                model.sessionData.erase(context)
            }
            val controller = rememberNavController()
            val redirector: (String) -> Unit = {
                if (it == "back") {
                    controller.popBackStack()
                } else {
                    controller.navigate(it)
                }
            }
            val router: UserScreenNavigator = { route, header ->
                if (route == "back") {
                    controller.popBackStack()
                } else {
                    controller.navigate(route)
                }
            }
            val redirectorAndPopUp: (String) -> Unit = {
                controller.navigate(it) {
                    popUpTo(controller.graph.startDestinationId) { inclusive = true }
                }
            }
            val routerAndPopUp: UserScreenNavigator = { route, header ->
                controller.navigate(route) {
                    popUpTo(controller.graph.startDestinationId) { inclusive = true }
                }
            }

            NavHost(navController = controller, startDestination = "home") {
                composable("home") {
                    NewMainScreen(redirector)
                }
                composable("trader") {
                    NewTraderMainScreen(redirector)
                }
                composable("map") {
                    NewMapScreen(redirector, -1L)
                }
                composable("map/{id}", arguments = listOf(navArgument("id") { type = NavType.LongType })) {
                    NewMapScreen(redirector, it.arguments?.getLong("id") ?: -1L)
                }
                composable(
                    route = "webview?url={url}",
                    arguments = listOf(navArgument("url") { type = NavType.StringType })
                ) {
                    WebViewScreen(mUrl = it.arguments?.getString("url") ?: "")
                }
                composable("profile") {
                    EstraderScreen.UserProfileScreen(router)
                }
                composable("userinfochange") {
                    EstraderScreen.UserProfileChangeScreen(router)
                }
                composable(
                    "itemDetail/{itemId}",
                    arguments = listOf(navArgument("itemId") { type = NavType.LongType })
                ) {
                    EstraderScreen.ItemDetailScreen(
                        itemId = it.arguments!!.getLong("itemId"),
                        router
                    )
                }
                composable("network_error") {
                    ErrorScreen(controller)
                }
                composable("item_confirm") {
                    ItemConfirmScreen(redirector, model)
                }
                composable("ItemSearchScreen") {
                    ItemSearchScreen(redirector, model)
                }
                composable("title") {
                    // TODO
                }
                composable("signin") {
                    NewSignInScreen(navigator = redirector, navigatorAndPopUp = redirectorAndPopUp)
                }
                composable("member_type") {
                    NewMemberTypeScreen(navigator = redirector)
                }
                composable("user_signup") {
                    NewUserSignUpScreen(navigator = redirector, navigatorAndPopUp = redirectorAndPopUp)
                }
                composable("trader_signup") {
                    NewTraderSignUpScreen(navigator = redirector, navigatorAndPopUp = redirectorAndPopUp)
                }
                composable("findid") {
                    NewFindIDScreen(navigator = redirector)
                }
                composable("findpw") {
                    NewFindPWScreen(navigator = redirector)
                }
            }
        }

        askNotificationPermission()
    }

    // Declare the launcher at the top of your Activity/Fragment:
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { isGranted: Boolean ->
        if (isGranted) {
            // FCM SDK (and your app) can post notifications.
            Toast.makeText(this, "POST NOTIFICATIONS permission are accepted.", Toast.LENGTH_SHORT).show()
        } else {
            // TODO: Inform user that that your app will not show notifications.
            Toast.makeText(this, "POST NOTIFICATIONS permission are not accepted.", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun askNotificationPermission() {
        // This is only necessary for API level >= 33 (TIRAMISU)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) ==
                PackageManager.PERMISSION_GRANTED
            ) {
                // FCM SDK (and your app) can post notifications.
            } else if (shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS)) {
                // TODO: display an educational UI explaining to the user the features that will be enabled
                //       by them granting the POST_NOTIFICATION permission. This UI should provide the user
                //       "OK" and "No thanks" buttons. If the user selects "OK," directly request the permission.
                //       If the user selects "No thanks," allow the user to continue without notifications.
                alertPermission(this)
            } else {
                // Directly ask for the permission
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    /**
     * The user clicks positive Button, the app will pop up ACTION_APP_NOTIFICATION_SETTINGS.
     * This ACTION_APP_NOTIFICATION_SETTINGS can set up notification permission.
     */
    @RequiresApi(Build.VERSION_CODES.O)
    private fun alertPermission(context: Context) {
        AlertDialog.Builder(this).apply {
            setTitle("Permission Required")
            setMessage("This app requires permission to access the post notification.")
            setCancelable(false)
            setPositiveButton("Accept") { dialog, _ ->
                dialog.dismiss()
                Toast.makeText(context, "If you didn't accept the permission, you not receiving push notification.", Toast.LENGTH_SHORT).show()
                notificationInfoActivity()
            }
            setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
                Toast.makeText(context, "POST NOTIFICATIONS permission are not accepted.", Toast.LENGTH_SHORT).show()
                finish()
            }
            create()
            show()
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun notificationInfoActivity() {
        val intent = Intent(ACTION_APP_NOTIFICATION_SETTINGS)
        intent.putExtra(EXTRA_APP_PACKAGE, packageName)
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Sentry.captureException(e)
            finish()
        }
    }
}