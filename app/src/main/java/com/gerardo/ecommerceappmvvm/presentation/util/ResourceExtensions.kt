package com.gerardo.ecommerceappmvvm.presentation.util
import androidx.annotation.StringRes
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.util.Resource

suspend fun <T> Resource<T>.handle(
    @StringRes blankMessageRes: Int = R.string.str_unknown_error,
    onSuccess: suspend (T) -> Unit,
    onFailure: suspend (String) -> Unit,
    onErrorRes: suspend (Int) -> Unit
) {

    when (this) {
        is Resource.Success -> onSuccess(data)
        is Resource.Failure -> {
            if (message.isBlank()) {
                onErrorRes(blankMessageRes)
            } else {
                onFailure(message)
            }
        }
        Resource.Loading -> Unit
    }
}
