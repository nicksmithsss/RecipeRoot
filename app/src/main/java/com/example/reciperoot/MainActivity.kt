@file:OptIn(androidx.camera.core.ExperimentalGetImage::class)
package com.example.reciperoot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.google.gson.Gson
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import android.content.pm.PackageManager
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.core.content.ContextCompat
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.border
import androidx.compose.material.icons.filled.ArrowBack
import android.Manifest
import android.content.Context
import android.graphics.Bitmap
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.camera.core.*
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import android.graphics.BitmapFactory
import android.graphics.ImageFormat
import android.graphics.Rect
import android.graphics.YuvImage
import java.io.ByteArrayOutputStream
import androidx.compose.animation.core.*
import androidx.compose.material.icons.filled.Star
import kotlinx.coroutines.delay
import androidx.compose.foundation.*
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Button
import androidx.compose.ui.draw.clip
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.rotate
import android.widget.Toast
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import kotlin.collections.component1
import kotlin.collections.component2
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import androidx.annotation.RequiresPermission
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.google.firebase.auth.UserProfileChangeRequest
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.gestures.detectTransformGestures


val videoCredits = mapOf(
    "Chicken Adobo" to "Video credits to Cooks PH",
    "Pork Sinigang" to "Video credits to Cooks PH",
    "Shanghai" to "Video credits to lifewithcherry1",
    "Pinakbet" to "Video credits to Montanez",
    "Vegetable Salad" to "Video credits to joysamson0308",
    "Chop Suey" to "Video credits to tikimtimpla",
    "Lechon Cebu" to "Video credits to lolo.herman",
    "Puso (Hangingrice)" to "Video credits to blazingstarbbq",
    "Beef Caldereta" to "Video credits to whatsin.jansplate",
    "Bicol Express" to "Video credits to whatsin.jansplate",
    "Bulalo" to "Video credits to YummyPH",
    "Goto Batangas" to "Video credits to whatsin.jansplate",
    "Ground Meat Omelet" to "Video credits to Mama's Plate",
    "Laing" to "Video credits to whatsin.jansplate",
    "Lomi Batangas" to "Video credits to K R I S M E N D O Z A",
    "Ngohiong Cebuano" to "Video credits to DaddyCooks_PH",
    "Sautéed Sardines & Bitter Melon" to "Video credits to SimpleFilipinoFood",
    "Water Spinach Adobo" to "Video credits to ReyCipesTV"
)

val ingredientDrawables = mapOf(
    "Garlic" to R.drawable.garlic,
    "Onion" to R.drawable.onion,
    "Tomato" to R.drawable.tomato,
    "Pepper" to R.drawable.pepper,
    "Eggs" to R.drawable.egg,
    "Carrot" to R.drawable.carrot,
    "Potato" to R.drawable.potato,
    "Cabbage" to R.drawable.cabbage,
    "Egg-plant" to R.drawable.eggplant,
    "Ampalaya" to R.drawable.ampalaya,
    "Okra" to R.drawable.okra,
    "Ginger" to R.drawable.ginger,
    "Fish" to R.drawable.fish,
    "Chicken" to R.drawable.chicken,
    "Pork" to R.drawable.pork,
    "Beef" to R.drawable.beef,
    "Rice" to R.drawable.rice,
    "Noodles" to R.drawable.noodles,
    "Tofu" to R.drawable.tofu,
    "Milk" to R.drawable.milk,
    "Butter" to R.drawable.butter,
    "Cheese" to R.drawable.cheese,
    "Salt" to R.drawable.salt,
    "Sugar" to R.drawable.sugar,
    "Flour" to R.drawable.flour,
    "Asparagus" to R.drawable.asparagus,
    "Beech Mushroom" to R.drawable.beechmushroom,
    "Black Trumpet Mushroom" to R.drawable.blacktrumpetmushroom,
    "Button Mushroom" to R.drawable.buttonmushroom,
    "Chanterelle Mushroom" to R.drawable.chanterellemushroom,
    "Crimini Mushroom" to R.drawable.criminimushroom,
    "Enoki Mushroom" to R.drawable.enokimushroom,
    "Hedgehog Mushroom" to R.drawable.hedgehogmushroom,
    "King Oyster Mushroom" to R.drawable.kingoystermushroom,
    "Lion’s Mane Mushroom" to R.drawable.lionsmanemushroom,
    "Maitake Mushroom" to R.drawable.maitakemushroom,
    "Morel Mushroom" to R.drawable.morelmushroom,
    "Oyster Mushroom" to R.drawable.oystermushroom,
    "Porcini Mushroom" to R.drawable.porcinimushroom,
    "Portobello Mushroom" to R.drawable.portobellomushroom,
    "Shiitake Mushroom" to R.drawable.shiitakemushroom,
)

val dishVideos = mapOf(
    "Pinakbet" to listOf(R.raw.pinakbet_video),
    "Chicken Adobo" to listOf(R.raw.chickenadobo_video),
    "Pork Sinigang" to listOf(R.raw.porksinigang_video),
    "Shanghai" to listOf(R.raw.shanghai_video),
    "Vegetable Salad" to listOf(R.raw.vegetablesalad_video),
    "Chop Suey" to listOf(R.raw.chopsuey_video),
    "Lechon Cebu" to listOf(R.raw.lechoncebu_video),
    "Puso (Hangingrice)" to listOf(R.raw.pusohangingrice_video),
    "Beef Caldereta" to listOf(R.raw.beef_caldereta_video),
    "Bicol Express" to listOf(R.raw.bicol_express_video),
    "Bulalo" to listOf(R.raw.bulalo_video),
    "Goto Batangas" to listOf(R.raw.goto_batangas_video),
    "Ground Meat Omelet" to listOf(R.raw.ground_meat_omelete_video),
    "Laing" to listOf(R.raw.laing_video),
    "Lomi Batangas" to listOf(R.raw.lomi_batangas_video),
    "Ngohiong Cebuano" to listOf(R.raw.ngohiong_cebuano_video),
    "Sautéed Sardines & Bitter Melon" to listOf(R.raw.sauteed_sardines_video),
    "Water Spinach Adobo" to listOf(R.raw.water_spinach_adobo_video)
)
val nutritionImages = mapOf(
    "Chicken Adobo" to R.drawable.nutrition_adobo,
    "Pork Sinigang" to R.drawable.nutrition_porksinigang,
    "Shanghai" to R.drawable.nutrition_shanghai,
    "Pinakbet" to R.drawable.nutrition_pinakbet,
    "Vegetable Salad" to R.drawable.nutrition_vegetablesalad,
    "Chop Suey" to R.drawable.nutrition_chopsuey,
    "Lechon Cebu" to R.drawable.nutrition_lechoncebu,
    "Puso (Hangingrice)" to R.drawable.nutrition_puso,
    "Beef Caldereta" to R.drawable.nutrition_beefcaldereta,
    "Bulalo" to R.drawable.nutrition_bulalo,
    "Ground Meat Omelet" to R.drawable.nutrition_groundmeatomelet,
    "Sautéed Sardines & Bitter Melon" to R.drawable.nutrition_sauteedsardinesbittermelon,
    "Ngohiong Cebuano" to R.drawable.nutrition_ngohiongcebuano,
    "Water Spinach Adobo" to R.drawable.nutrition_waterspinachadobo,
    "Pinangat" to R.drawable.nutrition_pinangat,
    "Bagnet" to R.drawable.nutrition_bagnet,
    "Piaya" to R.drawable.nutrition_piaya,
    "Lomi Batangas" to R.drawable.nutrition_lomibatangas,
    "Goto Batangas" to R.drawable.nutrition_gotobatangas,
    "Bringhe" to R.drawable.nutrition_bringhe,
    "Morcon" to R.drawable.nutrition_morcon,
    "Laing" to R.drawable.nutrition_laing,
    "Dinengdeng" to R.drawable.nutrition_dinengdeng,
    "Bicol Express" to R.drawable.nutrition_bicolexpress,
    "Longganisang Ilocos" to R.drawable.nutrition_longganisangilocos,
    "Sisig" to R.drawable.nutrition_sisig,
    "Batchoy" to R.drawable.nutrition_batchoy,
    "Pancit Molo" to R.drawable.nutrition_pancitmolo,
    "Kansi" to R.drawable.nutrition_kansi,
    "Tibok-Tibok" to R.drawable.nutrition_tiboktibok,
    "Chicken Inasal" to R.drawable.nutrition_chickeninasal

    )
data class Dish(val name: String, val imageRes: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RecipeRootApp()
        }
    }
}

@Composable
fun RecipeRootApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "start") {
        composable("start") { StartScreen(navController) }
        composable("main") { MainScreen(navController) }
        composable("online") { OnlineScreen(navController) }
        composable("accountScreen") { AccountScreen(navController) }
        composable("rateScreen") { RateScreen() }
        composable("reportsScreen") { ReportsScreen() }
        composable("premiumScreen") { PremiumScreen() }
        composable("settingsScreen") { SettingsScreen() }
        composable("login") { LoginSignUpScreen(navController) }


        composable("ingredients/{dishName}") { backStackEntry ->
            val dishName = backStackEntry.arguments?.getString("dishName") ?: ""
            IngredientScreen(dishName, navController)
        }

        composable("procedure/{dishName}") { backStackEntry ->
            val dishName = backStackEntry.arguments?.getString("dishName") ?: ""
            ProcedureScreen(dishName, navController)
        }

        composable("nutrition/{dishName}") { backStackEntry ->
            val dishName = backStackEntry.arguments?.getString("dishName") ?: ""
            NutritionScreen(dishName, navController)
        }

        composable("recipeFinder") { RecipeFinderScreen(navController) }

        composable("video/{dishName}/{videoIndex}") { backStackEntry ->
            val dishName = backStackEntry.arguments?.getString("dishName") ?: ""
            val videoIndex = backStackEntry.arguments?.getString("videoIndex")?.toIntOrNull() ?: 0
            VideoScreen(dishName, videoIndex, navController)
        }

        composable("recipe_results/{ingredients}") { backStackEntry ->
            val ingredientsJson = backStackEntry.arguments?.getString("ingredients") ?: "[]"
            val gson = Gson()
            val selectedIngredients =
                gson.fromJson(ingredientsJson, Array<String>::class.java).toList()

            RecipeResultsScreen(navController, selectedIngredients)
        }

        composable("cameraScreen") {
            IngredientScannerScreen(navController)

        }

        composable("mealPlanner") { IngredientComputerScreen(navController) }

        composable("mealResults/{country}/{ingredients}") { backStackEntry ->
            val country = backStackEntry.arguments?.getString("country") ?: "Philippines"
            val ingredientsArg = backStackEntry.arguments?.getString("ingredients") ?: ""
            val selected = ingredientsArg.split(",").filter { it.isNotBlank() }
            ComputeResultsScreen(navController, country, selected)
        }
    }
}

@Composable
fun LoginSignUpScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var isLogin by remember { mutableStateOf(true) }

    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.reciperoot_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = if (isLogin) "WELCOME" else "CREATE ACCOUNT",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(32.dp))

            if (!isLogin) {
                RoundedInput(
                    value = username,
                    hint = "Username",
                    onValueChange = { username = it }
                )
                Spacer(modifier = Modifier.height(14.dp))
            }

            RoundedInput(
                value = email,
                hint = if (isLogin) "Email or username" else "Email / Phone Number",
                onValueChange = { email = it }
            )

            Spacer(modifier = Modifier.height(14.dp))

            RoundedInput(
                value = password,
                hint = "Password",
                isPassword = true,
                onValueChange = { password = it }
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (isLogin) {
                Text(
                    text = "Forgot your password?",
                    fontSize = 14.sp,
                    color = Color.Black,
                    modifier = Modifier
                        .align(Alignment.End)
                        .clickable {
                            Toast.makeText(context, "Reset password soon", Toast.LENGTH_SHORT).show()
                        }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (isLogin) {
                        auth.signInWithEmailAndPassword(email, password)
                            .addOnCompleteListener { task ->
                                if (task.isSuccessful) {
                                    Toast.makeText(context, "Login successful", Toast.LENGTH_SHORT).show()
                                    navController.navigate("main") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                } else {
                                    Toast.makeText(
                                        context,
                                        task.exception?.message ?: "Login failed",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }
                    } else {
                        auth.createUserWithEmailAndPassword(email, password)
                            .addOnCompleteListener { task ->
                                if (task.isSuccessful) {
                                    auth.currentUser?.updateProfile(
                                        UserProfileChangeRequest.Builder()
                                            .setDisplayName(username)
                                            .build()
                                    )
                                    Toast.makeText(context, "Account created!", Toast.LENGTH_SHORT).show()
                                    navController.navigate("main") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                } else {
                                    Toast.makeText(
                                        context,
                                        task.exception?.message ?: "Sign up failed",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1B5E20)
                )
            ) {
                Text(
                    text = if (isLogin) "Login" else "Sign Up",
                    color = Color.White,
                    fontSize = 18.sp
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            Text(text = "OR", color = Color.Black)

            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                SocialButton(R.drawable.google, "Google")
                SocialButton(R.drawable.facebook, "Facebook")
            }

            Spacer(modifier = Modifier.height(26.dp))

            TextButton(onClick = { isLogin = !isLogin }) {
                Text(
                    text = if (isLogin)
                        "Don’t have account? Sign up"
                    else
                        "Already have an account? Login",
                    color = Color.Blue
                )
            }
        }
    }
}

@Composable
fun RoundedInput(
    value: String,
    hint: String,
    isPassword: Boolean = false,
    onValueChange: (String) -> Unit
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(hint) },
        singleLine = true,
        visualTransformation =
            if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun SocialButton(icon: Int, label: String) {
    Button(
        onClick = { },
        shape = RoundedCornerShape(30.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B5E20))
    ) {
        Image(
            painter = painterResource(icon),
            contentDescription = label,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(label, color = Color.White)
    }
}

@Composable
fun StartScreen(navController: NavHostController) {

    val context = LocalContext.current
    val infiniteTransition = rememberInfiniteTransition()
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.reciperoot_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.35f))
        )

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier.size(180.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.spike_ring),
                    contentDescription = "Spiked Ring",
                    modifier = Modifier
                        .size(180.dp)
                        .rotate(rotation),
                    contentScale = ContentScale.Fit
                )

                Image(
                    painter = painterResource(id = R.drawable.app_logo),
                    contentDescription = "App Logo",
                    modifier = Modifier
                        .size(115.dp)
                        .offset(x = 2.5.dp, y = (-2).dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "RecipeRoot",
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(40.dp))

            FancyButton(
                text = "Offline Mode",
                onClick = { navController.navigate("main")
                    Toast
                        .makeText(context, "Welcome to Offline Mode", Toast.LENGTH_SHORT)
                        .show()
                }

            )

            Spacer(modifier = Modifier.height(20.dp))

            val context = LocalContext.current
            FancyButton(
                text = "Online Mode",
                onClick = {
                    if (isOnline(context)) {
                        if (isUserLoggedIn()) {
                            navController.navigate("main")
                        } else {
                            navController.navigate("login")
                        }
                        Toast
                            .makeText(context, "Welcome to Online Mode", Toast.LENGTH_SHORT)
                            .show()
                    } else {
                        Toast
                            .makeText(context, "No internet connection", Toast.LENGTH_SHORT)
                            .show()
                    }
                }
            )

            Spacer(modifier = Modifier.height(15.dp))

            FancyButton(
                text = "About RecipeRoot",
                onClick = {
                    navController.navigate("online")
                }
            )
        }
    }
}

