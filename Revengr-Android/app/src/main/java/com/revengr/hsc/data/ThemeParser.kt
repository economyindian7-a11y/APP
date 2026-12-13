package com.revengr.hsc.data
import java.io.File
object ThemeParser {
 fun parse(file:File):Theme {
  val s=runCatching{file.readText()}.getOrDefault("")
  fun color(k:String,d:String):String { val r=Regex("[\\\"']?"+k+"[\\\"']?\\s*:\\s*[\\\"'](#[0-9a-fA-F]{6})[\\\"']");return r.find(s)?.groupValues?.get(1)?:d }
  return Theme(color("primary","#6750A4"),color("background","#FFFBFE"))
 }
}
