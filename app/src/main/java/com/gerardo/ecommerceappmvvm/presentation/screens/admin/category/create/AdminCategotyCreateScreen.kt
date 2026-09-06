package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.create

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTopBar
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.create.components.AdminCategoryCreateContent
import com.gerardo.ecommerceappmvvm.ui.theme.Gray200

@Composable
fun AdminCategoryCreateScreen(navController: NavHostController) {

    Scaffold(
        topBar = {
            DefaultTopBar(
                title = stringResource( id=R.string.str_new_category),
                upAvailable = true,
                navcontroller = navController,
                onBackClick = { navController.popBackStack() }
            )
        },
        containerColor = Gray200
    ) { paddingValues ->
        AdminCategoryCreateContent(
            paddingValues = paddingValues,
            onCreateClick = {},
            onNameCategoryInput = {},
            onDescriptionInput = {}
        )
    }
}