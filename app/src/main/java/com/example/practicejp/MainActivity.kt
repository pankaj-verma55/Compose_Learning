package com.example.practicejp

import android.R
import android.R.attr.content
import android.R.id.content
import android.os.Bundle
import android.text.Layout
import android.view.Surface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practicejp.ui.theme.PracticeJPTheme
import com.example.practicejp.ui.theme.Typography

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeJPTheme(
                darkTheme = isSystemInDarkTheme(),
            dynamicColor = true
            ) {
//                Scaffold(modifier = Modifier.fillMaxSize()) {
                //                innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
                MyApp(
                    modifier = Modifier.fillMaxSize()
                )
//                }
            }
        }
    }
}

@Composable
fun MyApp(
    modifier: Modifier = Modifier
) {
    var onBoardingShow by remember { mutableStateOf(true) }
    Surface(
        modifier = modifier,
        color = colorScheme.background,
    ) {
        if(onBoardingShow) {
            OnBoardingScreen(
                onContinueClicked = { onBoardingShow = false }
            )
        } else{
            Greetings()
        }
    }
}


@Composable
private fun Greetings(
    modifier: Modifier = Modifier,
    names: List<String> = List(1000) { "${it + 1}" }
) {

    LazyColumn(modifier = modifier.padding(vertical = 4.dp)) {
        items(items = names) { name ->
            Greeting(name = name)
        }
    }
}



@Composable
fun Greeting(modifier: Modifier = Modifier,
             name: String) {
    val expend = remember { mutableStateOf(false) }
    val expendedPadding by animateDpAsState(if(expend.value) 48.dp else 0.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness= Spring.StiffnessLow
        )
    )
    Surface(color = colorScheme.primary,
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp, horizontal = 8.dp)) {
        Row(modifier = Modifier.padding(24.dp)) {
            Column(modifier = Modifier.weight(1f)
                .padding(bottom = expendedPadding.coerceAtLeast(0.dp))) {
                Text(
                    text = "Hello!"
                )
                Text(
                    text = name
                )
            }
            ElevatedButton(
                onClick = { expend.value = !expend.value }
            ) {
                Text(if(expend.value) "Show more" else "Show Less")
            }

        }


    }

}
@Composable
fun OnBoardingScreen(onContinueClicked:()-> Unit,
                     modifier: Modifier= Modifier
) {
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text(text = "Welcome to the Basics Codelab!")
        Button(modifier = Modifier.padding(vertical = 24.dp),
            onClick = onContinueClicked) {
            Text(text = "Continue")
        }
    }

}

@Preview(showBackground = true, widthDp = 320, heightDp = 320)
@Composable
fun OnboardingPreview() {
    PracticeJPTheme {
        OnBoardingScreen(onContinueClicked = {})
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PracticeJPTheme {
        MyApp()
    }
}