@Composable
fun FancyButton(
    text: String,
    onClick: () -> Unit,
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth(0.7f)
            .height(56.dp),
        shape = RoundedCornerShape(30.dp),
        contentPadding = PaddingValues(),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 6.dp,
            pressedElevation = 10.dp
        )
    ) {
        Box(
            modifier = Modifier
                .background(
                    brush = Brush.horizontalGradient(
                        listOf(Color(0xFF66BB6A), Color(0xFF388E3C))
                    ),
                    shape = RoundedCornerShape(30.dp)
                )
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnlineScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("About RecipeRoot") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = Color.Transparent
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF81C784), Color(0xFF388E3C))
                    )
                )
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = R.drawable.reciperoot_logo),
                    contentDescription = "App Logo",
                    modifier = Modifier
                        .size(150.dp)
                        .padding(bottom = 12.dp)
                )

                Text(
                    text = "ABOUT RECIPEROOT APPLICATION ",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "This Screen Provides Information About RecipeRoot",
                    fontSize = 14.sp,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                InfoCard(
                    emoji = "🔍",
                    title = "How it was built?",
                    content = "The application was built for a purpose to help the Senior High School Cookery Students of Camp Vicente Lim Integrated School this project is for our educational purpose research topic."
                )

                Spacer(modifier = Modifier.height(12.dp))

                InfoCard(
                    emoji = "✨",
                    title = "What is RecipeRoot for?",
                    content = "RecipeRoot is a digital cooking instruction application that helps the user on how to cook by using step by step instructions, hands on experience and visual support."
                )

                Spacer(modifier = Modifier.height(12.dp))

                InfoCard(
                    emoji = "🔥",
                    title = "What does it offer?",
                    content = "RecipeRoot Offers several variety of recipes of dishes from the Philippines in different regions and their popular dishes which is accessible in both Offline mode and Online mode ."
                )
            }
        }
    }
}

@Composable
fun InfoCard(emoji: String, title: String, content: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xA0FFFFFF))
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Text(
                text = "$emoji $title",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B5E20)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = content,
                fontSize = 14.sp,
                color = Color.Black
            )
        }
    }
}

@Composable
fun AccountScreen(navController: NavHostController) {
    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()
    val user = auth.currentUser
    val db = FirebaseFirestore.getInstance()

    var displayName by remember { mutableStateOf(user?.displayName ?: "N/A") }
    var email by remember { mutableStateOf(user?.email ?: "N/A") }
    var membership by remember { mutableStateOf("Free") }

    LaunchedEffect(user?.uid) {
        user?.uid?.let { uid ->
            db.collection("users").document(uid).get()
                .addOnSuccessListener { snapshot ->
                    val data = snapshot.data
                    membership = data?.get("membership") as? String ?: "Free"
                    displayName = data?.get("name") as? String ?: displayName
                }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E1E1E)),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .wrapContentHeight(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Account Information", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(modifier = Modifier.height(16.dp))
                Text("User name: $displayName", color = Color.White)
                Text("Email: $email", color = Color.White)
                Text("Membership: $membership", color = Color.White)
                Spacer(modifier = Modifier.height(32.dp))
                Button(
                    onClick = {
                        auth.signOut()
                        Toast.makeText(context, "Logged out", Toast.LENGTH_SHORT).show()
                        navController.navigate("start") { popUpTo("account") { inclusive = true } }
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Magenta),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Logout", color = Color.White) }
            }
        }
    }
}

