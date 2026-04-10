package com.example.bottomnavjetpackcompapp.navigation

// Sealed classes are used to represent restricted class hierarchies,
// where a value can have one of the types from a limited set,
// but no other types
// They are commonly used to represent restricted hierarchies in kotlin
sealed class NavRoute(val path: String) {

    object Home: NavRoute("home")

    object Profile: NavRoute("profile"){

        fun createRoute(id: Int, showDetails: Boolean) : String{
            return "profile/$id/$showDetails"
        }
    }
    object Settings: NavRoute("settings"){

    }
}
