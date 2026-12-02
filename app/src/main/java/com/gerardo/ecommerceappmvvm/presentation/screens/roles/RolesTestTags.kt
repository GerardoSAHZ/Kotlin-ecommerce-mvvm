package com.gerardo.ecommerceappmvvm.presentation.screens.roles

/** Tags estables para los tests de UI de la pantalla de roles. */
object RolesTestTags {
    const val LOADING = "roles_loading"
    const val EMPTY = "roles_empty"
    const val ROLE_ITEM_PREFIX = "role_item_"

    fun roleItem(id: String) = "$ROLE_ITEM_PREFIX${id.ifBlank { "role" }}"
}
