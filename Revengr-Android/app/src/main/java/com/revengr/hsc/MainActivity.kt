package com.revengr.hsc
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.revengr.hsc.ui.theme.RevengrTheme
import com.revengr.hsc.ui.home.HomeScreen
import com.revengr.hsc.ui.practice.PracticeScreen
import com.revengr.hsc.ui.test.TestScreen
import com.revengr.hsc.ui.sq.SqScreen
import com.revengr.hsc.ui.leaderboard.LeaderboardScreen
class MainActivity:ComponentActivity(){ override fun onCreate(savedInstanceState:Bundle?){ super.onCreate(savedInstanceState)
 setContent { RevengrTheme { var page by remember { mutableStateOf("Home") }
 Scaffold(bottomBar={ NavigationBar { listOf("Home","Practice","Test","SQ","Ranks").forEach { NavigationBarItem(page==it,{page=it},icon={},label={Text(it)}) } } }) { pad ->
 Box(Modifier.padding(pad).fillMaxSize()) { when(page) {
 "Home" -> HomeScreen { page="Practice" }; "Practice" -> PracticeScreen(); "Test" -> TestScreen(); "SQ" -> SqScreen(); else -> LeaderboardScreen()
 } }
 } } }
} }
