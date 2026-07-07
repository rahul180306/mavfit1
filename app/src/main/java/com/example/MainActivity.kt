package com.example

import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.LocalIndication

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import com.example.R
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.material3.IconButton
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme(dynamicColor = false) {
        Scaffold(
          modifier = Modifier
            .fillMaxSize()
            .testTag("main_scaffold"),
          containerColor = Color.Black
        ) { innerPadding ->
          PhysiqOnboardingScreen(
            modifier = Modifier.fillMaxSize(),
            context = this,
            contentPadding = innerPadding
          )
        }
      }
    }
  }
}

@Composable
fun VideoBackground(modifier: Modifier = Modifier) {
  Box(
    modifier = modifier
      .fillMaxSize()
      .background(
        Brush.verticalGradient(
          colors = listOf(
            Color(0xFF121214),
            Color(0xFF09090A)
          )
        )
      )
  )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhysiqOnboardingScreen(
  modifier: Modifier = Modifier,
  context: Context = LocalContext.current,
  contentPadding: PaddingValues = PaddingValues()
) {
  var showLoginDialog by remember { mutableStateOf(false) }
  val configuration = LocalConfiguration.current
  val screenHeight = configuration.screenHeightDp
  
  // Choose compact vs super compact spacing based on device size
  val outerPadding = if (screenHeight < 680) 12.dp else 20.dp
  val itemSpacing = if (screenHeight < 680) 8.dp else 14.dp
  val headlineSizeMultiplier = if (screenHeight < 680) 0.8f else 1.0f

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(Color.Black)
  ) {
    // 1. Full screen looping video background
    VideoBackground(
      modifier = Modifier
        .fillMaxSize()
        .background(Color.Black)
    )

    // 2. Premium high-contrast overlay
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(
              Color.Black.copy(alpha = 0.60f),
              Color.Black.copy(alpha = 0.40f),
              Color.Black.copy(alpha = 0.80f)
            )
          )
        )
    )

    // 3. Main content wrapped in a non-scrolling flex container optimized for any screen size.
    // If the screen is exceptionally short (e.g. landscape or tiny emulator), a scrollbar is enabled as a safe container.
    Column(
      modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(contentPadding)
        .padding(horizontal = 20.dp, vertical = outerPadding),
      verticalArrangement = Arrangement.SpaceBetween,
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      
      // HEADER BAR
      val headerInteractionSource = remember { MutableInteractionSource() }
      val isHeaderHovered by headerInteractionSource.collectIsHoveredAsState()
      val isHeaderPressed by headerInteractionSource.collectIsPressedAsState()
      val isHeaderInteracting = isHeaderHovered || isHeaderPressed

      val mavfitTextColor by animateColorAsState(
        targetValue = if (isHeaderInteracting) MaterialTheme.colorScheme.primary else Color.White,
        animationSpec = tween(durationMillis = 350, easing = FastOutSlowInEasing),
        label = "MavfitTextColor"
      )

      val logoRotation by animateFloatAsState(
        targetValue = if (isHeaderInteracting) 12f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "LogoRotation"
      )

      val mavfitScale by animateFloatAsState(
        targetValue = if (isHeaderInteracting) 1.06f else 1.00f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "MavfitScale"
      )

      Row(
        modifier = Modifier
          .fillMaxWidth()
          .hoverable(headerInteractionSource)
          .clickable(
            interactionSource = headerInteractionSource,
            indication = null
          ) {
            // Interactive header click block
          },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Image(
            painter = painterResource(id = R.drawable.mavlogo),
            contentDescription = "MAVFIT Logo",
            modifier = Modifier
              .size(48.dp)
              .graphicsLayer(rotationZ = logoRotation)
          )
          Text(
            text = "MAVFIT",
            style = MaterialTheme.typography.headlineMedium.copy(
              fontWeight = FontWeight.Black,
              letterSpacing = 2.sp
            ),
            color = mavfitTextColor,
            modifier = Modifier.graphicsLayer(scaleX = mavfitScale, scaleY = mavfitScale)
          )
        }
        
        Text(
          text = "DISCIPLINE TODAY.",
          style = MaterialTheme.typography.labelSmall.copy(
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            fontSize = 9.sp
          ),
          color = Color.White.copy(alpha = 0.6f)
        )
      }

      // MIDDLE CALLOUT SECTION: Compact Headline
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = itemSpacing),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        Column(
          verticalArrangement = Arrangement.spacedBy(1.dp)
        ) {
          Text(
            text = "BECOME",
            style = MaterialTheme.typography.titleLarge.copy(
              fontSize = (20 * headlineSizeMultiplier).sp,
              fontWeight = FontWeight.Light,
              letterSpacing = (-0.2).sp
            ),
            color = Color.White
          )
          Text(
            text = "STRONGER",
            style = MaterialTheme.typography.headlineLarge.copy(
              fontSize = (32 * headlineSizeMultiplier).sp,
              fontWeight = FontWeight.Black,
              letterSpacing = (-0.5).sp,
              lineHeight = (34 * headlineSizeMultiplier).sp
            ),
            color = Color(0xFFE5A13B)
          )
          Text(
            text = "EVERYDAY.",
            style = MaterialTheme.typography.titleLarge.copy(
              fontSize = (20 * headlineSizeMultiplier).sp,
              fontWeight = FontWeight.ExtraBold,
              letterSpacing = (-0.2).sp
            ),
            color = Color.White
          )
        }

        Text(
          text = "Your all-in-one companion for workouts, tracking, and discipline.",
          style = MaterialTheme.typography.bodyMedium.copy(
            fontSize = 12.sp,
            lineHeight = 16.sp
          ),
          color = Color.White.copy(alpha = 0.75f),
          modifier = Modifier.fillMaxWidth(0.6f)
        )
      }

      // FITNESS UTILITIES: Super Compact and Aligned to the Left
      Column(
        modifier = Modifier
          .fillMaxWidth(0.6f)
          .align(Alignment.Start),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        FeatureCard(
          title = "WORKOUT PLANS",
          description = "Custom routines for your goals.",
          icon = Icons.Default.FitnessCenter,
          onClick = {
            Toast.makeText(context, "Explore Premium Workouts", Toast.LENGTH_SHORT).show()
          }
        )
        FeatureCard(
          title = "TRACK PROGRESS",
          description = "Monitor. Improve. Repeat.",
          icon = Icons.Default.TrendingUp,
          onClick = {
            Toast.makeText(context, "Unlock Progress Analytic Dashboards", Toast.LENGTH_SHORT).show()
          }
        )
        FeatureCard(
          title = "NUTRITION GUIDE",
          description = "Fuel your transformation.",
          icon = Icons.Default.Restaurant,
          onClick = {
            Toast.makeText(context, "Configure Custom Macro Trackers", Toast.LENGTH_SHORT).show()
          }
        )
        FeatureCard(
          title = "ACHIEVE MORE",
          description = "Stay motivated. Stay consistent.",
          icon = Icons.Default.EmojiEvents,
          onClick = {
            Toast.makeText(context, "Join Active Workout Streaks", Toast.LENGTH_SHORT).show()
          }
        )
      }

      // INTERACTIVE ACTIONS & BOTTOM HERO CONTROLS
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = itemSpacing),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        // Compact Brand Action Button (START YOUR JOURNEY)
        Button(
          onClick = {
            Toast.makeText(context, "Starting Onboarding Flow...", Toast.LENGTH_LONG).show()
          },
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFE5A13B),
            contentColor = Color(0xFF121214)
          ),
          modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
            .testTag("start_journey_button")
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Spacer(modifier = Modifier.width(16.dp))
            Text(
              text = "START YOUR JOURNEY",
              style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                letterSpacing = 0.5.sp
              )
            )
            Icon(
              imageVector = Icons.Default.ChevronRight,
              contentDescription = "Navigate Forward",
              tint = Color(0xFF121214),
              modifier = Modifier.size(18.dp)
            )
          }
        }

        // Divider
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.Center
        ) {
          Box(
            modifier = Modifier
              .weight(1f)
              .height(1.dp)
              .background(Color.White.copy(alpha = 0.12f))
          )
          Text(
            text = "  OR CONTINUE WITH  ",
            style = MaterialTheme.typography.labelSmall.copy(
              fontWeight = FontWeight.Bold,
              fontSize = 8.sp,
              letterSpacing = 1.sp
            ),
            color = Color.White.copy(alpha = 0.4f)
          )
          Box(
            modifier = Modifier
              .weight(1f)
              .height(1.dp)
              .background(Color.White.copy(alpha = 0.12f))
          )
        }

        // Compact Social Logins Group
        Row(
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          SocialLoginButton(
            iconRes = R.drawable.google,
            label = "Google",
            onClick = { Toast.makeText(context, "Connecting Google Account...", Toast.LENGTH_SHORT).show() }
          )
          SocialLoginButton(
            iconRes = R.drawable.apple_logo,
            label = "Apple",
            onClick = { Toast.makeText(context, "Connecting Secure Biometrics...", Toast.LENGTH_SHORT).show() }
          )
          SocialLoginButton(
            iconRes = R.drawable.email,
            label = "Email",
            onClick = { Toast.makeText(context, "Continuing via Email Onboarding...", Toast.LENGTH_SHORT).show() }
          )
        }

        // Account Redirect Link
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.Center,
          modifier = Modifier.padding(top = 4.dp)
        ) {
          Text(
            text = "ALREADY HAVE AN ACCOUNT? ",
            style = MaterialTheme.typography.labelSmall.copy(
              fontSize = 10.sp,
              letterSpacing = 0.3.sp
            ),
            color = Color.White.copy(alpha = 0.5f)
          )
          Text(
            text = "LOGIN",
            style = MaterialTheme.typography.labelSmall.copy(
              fontWeight = FontWeight.Bold,
              fontSize = 10.sp,
              letterSpacing = 0.3.sp
            ),
            color = Color(0xFFE5A13B),
            modifier = Modifier
              .clickable { showLoginDialog = true }
              .testTag("login_link")
          )
        }
      }
    }

    if (showLoginDialog) {
      LoginDialog(
        onDismiss = { showLoginDialog = false },
        onLoginSuccess = { username ->
          showLoginDialog = false
          Toast.makeText(context, "Welcome back, $username!", Toast.LENGTH_LONG).show()
        }
      )
    }
  }
}

