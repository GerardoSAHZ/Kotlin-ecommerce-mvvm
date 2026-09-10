package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.domain.useCase.categories.CategoriesUseCase
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AdminCategoryListViewModel @Inject constructor(private val categoriesUseCase: CategoriesUseCase) : ViewModel() {

    //region components
    var categoriesResponse by mutableStateOf<Resource<List<Category>>?>(null)
    private set
    //endregion


    init {
        getCategories()
    }
    //region functions
    fun getCategories() = viewModelScope.launch {

        categoriesResponse = Resource.Loading
        categoriesUseCase.getCategories().collect { data ->
            categoriesResponse = data
        }
    }

    //endregion
}