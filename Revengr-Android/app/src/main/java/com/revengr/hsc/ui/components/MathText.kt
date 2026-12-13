package com.revengr.hsc.ui.components
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
@Composable fun MathText(text:String,modifier:Modifier=Modifier){AndroidView(modifier=modifier,factory={c->WebView(c).apply{settings.javaScriptEnabled=true;webViewClient=WebViewClient()}},update={it.loadDataWithBaseURL("file:///android_asset/katex/","<html><body>"+text+"</body></html>","text/html","UTF-8",null)})}
