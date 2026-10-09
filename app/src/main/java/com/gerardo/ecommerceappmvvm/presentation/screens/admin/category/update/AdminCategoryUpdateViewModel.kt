package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update

import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.domain.useCase.categories.CategoriesUseCase
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.category.AdminCategoryRoute
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update.mapper.toCategory
import com.gerardo.ecommerceappmvvm.presentation.util.ComposeFileProvider
import com.gerardo.ecommerceappmvvm.presentation.util.ResultingActivityHandler
import com.google.gson.Gson
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class AdminCategoryUpdateViewModel @Inject constructor(
    private val categoriesUseCase: CategoriesUseCase,
    private val savedStateHandle: SavedStateHandle,
    @ApplicationContext private val context: Context,
    private val gson: Gson
) : ViewModel() {

    //region properties

    var state by mutableStateOf(AdminCategoryUpdateState())
        private set

    var categoryResponse by mutableStateOf<Resource<Category>?>(null)

    var file: File? = null

    val resultingActivityHandler = ResultingActivityHandler() //Lanza un Activity externo (como la app de la cámara o la galería) y queda a la espera del resultado que este devuelva.

    //ARGUMENTS
    private val routeData = savedStateHandle.toRoute<AdminCategoryRoute.CategoryUpdate>()
    val category = gson.fromJson(routeData.category, Category::class.java)
    //endregion

    init {
        Log.d("category", category.toString())
        state = state.copy(
            name = category.name,
            description = category.description,
            image = category.image ?: ""
        )
    }
    //region functions

    //region updateCategory

    fun onUpdateCategory() {
        if (file != null) {
            updateCategoryWithImage()
        } else {
            updateCategory()
        }
    }
    fun updateCategory() = viewModelScope.launch {
        categoryResponse = Resource.Loading
        val result = categoriesUseCase.update(category.id ?: "", state.toCategory())
        categoryResponse = result
    }

    fun updateCategoryWithImage() = viewModelScope.launch {
        categoryResponse = Resource.Loading
        val result = categoriesUseCase.updateWithImage(category.id ?: "", state.toCategory(), file)
        categoryResponse = result
    }

    fun onNameInput(input: String) {
        state = state.copy(name = input)
    }

    fun onDescriptionInput(input: String) {
        state = state.copy(description = input)
    }
    //endregion

    //region PickImage / TakePhoto

    fun pickImage() = viewModelScope.launch {

        val result =
            resultingActivityHandler.getContent("image/*") //abre el selector de archivos del sistema filtrando solo por imágenes, Espera hasta que el usuario elija una foto y devuelve un Uri
        if (result != null) {
            file =
                ComposeFileProvider.createFileFromUri(  //Crea un archivo a partir del Uri, almacenamiento local/temporal del teléfono
                    context = context,
                    uri = result
                )
            state = state.copy(image = result.toString()) //Actualiza el estado con el nuevo Uri

        }
    }


    fun takePhoto() = viewModelScope.launch {
        val result =
            resultingActivityHandler.takePicturePreview() //: Abre la app de la cámara del teléfono y frena la ejecución hasta que el usuario toma la foto
        if (result != null) {
            state = state.copy(
                image = ComposeFileProvider.getPathFromBitmap( //Guarda la imagen Bitmap (que vive en la memoria RAM) como un archivo dentro del almacenamiento del teléfono y retorna su ruta física (el path).
                    context = context,
                    bitmap = result
                )
            )
            file = File(state.image)
        }

    }

    //endregion


    //endregion

}