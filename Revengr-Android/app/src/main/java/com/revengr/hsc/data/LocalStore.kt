package com.revengr.hsc.data
import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
private val Context.localData by preferencesDataStore("revengr_local")
class LocalStore(private val context:Context){
 private val saved=stringSetPreferencesKey("bookmarks")
 private val streakKey=intPreferencesKey("streak")
 private val aiTurns=intPreferencesKey("ai_turns")
 suspend fun bookmarkIds()=context.localData.data.map{it[saved]?: emptySet()}.first()
 suspend fun setBookmarked(id:String,value:Boolean){context.localData.edit{val s=(it[saved]?:emptySet()).toMutableSet();if(value)s.add(id)else s.remove(id);it[saved]=s}}
 suspend fun incrementAiTurns(){context.localData.edit{it[aiTurns]=(it[aiTurns]?:0)+1}}
 suspend fun streak()=context.localData.data.map{it[streakKey]?:0}.first()
}