@Composable
fun FeatureCard(
  title: String,
  description: String,
  icon: ImageVector,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val interactionSource = remember { MutableInteractionSource() }
  val isPressed by interactionSource.collectIsPressedAsState()
  val scale by animateFloatAsState(
    targetValue = if (isPressed) 1.03f else 1f,
    animationSpec = spring(
      dampingRatio = Spring.DampingRatioMediumBouncy,
      stiffness = Spring.StiffnessLow
    ),
    label = "ScaleAnimation"
  )

  Card(
    shape = RoundedCornerShape(12.dp),
    colors = CardDefaults.cardColors(
      containerColor = Color.Black.copy(alpha = 0.45f)
    ),
    border = BorderStroke(
      width = 1.dp,
      color = Color.White.copy(alpha = 0.08f)
    ),
    modifier = modifier
      .fillMaxWidth()
      .graphicsLayer {
        scaleX = scale
        scaleY = scale
      }
      .clickable(
        interactionSource = interactionSource,
        indication = LocalIndication.current,
        onClick = onClick
      )
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Box(
        modifier = Modifier
          .size(32.dp)
          .clip(RoundedCornerShape(8.dp))
          .background(Color(0xFFE5A13B).copy(alpha = 0.12f)),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = Color(0xFFE5A13B),
          modifier = Modifier.size(16.dp)
        )
      }
      
      Column(
        verticalArrangement = Arrangement.spacedBy(1.dp)
      ) {
        Text(
          text = title,
          style = MaterialTheme.typography.labelLarge.copy(
            fontWeight = FontWeight.ExtraBold,
            fontSize = 11.sp,
            letterSpacing = 0.3.sp
          ),
          color = Color.White
        )
        Text(
          text = description,
          style = MaterialTheme.typography.labelSmall.copy(
            fontSize = 9.sp
          ),
          color = Color.White.copy(alpha = 0.55f)
        )
      }
    }
  }
}

