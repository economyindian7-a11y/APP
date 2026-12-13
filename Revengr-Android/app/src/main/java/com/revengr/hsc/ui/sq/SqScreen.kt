package com.revengr.hsc.ui.sq
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@Composable fun SqScreen(){var mode by remember{mutableStateOf("Board")};Column(Modifier.padding(16.dp)){Text("Short Questions",style=MaterialTheme.typography.headlineMedium);Row{listOf("Board","University").forEach{FilterChip(mode==it,{mode=it},label={Text(it)})}};Text("$mode questions")}}
