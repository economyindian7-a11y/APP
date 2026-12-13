package com.revengr.hsc.data
import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.net.URL
class SyncManager(private val context:Context,private val baseUrl:String){
 suspend fun download(path:String):File=withContext(Dispatchers.IO){
 require(!path.startsWith("/")&&!path.contains(".."))
 val f=File(context.filesDir,path);f.parentFile?.mkdirs()
 URL(baseUrl.trimEnd('/')+"/"+path).openStream().use{input->f.outputStream().use{input.copyTo(it)}};f
 }
 suspend fun syncManifest()=download("manifest.json")
 suspend fun syncTheme()=download("themes.js")
}