@Composable
fun RateScreen() {
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()
    var rating by remember { mutableStateOf(0) }
    val totalStars = 5
    var averageRating by remember { mutableStateOf(0f) }

    LaunchedEffect(Unit) {
        db.collection("ratings").addSnapshotListener { snapshot, _ ->
            if (snapshot != null && snapshot.documents.isNotEmpty()) {
                val sum = snapshot.documents.sumOf { it.getLong("rating") ?: 0 }
                averageRating = sum.toFloat() / snapshot.size()
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Card(
            modifier = Modifier.fillMaxWidth(0.9f),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Rate the App", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Text("We would love your feedback!")
                Spacer(modifier = Modifier.height(16.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (i in 1..totalStars) {
                        val starAlpha by animateFloatAsState(targetValue = if (i <= rating) 1f else 0.5f)
                        Box(modifier = Modifier.size(48.dp).clickable { rating = i }, contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "Star $i",
                                tint = Color.Yellow.copy(alpha = starAlpha),
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {
                    val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "anonymous"
                    db.collection("ratings").add(mapOf(
                        "userId" to userId,
                        "rating" to rating,
                        "timestamp" to System.currentTimeMillis()
                    ))
                    Toast.makeText(context, "Thanks for your rating!", Toast.LENGTH_SHORT).show()
                    rating = 0
                }) { Text("Submit Rating") }

                Spacer(modifier = Modifier.height(16.dp))
                Text("Average Rating: ${String.format("%.1f", averageRating)} / $totalStars")
            }
        }
    }
}

@Composable
fun ReportsScreen() {
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()
    var reportText by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Card(modifier = Modifier.fillMaxWidth(0.9f), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(8.dp)) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Reports", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = reportText,
                    onValueChange = { reportText = it },
                    placeholder = { Text("Type your report here...") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = {
                    val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "anonymous"
                    db.collection("reports").add(mapOf(
                        "userId" to userId,
                        "report" to reportText,
                        "timestamp" to System.currentTimeMillis()
                    ))
                    Toast.makeText(context, "Report submitted!", Toast.LENGTH_SHORT).show()
                    reportText = ""
                }) { Text("Submit Report") }
            }
        }
    }
}

@Composable
fun PremiumScreen() {
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()
    val userId = FirebaseAuth.getInstance().currentUser?.uid
    var isPremium by remember { mutableStateOf(false) }

    LaunchedEffect(userId) {
        userId?.let {
            db.collection("users").document(it).addSnapshotListener { snapshot, _ ->
                isPremium = snapshot?.getString("membership") == "Premium"
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Card(
            modifier = Modifier.fillMaxWidth(0.9f).wrapContentHeight().clickable {
                Toast.makeText(context, if (!isPremium) "Upgrade coming soon!" else "Premium active", Toast.LENGTH_SHORT).show()
            },
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Premium Features", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Text(if (isPremium) "You have premium access!" else "Unlock exclusive recipes, ad-free experience, and videos!")
            }
        }
    }
}

@Composable
fun SettingsScreen() {
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()
    val prefs = context.getSharedPreferences("app_stats", Context.MODE_PRIVATE)

    var totalTime by remember { mutableStateOf(prefs.getLong("total_time", 0L)) }
    var openCount by remember { mutableStateOf(prefs.getInt("open_count", 0)) }
    val userId = FirebaseAuth.getInstance().currentUser?.uid

    LaunchedEffect(Unit) {
        openCount += 1
        prefs.edit().putInt("open_count", openCount).apply()
        userId?.let { db.collection("analytics").document(it).set(mapOf(
            "openCount" to openCount,
            "totalTime" to totalTime
        ), SetOptions.merge()) }
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L)
            totalTime += 1
            prefs.edit().putLong("total_time", totalTime).apply()
            userId?.let { db.collection("analytics").document(it).update("totalTime", totalTime) }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Settings", fontSize = 28.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 24.dp))
        SettingCard(Icons.Default.Notifications, "Notifications", "Manage notifications") {}
        Spacer(modifier = Modifier.height(12.dp))
        SettingCard(Icons.Default.LightMode, "Light Mode", "Toggle light/dark theme") {}
        Spacer(modifier = Modifier.height(12.dp))
        SettingCard(Icons.Default.Language, "Language", "Select app language") {}
        Spacer(modifier = Modifier.height(12.dp))
        SettingCard(Icons.Default.Timer, "Total Time", "App used for ${totalTime}s") {}
        Spacer(modifier = Modifier.height(12.dp))
        SettingCard(Icons.Default.ListAlt, "Total App Opens", "App opened $openCount times") {}
    }
}

@Composable
fun SettingCard(icon: ImageVector, title: String, description: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = icon, contentDescription = title, tint = Color(0xFF3F51B5), modifier = Modifier.size(36.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(description, fontSize = 14.sp, color = Color.DarkGray)
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MainScreen(navController: NavHostController) {
    RequireInternet(navController)
    var menuExpanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    val recentSearches = remember { mutableStateListOf<String>() }

    val categories: Map<String, List<Dish>> = mapOf(
        "Recommended" to listOf(
            Dish("Chicken Adobo", R.drawable.adobo),
            Dish("Pork Sinigang", R.drawable.sinigang),
            Dish("Shanghai", R.drawable.shanghai)
        ),
        "Healthy" to listOf(
            Dish("Vegetable Salad", R.drawable.salad),
            Dish("Pinakbet", R.drawable.pinakbet),
            Dish("Chop Suey", R.drawable.chopsuey)
        ),
        "Student/Budget Friendly" to listOf(
            Dish("Ground Meat Omelet", R.drawable.groundmeatomelet),
            Dish("Sautéed Sardines & Bitter Melon", R.drawable.sauteedsardinesbittermelon),
            Dish("Water Spinach Adobo", R.drawable.adobongkangkong)
        ),
        "Cebu Specials" to listOf(
            Dish("Lechon Cebu", R.drawable.lechoncebu),
            Dish("Puso (Hangingrice)", R.drawable.hangingrice),
            Dish("Ngohiong Cebuano", R.drawable.ngohiong)
        ),
        "Batangas Specials" to listOf(
            Dish("Bulalo", R.drawable.bulalo),
            Dish("Lomi Batangas", R.drawable.lomi),
            Dish("Goto Batangas", R.drawable.batangasgoto)
        ),
        "Bicol Specials" to listOf(
            Dish("Bicol Express", R.drawable.bicolexpress),
            Dish("Laing", R.drawable.laing),
            Dish("Pinangat", R.drawable.pinangat)
        ),
        "Ilocos Region" to listOf(
            Dish("Bagnet", R.drawable.bagnet),
            Dish("Dinengdeng", R.drawable.dinengdeng),
            Dish("Longganisang Ilocos", R.drawable.longganisa)
        ),
        "Pampanga Specials" to listOf(
            Dish("Sisig", R.drawable.sisig),
            Dish("Bringhe", R.drawable.bringhe),
            Dish("Morcon", R.drawable.morcon),
            Dish("Tibok-Tibok", R.drawable.tiboktibok)
        ),
        "Negros Specials" to listOf(
            Dish("Chicken Inasal", R.drawable.inasal),
            Dish("Kansi", R.drawable.kansi),
            Dish("Piaya", R.drawable.piaya)
        ),
        "Iloilo Specials" to listOf(
            Dish("Batchoy", R.drawable.batchoy),
            Dish("Pancit Molo", R.drawable.pancitmolo),
            Dish("La Paz Batchoy", R.drawable.lapazbatchoy)
        ),
        "Mindanao Specials" to listOf(
            Dish("Beef Rendang (Maranao)", R.drawable.beefrendang),
            Dish("Chicken Piyanggang", R.drawable.chickenpiyanggang),
            Dish("Satti", R.drawable.satti)
        ),
        "Palawan Specials" to listOf(
            Dish("Tamilok", R.drawable.tamilok),
            Dish("Chao Long", R.drawable.chaolong),
            Dish("Danggit Lamayo", R.drawable.danggitlamayo)
        ),
        "Quezon Province Specials" to listOf(
            Dish("Pancit Habhab", R.drawable.pancithabhab),
            Dish("Hardinera", R.drawable.hardinera),
            Dish("Longganisang Lucban", R.drawable.longganisalucban)
        ),
        "Bohol Specials" to listOf(
            Dish("Peanut Kisses", R.drawable.peanutkisses),
            Dish("Kalamay", R.drawable.kalamay),
            Dish("Ube Kinampay", R.drawable.ubekinampay)
        )
    )

    val featuredDishes = listOf(
        Dish("Beef Caldereta", R.drawable.beefcaldereta),
        Dish("Spaghetti", R.drawable.spaghetti),
        Dish("Kare-Kare", R.drawable.karekare),
        Dish("Ramen", R.drawable.ramen),
        Dish("Lechon Kawali", R.drawable.lechonkawali),
        Dish("Fried Chicken", R.drawable.friedchicken)
    )

    val filteredCategories by remember(searchQuery) {
        derivedStateOf {
            categories.mapValues { (_, dishes) ->
                dishes.filter { dish ->
                    dish.name.contains(searchQuery, ignoreCase = true)
                }
            }.filterValues { it.isNotEmpty() }
        }
    }


    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.menu_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { menuExpanded = !menuExpanded }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                    Text(
                        text = "RecipeRoot",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                    IconButton(onClick = { /* Profile click */ }) {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    }
                }
            },
            floatingActionButton = {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

                    FloatingActionButton(
                        onClick = { navController.navigate("mealPlanner") },
                        containerColor = Color(0xFF8A2BE2),
                        shape = CircleShape,
                        modifier = Modifier.size(64.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "Meal Planner",
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }

                    FloatingActionButton(
                        onClick = { navController.navigate("recipeFinder") },
                        containerColor = Color(0xFF388E3C),
                        shape = CircleShape,
                        modifier = Modifier.size(64.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Recipe Finder",
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            },
            floatingActionButtonPosition = FabPosition.Center
        ) { padding ->

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                stickyHeader {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.Transparent)
                            .padding(12.dp)
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search") },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(Icons.Default.Close, contentDescription = "Clear")
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Search),
                            keyboardActions = KeyboardActions(
                                onSearch = {
                                    if (searchQuery.isNotBlank() && !recentSearches.contains(searchQuery)) {
                                        recentSearches.add(0, searchQuery)
                                        if (recentSearches.size > 5) recentSearches.removeAt(recentSearches.lastIndex)
                                    }
                                }
                            )
                        )

                        // --- Recent Searches ---
                        if (searchQuery.isEmpty() && recentSearches.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Recent searches",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            recentSearches.forEach { recent ->
                                Text(
                                    text = recent,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { searchQuery = recent }
                                        .padding(vertical = 4.dp),
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }

                // --- Filtered Categories (scrollable) ---
                filteredCategories.forEach { (categoryName, dishes) ->
                    if (dishes.isNotEmpty()) {
                        item {
                            Text(categoryName, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        }

                        item {
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.padding(vertical = 3.dp)
                            ) {
                                items(dishes) { dish ->
                                    DishCard(dish) {
                                        navController.navigate("ingredients/${dish.name}")
                                    }
                                }
                            }
                        }
                    }
                }

                // --- Featured dishes / Chef's Specials ---
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Featured Dishes",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
                    )
                }
                items(featuredDishes.chunked(2)) { rowItems ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        rowItems.forEach { dish ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(170.dp)
                                    .clickable { navController.navigate("ingredients/${dish.name}") },
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(6.dp)
                            ) {
                                Column(modifier = Modifier.fillMaxSize()) {
                                    Image(
                                        painter = painterResource(id = dish.imageRes),
                                        contentDescription = dish.name,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(143.dp)
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .weight(1f)
                                            .background(Color.White.copy(alpha = 0.9f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = dish.name,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color.Black
                                        )
                                    }
                                }
                            }
                        }
                        if (rowItems.size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }

        AnimatedVisibility(
            visible = menuExpanded,
            enter = slideInVertically(
                initialOffsetY = { -it },
                animationSpec = tween(durationMillis = 300)
            ),
            exit = slideOutVertically(
                targetOffsetY = { -it },
                animationSpec = tween(durationMillis = 220)
            ),
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .clickable { menuExpanded = false }
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.5f)
                        .align(Alignment.TopCenter),
                    color = Color.White,
                    shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp),
                    tonalElevation = 8.dp,
                    shadowElevation = 8.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp, vertical = 18.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        MenuItem("Home", Icons.Default.Home) {
                            navController.navigate("start") {
                                popUpTo("start") { inclusive = true }
                            }
                            menuExpanded = false
                        }
                        Divider()
                        MenuItem("Account", Icons.Default.Person) {
                            navController.navigate("accountScreen")
                            menuExpanded = false
                        }
                        Divider()
                        MenuItem("Rate", Icons.Default.Star) {
                            navController.navigate("rateScreen")
                            menuExpanded = false
                        }
                        Divider()
                        MenuItem("Reports", Icons.Default.Info) {
                            navController.navigate("reportsScreen")
                            menuExpanded = false
                        }
                        Divider()
                        MenuItem("Premium", Icons.Default.ShoppingCart) {
                            navController.navigate("premiumScreen")
                            menuExpanded = false
                        }
                        Divider()
                        MenuItem("Settings", Icons.Default.Settings) {
                            navController.navigate("settingsScreen")
                            menuExpanded = false
                        }
                    }
                }
            }
        }
    }



    @Composable
    fun MenuItem(text: String, icon: ImageVector, onClick: () -> Unit) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFFF1F1F1), shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = text,
                    tint = Color(0xFF222222),
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(text, color = Color(0xFF111111), fontSize = 18.sp, fontWeight = FontWeight.Medium)
        }
    }

    @Composable
    fun DishCard(dish: Dish, onClick: () -> Unit) {
        Card(
            modifier = Modifier
                .width(150.dp)
                .height(150.dp)
                .clickable { onClick() },
            shape = RoundedCornerShape(16.dp)
        ) {
            Box {
                Image(
                    painter = painterResource(id = dish.imageRes),
                    contentDescription = dish.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .background(
                            color = Color.White.copy(alpha = 0.85f)
                        )
                        .padding(vertical = 4.dp)
                ) {
                    Text(
                        text = dish.name,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        color = Color.Black,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun IngredientScreen(dishName: String, navController: NavHostController) {

        val warningMap = mapOf(
            "Chicken Adobo" to "Allergen Notice: Contains chicken",
            "Pork Sinigang" to "Allergen Notice: Contains pork",
            "Shanghai" to "Allergen Notice: Contains pork",
            "Pinakbet" to "Allergen Notice: Contains pork (bagoong)",
            "Chop Suey" to "Allergen Notice: Contains meat (chicken & shrimp)",
            "Ground Meat Omelet" to "Allergen Notice: Contains pork & eggs",
            "Sautéed Sardines & Bitter Melon" to "Allergen Notice: Contains fish & eggs",
            "Water Spinach Adobo" to "Allergen Notice: Contains pork",
            "Beef Caldereta" to "Allergen Notice: Contains beef",
            "Spaghetti" to "Allergen Notice: Contains pork & processed meat",
            "Ramen" to "Allergen Notice: Contains meat & eggs",
            "Kare-Kare" to "Allergen Notice: Contains beef",
            "Lechon Kawali" to "Allergen Notice: Contains pork",
            "Fried Chicken" to "Allergen Notice: Contains chicken",
            "Lechon Cebu" to "Allergen Notice: Contains pork",
            "Puso (Hangingrice)" to "Allergen Notice: Contains rice",
            "Ngohiong Cebuano" to "Allergen Notice: Contains pork",
            "Bulalo" to "Allergen Notice: Contains beef",
            "Lomi Batangas" to "Allergen Notice: Contains pork, chicken liver & egg",
            "Goto Batangas" to "Allergen Notice: Contains beef (tripe)",
            "Bicol Express" to "Allergen Notice: Contains pork & shrimp paste",
            "Laing" to "Allergen Notice: Contains shrimp paste",
            "Pinangat" to "Allergen Notice: Contains fish & shrimp paste",
            "Bagnet" to "Allergen Notice: Contains pork",
            "Dinengdeng" to "Allergen Notice: Contains fish (bagoong)",
            "Longganisang Ilocos" to "Allergen Notice: Contains pork",
            "Sisig" to "Allergen Notice: Contains pork & egg",
            "Bringhe" to "Allergen Notice: Contains chicken & coconut milk",
            "Morcon" to "Allergen Notice: Contains beef, pork (hotdog) & egg",
            "Tibok-tibok" to "Allergen Notice: Contains dairy (carabao milk)",
            "Chicken Inasal" to "Allergen Notice: Contains chicken",
            "Kansi" to "Allergen Notice: Contains beef",
            "Piaya" to "Allergen Notice: Contains gluten (flour)",
            "Batchoy" to "Allergen Notice: Contains pork & chicken liver",
            "Pancit Molo" to "Allergen Notice: Contains pork",
            "La Paz Batchoy" to "Allergen Notice: Contains pork & beef",
            "Beef Rendang" to "Allergen Notice: Contains beef",
            "Chicken Piyanggang" to "Allergen Notice: Contains chicken",
            "Satti" to "Allergen Notice: Contains chicken or beef & peanuts",
            "Tamilok" to "Allergen Notice: Contains shellfish (woodworms)",
            "Chao Long" to "Allergen Notice: Contains beef",
            "Danggit Lamayo" to "Allergen Notice: Contains fish",
            "Pancit Habhab" to "Allergen Notice: Contains gluten (noodles)",
            "Hardinera" to "TAllergen Notice: Contains pork & egg",
            "Longganisang Lucban" to "Allergen Notice: Contains pork",
            "Peanut Kisses" to "Allergen Notice: Contains peanuts & egg",
            "Kalamay" to "Allergen Notice: Contains coconut",
            "Ube Kinampay" to "Allergen Notice: Contains dairy"
        )

        val warningText = warningMap[dishName]

        val ingredientsMap = mapOf(
            "Chicken Adobo" to listOf(
                "1 tbsp canola oil",
                "2 cloves garlic crushed",
                "2 tbsp onion sliced",
                "180 g chicken cut ups",
                "2 tsp vinegar",
                "1 tbsp soy sauce",
                "1/3 cup water",
                "1 pc bay leaf",
                "1/4 tsp whole black peppercorns",
                "1/2 pc chicken cube",
                "1/4 tsp brown sugar",
                "1/3 cup kale or spinach"
            ),
            "Pork Sinigang" to listOf(
                "1 cup water",
                "120 g pork spare ribs",
                "2 tbsp red onion",
                "1/2 medium tomato",
                "2 pcs sitaw",
                "1/2 cup kangkong",
                "4 slices eggplant",
                "1 pc siling pangsigang",
                "1 tbsp sinigang mix",
                "3 slices labanos",
                "2 pcs okra"
            ),
            "Shanghai" to listOf(
                "120 g Ground Pork",
                "30 g Carrot",
                "25 g Onion",
                "10 g Scallions",
                "2 cloves Garlic",
                "6 to 8 pcs Lumpia wrappers",
                "1/2 pc Egg",
                "2 tbsp Dipping sauce",
                "1 cup Cooking oil (for frying)"
            ),
            "Vegetable Salad" to listOf(
                "1 cup chopped (50 g) Lettuce",
                "1/2 medium (80 g) Cucumber",
                "1 small (70 g) Tomato",
                "1 pc Boiled Egg",
                "1 1/2 tbsp Mayonnaise",
                "1/4 tsp Salt",
                "1/4 tsp Pepper"
            ),
            "Pinakbet" to listOf(
                "60 g String beans",
                "100 g Squash",
                "80 g Eggplant",
                "3 pcs (40 g) Okra",
                "1 tbsp Bagoong",
                "70 g Ground pork",
                "3/4 cup Water",
                "1 tsp Fish sauce",
                "1/4 tsp Ground pepper",
                "1/4 cube Pork cube",
                "1 tbsp Cooking oil",
                "1/4 medium (25 g) Onion",
                "2 cloves Garlic"
            ),
            "Chop Suey" to listOf(
                "1 tsp Butter",
                "2 cloves Garlic",
                "1/4 medium Onion",
                "40 g Chicken liver",
                "4 pcs (60 g) Squid balls",
                "80 g Chayote",
                "40 g Carrots",
                "40 g Green beans",
                "1/4 tsp Salt",
                "3/4 cup Water",
                "1/4 tsp Pepper",
                "60 g Cauliflower",
                "60 g Cabbage",
                "40 g Bell pepper",
                "60 g Broccoli"
            ),
            "Ground Meat Omelet" to listOf(
                "1 clove garlic minced",
                "2 tbsp onion chopped",
                "3 tbsp tomato chopped",
                "60 g ground pork",
                "2 tbsp potato diced",
                "2 tbsp carrot diced",
                "1 tsp vegetable oil",
                "1 large egg",
                "1/4 tsp seasoning powder"
            ),
            "Sautéed Sardines & Bitter Melon" to listOf(
                "1 clove garlic crushed",
                "2 tbsp onion diced",
                "3 tbsp tomato diced",
                "1/3 can sardines in tomato sauce",
                "1 tsp vegetable oil",
                "60 g ampalaya sliced",
                "1 egg beaten",
                "1/4 tsp seasoning powder",
                "2 tbsp water"
            ),
            "Water Spinach Adobo" to listOf(
                "2 cloves garlic crushed",
                "1 tbsp shallots sliced",
                "40 g ground pork",
                "1 tsp vegetable oil",
                "1 tbsp vinegar",
                "pinch peppercorn",
                "1 tbsp oyster sauce",
                "1/2 tsp brown sugar",
                "1 tbsp water",
                "1 cup kangkong",
                "1 tsp toasted garlic"
            ),
            "Beef Caldereta" to listOf(
                "120 g beef cubes",
                "1 clove garlic chopped",
                "2 tbsp onion chopped",
                "1/2 cup beef broth",
                "2 tbsp red bell pepper",
                "2 tbsp green bell pepper",
                "1/3 cup tomato sauce",
                "2 tbsp liver spread",
                "pinch chili flakes",
                "1 bay leaf",
                "1/3 cup potatoes",
                "1/3 cup carrots",
                "2 tsp cooking oil",
                "1 tbsp green olives",
                "salt and pepper to taste"
            ),
            "Spaghetti" to listOf(
                "80 g spaghetti pasta",
                "50 g ground pork",
                "1 tbsp tomato sauce",
                "1 tbsp onion chopped",
                "1 clove garlic minced",
                "20 g hotdog sliced",
                "2 tbsp grated cheese"
            ),
            "Ramen" to listOf(
                "1 1/2 cups broth",
                "80 g ramen noodles",
                "60 g cooked pork or chicken slices",
                "1/2 soft boiled egg",
                "1 tbsp spring onions",
                "1 tsp soy sauce",
                "1/4 tsp fish sauce",
                "pinch salt and pepper",
                "1/4 tsp sesame oil"
            ),
            "Kare-Kare" to listOf(
                "120 g oxtail or beef",
                "2 tbsp peanut butter",
                "1 tsp ground toasted rice",
                "1/4 cup banana heart",
                "3 pcs sitaw",
                "4 slices eggplant",
                "2 tbsp onion",
                "1 clove garlic",
                "2 tbsp annatto water",
                "salt to taste",
                "1 tbsp bagoong (for serving)"
            ),
            "Lechon Kawali" to listOf(
                "150 g pork belly",
                "1/2 bay leaf",
                "1/4 tsp peppercorn",
                "salt to taste",
                "2 cups water (for boiling)",
                "1 cup cooking oil (for frying)"
            ),
            "Fried Chicken" to listOf(
                "150 g chicken",
                "3 tbsp milk or buttermilk",
                "1 clove garlic",
                "salt and pepper",
                "3 tbsp all purpose flour",
                "pinch paprika",
                "pinch garlic powder",
                "pinch salt",
                "pinch pepper",
                "1 cup cooking oil (for frying)"
            ),
            "Lechon Cebu" to listOf(
                "180 g pork belly",
                "salt to taste",
                "pinch pepper",
                "1 stalk lemongrass",
                "2 cloves garlic",
                "2 tbsp onion",
                "1/2 bay leaf"
            ),
            "Puso (Hangingrice)" to listOf(
                "3/4 cup cooked rice",
                "1 cup water",
                "1 woven coconut leaf pouch"
            ),
            "Ngohiong Cebuano" to listOf(
                "60 g ground pork",
                "1/4 cup singkamas julienned",
                "1 clove garlic",
                "1 tbsp onion",
                "pinch five spice powder",
                "2 lumpia wrappers",
                "1 cup cooking oil (for frying)"
            ),
            "Bulalo" to listOf(
                "150 g beef shank with bone",
                "1 1/2 cups water",
                "2 tbsp onion",
                "2 slices corn",
                "1/2 cup cabbage",
                "1/4 tsp peppercorn",
                "1 tsp fish sauce"
            ),
            "Lomi Batangas" to listOf(
                "90 g fresh egg noodles",
                "60 g pork belly",
                "30 g chicken liver",
                "1 clove garlic",
                "1 tbsp onion",
                "1 tsp cornstarch",
                "1 egg",
                "1 tsp soy sauce",
                "pinch pepper"
            ),
            "Goto Batangas" to listOf(
                "1/3 cup rice",
                "60 g beef tripe",
                "1 clove garlic",
                "2 tsp ginger",
                "1 tbsp onion",
                "1 tsp fish sauce",
                "pinch pepper"
            ),
            "Bicol Express" to listOf(
                "60 g pork belly",
                "1/3 cup coconut milk",
                "1 tbsp coconut cream",
                "1 clove garlic",
                "1 tbsp onion",
                "1 tsp shrimp paste",
                "1–2 pcs chili peppers"
            ),
            "Laing" to listOf(
                "30 g dried gabi leaves",
                "1/3 cup coconut milk",
                "1 tbsp coconut cream",
                "1 clove garlic",
                "1 tbsp onion",
                "1 tsp shrimp paste",
                "1 chili pepper"
            ),
            "Pinangat" to listOf(
                "60 g fish",
                "3–4 taro leaves",
                "2 tbsp coconut milk",
                "1 clove garlic",
                "1 tbsp onion",
                "1 tsp shrimp paste"
            ),
            "Bagnet" to listOf(
                "150 g pork belly",
                "1/4 tsp salt",
                "1/4 bay leaf",
                "1/4 tsp peppercorn",
                "1 cup water (for boiling)",
                "1/2 cup cooking oil (for frying)"
            ),
            "Dinengdeng" to listOf(
                "1 cup mixed vegetables",
                "1 tbsp bagoong isda",
                "1/2 cup water",
                "optional: 40 g grilled fish"
            ),
            "Longganisang Ilocos" to listOf(
                "60 g ground pork",
                "1 clove garlic",
                "1/4 tsp salt",
                "1 tsp vinegar",
                "1 sausage casing"
            ),
            "Sisig" to listOf(
                "80 g pork face or pork belly",
                "1 tbsp onion chopped",
                "1/2 calamansi (juice)",
                "1 tsp soy sauce",
                "1 small chili pepper",
                "pinch salt",
                "pinch pepper",
                "1 tsp cooking oil",
                "optional: 1/2 egg"
            ),
            "Bringhe" to listOf(
                "1/2 cup glutinous rice",
                "60 g chicken",
                "2 tbsp coconut milk",
                "2 tbsp bell peppers sliced",
                "2 tbsp green peas",
                "1/4 tsp turmeric",
                "1 clove garlic",
                "1 tbsp onion"
            ),
            "Morcon" to listOf(
                "80 g beef flank",
                "1 small hotdog",
                "1/2 egg",
                "10 g cheese",
                "2 tbsp tomato sauce",
                "1 clove garlic",
                "1 tbsp onion"
            ),
            "Tibok-Tibok" to listOf(
                "1/2 cup carabao milk",
                "2 tbsp rice flour",
                "1 tbsp sugar"
            ),
            "Chicken Inasal" to listOf(
                "150 g chicken",
                "1 tsp calamansi juice",
                "1 tsp vinegar",
                "1 clove garlic",
                "1 tsp ginger grated",
                "pinch salt",
                "pinch pepper",
                "1 tsp annatto oil"
            ),
            "Kansi" to listOf(
                "120 g beef shank",
                "2–3 pieces batuan fruit",
                "1 stalk lemongrass",
                "1 1/2 cups water",
                "pinch salt"
            ),
            "Piaya" to listOf(
                "1/2 cup flour",
                "3 tbsp water",
                "1 tsp cooking oil",
                "1 tbsp muscovado sugar"
            ),
            "Batchoy" to listOf(
                "80 g fresh egg noodles",
                "60 g pork bones",
                "40 g pork belly",
                "20 g chicken liver",
                "1 clove garlic",
                "1 tbsp onion",
                "pinch salt",
                "pinch pepper",
                "1 tbsp spring onions"
            ),
            "Pancit Molo" to listOf(
                "6 pcs wonton wrappers",
                "50 g ground pork",
                "1 clove garlic",
                "1 tbsp onion",
                "1 cup chicken broth"
            ),
            "La Paz Batchoy" to listOf(
                "80 g egg noodles (miki)",
                "40 g pork bones",
                "40 g beef bones",
                "40 g pork belly sliced",
                "20 g pork liver sliced",
                "20 g pork intestines cleaned",
                "1 clove garlic",
                "1 tbsp onion",
                "pinch salt",
                "pinch pepper",
                "1 tbsp crushed chicharon",
                "1 tsp fried garlic",
                "1 tbsp spring onions"
            ),
            "Beef Rendang" to listOf(
                "80 g beef",
                "2 tbsp coconut milk",
                "1 clove garlic",
                "1 tsp ginger grated",
                "1 small chili pepper",
                "1/4 tsp mixed spices"
            ),
            "Chicken Piyanggang" to listOf(
                "120 g chicken",
                "1 tsp burnt coconut",
                "1 clove garlic",
                "1 tsp ginger grated",
                "1 small chili pepper"
            ),
            "Satti" to listOf(
                "80 g chicken or beef",
                "2 tbsp peanut sauce",
                "1 small chili pepper",
                "1/3 cup cooked rice"
            ),
            "Tamilok" to listOf(
                "50 g woodworms",
                "1 tsp vinegar",
                "1 small chili pepper"
            ),
            "Chao Long" to listOf(
                "80 g rice noodles",
                "60 g beef",
                "1 cup broth",
                "1 clove garlic",
                "1 tbsp onion"
            ),
            "Danggit Lamayo" to listOf(
                "60 g dried rabbitfish",
                "1 tsp vinegar",
                "1 clove garlic",
                "pinch pepper"
            ),
            "Pancit Habhab" to listOf(
                "80 g miki noodles",
                "1 cup mixed vegetables",
                "1 tsp soy sauce",
                "1 tsp vinegar"
            ),
            "Hardinera" to listOf(
                "60 g ground pork",
                "1/2 egg",
                "2 tbsp carrots diced",
                "1 tbsp pickles chopped"
            ),
            "Longganisang Lucban" to listOf(
                "60 g ground pork",
                "1 clove garlic",
                "1 tsp sugar",
                "1 tsp vinegar",
                "1 sausage casing"
            ),
            "Peanut Kisses" to listOf(
                "2 tbsp peanuts",
                "1 egg white",
                "1 tsp sugar"
            ),
            "Kalamay" to listOf(
                "2 tbsp glutinous rice flour",
                "2 tbsp coconut milk",
                "1 tbsp brown sugar"
            ),
            "Ube Kinampay" to listOf(
                "3 tbsp ube kinampay",
                "1 tsp sugar",
                "1 tsp butter",
                "2 tbsp milk"
            )
        )

        val ingredients = ingredientsMap[dishName] ?: listOf("No ingredients found")
        val backgroundMap = mapOf(
            "Chicken Adobo" to R.drawable.adobo2,
            "Pork Sinigang" to R.drawable.porksinigang2,
            "Shanghai" to R.drawable.shanghai2,
            "Vegetable Salad" to R.drawable.salad,
            "Pinakbet" to R.drawable.pinakbet2,
            "Chop suey" to R.drawable.chopsuey2,
            "Ground Meat Omelet" to R.drawable.groundmeatomelet2,
            "Sautéed Sardines & Bitter Melon" to R.drawable.sauteedsardinesbittermelon2,
            "Water spinach adobo" to R.drawable.waterspinachadobo2
        )

        val backgroundRes = backgroundMap[dishName] ?: R.drawable.login_bg

        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = backgroundRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f))
            )

            Scaffold(
                containerColor = Color.Transparent,
                topBar = {
                    TopAppBar(
                        title = { Text("Ingredients") },
                        navigationIcon = {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color(0xFF81C784),
                            titleContentColor = Color.White,
                            navigationIconContentColor = Color.White
                        )
                    )
                }
            ) { padding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(125.dp))

                    Text(
                        text = "Ingredients for $dishName",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    if (warningText != null) {
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .background(
                                    color = Color(0xFFFFCDD2).copy(alpha = 0.9f),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = "Warning",
                                tint = Color.Red
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = warningText,
                                color = Color.Black,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(50.dp))

                    val visibleCount = 8
                    val ingredientHeight = 35.dp
                    val cardHeight = if (ingredients.size > visibleCount) {
                        ingredientHeight * visibleCount
                    } else {
                        Dp.Unspecified
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(if (cardHeight != Dp.Unspecified) Modifier.height(cardHeight) else Modifier),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.35f))
                    ) {
                        if (ingredients.size > visibleCount) {
                            Column(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ingredients.forEach { ingredient ->
                                    Text("• $ingredient", fontSize = 18.sp, color = Color.Black)
                                }
                            }
                        } else {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ingredients.forEach { ingredient ->
                                    Text("• $ingredient", fontSize = 18.sp, color = Color.Black)
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(40.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        Button(
                            onClick = { navController.navigate("procedure/$dishName") },
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF388E3C)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                "Procedure",
                                color = Color.White,
                                fontSize = 16.sp
                            )
                        }

                        Button(
                            onClick = { navController.navigate("nutrition/$dishName") },
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                "Nutritional Facts",
                                color = Color.White,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun ProcedureScreen(dishName: String, navController: NavHostController) {
        val procedureMap = mapOf(
            "Chicken Adobo" to listOf(
                "Heat oil in pan and sauté garlic and onions. Then add chicken to the pan and sear on all sides, until you have a little browning in the chicken skin.",
                "Pour in vinegar, soy sauce and water. Add bay leaves, pepper and Knorr Chicken Cubes. Bring to a boil over high heat then reduce heat to simmer, but do not cover the pan. Continue to simmer for 10 mins.",
                "Remove chicken pieces from sauce and fry in another pan until nicely browned.",
                "Put back fried chicken pieces into sauce. Add sugar and let simmer again for another 10 minutes or until sauce has thickened. Serve warm."
            ),
            "Pork Sinigang" to listOf(
                "Begin by washing pork spare ribs in cold running water to remove any visible impurities. Then, place pork ribs submerge in a medium pot with a liter of water. Bring to a boil without covering the pot and allow the scum to float to the surface. Meticulously remove the scums from the surface of the water using a slotted spoon or a spatula. Scums are impurities found in meat.",
                "After the broth clears up, turn you heat to medium setting, then it’s time toss in your onions and tomatoes to add flavor to the broth. Cover your pot and let it simmer to fully cook your meat. Use a fork to pierce the meat so that the flavors would also enter the meaty parts of the spare ribs, You also do this so you can tell if it’s already set and tender.",
                "You can already add your vegetables. Start by adding the sitaw, kangkong stalks and talong into the pot and cook until these turn dark green. If you decide to use labanos and okra, you can also add those at this point. This should take roughly around 2-3 minutes.",
                "Add in your siling sigang, kangkong leaves and the Knorr Sinigang sa Sampaloc Mix. Stir and let it simmer. It should be done in about 2-3 minutes.",
                "All done! Transfer your Sinigang to a serving bowl. This is a happy treat that warms, soothes and satisfies everyone in the family! Remember to prepare extra servings of rice to enjoy the extra asim kilig taste of this Filipino classic soup. Enjoy!"
            ),
            "Shanghai" to listOf(
                "Start by mixing ground pork with onion, scallions, lots of garlic, grated carrots, kosher salt, and black pepper.",
                "Separate the thawed lumpia wrappers from one another. Working with one at a time, lay the wrapper on the work surface with one corner pointed towards your body.  Add a bit of the meat filling to one side of the wrapper and form into a 5-inch thin log.",
                "Fold the corner closest to you tightly over the filling, then fold the sides over and crease the edges. Tightly roll the lumpia into a long, thin egg roll and use a dab of the egg white to seal the wrapper shut. Repeat with the remaining wrappers and filling until you have used everything up.",
                "Cook the lumpia by shallow-frying in a skillet over medium to medium-high heat until the wrapper is deep golden-brown and crisp and the center is cooked through completely."
            ),
            "Vegetable Salad" to listOf(
                "Gather the ingredients.",
                "Place lettuce, radishes, tomatoes, green onion, jicama, cucumber, and bell pepper in a large salad bowl.",
                "Whisk olive oil, lemon juice, pomegranate juice, water, garlic, dill, basil, salt, and black pepper in a small bowl. Drizzle dressing over the salad just before serving."
            ),
            "Pinakbet" to listOf(
                "Heat a frying pan, add a little oil. When hot, add the garlic and onion and sauté until golden brown.",
                "Next, add the ground pork and cook until browned. Add a little water to make the meat more juicy and cooked.",
                "It's time for the vegetables! Add the squash, beans, and eggplant. Mix and let cook evenly.",
                "Season with 1 tablespoon of fish sauce, add the pork cubes, and sprinkle with ground pepper. Mix well and the cooked Pinakbet is ready to serve!"
            ),
            "Chop Suey" to listOf(
                "Heat wok for 1 minute over medium heat.Add Butter into wok and sauté garlic and onions until garlic has slightly browned.",
                "Add chicken liver and squid-balls until fully cooked.",
                "Add chayote, carrots, cauliflower, water, salt and pepper. Mix well. Cover and simmer until almost fully cooked. About 5 minutes.",
                "Add cabbage and bell peppers. Mix well. Cover and allow to cook for 3 minutes."
            ),
            "Ground Meat Omelet" to listOf(
                "Sauté garlic, onion, tomato, ground pork, potatoes, and carrots in vegetable oil and season with ½ sachet of MAGGI MAGIC SARAP",
                "Mix the egg and sprinkle with the remaining half of MAGGI MAGIC SARAP.",
                "Add and mix the beaten eggs, and cook. Cover the pan with a plate and invert. Place on a serving plate and serve with your preferred sauce.",
            ),
            "Sautéed Sardines & Bitter Melon" to listOf(
                "Saute garlic, onion, tomato, and sardines in oil.",
                "Add the ampalaya and sauté for five (5) minutes. Stir in the beaten egg and cook.",
                "Sprinkle with MAGGI MAGIC SARAP and add ½ cup of water.",
            ),
            "Water Spinach Adobo" to listOf(
                "Saute garlic, shallots, and ground pork in vegetable oil.",
                "Add vinegar, pepper, MAGGI Oyster Sauce, brown sugar, and water. Boil for two (2) minutes.",
                "Stir in the spinach and cook for two (2) more minutes. Transfer to a plate and top with toasted garlic.",
            ),
            "Beef Caldereta" to listOf(
                "Heat the cooking oil in the pot or pressure cooker.",
                "Sauté the onion and garlic.",
                "Add the beef and cook for 5 minutes or until the color turns light brown.",
                "Add the dried bay leaves and chili flakes (or crushed pepper), then stir.",
                "Add the liver spread and stir until well blended.",
                "Pour in the tomato sauce and beef broth. Cook the beef until it becomes tender (about 30 mins if using a pressure cooker, or 1–2 hours if using a regular pot).",
                "Add the potato and carrots and cook for 8 to 10 minutes.",
                "Put in the green olives and bell peppers. Stir and continue to cook for 5 more minutes.",
                "Season with salt and pepper to taste.",
                "Serve hot and enjoy!"
            ),
            "Spaghetti" to listOf(
                "Prepare the Spaghetti. Start by cooking the spaghetti noodles according to the instructions on the package. Different brands may have slightly different preparation times, so it’s important to follow them closely to achieve the perfect texture. Once the noodles are done, drain them and set them aside in a bowl to keep them from sticking together.",
                "Saute the aromatics and ground pork. Heat the oil in a pan. Add the minced onions and garlic, and sauté them until the onions soften and become translucent. Once the onions and garlic are soft, add the ground pork to the pan. Brown the pork until it turns a light brown color. This browning process adds depth of flavor to the meat and helps develop a richer taste for our Filipino-style sauce later.",
                "Add Luncheon Meat and Hotdogs. Afterward, add the minced luncheon meat and sliced hotdogs (or beef franks). Stir everything together and cook for about 2 to 3 minutes.",
                "Add the sauce. Pour in the Filipino Style Spaghetti Sauce and beef broth. Stir well and bring it to a boil. Once boiling, reduce the heat, cover the pan, and let it simmer for 30 minutes. This allows the flavors to meld together, making the sauce rich and delicious! Taste the sauce and adjust with salt and pepper to suit your preference. Once the sauce is ready, pour it over the cooked spaghetti noodles and top with shredded cheddar cheese. Serve your Filipino spaghetti hot and enjoy!",
            ),
            "Ramen" to listOf(
                "Put bones, onion, ginger, and garlic in a pot.",
                "Cover with water and boil for 1–1.5 hours (low simmer).",
                "Strain the broth, then season with soy sauce, fish sauce, salt, and pepper.",
                "Cook ramen noodles separately according to package instructions.",
                "Assemble noodles  hot broth  toppings.",
                "Drizzle a little sesame oil on top.",
            ),
            "Kare-Kare" to listOf(
                "Boil the meat in water until very tender.",
                "Sauté garlic and onion in a pan.",
                "Add annatto water and peanut butter, then stir until smooth.",
                "Pour in meat broth and add ground rice to thicken.",
                "Add cooked meat and simmer for 10 minutes.",
                "Add vegetables and cook until tender.",
                "Season with salt and serve with bagoong."
            ),
            "Lechon Kawali" to listOf(
                "Boil pork belly with bay leaves, peppercorn, and salt until tender.",
                "Remove pork and let it air-dry or refrigerate for 1–2 hours.",
                "Heat deep oil in a pan.",
                "Fry pork until golden brown and crispy.",
                "Chop into serving pieces and serve with sauce."
            ),
            "Fried Chicken" to listOf(
                "Marinate chicken in milk, garlic, salt, and pepper for at least 1 hour.",
                "Mix flour and spices in a bowl.",
                "Coat chicken evenly with the flour mixture.",
                "Heat oil over medium heat.",
                "Fry chicken for 12–15 minutes until golden brown and cooked through.",
                "Drain on paper towels before serving."
            ),
            "Lechon Cebu" to listOf(
                "Rub pork with salt and pepper.",
                "Stuff with lemongrass, garlic, onion, and bay leaves.",
                "Roll and secure with skewers or twine.",
                "Roast slowly over charcoal while rotating.",
                "Cook until skin is crispy and meat is tender."
            ),
            "Puso (Hangingrice)" to listOf(
                "Wash rice thoroughly.",
                "Place rice and water inside woven coconut leaves.",
                "Seal tightly.",
                "Boil until rice is fully cooked."
            ),
            "Ngohiong Cebuano" to listOf(
                "Mix pork, singkamas, garlic, onion, and five-spice powder.",
                "Wrap mixture in lumpia wrappers.",
                "Deep fry until golden brown.",
                "Serve hot with dipping sauce."
            ),
            "Bulalo" to listOf(
                "Boil beef shank in water until tender.",
                "Skim off impurities from the surface.",
                "Add onion, corn, and peppercorn.",
                "Season with fish sauce.",
                "Add cabbage and cook briefly.",
                "Serve hot."
            ),
            "Lomi Batangas" to listOf(
                "Boil pork to create a rich broth.",
                "Sauté garlic and onion, then add to broth.",
                "Add egg noodles and chicken liver.",
                "Thicken with cornstarch slurry.",
                "Add egg and season with soy sauce and pepper.",
                "Serve hot."
            ),
            "Goto Batangas" to listOf(
                "Boil beef tripe until tender.",
                "Cook rice in the tripe broth.",
                "Add garlic, ginger, and onion.",
                "Season with fish sauce and pepper.",
                "Simmer until thick.",
                "Serve hot."
            ),
            "Bicol Express" to listOf(
                "Sauté garlic and onion until fragrant.",
                "Add pork and cook until lightly browned.",
                "Add shrimp paste and chili peppers.",
                "Pour in coconut milk and simmer until pork is tender.",
                "Add coconut cream and reduce sauce.",
                "Serve hot."
            ),
            "Laing" to listOf(
                "Simmer coconut milk with garlic and onion.",
                "Add dried gabi leaves without stirring.",
                "Add shrimp paste and chili.",
                "Pour coconut cream and cook until thick.",
                "Serve warm."
            ),
            "Pinangat" to listOf(
                "Wrap fish with taro leaves.",
                "Place in pot with coconut milk and aromatics.",
                "Simmer gently until cooked.",
                "Serve hot."
            ),
            "Bagnet" to listOf(
                "Boil pork belly with salt, bay leaves, and peppercorn until tender.",
                "Drain and let dry completely.",
                "Deep fry until golden and crispy.",
                "Cool slightly, then fry again for extra crispiness.",
                "Chop and serve."
            ),
            "Dinengdeng" to listOf(
                "Boil water with bagoong.",
                "Add vegetables and cook until tender.",
                "Optional: add grilled fish.",
                "Serve hot."
            ),
            "Longganisang Ilocos" to listOf(
                "Mix pork with garlic, salt, and vinegar.",
                "Stuff mixture into sausage casing.",
                "Air-dry briefly.",
                "Pan-fry until cooked through."
            ),
            "Sisig" to listOf(
                "Boil pork until tender.",
                "Grill or fry until crispy.",
                "Chop finely.",
                "Mix with onion, calamansi, soy sauce, and chili.",
                "Season and serve sizzling."
            ),
            "Bringhe" to listOf(
                "Sauté garlic and onion.",
                "Add chicken and cook lightly.",
                "Add glutinous rice and turmeric.",
                "Pour coconut milk and simmer until rice is cooked.",
                "Add vegetables and serve."
            ),
            "Morcon" to listOf(
                "Flatten beef and place fillings inside.",
                "Roll tightly and secure with string.",
                "Brown in oil.",
                "Simmer in tomato sauce until tender.",
                "Slice and serve."
            ),
            "Tibok-tibok" to listOf(
                "Heat carabao milk with sugar.",
                "Gradually add rice flour while stirring.",
                "Cook until thick and smooth.",
                "Cool before serving."
            ),
            "Chicken Inasal" to listOf(
                "Marinate chicken in calamansi, vinegar, garlic, and ginger.",
                "Rest for at least one hour.",
                "Grill over charcoal while basting with annatto oil.",
                "Cook until juicy and lightly charred.",
                "Serve hot."
            ),
            "Kansi" to listOf(
                "Boil beef shank until tender.",
                "Add batuan fruit and lemongrass.",
                "Simmer until soup becomes sour.",
                "Season and serve hot."
            ),
            "Piaya" to listOf(
                "Prepare dough and flatten into circles.",
                "Place muscovado sugar in center.",
                "Seal edges.",
                "Cook on griddle until lightly toasted.",
                "Serve warm."
            ),
            "Batchoy" to listOf(
                "Boil pork bones to create broth.",
                "Add garlic and onion.",
                "Cook pork belly and liver in broth.",
                "Season with salt and pepper.",
                "Cook noodles separately.",
                "Assemble noodles, broth, and toppings."
            ),
            "Pancit Molo" to listOf(
                "Prepare pork-filled dumplings.",
                "Boil chicken broth.",
                "Add dumplings and cook until done.",
                "Season and serve hot."
            ),
            "La Paz Batchoy" to listOf(
                "Boil pork bones and beef bones to make a rich broth.",
                "Add garlic, onion, and simmer until flavorful.",
                "Cook pork belly, liver, and intestines in the broth.",
                "Season with salt and pepper.",
                "Cook egg noodles separately.",
                "Assemble noodles in a bowl.",
                "Pour hot broth over noodles.",
                "Top with pork, liver, chicharon, fried garlic, and green onions.",
                "Serve hot."
            ),
            "Beef Rendang" to listOf(
                "Combine beef, coconut milk, and spices.",
                "Cook slowly over low heat.",
                "Stir occasionally until sauce thickens and dries.",
                "Serve hot."
            ),
            "Chicken Piyanggang" to listOf(
                "Prepare burnt coconut paste.",
                "Marinate chicken with spices.",
                "Simmer chicken with coconut paste.",
                "Cook until blackened and tender.",
                "Serve."
            ),
            "Satti" to listOf(
                "Grill skewered chicken or beef.",
                "Prepare spicy peanut sauce.",
                "Serve skewers with sauce and rice."
            ),
            "Tamilok" to listOf(
                "Clean woodworms thoroughly.",
                "Serve fresh with vinegar and chili."
            ),
            "Chao Long" to listOf(
                "Prepare beef broth.",
                "Cook rice noodles separately.",
                "Add beef to broth.",
                "Assemble noodles and soup.",
                "Serve hot."
            ),
            "Danggit Lamayo" to listOf(
                "Marinate dried fish in vinegar, garlic, and pepper.",
                "Pan-fry until crispy.",
                "Serve with rice."
            ),
            "Pancit Habhab" to listOf(
                "Cook miki noodles with vegetables.",
                "Season with soy sauce.",
                "Serve on banana leaf.",
                "Eat with vinegar."
            ),
            "Hardinera" to listOf(
                "Mix pork, egg, vegetables, and seasonings.",
                "Place mixture in mold.",
                "Steam until firm.",
                "Slice and serve."
            ),
            "Longganisang Lucban" to listOf(
                "Mix pork with garlic, sugar, and vinegar.",
                "Stuff into sausage casing.",
                "Air-dry briefly.",
                "Pan-fry until cooked."
            ),
            "Peanut Kisses" to listOf(
                "Mix ground peanuts with egg whites and sugar.",
                "Shape into small mounds.",
                "Bake until golden.",
                "Cool before serving."
            ),
            "Kalamay" to listOf(
                "Combine rice flour, coconut milk, and sugar.",
                "Cook while stirring continuously.",
                "Continue until thick and sticky.",
                "Cool and serve."
            ),
            "Ube Kinampay" to listOf(
                "Boil and mash ube.",
                "Cook with sugar, butter, and milk.",
                "Stir until smooth.",
                "Serve."
            )
        )

        val procedures = procedureMap[dishName] ?: listOf("No procedure found")
        val backgroundMap = mapOf(
            "Chicken Adobo" to R.drawable.adobo2,
            "Pork Sinigang" to R.drawable.porksinigang2,
            "Shanghai" to R.drawable.shanghai2,
            "Vegetable Salad" to R.drawable.salad,
            "Pinakbet" to R.drawable.pinakbet2,
            "Chop suey" to R.drawable.chopsuey2,
            "Ground Meat Omelet" to R.drawable.groundmeatomelet2,
            "Sautéed Sardines & Bitter Melon" to R.drawable.sauteedsardinesbittermelon2,
            "Water spinach adobo" to R.drawable.waterspinachadobo2
        )

        val backgroundRes = backgroundMap[dishName] ?: R.drawable.login_bg

        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = backgroundRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.2f))
            )

            Scaffold(
                containerColor = Color.Transparent,
                topBar = {
                    TopAppBar(
                        title = { Text("Procedure") },
                        navigationIcon = {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color(0xFF81C784),
                            titleContentColor = Color.White,
                            navigationIconContentColor = Color.White
                        )
                    )
                }
            ) { padding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(100.dp))

                    Text(
                        "Procedure for $dishName",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    val visibleCount = 6
                    val ingredientHeight = 40.dp
                    val cardHeight = if (procedures.size > visibleCount) {
                        ingredientHeight * visibleCount
                    } else {
                        Dp.Unspecified
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(if (cardHeight != Dp.Unspecified) Modifier.height(cardHeight) else Modifier),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.35f))
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(16.dp)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            procedures.forEachIndexed { index, step ->
                                Text("${index + 1}. $step", fontSize = 18.sp, color = Color.Black)
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Button(
                                onClick = { navController.navigate("video/$dishName/0") },
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(
                                        0xFF388E3C
                                    )
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Watch Video", color = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NutritionScreen(dishName: String, navController: NavHostController) {

    var scale by remember { mutableStateOf(1f) }
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }

    val nutritionImage = nutritionImages[dishName]

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.login_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.35f))
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text("Nutritional Facts") },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF81C784),
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    )
                )
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "Nutrition Facts for $dishName",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .height(420.dp)
                ) {

                    Box(contentAlignment = Alignment.Center) {
                        if (nutritionImage != null) {
                            Image(
                                painter = painterResource(id = nutritionImage),
                                contentDescription = "Nutrition Label",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp)
                                    .graphicsLayer(
                                        scaleX = scale,
                                        scaleY = scale,
                                        translationX = offsetX,
                                        translationY = offsetY
                                    )
                                    .pointerInput(Unit) {
                                        detectTransformGestures { _, pan, zoom, _ ->

                                            val newScale = (scale * zoom).coerceIn(1f, 5f)
                                            scale = newScale

                                            offsetX += pan.x
                                            offsetY += pan.y
                                        }
                                    }
                            )
                        } else {
                            Text(
                                "No nutrition facts available",
                                color = Color.Black,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
    @Composable
    fun VideoScreen(
        dishName: String,
        videoIndex: Int = 0,
        navController: NavHostController
    ) {
        val context = LocalContext.current
        val videos = dishVideos[dishName] ?: emptyList()
        if (videos.isEmpty()) return

        val videoResId = videos[videoIndex]
        val creditText =
            videoCredits[dishName] ?: "Video credits to the rightful owner"

        var showDescription by remember { mutableStateOf(false) }
        var isFullscreen by remember { mutableStateOf(false) }

        LaunchedEffect(Unit) {
            if (!isOnline(context)) {
                Toast.makeText(
                    context,
                    "Videos are available in Online Mode only",
                    Toast.LENGTH_LONG
                ).show()
                navController.popBackStack()
            }
        }

        val player = remember {
            ExoPlayer.Builder(context).build().apply {
                setMediaItem(
                    MediaItem.fromUri(
                        "android.resource://${context.packageName}/$videoResId"
                    )
                )
                prepare()
                playWhenReady = true
            }
        }

        DisposableEffect(Unit) {
            onDispose { player.release() }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF4D5747))
        ) {

            Column {

                // 🔙 TOP BAR (hidden in fullscreen)
                if (!isFullscreen) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(30.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                        Text(
                            text = dishName,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // 🎬 VIDEO PLAYER
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (isFullscreen)
                                Modifier.fillMaxHeight()
                            else
                                Modifier.aspectRatio(16f / 9f)
                        )
                ) {

                    AndroidView(
                        factory = { ctx ->
                            PlayerView(ctx).apply {
                                this.player = player
                                useController = true
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )

                    // ⛶ FULLSCREEN BUTTON (YouTube-style)
                    IconButton(
                        onClick = { isFullscreen = !isFullscreen },
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(12.dp)
                            .background(
                                Color.Black.copy(alpha = 0.6f),
                                shape = CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = if (isFullscreen)
                                Icons.Default.FullscreenExit
                            else
                                Icons.Default.Fullscreen,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                }

                // 📄 REST OF UI (hidden in fullscreen)
                if (!isFullscreen) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = dishName,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Video ${videoIndex + 1} of ${videos.size}",
                            fontSize = 13.sp,
                            color = Color.Gray
                        )
                    }

                    Divider(thickness = 0.6.dp)

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDescription = !showDescription }
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Description",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (showDescription)
                                    Icons.Default.KeyboardArrowUp
                                else
                                    Icons.Default.KeyboardArrowDown,
                                contentDescription = null
                            )
                        }

                        if (showDescription) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = creditText,
                                fontSize = 14.sp,
                                color = Color.DarkGray
                            )
                        }
                    }

                    Divider(thickness = 0.6.dp)

                    Spacer(modifier = Modifier.weight(1f))

                    if (videoIndex < videos.lastIndex) {
                        Button(
                            onClick = {
                                navController.navigate(
                                    "video/$dishName/${videoIndex + 1}"
                                )
                            },
                            modifier = Modifier
                                .align(Alignment.End)
                                .padding(16.dp)
                        ) {
                            Text("Next Video")
                        }
                    }
                }
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun RecipeFinderScreen(navController: NavHostController) {
        var searchQuery by remember { mutableStateOf("") }
        val selectedIngredients = remember { mutableStateListOf<String>() }

        Box(modifier = Modifier.fillMaxSize()) {

            Image(
                painter = painterResource(id = R.drawable.reciperoot_bg),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f))
            )

            Scaffold(
                containerColor = Color.Transparent,
                topBar = {
                    TopAppBar(
                        title = { Text("Recipe Finder", color = Color.White) },
                        navigationIcon = {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Back",
                                    tint = Color.White
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent
                        )
                    )
                }
            ) { padding ->

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        var isSearchFocused by remember { mutableStateOf(false) }

                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { if (!isSearchFocused) Text("Search ingredients") },
                            leadingIcon = {
                                Icon(Icons.Default.Search, contentDescription = "Search")
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .onFocusChanged { isSearchFocused = it.isFocused },
                            shape = RoundedCornerShape(20.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.White,
                                unfocusedBorderColor = Color.LightGray,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                cursorColor = Color.White
                            )
                        )
                    }

                    item {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(selectedIngredients) { ingredient ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .background(
                                            Color.White.copy(alpha = 0.85f),
                                            RoundedCornerShape(12.dp)
                                        )
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(ingredient, color = Color.Black, fontSize = 13.sp)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Remove",
                                        tint = Color.Black,
                                        modifier = Modifier
                                            .size(16.dp)
                                            .clickable { selectedIngredients.remove(ingredient) }
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(12.dp))

                        val allIngredients = ingredientDrawables.keys.toList()
                        val filteredIngredients = allIngredients.filter {
                            it.contains(searchQuery, ignoreCase = true)
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 400.dp)
                        ) {
                            LazyVerticalGrid(
                                columns = GridCells.Fixed(5),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxSize()
                            ) {
                                items(filteredIngredients) { ingredient ->
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.clickable {
                                            if (!selectedIngredients.contains(ingredient))
                                                selectedIngredients.add(ingredient)
                                            else
                                                selectedIngredients.remove(ingredient)
                                        }
                                    ) {
                                        Box(modifier = Modifier.size(70.dp)) {
                                            Card(
                                                modifier = Modifier.fillMaxSize(),
                                                shape = RoundedCornerShape(12.dp),
                                                colors = CardDefaults.cardColors(
                                                    containerColor = Color.White.copy(alpha = 0.9f)
                                                )
                                            ) {
                                                Image(
                                                    painter = painterResource(
                                                        id = ingredientDrawables[ingredient]
                                                            ?: R.drawable.garlic
                                                    ),
                                                    contentDescription = ingredient,
                                                    modifier = Modifier
                                                        .fillMaxSize()
                                                        .padding(8.dp),
                                                    contentScale = ContentScale.Fit
                                                )
                                            }

                                            if (selectedIngredients.contains(ingredient)) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(20.dp)
                                                        .align(Alignment.TopEnd)
                                                        .offset((-4).dp, 4.dp)
                                                        .background(
                                                            Color.Black.copy(alpha = 0.5f),
                                                            CircleShape
                                                        ),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Icon(
                                                        Icons.Default.Check,
                                                        contentDescription = "Selected",
                                                        tint = Color.White,
                                                        modifier = Modifier.size(12.dp)
                                                    )
                                                }
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            ingredient,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color.White
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = {
                                val gson = Gson()
                                val ingredientsJson = URLEncoder.encode(
                                    gson.toJson(selectedIngredients),
                                    StandardCharsets.UTF_8.toString()
                                )
                                navController.navigate("recipe_results/$ingredientsJson")
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Find Recipe")
                        }
                    }
                }
            }
        }
    }

    @Composable
    fun RecipeResultsScreen(
        navController: NavHostController,
        selectedIngredients: List<String>
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            Image(
                painter = painterResource(id = R.drawable.reciperoot_bg),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f))
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Recipes with: ${selectedIngredients.joinToString(", ")}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(12.dp))

                val allRecipes = mapOf(
                    "Chicken Adobo" to listOf(
                        "1 tbsp canola oil",
                        "2 cloves garlic crushed",
                        "2 tbsp onion sliced",
                        "180 g chicken cut ups",
                        "2 tsp vinegar",
                        "1 tbsp soy sauce",
                        "1/3 cup water",
                        "1 pc bay leaf",
                        "1/4 tsp whole black peppercorns",
                        "1/2 pc chicken cube",
                        "1/4 tsp brown sugar",
                        "1/3 cup kale or spinach"
                    ),
                    "Pork Sinigang" to listOf(
                        "1 cup water",
                        "120 g pork spare ribs",
                        "2 tbsp red onion",
                        "1/2 medium tomato",
                        "2 pcs sitaw",
                        "1/2 cup kangkong",
                        "4 slices eggplant",
                        "1 pc siling pangsigang",
                        "1 tbsp sinigang mix",
                        "3 slices labanos",
                        "2 pcs okra"
                    ),
                    "Shanghai" to listOf(
                        "120 g Ground Pork",
                        "30 g Carrot",
                        "25 g Onion",
                        "10 g Scallions",
                        "2 cloves Garlic",
                        "6 to 8 pcs Lumpia wrappers",
                        "1/2 pc Egg",
                        "2 tbsp Dipping sauce",
                        "1 cup Cooking oil (for frying)"
                    ),
                    "Vegetable Salad" to listOf(
                        "1 cup chopped (50 g) Lettuce",
                        "1/2 medium (80 g) Cucumber",
                        "1 small (70 g) Tomato",
                        "1 pc Boiled Egg",
                        "1 1/2 tbsp Mayonnaise",
                        "1/4 tsp Salt",
                        "1/4 tsp Pepper"
                    ),
                    "Pinakbet" to listOf(
                        "60 g String beans",
                        "100 g Squash",
                        "80 g Eggplant",
                        "3 pcs (40 g) Okra",
                        "1 tbsp Bagoong",
                        "70 g Ground pork",
                        "3/4 cup Water",
                        "1 tsp Fish sauce",
                        "1/4 tsp Ground pepper",
                        "1/4 cube Pork cube",
                        "1 tbsp Cooking oil",
                        "1/4 medium (25 g) Onion",
                        "2 cloves Garlic"
                    ),
                    "Chop Suey" to listOf(
                        "1 tsp Butter",
                        "2 cloves Garlic",
                        "1/4 medium Onion",
                        "40 g Chicken liver",
                        "4 pcs (60 g) Squid balls",
                        "80 g Chayote",
                        "40 g Carrots",
                        "40 g Green beans",
                        "1/4 tsp Salt",
                        "3/4 cup Water",
                        "1/4 tsp Pepper",
                        "60 g Cauliflower",
                        "60 g Cabbage",
                        "40 g Bell pepper",
                        "60 g Broccoli"
                    ),
                    "Ground Meat Omelet" to listOf(
                        "1 clove garlic minced",
                        "2 tbsp onion chopped",
                        "3 tbsp tomato chopped",
                        "60 g ground pork",
                        "2 tbsp potato diced",
                        "2 tbsp carrot diced",
                        "1 tsp vegetable oil",
                        "1 large egg",
                        "1/4 tsp seasoning powder"
                    ),
                    "Sautéed Sardines & Bitter Melon" to listOf(
                        "1 clove garlic crushed",
                        "2 tbsp onion diced",
                        "3 tbsp tomato diced",
                        "1/3 can sardines in tomato sauce",
                        "1 tsp vegetable oil",
                        "60 g ampalaya sliced",
                        "1 egg beaten",
                        "1/4 tsp seasoning powder",
                        "2 tbsp water"
                    ),
                    "Water Spinach Adobo" to listOf(
                        "2 cloves garlic crushed",
                        "1 tbsp shallots sliced",
                        "40 g ground pork",
                        "1 tsp vegetable oil",
                        "1 tbsp vinegar",
                        "pinch peppercorn",
                        "1 tbsp oyster sauce",
                        "1/2 tsp brown sugar",
                        "1 tbsp water",
                        "1 cup kangkong",
                        "1 tsp toasted garlic"
                    ),
                    "Beef Caldereta" to listOf(
                        "120 g beef cubes",
                        "1 clove garlic chopped",
                        "2 tbsp onion chopped",
                        "1/2 cup beef broth",
                        "2 tbsp red bell pepper",
                        "2 tbsp green bell pepper",
                        "1/3 cup tomato sauce",
                        "2 tbsp liver spread",
                        "pinch chili flakes",
                        "1 bay leaf",
                        "1/3 cup potatoes",
                        "1/3 cup carrots",
                        "2 tsp cooking oil",
                        "1 tbsp green olives",
                        "salt and pepper to taste"
                    ),
                    "Spaghetti" to listOf(
                        "80 g spaghetti pasta",
                        "50 g ground pork",
                        "1 tbsp tomato sauce",
                        "1 tbsp onion chopped",
                        "1 clove garlic minced",
                        "20 g hotdog sliced",
                        "2 tbsp grated cheese"
                    ),
                    "Ramen" to listOf(
                        "1 1/2 cups broth",
                        "80 g ramen noodles",
                        "60 g cooked pork or chicken slices",
                        "1/2 soft boiled egg",
                        "1 tbsp spring onions",
                        "1 tsp soy sauce",
                        "1/4 tsp fish sauce",
                        "pinch salt and pepper",
                        "1/4 tsp sesame oil"
                    ),
                    "Kare-Kare" to listOf(
                        "120 g oxtail or beef",
                        "2 tbsp peanut butter",
                        "1 tsp ground toasted rice",
                        "1/4 cup banana heart",
                        "3 pcs sitaw",
                        "4 slices eggplant",
                        "2 tbsp onion",
                        "1 clove garlic",
                        "2 tbsp annatto water",
                        "salt to taste",
                        "1 tbsp bagoong (for serving)"
                    ),
                    "Lechon Kawali" to listOf(
                        "150 g pork belly",
                        "1/2 bay leaf",
                        "1/4 tsp peppercorn",
                        "salt to taste",
                        "2 cups water (for boiling)",
                        "1 cup cooking oil (for frying)"
                    ),
                    "Fried Chicken" to listOf(
                        "150 g chicken",
                        "3 tbsp milk or buttermilk",
                        "1 clove garlic",
                        "salt and pepper",
                        "3 tbsp all purpose flour",
                        "pinch paprika",
                        "pinch garlic powder",
                        "pinch salt",
                        "pinch pepper",
                        "1 cup cooking oil (for frying)"
                    ),
                    "Lechon Cebu" to listOf(
                        "180 g pork belly",
                        "salt to taste",
                        "pinch pepper",
                        "1 stalk lemongrass",
                        "2 cloves garlic",
                        "2 tbsp onion",
                        "1/2 bay leaf"
                    ),
                    "Puso (Hangingrice)" to listOf(
                        "3/4 cup cooked rice",
                        "1 cup water",
                        "1 woven coconut leaf pouch"
                    ),
                    "Ngohiong Cebuano" to listOf(
                        "60 g ground pork",
                        "1/4 cup singkamas julienned",
                        "1 clove garlic",
                        "1 tbsp onion",
                        "pinch five spice powder",
                        "2 lumpia wrappers",
                        "1 cup cooking oil (for frying)"
                    ),
                    "Bulalo" to listOf(
                        "150 g beef shank with bone",
                        "1 1/2 cups water",
                        "2 tbsp onion",
                        "2 slices corn",
                        "1/2 cup cabbage",
                        "1/4 tsp peppercorn",
                        "1 tsp fish sauce"
                    ),
                    "Lomi Batangas" to listOf(
                        "90 g fresh egg noodles",
                        "60 g pork belly",
                        "30 g chicken liver",
                        "1 clove garlic",
                        "1 tbsp onion",
                        "1 tsp cornstarch",
                        "1 egg",
                        "1 tsp soy sauce",
                        "pinch pepper"
                    ),
                    "Goto Batangas" to listOf(
                        "1/3 cup rice",
                        "60 g beef tripe",
                        "1 clove garlic",
                        "2 tsp ginger",
                        "1 tbsp onion",
                        "1 tsp fish sauce",
                        "pinch pepper"
                    ),
                    "Bicol Express" to listOf(
                        "60 g pork belly",
                        "1/3 cup coconut milk",
                        "1 tbsp coconut cream",
                        "1 clove garlic",
                        "1 tbsp onion",
                        "1 tsp shrimp paste",
                        "1–2 pcs chili peppers"
                    ),
                    "Laing" to listOf(
                        "30 g dried gabi leaves",
                        "1/3 cup coconut milk",
                        "1 tbsp coconut cream",
                        "1 clove garlic",
                        "1 tbsp onion",
                        "1 tsp shrimp paste",
                        "1 chili pepper"
                    ),
                    "Pinangat" to listOf(
                        "60 g fish",
                        "3–4 taro leaves",
                        "2 tbsp coconut milk",
                        "1 clove garlic",
                        "1 tbsp onion",
                        "1 tsp shrimp paste"
                    ),
                    "Bagnet" to listOf(
                        "150 g pork belly",
                        "1/4 tsp salt",
                        "1/4 bay leaf",
                        "1/4 tsp peppercorn",
                        "1 cup water (for boiling)",
                        "1/2 cup cooking oil (for frying)"
                    ),
                    "Dinengdeng" to listOf(
                        "1 cup mixed vegetables",
                        "1 tbsp bagoong isda",
                        "1/2 cup water",
                        "optional: 40 g grilled fish"
                    ),
                    "Longganisang Ilocos" to listOf(
                        "60 g ground pork",
                        "1 clove garlic",
                        "1/4 tsp salt",
                        "1 tsp vinegar",
                        "1 sausage casing"
                    ),
                    "Sisig" to listOf(
                        "80 g pork face or pork belly",
                        "1 tbsp onion chopped",
                        "1/2 calamansi (juice)",
                        "1 tsp soy sauce",
                        "1 small chili pepper",
                        "pinch salt",
                        "pinch pepper",
                        "1 tsp cooking oil",
                        "optional: 1/2 egg"
                    ),
                    "Bringhe" to listOf(
                        "1/2 cup glutinous rice",
                        "60 g chicken",
                        "2 tbsp coconut milk",
                        "2 tbsp bell peppers sliced",
                        "2 tbsp green peas",
                        "1/4 tsp turmeric",
                        "1 clove garlic",
                        "1 tbsp onion"
                    ),
                    "Morcon" to listOf(
                        "80 g beef flank",
                        "1 small hotdog",
                        "1/2 egg",
                        "10 g cheese",
                        "2 tbsp tomato sauce",
                        "1 clove garlic",
                        "1 tbsp onion"
                    ),
                    "Tibok-Tibok" to listOf(
                        "1/2 cup carabao milk",
                        "2 tbsp rice flour",
                        "1 tbsp sugar"
                    ),
                    "Chicken Inasal" to listOf(
                        "150 g chicken",
                        "1 tsp calamansi juice",
                        "1 tsp vinegar",
                        "1 clove garlic",
                        "1 tsp ginger grated",
                        "pinch salt",
                        "pinch pepper",
                        "1 tsp annatto oil"
                    ),
                    "Kansi" to listOf(
                        "120 g beef shank",
                        "2–3 pieces batuan fruit",
                        "1 stalk lemongrass",
                        "1 1/2 cups water",
                        "pinch salt"
                    ),
                    "Piaya" to listOf(
                        "1/2 cup flour",
                        "3 tbsp water",
                        "1 tsp cooking oil",
                        "1 tbsp muscovado sugar"
                    ),
                    "Batchoy" to listOf(
                        "80 g fresh egg noodles",
                        "60 g pork bones",
                        "40 g pork belly",
                        "20 g chicken liver",
                        "1 clove garlic",
                        "1 tbsp onion",
                        "pinch salt",
                        "pinch pepper",
                        "1 tbsp spring onions"
                    ),
                    "Pancit Molo" to listOf(
                        "6 pcs wonton wrappers",
                        "50 g ground pork",
                        "1 clove garlic",
                        "1 tbsp onion",
                        "1 cup chicken broth"
                    ),
                    "La Paz Batchoy" to listOf(
                        "80 g egg noodles (miki)",
                        "40 g pork bones",
                        "40 g beef bones",
                        "40 g pork belly sliced",
                        "20 g pork liver sliced",
                        "20 g pork intestines cleaned",
                        "1 clove garlic",
                        "1 tbsp onion",
                        "pinch salt",
                        "pinch pepper",
                        "1 tbsp crushed chicharon",
                        "1 tsp fried garlic",
                        "1 tbsp spring onions"
                    ),
                    "Beef Rendang" to listOf(
                        "80 g beef",
                        "2 tbsp coconut milk",
                        "1 clove garlic",
                        "1 tsp ginger grated",
                        "1 small chili pepper",
                        "1/4 tsp mixed spices"
                    ),
                    "Chicken Piyanggang" to listOf(
                        "120 g chicken",
                        "1 tsp burnt coconut",
                        "1 clove garlic",
                        "1 tsp ginger grated",
                        "1 small chili pepper"
                    ),
                    "Satti" to listOf(
                        "80 g chicken or beef",
                        "2 tbsp peanut sauce",
                        "1 small chili pepper",
                        "1/3 cup cooked rice"
                    ),
                    "Tamilok" to listOf(
                        "50 g woodworms",
                        "1 tsp vinegar",
                        "1 small chili pepper"
                    ),
                    "Chao Long" to listOf(
                        "80 g rice noodles",
                        "60 g beef",
                        "1 cup broth",
                        "1 clove garlic",
                        "1 tbsp onion"
                    ),
                    "Danggit Lamayo" to listOf(
                        "60 g dried rabbitfish",
                        "1 tsp vinegar",
                        "1 clove garlic",
                        "pinch pepper"
                    ),
                    "Pancit Habhab" to listOf(
                        "80 g miki noodles",
                        "1 cup mixed vegetables",
                        "1 tsp soy sauce",
                        "1 tsp vinegar"
                    ),
                    "Hardinera" to listOf(
                        "60 g ground pork",
                        "1/2 egg",
                        "2 tbsp carrots diced",
                        "1 tbsp pickles chopped"
                    ),
                    "Longganisang Lucban" to listOf(
                        "60 g ground pork",
                        "1 clove garlic",
                        "1 tsp sugar",
                        "1 tsp vinegar",
                        "1 sausage casing"
                    ),
                    "Peanut Kisses" to listOf(
                        "2 tbsp peanuts",
                        "1 egg white",
                        "1 tsp sugar"
                    ),
                    "Kalamay" to listOf(
                        "2 tbsp glutinous rice flour",
                        "2 tbsp coconut milk",
                        "1 tbsp brown sugar"
                    ),
                    "Ube Kinampay" to listOf(
                        "3 tbsp ube kinampay",
                        "1 tsp sugar",
                        "1 tsp butter",
                        "2 tbsp milk"
                    )
                )

                val filteredRecipes = allRecipes.filter { (_, ingredients) ->
                    selectedIngredients.all { selected ->
                        ingredients.any { ing ->
                            ing.contains(selected, ignoreCase = true) ||
                                    selected.contains(ing, ignoreCase = true)
                        }
                    }
                }.keys.toList()

                if (filteredRecipes.isEmpty()) {
                    Text("No recipes found.", color = Color.White)
                } else {
                    Spacer(modifier = Modifier.height(12.dp))

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(filteredRecipes) { recipe ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(1f)     // keep square
                                    .clickable {
                                        navController.navigate("procedure/$recipe")
                                    },
                                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Box {
                                    Image(
                                        painter = painterResource(
                                            id = when (recipe) {
                                                "Chicken Adobo" -> R.drawable.adobo
                                                "Pork Sinigang" -> R.drawable.sinigang
                                                "Shanghai" -> R.drawable.shanghai
                                                "Vegetable Salad" -> R.drawable.salad
                                                "Pinakbet" -> R.drawable.pinakbet
                                                "Chop suey" -> R.drawable.chopsuey
                                                "Ground Meat Omelet" -> R.drawable.groundmeatomelet
                                                "Sautéed Sardines & Bitter Melon" -> R.drawable.sauteedsardinesbittermelon
                                                "Water spinach adobo" -> R.drawable.adobongkangkong
                                                "Beef Caldereta" -> R.drawable.beefcaldereta
                                                "Spaghetti Bolognese" -> R.drawable.spaghetti
                                                "Kare-Kare" -> R.drawable.karekare
                                                "Ramen" -> R.drawable.ramen
                                                "Lechon Kawali" -> R.drawable.lechonkawali
                                                "Fried Chicken" -> R.drawable.friedchicken
                                                "Lechon Cebu" -> R.drawable.lechoncebu
                                                "Puso (Hangingrice)" -> R.drawable.hangingrice
                                                "Ngohiong Cebuano" -> R.drawable.ngohiong
                                                "Bulalo" -> R.drawable.bulalo
                                                "Lomi Batangas" -> R.drawable.lomi
                                                "Goto Batangas" -> R.drawable.batangasgoto
                                                "Bicol Express" -> R.drawable.bicolexpress
                                                "Laing" -> R.drawable.laing
                                                "Pinangat" -> R.drawable.pinangat
                                                "Bagnet" -> R.drawable.bagnet
                                                "Dinengdeng" -> R.drawable.dinengdeng
                                                "Longganisang Ilocos" -> R.drawable.longganisa
                                                "Sisig" -> R.drawable.sisig
                                                "Bringhe" -> R.drawable.bringhe
                                                "Morcon" -> R.drawable.morcon
                                                "Tibok-tibok" -> R.drawable.tiboktibok
                                                "Chicken Inasal" -> R.drawable.inasal
                                                "Kansi" -> R.drawable.kansi
                                                "Piaya" -> R.drawable.piaya
                                                "Batchoy" -> R.drawable.batchoy
                                                "Pancit Molo" -> R.drawable.pancitmolo
                                                "La Paz Batchoy" -> R.drawable.lapazbatchoy
                                                "Beef Rendang" -> R.drawable.beefrendang
                                                "Chicken Piyanggang" -> R.drawable.chickenpiyanggang
                                                "Satti" -> R.drawable.satti
                                                "Tamilok" -> R.drawable.tamilok
                                                "Chao Long" -> R.drawable.chaolong
                                                "Danggit Lamayo" -> R.drawable.danggitlamayo
                                                "Pancit Habhab" -> R.drawable.pancithabhab
                                                "Hardinera" -> R.drawable.hardinera
                                                "Longganisang Lucban" -> R.drawable.longganisalucban
                                                "Peanut Kisses" -> R.drawable.peanutkisses
                                                "Kalamay" -> R.drawable.kalamay
                                                "Ube Kinampay" -> R.drawable.ubekinampay
                                                else -> R.drawable.reciperoot_bg
                                            }
                                        ),
                                        contentDescription = recipe,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )

                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(Color.Black.copy(alpha = 0.3f))
                                    )

                                    Text(
                                        text = recipe,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        modifier = Modifier
                                            .align(Alignment.BottomCenter)
                                            .padding(8.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Composable
    fun IngredientScannerScreen(navController: NavHostController) {
        val context = LocalContext.current
        val lifecycleOwner = LocalLifecycleOwner.current

        var detectedLabel by remember { mutableStateOf("Nothing detected") }

        var hasPermission by remember {
            mutableStateOf(
                ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                        == PackageManager.PERMISSION_GRANTED
            )
        }

        val permissionLauncher = rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted -> hasPermission = granted }

        LaunchedEffect(Unit) {
            if (!hasPermission) permissionLauncher.launch(Manifest.permission.CAMERA)
        }

        Box(modifier = Modifier.fillMaxSize()) {
            if (hasPermission) {

                AndroidView(factory = { ctx ->
                    val previewView = PreviewView(ctx)
                    val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)

                    cameraProviderFuture.addListener({
                        val cameraProvider = cameraProviderFuture.get()

                        val preview = Preview.Builder().build().apply {
                            setSurfaceProvider(previewView.surfaceProvider)
                        }

                        val selector = CameraSelector.DEFAULT_BACK_CAMERA

                        val analyzer = ImageAnalysis.Builder()
                            .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                            .build()
                            .also { imageAnalysis ->
                                val labeler =
                                    ImageLabeling.getClient(ImageLabelerOptions.DEFAULT_OPTIONS)

                                imageAnalysis.setAnalyzer(ContextCompat.getMainExecutor(ctx)) { imageProxy ->
                                    imageProxy.toBitmap()?.let { bmp ->
                                        val inputImage = InputImage.fromBitmap(bmp, 0)
                                        labeler.process(inputImage)
                                            .addOnSuccessListener { labels ->
                                                val topLabel =
                                                    labels.maxByOrNull { it.confidence }?.text
                                                        ?: "Unknown"
                                                detectedLabel = topLabel
                                            }
                                            .addOnCompleteListener { imageProxy.close() }
                                    } ?: imageProxy.close()
                                }
                            }

                        cameraProvider.unbindAll()
                        cameraProvider.bindToLifecycle(lifecycleOwner, selector, preview, analyzer)

                    }, ContextCompat.getMainExecutor(ctx))

                    previewView
                }, modifier = Modifier.fillMaxSize())

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(250.dp)
                            .border(3.dp, Color.White, RoundedCornerShape(8.dp))
                    )
                }

                androidx.compose.material3.Card(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .height(120.dp)
                        .align(Alignment.BottomCenter)
                        .padding(
                            bottom = 32.dp + WindowInsets.navigationBars.asPaddingValues()
                                .calculateBottomPadding()
                        ),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Object Detected", fontWeight = FontWeight.Bold)
                        Text(detectedLabel, fontSize = 16.sp)
                    }
                }

            } else {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Camera permission required", color = Color.White)
                }
            }
        }
    }

    fun ImageProxy.toBitmap(): Bitmap? {
        return try {
            val yBuffer = planes[0].buffer
            val uBuffer = planes[1].buffer
            val vBuffer = planes[2].buffer

            val ySize = yBuffer.remaining()
            val uSize = uBuffer.remaining()
            val vSize = vBuffer.remaining()

            val nv21 = ByteArray(ySize + uSize + vSize)
            yBuffer.get(nv21, 0, ySize)
            vBuffer.get(nv21, ySize, vSize)
            uBuffer.get(nv21, ySize + vSize, uSize)

            val yuvImage = YuvImage(nv21, ImageFormat.NV21, width, height, null)
            val out = ByteArrayOutputStream()
            yuvImage.compressToJpeg(Rect(0, 0, width, height), 100, out)
            val yuv = out.toByteArray()
            BitmapFactory.decodeByteArray(yuv, 0, yuv.size)
        } catch (e: Exception) {
            null
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun IngredientComputerScreen(navController: NavHostController) {
        val countries = listOf("Philippines", "USA", "Japan")
        var selectedCountry by remember { mutableStateOf("Philippines") }

        val currencySymbols = mapOf(
            "Philippines" to "₱",
            "USA" to "$",
            "Japan" to "¥"
        )

        val economyData = mapOf(
            "Philippines" to mapOf(
                "Egg" to mapOf("1 pc" to 10),
                "Onion" to mapOf("1 pc" to 13),
                "Garlic" to mapOf("1 clove" to 3, "1 bulb" to 20),
                "Ginger" to mapOf("1 thumb-size" to 15),
                "Chicken" to mapOf("500g" to 65, "1kg" to 125),
                "Carrot" to mapOf("250g" to 10, "500g" to 18, "1kg" to 35),
                "Cabbage" to mapOf("½ head" to 15, "1 head" to 30, "1kg" to 55),
                "Fish" to mapOf("1 pc" to 95),
                "Tomato" to mapOf("1 pc" to 18),
                "Pepper" to mapOf("Ground" to 5, "Whole" to 7)
            ),
            "USA" to mapOf(
                "Egg" to mapOf("1 pc" to 5),
                "Onion" to mapOf("1 pc" to 3),
                "Garlic" to mapOf("1 clove" to 1, "1 bulb" to 5),
                "Ginger" to mapOf("1 thumb-size" to 4),
                "Chicken" to mapOf("500g" to 8, "1kg" to 15),
                "Carrot" to mapOf("250g" to 2, "500g" to 4, "1kg" to 8),
                "Cabbage" to mapOf("½ head" to 5, "1 head" to 9, "1kg" to 15),
                "Fish" to mapOf("1 pc" to 20),
                "Tomato" to mapOf("1 pc" to 6),
                "Pepper" to mapOf("Ground" to 2, "Whole" to 3)
            ),
            "Japan" to mapOf(
                "Egg" to mapOf("1 pc" to 12),
                "Onion" to mapOf("1 pc" to 10),
                "Garlic" to mapOf("1 clove" to 5, "1 bulb" to 20),
                "Ginger" to mapOf("1 thumb-size" to 10),
                "Chicken" to mapOf("500g" to 120, "1kg" to 200),
                "Carrot" to mapOf("250g" to 15, "500g" to 28, "1kg" to 50),
                "Cabbage" to mapOf("½ head" to 20, "1 head" to 40, "1kg" to 70),
                "Fish" to mapOf("1 pc" to 150),
                "Tomato" to mapOf("1 pc" to 25),
                "Pepper" to mapOf("Ground" to 7, "Whole" to 10)
            )
        )

        val ingredientPrices by remember(selectedCountry) {
            mutableStateOf(economyData[selectedCountry] ?: emptyMap())
        }

        val selectedIngredients = remember { mutableStateMapOf<String, String>() }
        val ingredientOptionsMap = ingredientPrices.mapValues { it.value.keys.toList() }

        var selectedIngredientForDialog by remember { mutableStateOf<String?>(null) }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Ingredient Computer") },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF81C784))
                )
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
            ) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Select Your Country", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Spacer(modifier = Modifier.height(8.dp))

                        var expanded by remember { mutableStateOf(false) }
                        Box {
                            OutlinedButton(
                                onClick = { expanded = !expanded },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, Color.Gray)
                            ) {
                                Text(selectedCountry)
                                Spacer(modifier = Modifier.weight(1f))
                                Icon(
                                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                    contentDescription = null
                                )
                            }

                            DropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }) {
                                countries.forEach { country ->
                                    DropdownMenuItem(
                                        text = { Text(country) },
                                        onClick = {
                                            selectedCountry = country
                                            selectedIngredients.clear()
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text("Select Ingredients", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(4),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp)
                    ) {
                        items(ingredientPrices.keys.toList()) { ingredient ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.clickable {
                                    if (ingredientOptionsMap[ingredient]?.size ?: 0 > 1) {
                                        selectedIngredientForDialog = ingredient
                                    } else {
                                        val defaultOption =
                                            ingredientOptionsMap[ingredient]?.first() ?: "Default"
                                        if (selectedIngredients.containsKey(ingredient))
                                            selectedIngredients.remove(ingredient)
                                        else
                                            selectedIngredients[ingredient] = defaultOption
                                    }
                                }
                            ) {
                                Box(modifier = Modifier.size(70.dp)) {
                                    Card(
                                        modifier = Modifier.fillMaxSize(),
                                        shape = RoundedCornerShape(12.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = Color.White.copy(
                                                alpha = 0.9f
                                            )
                                        )
                                    ) {
                                        Image(
                                            painter = painterResource(
                                                id = ingredientDrawables[ingredient]
                                                    ?: R.drawable.egg
                                            ),
                                            contentDescription = ingredient,
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(6.dp),
                                            contentScale = ContentScale.Fit
                                        )
                                    }

                                    if (selectedIngredients.containsKey(ingredient)) {
                                        Box(
                                            modifier = Modifier
                                                .size(22.dp)
                                                .align(Alignment.TopEnd)
                                                .background(
                                                    Color.Black.copy(alpha = 0.5f),
                                                    CircleShape
                                                ),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                Icons.Default.Check,
                                                contentDescription = "Selected",
                                                tint = Color.White,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(ingredient, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                                val price = selectedIngredients[ingredient]?.let {
                                    ingredientPrices[ingredient]?.get(it)
                                } ?: ingredientPrices[ingredient]?.values?.firstOrNull() ?: 0
                                Text(
                                    text = "${currencySymbols[selectedCountry]} $price",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "View Lists",
                            color = Color(0xFF8A2BE2),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable {
                                val selectedParam =
                                    if (selectedIngredients.isEmpty()) "none"
                                    else selectedIngredients.map { "${it.key}:${it.value}" }
                                        .joinToString(",")

                                navController.navigate("mealResults/$selectedCountry/$selectedParam")
                            }
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            selectedIngredients.keys.take(3).forEach { ing ->
                                Image(
                                    painter = painterResource(
                                        id = ingredientDrawables[ing] ?: R.drawable.egg
                                    ),
                                    contentDescription = ing,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .clip(RoundedCornerShape(8.dp)),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                    }

                    Button(
                        onClick = {
                            val selectedParam =
                                if (selectedIngredients.isEmpty()) "none"
                                else selectedIngredients.map { "${it.key}:${it.value}" }
                                    .joinToString(",")

                            navController.navigate("mealResults/$selectedCountry/$selectedParam")
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8A2BE2)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Compute Ingredient", color = Color.White)
                    }
                }
                selectedIngredientForDialog?.let { ingredientName ->
                    val options = ingredientOptionsMap[ingredientName] ?: emptyList()
                    AlertDialog(
                        onDismissRequest = { selectedIngredientForDialog = null },
                        title = { Text("Select type/amount for $ingredientName") },
                        text = {
                            Column {
                                options.forEach { option ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                selectedIngredients[ingredientName] = option
                                                selectedIngredientForDialog = null
                                            }
                                            .padding(12.dp)
                                    ) {
                                        val price =
                                            ingredientPrices[ingredientName]?.get(option) ?: 0
                                        Text("$option - ${currencySymbols[selectedCountry]} $price")
                                    }
                                }
                            }
                        },
                        confirmButton = {}
                    )
                }
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun ComputeResultsScreen(
        navController: NavHostController,
        country: String,
        selected: List<String>
    ) {
        val currencySymbols = mapOf(
            "Philippines" to "₱",
            "USA" to "$",
            "Japan" to "¥"
        )
        val symbol = currencySymbols[country] ?: "₱"

        val economyData = mapOf(
            "Philippines" to mapOf(
                "Egg" to mapOf("1 pc" to 10),
                "Onion" to mapOf("1 pc" to 13),
                "Garlic" to mapOf("1 clove" to 3, "1 bulb" to 20),
                "Ginger" to mapOf("1 thumb-size" to 15),
                "Chicken" to mapOf("500g" to 65, "1kg" to 125),
                "Carrot" to mapOf("250g" to 10, "500g" to 18, "1kg" to 35),
                "Cabbage" to mapOf("½ head" to 15, "1 head" to 30, "1kg" to 55),
                "Fish" to mapOf("1 pc" to 95),
                "Tomato" to mapOf("1 pc" to 18),
                "Pepper" to mapOf("Ground" to 5, "Whole" to 7)
            ),
            "USA" to mapOf(
                "Egg" to mapOf("1 pc" to 5),
                "Onion" to mapOf("1 pc" to 3),
                "Garlic" to mapOf("1 clove" to 1, "1 bulb" to 5),
                "Ginger" to mapOf("1 thumb-size" to 4),
                "Chicken" to mapOf("500g" to 8, "1kg" to 15),
                "Carrot" to mapOf("250g" to 2, "500g" to 4, "1kg" to 8),
                "Cabbage" to mapOf("½ head" to 5, "1 head" to 9, "1kg" to 15),
                "Fish" to mapOf("1 pc" to 20),
                "Tomato" to mapOf("1 pc" to 6),
                "Pepper" to mapOf("Ground" to 2, "Whole" to 3)
            ),
            "Japan" to mapOf(
                "Egg" to mapOf("1 pc" to 12),
                "Onion" to mapOf("1 pc" to 10),
                "Garlic" to mapOf("1 clove" to 5, "1 bulb" to 20),
                "Ginger" to mapOf("1 thumb-size" to 10),
                "Chicken" to mapOf("500g" to 120, "1kg" to 200),
                "Carrot" to mapOf("250g" to 15, "500g" to 28, "1kg" to 50),
                "Cabbage" to mapOf("½ head" to 20, "1 head" to 40, "1kg" to 70),
                "Fish" to mapOf("1 pc" to 150),
                "Tomato" to mapOf("1 pc" to 25),
                "Pepper" to mapOf("Ground" to 7, "Whole" to 10)
            )
        )

        val ingredientPrices = economyData[country] ?: emptyMap()

        val selectedMap =
            if (selected.isEmpty() || selected.first() == "none") {
                emptyMap()
            } else {
                selected.mapNotNull {
                    val split = it.split(":")
                    if (split.isNotEmpty()) {
                        split[0] to split.getOrElse(1) { "Default" }
                    } else null
                }.toMap()
            }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Ingredient Cost - $country") },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF81C784))
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)

            ) {
                if (selectedMap.isEmpty()) {
                    item {
                        Text(
                            text = "No ingredients selected",
                            fontSize = 16.sp,
                            color = Color.Gray
                        )
                    }
                }
                selectedMap.forEach { (ingredient, option) ->
                    val price = ingredientPrices[ingredient]?.get(option) ?: 0
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Card(
                                modifier = Modifier.size(80.dp),
                                shape = RoundedCornerShape(12.dp),
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                Image(
                                    painter = painterResource(
                                        id = ingredientDrawables[ingredient] ?: R.drawable.garlic
                                    ),
                                    contentDescription = ingredient,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }

                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(80.dp),
                                shape = RoundedCornerShape(12.dp),
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(12.dp),
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        "$ingredient ($option)",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp
                                    )
                                    Text("${symbol}${price}", fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                }

                val total = selectedMap.entries.sumOf { (ingredient, option) ->
                    ingredientPrices[ingredient]?.get(option) ?: 0
                }
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Total: ${symbol}$total",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                }
            }
        }
    }

    @Composable
    fun RequireInternet(
        navController: NavHostController
    ) {
        val context = LocalContext.current
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE)
                    as ConnectivityManager

        val isConnected = remember { mutableStateOf(true) }

        DisposableEffect(Unit) {
            val callback = object : ConnectivityManager.NetworkCallback() {
                override fun onLost(network: Network) {
                    isConnected.value = false
                }

                override fun onAvailable(network: Network) {
                    isConnected.value = true
                }
            }

            val request = NetworkRequest.Builder()
                .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                .build()

            connectivityManager.registerNetworkCallback(request, callback)

            onDispose {
                connectivityManager.unregisterNetworkCallback(callback)
            }
        }

        LaunchedEffect(isConnected.value) {
            if (!isConnected.value) {
                Toast.makeText(
                    context,
                    "Internet lost. Returning to mode selection.",
                    Toast.LENGTH_LONG
                ).show()

                navController.navigate("start") {
                    popUpTo(0) { inclusive = true }
                }
            }
        }
    }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    fun isOnline(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false

        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    fun isUserLoggedIn(): Boolean {
        return FirebaseAuth.getInstance().currentUser != null
    }
