package cz.cvut.fit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

@Composable
fun DetailScreen(id: String) {
    var counter by remember {
        mutableIntStateOf(0)
    }

//    LaunchedEffect(counter) {
//        println("Launched effect executed ${counter}")
//    }

    val lazyListState = rememberLazyListState()
    val hasScrolled by remember {
        derivedStateOf {
            lazyListState.firstVisibleItemIndex > 5
        }
    }

    SideEffect {
        println("RECOMPOSITION")
    }

    DisposableEffectExample {
        println("On start")
    }


    Column {
        if (hasScrolled) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.Green)
            )
        }

        LazyColumn(
            state = lazyListState
        ) {
            items(100) {
                Text("Item $it")
            }
        }
    }
}

@Composable
fun DisposableEffectExample (
    onStart: () -> Unit
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    val onStartUpdated by rememberUpdatedState(onStart)

    DisposableEffect(lifecycleOwner, onStart) {
        val observer = LifecycleEventObserver{ _, event ->
            if (event == Lifecycle.Event.ON_START) {
                onStart()
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            println("Disposing")
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }
}