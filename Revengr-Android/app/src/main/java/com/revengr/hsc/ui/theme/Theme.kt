package com.revengr.hsc.ui.theme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
@Composable fun RevengrTheme(darkTheme:Boolean=false,content:@Composable()->Unit){MaterialTheme(colorScheme=if(darkTheme)darkColorScheme(primary=Color(0xFFD0BCFF)) else lightColorScheme(primary=Color(0xFF6750A4)),content=content)}
