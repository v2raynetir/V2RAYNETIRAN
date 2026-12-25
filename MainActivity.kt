package com.v2raynetir.client

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF090909)
private val Panel = Color(0xFF171717)
private val Gold = Color(0xFFD4AF62)
private val Muted = Color(0xFF9A9A9A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { V2RayNetTheme { HomeScreen() } }
    }
}

@Composable
private fun V2RayNetTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Gold,
            secondary = Gold,
            background = Ink,
            surface = Panel,
            onPrimary = Ink,
            onBackground = Color.White,
            onSurface = Color.White
        ),
        content = content
    )
}

@Composable
private fun HomeScreen() {
    var connected by remember { mutableStateOf(false) }
    var serverCount by remember { mutableIntStateOf(0) }

    Surface(Modifier.fillMaxSize(), color = Ink) {
        Column(
            Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("V2RAYNETIR", color = Gold, fontSize = 23.sp, fontWeight = FontWeight.Black, letterSpacing = 1.4.sp)
                    Text("SECURE CONNECTION", color = Muted, fontSize = 9.sp, letterSpacing = 2.sp)
                }
                IconButton(onClick = { /* TODO: settings screen */ }) {
                    Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Gold)
                }
            }

            Spacer(Modifier.height(34.dp))
            Text(if (connected) "CONNECTED" else "DISCONNECTED",
                color = if (connected) Gold else Muted, fontSize = 12.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(18.dp))
            Box(
                Modifier.size(156.dp).border(2.dp, Gold, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                IconButton(onClick = { connected = !connected }, modifier = Modifier.size(112.dp)) {
                    Icon(Icons.Default.PowerSettingsNew, contentDescription = "Connect",
                        tint = Gold, modifier = Modifier.size(64.dp))
                }
            }
            Spacer(Modifier.height(14.dp))
            Text(if (connected) "اتصال آزمایشی فعال" else "برای اتصال ضربه بزنید",
                color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Text("سرور انتخابی: هنوز انتخاب نشده", color = Muted, fontSize = 12.sp)

            Spacer(Modifier.height(30.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("دریافت", "0 KB", Modifier.weight(1f))
                StatCard("ارسال", "0 KB", Modifier.weight(1f))
            }
            Spacer(Modifier.height(26.dp))

            Column(
                Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("مدیریت کانفیگ‌ها", color = Color.White, fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f))
                    Text("$serverCount سرور", color = Gold, fontSize = 12.sp)
                }
                Spacer(Modifier.height(12.dp))
                MenuRow(Icons.Default.Add, "افزودن کانفیگ") { /* TODO: URI import */ }
                MenuRow(Icons.Default.QrCodeScanner, "اسکن QR Code") { /* TODO: QR scanner */ }
                MenuRow(Icons.Default.Refresh, "به‌روزرسانی اشتراک") { /* TODO: subscription refresh */ }
            }
            Spacer(Modifier.weight(1f))
            Text("V2RAYNETIR  •  ANDROID CLIENT", color = Muted, fontSize = 9.sp, letterSpacing = 1.2.sp)
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Panel, RoundedCornerShape(14.dp)).padding(16.dp)) {
        Text(title, color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(6.dp))
        Text(value, color = Gold, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun MenuRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, onClick: () -> Unit) {
    TextButton(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Icon(icon, contentDescription = null, tint = Gold)
        Spacer(Modifier.width(12.dp))
        Text(title, color = Color.White, modifier = Modifier.weight(1f))
        Text("‹", color = Muted, fontSize = 24.sp)
    }
}
