package com.gerardo.ecommerceappmvvm.presentation.components

import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.gerardo.ecommerceappmvvm.domain.util.Resource

@Composable
fun <T> ResourceHandler(
    resource: Resource<T>?,
    onSuccess: (() -> Unit)? = null,
    successMessage: Int? = null,
    loadingComponent: @Composable () -> Unit = { ProgressBar() },
    errorComponent: @Composable (String) -> Unit = { message -> ShowToast(message) },
    // Valor por defecto: lambda vacía que ignora el parámetro (_). Si no pasas
    // un componente, por defecto no dibuja nada.
    successComponent: @Composable (T) -> Unit = { _ -> }
) {
    val context = androidx.compose.ui.platform.LocalContext.current

    LaunchedEffect(resource) {
        if (resource is Resource.Success) {
            successMessage?.let { resId ->
                Log.d("ResourceHandler", "ResourceHandlerSuccess: ${context.getString(resId)}")
                Toast.makeText(context, context.getString(resId), Toast.LENGTH_SHORT).show()
            }
            onSuccess?.invoke() // Llama a invoke() solo si onSuccess NO es null
        }
    }

    when (resource) {
        is Resource.Loading -> {
            loadingComponent()
        }
        is Resource.Failure -> {
            errorComponent(resource.message)
        }
        is Resource.Success -> {
            successComponent(resource.data)
        }
        else -> {}
    }
}
