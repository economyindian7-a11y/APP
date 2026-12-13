package com.revengr.hsc.data
import com.revengr.hsc.BuildConfig
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
object SupabaseClient { val client by lazy { createSupabaseClient(BuildConfig.SUPABASE_URL,BuildConfig.SUPABASE_ANON_KEY){ install(Auth); install(Postgrest) } } }
