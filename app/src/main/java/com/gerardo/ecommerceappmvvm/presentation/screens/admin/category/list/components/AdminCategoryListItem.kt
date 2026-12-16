package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.ui.theme.Dimens
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme
import com.google.gson.Gson

@Composable
fun AdminCategoryListItem(
    category: Category,
    onEditClick: (String) -> Unit = {},
    onDeleteClick: (String) -> Unit = {},
    isDeleting: Boolean = false,
    gson: Gson = Gson()
) {
    Column(
        modifier =
        Modifier
            .padding(start = Dimens.spacingLg, end = Dimens.spacingLg, top = Dimens.spacingMd)
            .height(90.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                modifier =
                Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(Dimens.cornerSm)),
                model = category.image,
                contentDescription = "Image category"
            )
            Spacer(modifier = Modifier.width(Dimens.spacingMd))
            Column(
                modifier =
                Modifier
                    .weight(1f)
                    .padding(start = Dimens.spacingMd)
            ) {
                Text(
                    text = category.name,
                    color = Color.Black,
                    fontSize = Dimens.textLg,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(Dimens.spacingSm))

                Text(
                    text = category.description,
                    color = Color.Gray,
                    fontSize = Dimens.textMd,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(Dimens.spacingMd))

            CategoryItemActions(
                category = category,
                isDeleting = isDeleting,
                onEditClick = onEditClick,
                onDeleteClick = onDeleteClick,
                gson = gson
            )
        }
        Spacer(modifier = Modifier.height(Dimens.spacingSm))
        HorizontalDivider(
            modifier = Modifier.padding(start = 16.dp),
            thickness = 1.dp,
            color = Color.LightGray
        )
    }
}

@Composable
private fun CategoryItemActions(
    category: Category,
    isDeleting: Boolean,
    onEditClick: (String) -> Unit,
    onDeleteClick: (String) -> Unit,
    gson: Gson
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(
            onClick = { onEditClick(gson.toJson(category)) },
            enabled = !isDeleting
        ) {
            Image(
                modifier = Modifier.size(Dimens.IconSizeMd),
                painter = painterResource(id = R.drawable.edit),
                contentDescription = "Edit"
            )
        }

        Spacer(modifier = Modifier.height(Dimens.spacingXs))

        if (isDeleting) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                strokeWidth = 2.dp
            )
        } else {
            IconButton(
                onClick = { category.id?.let { onDeleteClick(it) } },
                enabled = !isDeleting
            ) {
                Image(
                    modifier = Modifier.size(Dimens.IconSizeMd),
                    painter = painterResource(id = R.drawable.trash),
                    contentDescription = "Delete"
                )
            }
        }
    }
}

//region CategoryListItemPreview
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AdminCategoryListItemPreview() {
    KotlinEcommerceMVVMTheme {
        AdminCategoryListItem(
            category =
            Category(
                id = "1",
                name = "Jardin",
                description = "Todo para tu Jardin"
            )
        )
    }
}
