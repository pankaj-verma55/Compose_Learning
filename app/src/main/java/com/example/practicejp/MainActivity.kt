package com.example.practicejp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practicejp.ui.theme.PracticeJPTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeJPTheme(
                darkTheme = isSystemInDarkTheme(),
                dynamicColor = true
            ) {
                HomeScreen()
            }
        }
    }
}


@Composable
fun HomeScreen() {
    Scaffold(
        bottomBar = { SootheBottomNavigation() }
    ) {innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            SearchBar(Modifier.padding(horizontal = 16.dp))
            Text(modifier = Modifier.padding(8.dp),
                text = "Align Your Body")
            circleItem()
            Text(modifier = Modifier.padding(8.dp),
                text = "Favorite Collections")
            gridItem()
        }
    }

}


@Composable
fun CircularAlign(modifier: Modifier) {
    Column(modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            modifier = Modifier
                .size(88.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop,
            painter = painterResource(R.drawable.yoga),
            contentDescription = null
        )
        Text(
            modifier = Modifier.paddingFromBaseline(top = 24.dp, bottom = 8.dp),
            text = "Yoga Girl"
        )

    }


}

@Preview(showBackground = true)
@Composable
fun CircularAlignPreview() {
    PracticeJPTheme {
        CircularAlign(modifier = Modifier)
    }
}


@Composable
fun GridAlign(@DrawableRes drawable:Int,
              @StringRes string: Int,
              modifier: Modifier) {
    Surface(shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant,
        modifier = Modifier
    ) {
        Row(modifier = Modifier.width(255.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(drawable),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(80.dp)
            )
            Text(
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(horizontal = 16.dp),
                text = stringResource(string)
            )
        }
    }
}

@Composable
fun circleItem() {
    LazyRow(modifier = Modifier,
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(40) {item->
            CircularAlign(modifier = Modifier)

        }
    }
}
@Preview(backgroundColor = 0xFFF0, showBackground = true)
@Composable
fun circleItemPreview() {
    circleItem()
}

@Composable
fun gridItem() {
    LazyHorizontalGrid(modifier = Modifier.height(168.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
        , rows = GridCells.Fixed(2)) {
        items(40) {item->
            GridAlign( string = R.string.search,
                drawable = R.drawable.yoga,
                modifier = Modifier.padding(8.dp))

        }
    }

}

@Preview
@Composable
fun gridItemPreview() {
    gridItem()

}


@Preview
@Composable
fun GridAlignPreview() {
    PracticeJPTheme {
        GridAlign(
            string = R.string.search,
            drawable = R.drawable.yoga,
            modifier = Modifier.padding(8.dp),
        )
    }
}


@Composable
fun SearchBar(modifier: Modifier) {
    TextField(
        value = "",
        onValueChange = {},
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null
            )
        },
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedContainerColor = MaterialTheme.colorScheme.surface
        ),
        placeholder = {
            Text(stringResource(R.string.search))
        },
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun SearchBarPreview() {
    PracticeJPTheme {
        SearchBar(modifier = Modifier)
    }
}
@Composable
fun SootheBottomNavigation(modifier: Modifier = Modifier) {
    NavigationBar(modifier= Modifier) {
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null
                )
            },
            label = {
                Text(stringResource(R.string.profile))
            },
            selected = true,
            onClick = {})
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = null
                )
            },
            label = {
                Text(stringResource(R.string.setting))
            },
            selected = false,
            onClick = {})
    }
}
@Preview(showBackground = true)
@Composable
fun SootheBottomNavigationPreview() {
    SootheBottomNavigation()
}


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    PracticeJPTheme {
        HomeScreen()
    }
}
