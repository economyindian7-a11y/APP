package com.revengr.hsc.ui.practice
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@Composable fun PracticeScreen(){var answer by remember{mutableIntStateOf(-1)};Column(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){Text("MCQ Practice",style=MaterialTheme.typography.headlineMedium);Text("Sample: Which component processes instructions?");listOf("CPU","Monitor","Keyboard","Printer").forEachIndexed{i,s->Row{RadioButton(answer==i,{answer=i});Text(s)}};if(answer>=0)Text(if(answer==0)"Correct answer" else "Try again")}}
