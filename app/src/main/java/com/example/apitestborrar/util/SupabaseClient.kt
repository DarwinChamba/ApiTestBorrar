package com.example.apitestborrar.util


import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.storage.Storage

object SupabaseClient {

    val supbaseClient = createSupabaseClient(
        supabaseUrl = "https://oeeettvfszqjmrauxlzf.supabase.co",
        supabaseKey = "sb_publishable_2mlU28uWYO0Y0eHVL4A0zQ_GipxrWnN"
    ){
        install(Storage)
    }

}