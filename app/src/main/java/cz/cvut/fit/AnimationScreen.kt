package cz.cvut.fit

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

@Composable
fun AnimationScreen() {
    Column {
        VisibilitySample()

        AnimatedContentExample()

        AnimateAsStateExample()

        val infiniteTransition = rememberInfiniteTransition()
        val rotation by infiniteTransition.animateFloat(
            0f,
            360f,
            animationSpec = infiniteRepeatable(
                animation = tween(1000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            )
        )

        Box(
            modifier = Modifier
                .size(60.dp)
                .graphicsLayer(rotationZ = rotation)
                .background(Color.Blue)
        )
    }
}

@Composable
private fun AnimateAsStateExample() {
    var enabled by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        if (enabled) 1f else .5f
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .graphicsLayer(alpha = alpha)
            .background(Color.Red)
            .clickable { enabled = !enabled }
    )
}

@Composable
private fun AnimatedContentExample() {
    var counter by remember {
        mutableIntStateOf(0)
    }

    AnimatedContent(
        counter,
        transitionSpec = {
            slideInVertically { height -> height } + fadeIn() togetherWith
                    slideOutVertically { height -> -height } + fadeOut()
        }
    ) { animatedValue ->
        Text(
            "$animatedValue",
            style = MaterialTheme.typography.headlineMedium
        )
    }

    Button(onClick = { counter++ }) {
        Text("Increase counter")
    }
}

@Composable
private fun ColumnScope.VisibilitySample() {
    var visible by remember { mutableStateOf(false) }

    AnimatedVisibility(visible) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(Color.Green)
        )
    }

    Button(onClick = { visible = !visible }) {
        Text("Toggle visibility")
    }
}