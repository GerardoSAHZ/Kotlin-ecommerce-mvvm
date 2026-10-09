package com.gerardo.ecommerceappmvvm.presentation.screens.profile.info

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.gerardo.ecommerceappmvvm.presentation.MainActivity
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.info.components.ProfileContent
import com.google.gson.Gson

@SuppressLint("ContextCastToActivity")
@Composable
fun ProfileScreen(
    onUpdateProfileClick: (String) -> Unit,
    vm: ProfileViewModel = hiltViewModel(),
    gson: Gson = Gson()
) {


    val activity = LocalContext.current as? Activity

    Scaffold() { paddingValues ->
        ProfileContent(
            paddingValues = paddingValues,
            onLogoutClick = {
                vm.logout()
                activity?.finish()
                activity?.startActivity(Intent(activity, MainActivity::class.java))
                /*
                navController.navigate(Graph.AUTH) {
                    popUpTo(Graph.CLIENT) { inclusive = true }
                    popUpTo(Graph.ADMIN) { inclusive = true }
                    launchSingleTop = true
                }
                 */
            },
            onUpdateProfileClick = {
                vm.user?.let { user ->
                   onUpdateProfileClick(gson.toJson(user))
                }
            },
            vm.user
        )
    }
}