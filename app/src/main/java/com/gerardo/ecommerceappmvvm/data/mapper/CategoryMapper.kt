package com.gerardo.ecommerceappmvvm.data.mapper

import com.gerardo.ecommerceappmvvm.data.dataSource.local.entity.CategoryEntity
import com.gerardo.ecommerceappmvvm.domain.model.Category

fun CategoryEntity.toCategory(): Category {
    return Category(
        id = id,
        name = name,
        description = description,
        image = image
    )
}

fun Category.toCategoryEntity(): CategoryEntity {
    return CategoryEntity(
        id = id ?: "",
        name = name,
        description = description,
        image = image ?: ""
    )
}