@Composable
fun SocialLoginButton(
  iconRes: Int,
  label: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .size(42.dp)
      .clip(RoundedCornerShape(12.dp))
      .background(Color.White.copy(alpha = 0.06f))
      .clickable { onClick() }
      .border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(12.dp)),
    contentAlignment = Alignment.Center
  ) {
    Image(
      painter = painterResource(id = iconRes),
      contentDescription = "Social Login with $label",
      modifier = Modifier.size(24.dp)
    )
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginDialog(
  onDismiss: () -> Unit,
  onLoginSuccess: (String) -> Unit
) {
  var usernameInput by remember { mutableStateOf("") }
  var passwordInput by remember { mutableStateOf("") }
  var passwordVisible by remember { mutableStateOf(false) }

  Dialog(
    onDismissRequest = { onDismiss() },
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Card(
      shape = RoundedCornerShape(24.dp),
      colors = CardDefaults.cardColors(
        containerColor = Color(0xFF121214)
      ),
      border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
      modifier = Modifier
        .fillMaxWidth(0.85f)
        .padding(16.dp)
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        Text(
          text = "Welcome Back",
          style = MaterialTheme.typography.titleLarge.copy(
            fontWeight = FontWeight.Bold
          ),
          color = Color.White
        )
        
        Text(
          text = "Sign in to sync your statistics.",
          style = MaterialTheme.typography.bodySmall,
          color = Color.White.copy(alpha = 0.6f),
          textAlign = TextAlign.Center
        )

        OutlinedTextField(
          value = usernameInput,
          onValueChange = { usernameInput = it },
          label = { Text("Email or Username", fontSize = 11.sp) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
          colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedLabelColor = Color(0xFFE5A13B),
            unfocusedLabelColor = Color.White.copy(alpha = 0.4f),
            focusedBorderColor = Color(0xFFE5A13B),
            unfocusedBorderColor = Color.White.copy(alpha = 0.2f)
          )
        )

        OutlinedTextField(
          value = passwordInput,
          onValueChange = { passwordInput = it },
          label = { Text("Password", fontSize = 11.sp) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
          visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation('*'),
          trailingIcon = {
            if (passwordInput.isNotEmpty()) {
              IconButton(onClick = { passwordVisible = !passwordVisible }) {
                Image(
                  painter = painterResource(id = if (passwordVisible) R.drawable.hidden else R.drawable.eye),
                  contentDescription = if (passwordVisible) "Hide password" else "Show password",
                  modifier = Modifier.size(20.dp),
                  colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color.White.copy(alpha = 0.6f))
                )
              }
            }
          },
          colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedLabelColor = Color(0xFFE5A13B),
            unfocusedLabelColor = Color.White.copy(alpha = 0.4f),
            focusedBorderColor = Color(0xFFE5A13B),
            unfocusedBorderColor = Color.White.copy(alpha = 0.2f)
          )
        )

        Button(
          onClick = {
            if (usernameInput.trim().isNotEmpty()) {
              onLoginSuccess(usernameInput.trim())
            } else {
              onLoginSuccess("Athlete")
            }
          },
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFE5A13B),
            contentColor = Color(0xFF121214)
          ),
          modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
        ) {
          Text(
            text = "SIGN IN",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelLarge
          )
        }

        TextButton(
          onClick = { onDismiss() }
        ) {
          Text(
            text = "CANCEL",
            color = Color.White.copy(alpha = 0.5f),
            fontWeight = FontWeight.Bold
          )
        }
      }
    }
  }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
  MyApplicationTheme(dynamicColor = false) {
    Surface {
      PhysiqOnboardingScreen()
    }
  }
}
