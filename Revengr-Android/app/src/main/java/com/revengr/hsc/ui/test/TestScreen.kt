package com.revengr.hsc.ui.test
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@Composable fun TestScreen(){var flag by remember{mutableStateOf(false)};var done by remember{mutableStateOf(false)};Column(Modifier.padding(16.dp)){Text("Timed CBT Exam",style=MaterialTheme.typography.headlineMedium);Row{Checkbox(flag,{flag=it});Text("Flag question")};Button(onClick={done=true}){Text("Submit test")};if(done)Text("Submitted locally. Configure Supabase for score sync.")}}
