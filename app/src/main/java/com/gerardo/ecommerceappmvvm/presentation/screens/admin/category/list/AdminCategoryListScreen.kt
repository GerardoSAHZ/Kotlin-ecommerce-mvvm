package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list.components.AdminCategoryListContent
import com.gerardo.ecommerceappmvvm.presentation.components.ResourceHandler
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph

@Composable
fun AdminCategoryListScreen(navController: NavHostController) {

    //region components
    val vm: AdminCategoryListViewModel = hiltViewModel()
    //endregion

    Scaffold(
        floatingActionButton = {

            FloatingActionButton(
                modifier = Modifier.padding(bottom = 80.dp),
                onClick = { navController.navigate(AppGraph.AdminCategory) },
                containerColor = Color.DarkGray
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add",
                    tint = Color.White
                )

            }
        }
    ) { paddingValues ->
        ResourceHandler(
            resource = vm.categoriesResponse,
            successMessage = R.string.str_update_user,
            successComponent = { categories ->
                AdminCategoryListContent(
                    categories = categories,
                    paddingValues = paddingValues
                )
            }
        )
    }
}