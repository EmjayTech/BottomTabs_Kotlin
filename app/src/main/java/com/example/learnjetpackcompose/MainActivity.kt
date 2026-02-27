package com.example.learnjetpackcompose

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.learnjetpackcompose.ui.theme.GreenJS
import com.example.learnjetpackcompose.ui.theme.LearnJetpackComposeTheme
import kotlinx.coroutines.launch
import java.lang.System.console

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()
        setContent {
            LearnJetpackComposeTheme {
               MyBottomAppBar()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
//fun IntroCode(){
////    val clikText = {}
////    Text(text = stringResource(id = R.string.text), fontStyle = FontStyle.Italic, fontSize = 30.sp, color = Color.Red, modifier = Modifier.padding(10.dp).background(Color.Blue)
////        .clickable(onClick = clikText)
////    )
//    Column() {
//        Text("Hello Emjay")
//        Text("Hello Banjo")
//    }
//}
//fun ButtonFunction(){
//    val context = LocalContext.current.applicationContext
//    Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
//
//        Button(onClick = { Toast.makeText(context, "Login successful", Toast.LENGTH_LONG)},
//            shape = RoundedCornerShape(size = 116.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
//        ) {
//                Text("Login")
//        }
//    }
//}

//fun LearnImage(){
//    Image(painter = painterResource(R.drawable.whatsapp), null)
//}\\

//fun LearnMutable(){
////    var age = 0
//        var age by remember {
//            mutableStateOf(0)
//        }
//    Column() {
//        Button(onClick = {age++}) {
//            Text("I am $age years old")
//        }
//    }
//}
//fun LearnToApp(){
//    val context = LocalContext.current.applicationContext
//    TopAppBar(title = { Text(text = "WhatsApp") },
//        navigationIcon = {
//            IconButton(onClick = { Toast.makeText(context, "WhatsApp Icon", Toast.LENGTH_SHORT).show()}) {
//                Icon(painter = painterResource(R.drawable.whatsappbig), contentDescription = "whatsapp icon", tint = Color.White)
//            }
//        },
//        colors = TopAppBarDefaults.topAppBarColors(
//            containerColor = GreenJS,
//            navigationIconContentColor = Color.White,
//            titleContentColor = Color.White
//        ),
//        actions = {
//            IconButton(onClick = {Toast.makeText(context, "Profile", Toast.LENGTH_SHORT).show()}) {
//                Icon(imageVector = Icons.Filled.Person, "Profile", tint = Color.White)
//            }
//            IconButton(onClick = {Toast.makeText(context, "Search", Toast.LENGTH_SHORT).show()}) {
//                Icon(imageVector = Icons.Filled.Search, "Profile", tint = Color.White)
//            }
//            IconButton(onClick = {Toast.makeText(context, "Menu", Toast.LENGTH_SHORT).show()}) {
//                Icon(imageVector = Icons.Filled.MoreVert, "Profile", tint = Color.White)
//            }
//        }
//        )
//}
//

//fun LearnNavDrawer(){
//    val navigationController = rememberNavController()
//    val coroutineScope = rememberCoroutineScope()
//    val drawerState = rememberDrawerState(DrawerValue.Closed)
//    val context = LocalContext.current.applicationContext
//
//    ModalNavigationDrawer(
//        drawerState = drawerState,
//        gesturesEnabled = true,
//        drawerContent = {
//            ModalDrawerSheet {
//                Box(modifier = Modifier
//                    .background(GreenJS)
//                    .fillMaxWidth()
//                    .height(150.dp)){
//                    Text("")
//                }
//               HorizontalDivider()
//                NavigationDrawerItem(label = {Text("Home", color = GreenJS)},
//                    selected = false,
//                    icon = {Icon(imageVector = Icons.Default.Home, contentDescription = "Home")},
//                    onClick = {
//                        coroutineScope.launch {
//                            drawerState.close()
//                        }
//                        navigationController.navigate(Screens.Home.screen){
//                            popUpTo(0)
//                        }
//                    }
//                )
//                NavigationDrawerItem(label = {Text("Profile", color = GreenJS)},
//                    selected = false,
//                    icon = {Icon(imageVector = Icons.Default.Person, contentDescription = "Profile")},
//                    onClick = {
//                        coroutineScope.launch {
//                            drawerState.close()
//                        }
//                        navigationController.navigate(Screens.Profile.screen){
//                            popUpTo(0)
//                        }
//                    }
//                )
//                NavigationDrawerItem(label = {Text("Settings", color = GreenJS)},
//                    selected = false,
//                    icon = {Icon(imageVector = Icons.Default.Settings, contentDescription = "Settings")},
//                    onClick = {
//                        coroutineScope.launch {
//                            drawerState.close()
//                        }
//                        navigationController.navigate(Screens.Settings.screen){
//                            popUpTo(0)
//                        }
//                    }
//                )
//                NavigationDrawerItem(label = {Text("Logout", color = GreenJS)},
//                    selected = false,
//                    icon = {Icon(imageVector = Icons.Default.ExitToApp, contentDescription = "Logout")},
//                    onClick = {
//                        coroutineScope.launch {
//                            drawerState.close()
//                        }
//                        Toast.makeText(context, "Logout", Toast.LENGTH_SHORT).show()
//                    }
//                )
//            }
//        }
//    ) {
//        Scaffold(
//            topBar = {
//                val coroutineScope = rememberCoroutineScope()
//                TopAppBar(title = { Text("Whatsapp") },
//                    colors = TopAppBarDefaults.topAppBarColors(
//                        containerColor = GreenJS,
//                        titleContentColor = Color.White,
//                        navigationIconContentColor = Color.White
//                    ),
//                    navigationIcon = {
//                        IconButton(onClick = {
//                            coroutineScope.launch { drawerState.open() }
//                        }) {
//                            Icon(Icons.Rounded.Menu, contentDescription = "MenuButton")
//                        }
//                    }
//                    )
//            }
//        ) {
//            NavHost(navController = navigationController,
//                startDestination = Screens.Home.screen){
//                composable(Screens.Home.screen){Home()}
//                composable(Screens.Profile.screen){Profile()}
//                composable(Screens.Settings.screen){Settings()}
//            }
//        }
//    }
//}

fun MyBottomAppBar(){
    val navigationController = rememberNavController()
    val context = LocalContext.current.applicationContext
    val selected = remember{
        mutableStateOf(Icons.Default.Home)
    }
    Scaffold(
        bottomBar = {
            BottomAppBar(containerColor = GreenJS) {
                IconButton(onClick = {
                    selected.value = Icons.Default.Home
                    navigationController.navigate(Screens.Home.screen){
                        popUpTo(0)
                    }
                },
                    modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Home, contentDescription = null, modifier = Modifier.size(26.dp),
                        tint = if(selected.value == Icons.Default.Home) Color.White else Color.DarkGray)
                }

                IconButton(onClick = {
                    selected.value = Icons.Default.Search
                    navigationController.navigate(Screens.Search.screen){
                        popUpTo(0)
                    }
                },
                    modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.size(26.dp),
                        tint = if(selected.value == Icons.Default.Search) Color.White else Color.DarkGray)
                }

                Box(
                    modifier = Modifier.weight(1f).padding(16.dp),
                    contentAlignment = Alignment.Center
                ){
                    FloatingActionButton(onClick = { Toast.makeText(context, "Open Bottom Sheet", Toast.LENGTH_SHORT).show()}) {
                        Icon(Icons.Default.Add, null, tint = GreenJS)
                    }
                }

                IconButton(onClick = {
                    selected.value = Icons.Default.Notifications
                    navigationController.navigate(Screens.Notification.screen){
                        popUpTo(0)
                    }
                },
                    modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Notifications, contentDescription = null, modifier = Modifier.size(26.dp),
                        tint = if(selected.value == Icons.Default.Notifications) Color.White else Color.DarkGray)
                }

                IconButton(onClick = {
                    selected.value = Icons.Default.Person
                    navigationController.navigate(Screens.Profile.screen){
                        popUpTo(0)
                    }
                },
                    modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(26.dp),
                        tint = if(selected.value == Icons.Default.Person) Color.White else Color.DarkGray)
                }
            }
        }
    ) {
                paddingValues ->
        NavHost(navController = navigationController,
            startDestination = Screens.Home.screen,
            modifier = Modifier.padding(paddingValues)
            ) {
            composable(Screens.Home.screen){Home()}
            composable(Screens.Search.screen){Search()}
            composable(Screens.Notification.screen){Notification()}
            composable(Screens.Profile.screen){Profile()}
        }
    }
}

