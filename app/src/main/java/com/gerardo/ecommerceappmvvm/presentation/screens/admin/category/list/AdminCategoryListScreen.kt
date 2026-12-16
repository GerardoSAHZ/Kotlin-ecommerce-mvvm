package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list.components.AdminCategoryListContent
import com.gerardo.ecommerceappmvvm.presentation.util.ObserveAsEvents

@Composable
fun AdminCategoryListScreen(
    vm: AdminCategoryListViewModel = hiltViewModel(),
    onAddCategoryClick: () -> Unit,
    onEditClick: (String) -> Unit
) {
    // observamos el uistate de forma segura con el ciclo de vida.
    val uiState by vm.uiState.collectAsStateWithLifecycle()

    AdminCategoryListEvents(vm = vm, onEditClick = onEditClick)

    Scaffold(
        floatingActionButton = {
            AddCategoryFab(onClick = onAddCategoryClick)
        }
    ) { paddingValues ->
        AdminCategoryListBody(
            uiState = uiState,
            paddingValues = paddingValues,
            onEditClick = { categoryId ->
                vm.onCategoryEditClicked(categoryId)
            },
            onDeleteClick = { categoryId ->
                vm.deleteCategory(categoryId)
            }
        )
    }
}

@Composable
private fun AdminCategoryListEvents(vm: AdminCategoryListViewModel, onEditClick: (String) -> Unit) {
    val context = LocalContext.current
    ObserveAsEvents(flow = vm.eventFlow) { event ->
        when (event) {
            is AdminCategoryEvent.CategoryDeletedSuccessfully -> {
                Toast.makeText(context, R.string.str_category_deleted, Toast.LENGTH_SHORT).show()
            }

            is AdminCategoryEvent.ShowToast -> {
                Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
            }

            is AdminCategoryEvent.NavigateToEdit -> {
                // AQUÍ es donde ocurre la magia: el ViewModel nos dice a quién editar
                onEditClick(event.id)
            }
        }
    }
}

@Composable
private fun AddCategoryFab(onClick: () -> Unit) {
    FloatingActionButton(
        modifier = Modifier.padding(bottom = 80.dp),
        onClick = onClick,
        containerColor = Color.DarkGray
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add",
            tint = Color.White
        )
    }
}

@Composable
private fun AdminCategoryListBody(
    uiState: AdminCategoryUiState,
    paddingValues: PaddingValues,
    onEditClick: (String) -> Unit,
    onDeleteClick: (String) -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            uiState.isLoading -> {
                ProgressBar()
            }

            uiState.errorMessage != null -> {
                Text(
                    text = uiState.errorMessage ?: stringResource(R.string.str_unknown_error),
                    color = MaterialTheme.colorScheme.error
                )
            }

            uiState.categories.isEmpty() -> {
                Text(text = stringResource(R.string.str_no_categories))
            }
            else ->
                AdminCategoryListContent(
                    categories = uiState.categories,
                    paddingValues = paddingValues,
                    isDeleting = uiState.isDeleting,
                    onEditClick = onEditClick,
                    onDeleteClick = onDeleteClick
                )
        }
    }
}
