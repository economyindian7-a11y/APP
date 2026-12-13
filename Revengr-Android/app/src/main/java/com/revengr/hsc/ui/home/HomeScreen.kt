package com.revengr.hsc.ui.home
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.revengr.hsc.ui.components.RevengrAiCard
@Composable fun HomeScreen(onPractice:()->Unit){Column(Modifier.fillMaxSize().padding(20.dp),verticalArrangement=Arrangement.spacedBy(14.dp)){Text("Revengr",style=MaterialTheme.typography.headlineLarge);Text("Learn smarter. Practice better. Achieve more.");RevengrAiCard();Button(onClick=onPractice){Text("Start practicing")};OutlinedButton(onClick={}){Text("Login / Sign up")}}}
