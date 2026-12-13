package com.gerardo.ecommerceappmvvm.presentation.screens.profile.info.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultButton
import com.gerardo.ecommerceappmvvm.ui.theme.Dimens
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme

private const val BACKGROUND_IMAGE_SCALE = 0.6f

@Composable
fun ProfileContent(paddingValues: PaddingValues, onLogoutClick: () -> Unit, onUpdateProfileClick: () -> Unit, user: User?) {
    Box(
        modifier =
        Modifier
            .fillMaxSize()
    ) {
        Image(
            modifier = Modifier.fillMaxSize(),
            painter = painterResource(id = R.drawable.profile_background),
            contentDescription = "Profile Background",
            contentScale = ContentScale.Crop,
            colorFilter =
            ColorFilter.colorMatrix(
                ColorMatrix().apply {
                    setToScale(
                        BACKGROUND_IMAGE_SCALE,
                        BACKGROUND_IMAGE_SCALE,
                        BACKGROUND_IMAGE_SCALE,
                        1f
                    )
                }
            )
        )
        Column(
            modifier =
            Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues)
        ) {
            IconButton(
                modifier =
                Modifier
                    .align(Alignment.End)
                    .padding(end = Dimens.spacingMd, top = Dimens.spacingMd),
                onClick = { onLogoutClick() }
            ) {
                Icon(
                    modifier = Modifier.size(Dimens.IconSizeLg),
                    imageVector = Icons.Default.ExitToApp,
                    contentDescription = "Logout",
                    tint = Color.White
                )
            }
            if (!user?.image.isNullOrEmpty()) {
                AsyncImage(
                    model = user.image,
                    contentDescription = "Profile Image",
                    modifier =
                    Modifier
                        .size(150.dp)
                        .clip(CircleShape)
                        .align(Alignment.CenterHorizontally),
                    contentScale = ContentScale.Crop
                )
            } else {
                Image(
                    modifier =
                    Modifier
                        .size(150.dp)
                        .clip(CircleShape)
                        .align(Alignment.CenterHorizontally),
                    painter = painterResource(id = R.drawable.user_image),
                    contentDescription = "Profile"
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Card(
                modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(bottom = 60.dp),
                shape =
                RoundedCornerShape(
                    topEnd = Dimens.cornerXl,
                    topStart = Dimens.cornerXl
                ),
                colors =
                CardDefaults.cardColors(
                    // <-- Aquí va tu color de fondo
                    containerColor = Color.White.copy(alpha = 0.7f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(Dimens.spacingLg)
                ) {
                    Row(
                        modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(top = Dimens.spacingMd),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = stringResource(id = R.string.str_user_name)
                        )
                        Column(
                            modifier = Modifier.padding(horizontal = Dimens.spacingXs)
                        ) {
                            Text(text = (user?.name + user?.lastname) ?: "")
                            Text(
                                text = stringResource(id = R.string.str_user_name),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                    }
                    Row(
                        modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(top = Dimens.spacingMd),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = stringResource(id = R.string.str_email)
                        )
                        Column(
                            modifier = Modifier.padding(horizontal = Dimens.spacingXs)
                        ) {
                            Text(text = user?.email ?: "")
                            Text(
                                text = stringResource(id = R.string.str_email),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                    }
                    Row(
                        modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(top = Dimens.spacingMd),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = stringResource(id = R.string.str_phone)
                        )
                        Column(
                            modifier = Modifier.padding(horizontal = Dimens.spacingXs)
                        ) {
                            Text(text = user?.phone ?: "")
                            Text(
                                text = stringResource(id = R.string.str_phone),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(Dimens.spacingXXl))
                    DefaultButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = stringResource(id = R.string.str_update_profile),
                        onClick = { onUpdateProfileClick() }
                    )
                }
            }
        }
    }
}

//region Preview
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileContentPreview() {
    KotlinEcommerceMVVMTheme {
        ProfileContent(
            paddingValues = PaddingValues(Dimens.spacingMd),
            onLogoutClick = {},
            onUpdateProfileClick = {},
            user = User()
        )
    }
}
//endregion
