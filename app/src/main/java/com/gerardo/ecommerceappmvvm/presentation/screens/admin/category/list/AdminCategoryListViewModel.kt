package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.domain.useCase.categories.CategoriesUseCase
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class AdminCategoryListViewModel
@Inject
constructor(private val categoriesUseCase: CategoriesUseCase) : ViewModel() {
    //region components
    // estado de UI expuesto de forma inmutable como StateFlow
    private val _uiState = MutableStateFlow(AdminCategoryUiState())
    val uiState = _uiState.asStateFlow()

    // one-shot events
    private val _eventFlow = MutableSharedFlow<AdminCategoryEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var getCategoriesJob: Job? = null
    //endregion

    init {
        getCategories()
    }

    //region functions
    fun getCategories() {
        // cancela la sustracripcion previa si existe. antes de crear una nueva.
        getCategoriesJob?.cancel()

        getCategoriesJob =
            categoriesUseCase.getCategories()
                .onEach { resource -> // cada vez que llegue un Resource  ejecuta este bloque de codigo
                    _uiState.update { currentState ->
                        when (resource) {
                            is Resource.Loading ->
                                currentState.copy(
                                    isLoading = true,
                                    errorMessage = null
                                )
                            is Resource.Success ->
                                currentState.copy(
                                    categories = resource.data,
                                    isLoading = false,
                                    errorMessage = null
                                )
                            is Resource.Failure ->
                                currentState.copy(
                                    isLoading = false,
                                    errorMessage = resource.message ?: "Error desconocido"
                                )
                        }
                    }
                }
                .launchIn(viewModelScope)
    }

    // DELETE

    fun deleteCategory(id: String) = viewModelScope.launch {
        _uiState.update { it.copy(isDeleting = true) }

        when (val response = categoriesUseCase.delete(id)) {
            is Resource.Success -> {
                _eventFlow.emit(AdminCategoryEvent.CategoryDeletedSuccessfully)
            }
            is Resource.Failure -> {
                val errorMsg = response.message ?: "Error desconocido al eliminar la categoría"
                _eventFlow.emit(AdminCategoryEvent.ShowToast(response.message ?: errorMsg))
            }
            else -> {}
        }

        _uiState.update { it.copy(isDeleting = false) }
    }

    fun onCategoryEditClicked(categoryId: String) = viewModelScope.launch {
        // Aquí podrías añadir lógica extra, como validar si la categoría es editable
        _eventFlow.emit(AdminCategoryEvent.NavigateToEdit(id = categoryId))
    }
    //endregion
}
