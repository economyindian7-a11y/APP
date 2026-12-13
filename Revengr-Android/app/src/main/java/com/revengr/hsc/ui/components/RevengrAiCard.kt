package com.revengr.hsc.ui.components
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
@Composable fun RevengrAiCard(){var show by remember{mutableStateOf(false)};LaunchedEffect(Unit){while(true){delay(10000);show=!show}}
 Card(Modifier.fillMaxWidth().padding(12.dp)){Column(Modifier.padding(16.dp)){Text("Revengr AI",style=MaterialTheme.typography.titleMedium);AnimatedVisibility(show){Text("Need a hint? Ask Revengr AI.")};Text("Your study companion")}}}
