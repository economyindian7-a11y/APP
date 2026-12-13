package com.revengr.hsc.data
import kotlinx.serialization.Serializable
@Serializable data class Subject(val id:String,val name:String)
@Serializable data class Chapter(val id:String,val name:String,val subjectId:String="")
@Serializable data class MCQ(val id:String,val question:String,val options:List<String>,val answer:Int,val explanation:String?=null,val diagram:String?=null)
@Serializable data class SQ(val id:String,val question:String,val answer:String?=null,val boardYear:String?=null)
@Serializable data class TestResult(val score:Int,val total:Int)
@Serializable data class Theme(val primary:String="#6750A4",val background:String="#FFFBFE")
