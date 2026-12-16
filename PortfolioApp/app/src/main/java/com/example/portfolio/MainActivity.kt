package com.example.portfolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF0B1020)
private val CardColor = Color(0xFF171F35)
private val Purple = Color(0xFF9575FF)
private val White = Color(0xFFF5F5FF)
private val Gray = Color(0xFFA5AEC4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PortfolioScreen()
            }
        }
    }
}

@Composable
fun PortfolioScreen() {
    Surface(modifier = Modifier.fillMaxSize(), color = Background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Header()
            Spacer(Modifier.height(32.dp))
            ProfileSection()
            Spacer(Modifier.height(32.dp))
            AboutSection()
            Spacer(Modifier.height(32.dp))
            SkillsSection()
            Spacer(Modifier.height(32.dp))
            ProjectsSection()
            Spacer(Modifier.height(32.dp))
            ExperienceSection()
            Spacer(Modifier.height(32.dp))
            ContactSection()
            Spacer(Modifier.height(24.dp))
            Text(
                text = "© 2026 My Portfolio. All rights reserved.",
                color = Gray,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("PORTFOLIO.", color = Purple, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("ANDROID DEVELOPER", color = Gray, fontSize = 11.sp)
    }
}

@Composable
private fun ProfileSection() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(
                    Brush.linearGradient(listOf(Purple, Color(0xFF536DFE))),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("MS", color = White, fontSize = 42.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(20.dp))
        Text("Hello, I'm", color = Gray, fontSize = 18.sp)
        Text(
            "Mardon Shamurotov",
            color = White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text("Android Developer", color = Purple, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))
        Text(
            "I build modern Android applications using Kotlin and Jetpack Compose.",
            color = Gray,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        title,
        color = White,
        fontSize = 23.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
    )
}

@Composable
private fun AboutSection() {
    Column {
        SectionTitle("About Me")
        PortfolioCard {
            Text(
                "I am a passionate Android developer who enjoys creating beautiful, useful and high-performance mobile applications. I love learning new technologies and building creative solutions.",
                color = Gray,
                fontSize = 15.sp,
                lineHeight = 24.sp
            )
        }
    }
}

@Composable
private fun SkillsSection() {
    val skills = listOf(
        "Kotlin" to 0.90f,
        "Jetpack Compose" to 0.85f,
        "Android SDK" to 0.80f,
        "Firebase" to 0.75f,
        "Git & GitHub" to 0.80f
    )
    Column {
        SectionTitle("My Skills")
        PortfolioCard {
            skills.forEach { (name, progress) ->
                Column(Modifier.padding(vertical = 8.dp)) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(name, color = White)
                        Text("${(progress * 100).toInt()}%", color = Purple)
                    }
                    Spacer(Modifier.height(8.dp))
                    Box(
                        Modifier.fillMaxWidth().height(7.dp)
                            .background(Color(0xFF303B55), CircleShape)
                    ) {
                        Box(
                            Modifier.fillMaxWidth(progress).fillMaxHeight()
                                .background(Purple, CircleShape)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProjectsSection() {
    val projects = listOf(
        Triple("Weather App", "Weather application using API.", "Kotlin • Compose • Retrofit"),
        Triple("E-Commerce App", "Online shopping application.", "Kotlin • Firebase • Compose"),
        Triple("Task Manager", "Daily tasks management application.", "Kotlin • Room • MVVM")
    )
    Column {
        SectionTitle("My Projects")
        projects.forEachIndexed { index, project ->
            PortfolioCard {
                Text("0${index + 1}", color = Purple, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(project.first, color = White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text(project.second, color = Gray, fontSize = 14.sp)
                Spacer(Modifier.height(12.dp))
                Text(project.third, color = Purple, fontSize = 12.sp)
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ExperienceSection() {
    Column {
        SectionTitle("Experience")
        PortfolioCard {
            Text("Android Developer", color = White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text("2024 - Present", color = Purple, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                "Developing Android applications with Kotlin and Jetpack Compose.",
                color = Gray,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun ContactSection() {
    Column {
        SectionTitle("Contact Me")
        PortfolioCard {
            ContactItem("Email", "mardon@example.com")
            ContactItem("Telegram", "@your_username")
            ContactItem("GitHub", "github.com/yourusername")
            ContactItem("LinkedIn", "linkedin.com/in/yourusername")
        }
    }
}

@Composable
private fun ContactItem(label: String, value: String) {
    Column(Modifier.padding(vertical = 8.dp)) {
        Text(label, color = Purple, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        Text(value, color = White, fontSize = 15.sp)
    }
}

@Composable
private fun PortfolioCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(CardColor, RoundedCornerShape(18.dp))
            .border(1.dp, Color(0xFF293451), RoundedCornerShape(18.dp))
            .padding(18.dp),
        content = content
    )
}
