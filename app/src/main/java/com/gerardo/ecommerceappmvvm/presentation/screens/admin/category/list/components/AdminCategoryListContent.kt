package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.gerardo.ecommerceappmvvm.domain.model.Category

@Composable
fun AdminCategoryListContent(
    categories: List<Category>,
    paddingValues: PaddingValues,
    onEditClick: (String) -> Unit
) {

    LazyColumn(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
    ){
        items(
            items = categories
        ){ category ->
            AdminCategoryListItem(
                category = category,
                onEditClick = onEditClick)
        }
    }
}