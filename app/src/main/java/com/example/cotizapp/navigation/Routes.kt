package com.example.cotizapp.presentation.navigation

sealed class Routes(

    val route: String
) {

    data object Home :
        Routes("home")

    data object Categories :
        Routes("categories")

    data object Items :
        Routes("items")

    data object QuotationCategories :
        Routes("quotation_categories")

    data object QuotationItems :
        Routes("quotation_items/{categoryId}")

    data object Cart :
        Routes("cart")

    data object QuotationsHistory :
        Routes("quotations_history")

    data object Settings :
        Routes("settings")
}