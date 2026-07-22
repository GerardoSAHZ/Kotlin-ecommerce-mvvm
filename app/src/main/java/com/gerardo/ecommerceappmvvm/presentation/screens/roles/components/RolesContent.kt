package com.gerardo.ecommerceappmvvm.presentation.screens.roles.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gerardo.ecommerceappmvvm.domain.model.Rol
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme

@Composable
fun RolesContent(paddingValues: PaddingValues, data: User?,  onRoleClick: (Rol) -> Unit) {

   

    LazyColumn(
        modifier = Modifier
            .padding(paddingValues = paddingValues)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        items(
            items = data?.roles ?: arrayListOf()
        ){ rol ->
            RolesItem(rol = rol, onClick = {onRoleClick(rol)})
        }

    }
}

//region Preview
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RolesContentPreview() {
    KotlinEcommerceMVVMTheme {
        RolesContent(
            paddingValues = PaddingValues(16.dp),
            data = User(),
            onRoleClick = {}
        ) 
    }
}
//endregion