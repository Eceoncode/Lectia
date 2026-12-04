package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lectia.R

@Composable
fun LoginScreen(onGuestClick: () -> Unit) {
    var isLoginTab by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F10)) // Tam ekran siyah arka plan
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // Logo ve Başlık
            Icon(
                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                contentDescription = null,
                tint = Color(0xFF6C63FF),
                modifier = Modifier.size(48.dp)
            )
            Text(
                text = "Lectia",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(24.dp))

            // Yatay Sekmeler
            Row(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White.copy(alpha = 0.05f))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                TabButton(
                    text = "Giriş Yap",
                    isSelected = isLoginTab,
                    modifier = Modifier.weight(1f),
                    onClick = { isLoginTab = true }
                )
                TabButton(
                    text = "Kayıt Ol",
                    isSelected = !isLoginTab,
                    modifier = Modifier.weight(1f),
                    onClick = { isLoginTab = false }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Form Alanı
            Box(modifier = Modifier.fillMaxWidth().height(360.dp)) {
                AnimatedContent(
                    targetState = isLoginTab,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(400)) togetherWith fadeOut(animationSpec = tween(400))
                    },
                    label = "form_switch"
                ) { targetIsLogin ->
                    if (targetIsLogin) {
                        LoginForm()
                    } else {
                        SignUpForm()
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Alt Kısım: Sosyal Medya ve Misafir Girişi
            SocialSection(
                isLoginTab = isLoginTab,
                onGuestClick = onGuestClick,
                onToggleTab = { isLoginTab = !isLoginTab }
            )
            
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun TabButton(text: String, isSelected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) Color(0xFF6C63FF) else Color.Transparent)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.Gray,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )
    }
}

@Composable
fun LoginForm() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }
    var showForgotDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            title = { Text("Şifre Sıfırlama") },
            text = { Text("Şifre sıfırlama bağlantısı e-posta adresinize gönderildi.") },
            confirmButton = {
                TextButton(onClick = { showForgotDialog = false }) {
                    Text("Tamam")
                }
            },
            containerColor = Color(0xFF1E1E20),
            titleContentColor = Color.White,
            textContentColor = Color.Gray
        )
    }

    Column(horizontalAlignment = Alignment.Start) {
        Text(
            text = "Hoş Geldiniz..",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Light,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "Giriş Yap",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp, bottom = 24.dp),
            textAlign = TextAlign.Start
        )

        CustomTextField(
            value = email,
            onValueChange = { email = it },
            icon = Icons.Default.Email,
            label = "E-posta"
        )
        Spacer(modifier = Modifier.height(16.dp))
        CustomTextField(
            value = password,
            onValueChange = { password = it },
            icon = Icons.Default.Lock,
            label = "Şifre",
            isPassword = true
        )
        
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .clickable { rememberMe = !rememberMe }
            ) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .border(1.dp, if (rememberMe) Color(0xFF6C63FF) else Color.Gray, CircleShape)
                        .background(if (rememberMe) Color(0xFF6C63FF) else Color.Transparent, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    if (rememberMe) {
                        Icon(
                            Icons.Default.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                }
                Text("  Beni Hatırla", color = Color.Gray, fontSize = 12.sp)
            }
            Text(
                text = "Şifremi Unuttum", 
                color = Color.Gray, 
                fontSize = 12.sp,
                modifier = Modifier.clickable { showForgotDialog = true }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = {
                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(context, "Lütfen e-posta ve şifre alanlarını doldurun.", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Giriş yapılıyor...", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            shape = RoundedCornerShape(25.dp)
        ) {
            Text("GİRİŞ YAP", color = Color.Black, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun SignUpForm() {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current
    
    Column(horizontalAlignment = Alignment.Start) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Hesap Oluştur",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp),
            textAlign = TextAlign.Start
        )

        CustomTextField(
            value = username,
            onValueChange = { username = it },
            icon = Icons.Default.Person,
            label = "Kullanıcı Adı"
        )
        Spacer(modifier = Modifier.height(16.dp))
        CustomTextField(
            value = email,
            onValueChange = { email = it },
            icon = Icons.Default.Email,
            label = "E-posta"
        )
        Spacer(modifier = Modifier.height(16.dp))
        CustomTextField(
            value = password,
            onValueChange = { password = it },
            icon = Icons.Default.Lock,
            label = "Şifre",
            isPassword = true
        )

        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = {
                if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(context, "Lütfen tüm alanları doldurun.", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Kayıt olunuyor...", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.White), // Beyaz yapıldı
            shape = RoundedCornerShape(25.dp)
        ) {
            Text("KAYIT OL", color = Color.Black, fontWeight = FontWeight.Bold) // Yazı siyah yapıldı
        }
    }
}

@Composable
fun SocialSection(isLoginTab: Boolean, onGuestClick: () -> Unit, onToggleTab: () -> Unit) {
    val context = LocalContext.current
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            HorizontalDivider(modifier = Modifier.weight(1f), color = Color.White.copy(alpha = 0.1f))
            Text("  VEYA  ", color = Color.Gray, fontSize = 10.sp)
            HorizontalDivider(modifier = Modifier.weight(1f), color = Color.White.copy(alpha = 0.1f))
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(horizontalArrangement = Arrangement.spacedBy(20.dp), verticalAlignment = Alignment.CenterVertically) {
            SocialIcon(iconRes = R.drawable.ic_facebook, size = 36.dp) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com"))
                context.startActivity(intent)
            }
            SocialIcon(iconRes = R.drawable.ic_google, size = 26.dp) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
                context.startActivity(intent)
            }
            SocialIcon(iconRes = R.drawable.ic_twitter, size = 22.dp) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.x.com"))
                context.startActivity(intent)
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "Misafir olarak devam et",
            color = Color(0xFF6C63FF),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable { onGuestClick() },
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = if (isLoginTab) "Hesabın yok mu? Kayıt Ol" else "Zaten bir hesabın var mı? Giriş Yap",
            color = Color.Gray,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.clickable { onToggleTab() }
        )
    }
}

@Composable
fun SocialIcon(iconRes: Int, size: Dp = 24.dp, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.size(52.dp),
        shape = CircleShape,
        color = Color.White.copy(alpha = 0.05f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f)),
        onClick = onClick
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = Color.Unspecified, // Orijinal renkleri kullan
                modifier = Modifier.size(size)
            )
        }
    }
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    icon: ImageVector,
    label: String,
    isPassword: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(label, color = Color.Gray, fontSize = 14.sp) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(18.dp)) },
        shape = RoundedCornerShape(16.dp),
        textStyle = TextStyle(textAlign = TextAlign.Start, color = Color.White),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF6C63FF),
            unfocusedBorderColor = Color.White.copy(alpha = 0.1f),
            focusedContainerColor = Color.White.copy(alpha = 0.03f),
            unfocusedContainerColor = Color.White.copy(alpha = 0.03f),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        ),
        singleLine = true
    )
}
