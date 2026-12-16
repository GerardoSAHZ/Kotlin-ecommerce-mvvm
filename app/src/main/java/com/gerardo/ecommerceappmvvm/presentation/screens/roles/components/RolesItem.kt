package com.gerardo.ecommerceappmvvm.presentation.screens.roles.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import coil.compose.AsyncImage
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.Rol
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.RolesTestTags
import com.gerardo.ecommerceappmvvm.ui.theme.Dimens

@Composable
fun RolesItem(rol: Rol, onClick: () -> Unit) {
    Column(
        modifier =
        Modifier
            .testTag(RolesTestTags.roleItem(rol.id))
            .clickable(
                onClickLabel = stringResource(R.string.str_select_role, rol.name),
                role = Role.Button,
                onClick = onClick
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(Dimens.roleTopSpacing))
        AsyncImage(
            modifier = Modifier.size(Dimens.roleImageSize),
            model = rol.image,
            contentDescription = stringResource(R.string.str_role_image, rol.name)
        )
        Spacer(modifier = Modifier.height(Dimens.roleCaptionSpacing))
        Text(
            text = rol.name.uppercase(),
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.headlineSmall
        )
    }
}
