package com.example.sensorapp.views

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.dp

@Composable
fun CompassView(
    azimuth: Float,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier,
        onDraw = {
            val center = Offset(size.width / 2f, size.height / 2f)
            val radius = size.minDimension / 2f * 0.9f

            // Рисуем внешний круг
            drawCircle(
                color = Color.White,
                style = Stroke(width = 4f),
                radius = radius,
                center = center
            )

            // Рисуем стрелку с поворотом
            rotate(degrees = -azimuth, pivot = center) {
                // Северная часть (красная)
                drawRect(
                    color = Color.Red,
                    topLeft = Offset(center.x - radius * 0.1f, center.y - radius * 0.8f),
                    size = Size(radius * 0.2f, radius * 0.8f)
                )

                // Южная часть (чёрная)
                drawRect(
                    color = Color.Black,
                    topLeft = Offset(center.x - radius * 0.1f, center.y),
                    size = Size(radius * 0.2f, radius * 0.8f)
                )

                // Треугольник на конце
                val trianglePath = Path().apply {
                    moveTo(center.x - radius * 0.15f, center.y - radius * 0.8f)
                    lineTo(center.x, center.y - radius * 1.0f)
                    lineTo(center.x + radius * 0.15f, center.y - radius * 0.8f)
                    close()
                }
                drawPath(
                    path = trianglePath,
                    color = Color.Red
                )
            }

            // Рисуем букву N
            drawContext.canvas.nativeCanvas.apply {
                val textPaint = android.graphics.Paint().apply {
                    color = android.graphics.Color.WHITE
                    textSize = 60f
                    textAlign = android.graphics.Paint.Align.CENTER
                    isFakeBoldText = true
                    typeface = android.graphics.Typeface.DEFAULT_BOLD
                }

                drawText("N", center.x, center.y - radius * 0.7f + 20, textPaint)
            }
        }
    )
}