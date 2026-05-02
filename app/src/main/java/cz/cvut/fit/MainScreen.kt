package cz.cvut.fit

import android.accessibilityservice.GestureDescription
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

@Composable
fun MainScreen(
    onItemClick: (String) -> Unit
) {
//    Row {
//        Text("Item 1")
//        Text("Item 2")
//    }

//    Box(
//        modifier = Modifier
//            .size(200.dp)
//            .background(Color.Green)
//            .padding(16.dp)
//            .background(Color.Blue)
//            .clickable(onClick = {
//                println("Clicked")
//            })
//    ) {
//        Box(
//            modifier = Modifier
//                .size(24.dp)
//                .background(Color.Red)
//        )
//        Box(
//            modifier = Modifier
//                .size(24.dp)
//                .background(Color.Red)
//                .align(Alignment.Center)
//        )
//    }

    LazyColumn {
        item {
            Counter()
        }

        items(100) {
            Item(stringResource(R.string.card_name, "$it"), "Item Description", onClick = {onItemClick("$it")})
        }
    }
}

@Composable
private fun Counter() {
    var counter by remember {
        mutableIntStateOf(0)
    }

    Column {
        Text("Value: $counter")

        Button(onClick = {counter++}) {
            Text("Increase counter")
        }
    }
}

@Composable
private fun Item(
    name: String,
    description: String,
    onClick: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row {
            AsyncImage("https://placehold.co/600x400/png",
                contentDescription = name,
                modifier = Modifier.size(64.dp)
            )

            Box(modifier = Modifier.size(64.dp))

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(name, style = MaterialTheme.typography.titleMedium)
                Text(description)
            }
        }
    }
}