package com.gerardo.ecommerceappmvvm.presentation.screens.profile.update

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.users.UsersUseCase
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.mapper.toUser
import com.gerardo.ecommerceappmvvm.presentation.util.ComposeFileProvider
import com.gerardo.ecommerceappmvvm.presentation.util.ResultingActivityHandler
import com.google.gson.Gson
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class ProfileUpdateViewModel @Inject constructor(
    private val authUseCase: AuthUseCase,
    private val usersUseCase: UsersUseCase,
    private val savedStateHandle: SavedStateHandle,
    @ApplicationContext private val context: Context,
    private val gson: Gson
) : ViewModel() {

    //region vars
    var state by mutableStateOf(ProfileUpdateState())
        private set

    //ARGUMENTS
    private val data = savedStateHandle.get<String>("user")
    private var user = data?.let {gson.fromJson(it, User::class.java) } ?: User()

    //Images
    var file: File? = null
    val resultingActivityHandler= ResultingActivityHandler() //Lanza un Activity externo (como la app de la cámara o la galería) y queda a la espera del resultado que este devuelva.

    var updateResponse by mutableStateOf<Resource<User>?>(null)
        private set
    //endregion

    init {

        state = state.copy(
            name = user.name,
            lastname = user.lastname,
            phone = user.phone,
            image = user.image ?: ""
        )
    }

    //region updateUser

    fun onUpdate() {
        if (file != null) { //si selecciono una imagen
            updateWithImage()
        } else {
            update()
        }
    }
    fun updateWithImage() = viewModelScope.launch {
        updateResponse = Resource.Loading
        val result = usersUseCase.updateUserWithImage(user.id ?: "",state.toUser(),file!!)
        updateResponse = result
    }

    fun update() = viewModelScope.launch {
        updateResponse = Resource.Loading
        val result = usersUseCase.updateUser(user.id ?: "",state.toUser())
        updateResponse = result
    }

    fun updateUserSession(userResponse: User) = viewModelScope.launch {
        authUseCase.updateSession(userResponse)
    }
    //endregion

    //region profile fun


    fun onNameInput(input: String) {
        state = state.copy(name = input)
    }

    fun onLastnameInput(input: String) {
        state = state.copy(lastname = input)
    }

    fun onImageInput(input: String) {
        state = state.copy(image = input)
    }

    fun onPhoneInput(input: String) {
        state = state.copy(phone = input)
    }
    //endregion


    //region PickImage / TakePhoto

    fun pickImage() = viewModelScope.launch {

        val result = resultingActivityHandler.getContent("image/*") //abre el selector de archivos del sistema filtrando solo por imágenes, Espera hasta que el usuario elija una foto y devuelve un Uri
        if (result != null) {
            file = ComposeFileProvider.createFileFromUri(  //Crea un archivo a partir del Uri, almacenamiento local/temporal del teléfono
                context = context,
                uri = result
            )
            state = state.copy(image = result.toString()) //Actualiza el estado con el nuevo Uri

        }
    }


    fun takePhoto() = viewModelScope.launch {
        val result = resultingActivityHandler.takePicturePreview() //: Abre la app de la cámara del teléfono y frena la ejecución hasta que el usuario toma la foto
        if (result != null) {
            state = state.copy(image = ComposeFileProvider.getPathFromBitmap( //Guarda la imagen Bitmap (que vive en la memoria RAM) como un archivo dentro del almacenamiento del teléfono y retorna su ruta física (el path).
                context = context,
                bitmap = result
            ))
            file = File(state.image)
        }

    }
    //endregion
}