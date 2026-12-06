package com.gerardo.ecommerceappmvvm.presentation.navigation

import com.gerardo.ecommerceappmvvm.domain.model.Rol
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class RolRouteMapperTest {

    @Test
    fun `given client route then maps to client graph`() {
        assertThat(rol(AppRoutes.CLIENT).toAppGraphOrNull()).isEqualTo(AppGraph.Client)
    }

    @Test
    fun `given admin route then maps to admin graph`() {
        assertThat(rol(AppRoutes.ADMIN).toAppGraphOrNull()).isEqualTo(AppGraph.Admin)
    }

    @Test
    fun `given route with surrounding whitespace then maps to expected graph`() {
        assertThat(rol("  ${AppRoutes.CLIENT}  ").toAppGraphOrNull()).isEqualTo(AppGraph.Client)
        assertThat(rol("\n${AppRoutes.ADMIN}\t").toAppGraphOrNull()).isEqualTo(AppGraph.Admin)
    }

    @Test
    fun `given unknown route then returns null`() {
        assertThat(rol("unknown").toAppGraphOrNull()).isNull()
    }

    @Test
    fun `given blank route then returns null`() {
        assertThat(rol("").toAppGraphOrNull()).isNull()
        assertThat(rol("   ").toAppGraphOrNull()).isNull()
    }

    @Test
    fun `given route with different case then returns null`() {
        assertThat(rol(AppRoutes.CLIENT.uppercase()).toAppGraphOrNull()).isNull()
    }

    private fun rol(route: String) = Rol(route = route)
}
