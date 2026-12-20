package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.BlueprintType
import com.example.ui.theme.LoraFontFamily
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.VallimThemeTokens

/**
 * Geometric interlocking double-V monogram echoing the Vallim Engenharia brand mark.
 */
@Composable
fun VallimLogoMark(
  modifier: Modifier = Modifier,
  size: Dp = 34.dp,
  color: Color = MaterialTheme.colorScheme.primary,
  accentColor: Color = VallimThemeTokens.extended.steelAccent,
) {
  val logoCd = stringResource(R.string.cd_brand_logo)
  Canvas(
    modifier = modifier
      .size(size)
      .semantics { contentDescription = logoCd },
  ) {
    val w = this.size.width
    val h = this.size.height
    val strokeMain = Stroke(
      width = w * 0.105f,
      cap = StrokeCap.Butt,
      join = StrokeJoin.Miter,
    )
    val strokeInner = Stroke(
      width = w * 0.065f,
      cap = StrokeCap.Butt,
      join = StrokeJoin.Miter,
    )

    // Left outer structural V
    val outerV = Path().apply {
      moveTo(w * 0.09f, h * 0.18f)
      lineTo(w * 0.44f, h * 0.84f)
      lineTo(w * 0.79f, h * 0.18f)
    }
    drawPath(outerV, color = color, style = strokeMain)

    // Offset interlocking architectural V
    val innerV = Path().apply {
      moveTo(w * 0.27f, h * 0.18f)
      lineTo(w * 0.56f, h * 0.74f)
      lineTo(w * 0.91f, h * 0.18f)
    }
    drawPath(innerV, color = accentColor, style = strokeInner)

    // Structural cap beam tie-bars
    drawLine(
      color = color,
      start = Offset(w * 0.04f, h * 0.18f),
      end = Offset(w * 0.34f, h * 0.18f),
      strokeWidth = w * 0.055f,
    )
    drawLine(
      color = accentColor,
      start = Offset(w * 0.72f, h * 0.18f),
      end = Offset(w * 0.96f, h * 0.18f),
      strokeWidth = w * 0.055f,
    )
  }
}

@Composable
fun VallimBrandLockup(
  modifier: Modifier = Modifier,
  markSize: Dp = 32.dp,
  showSubtitle: Boolean = true,
) {
  Row(
    modifier = modifier,
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    VallimLogoMark(size = markSize)
    Column {
      Text(
        text = stringResource(R.string.brand_wordmark),
        fontFamily = LoraFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 19.sp,
        letterSpacing = 1.6.sp,
        color = MaterialTheme.colorScheme.primary,
      )
      if (showSubtitle) {
        Text(
          text = stringResource(R.string.brand_subtitle),
          fontFamily = PlusJakartaFontFamily,
          fontWeight = FontWeight.SemiBold,
          fontSize = 8.5.sp,
          lineHeight = 10.sp,
          letterSpacing = 2.4.sp,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}

/**
 * Subtle technical drafting grid background inspired by architectural blueprints.
 */
@Composable
fun Modifier.blueprintGridBackground(
  gridColor: Color = VallimThemeTokens.extended.blueprintLine.copy(alpha = 0.28f),
  majorColor: Color = VallimThemeTokens.extended.blueprintLine.copy(alpha = 0.45f),
): Modifier = this.drawBehind {
  val stepPx = 28.dp.toPx()
  var x = 0f
  var col = 0
  while (x <= size.width) {
    drawLine(
      color = if (col % 4 == 0) majorColor else gridColor,
      start = Offset(x, 0f),
      end = Offset(x, size.height),
      strokeWidth = if (col % 4 == 0) 1.dp.toPx() else 0.5.dp.toPx(),
    )
    x += stepPx
    col++
  }
  var y = 0f
  var row = 0
  while (y <= size.height) {
    drawLine(
      color = if (row % 4 == 0) majorColor else gridColor,
      start = Offset(0f, y),
      end = Offset(size.width, y),
      strokeWidth = if (row % 4 == 0) 1.dp.toPx() else 0.5.dp.toPx(),
    )
    y += stepPx
    row++
  }
}

/**
 * Crisp CAD-inspired technical schematic visual tailored for each structural service/case.
 */
@Composable
fun CadBlueprintBanner(
  type: BlueprintType,
  modifier: Modifier = Modifier,
  height: Dp = 156.dp,
  caption: String? = null,
) {
  val cd = stringResource(R.string.cd_cad_schematic)
  val primary = MaterialTheme.colorScheme.primary
  val accent = Color(0xFF7AB8D9)
  val faintLine = Color.White.copy(alpha = 0.14f)
  val lineMain = Color.White.copy(alpha = 0.85f)
  val lineSub = Color(0xFF9ACBE5)
  val highlight = Color(0xFFE9B96E)

  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(height)
      .clip(RoundedCornerShape(14.dp))
      .background(
        Brush.linearGradient(
          colors = listOf(Color(0xFF0A2E44), Color(0xFF103E56), Color(0xFF174F6B)),
        ),
      )
      .semantics { contentDescription = cd },
  ) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      val w = size.width
      val h = size.height
      val step = 18.dp.toPx()
      var gx = 0f
      while (gx <= w) {
        drawLine(faintLine, Offset(gx, 0f), Offset(gx, h), strokeWidth = 0.6.dp.toPx())
        gx += step
      }
      var gy = 0f
      while (gy <= h) {
        drawLine(faintLine, Offset(0f, gy), Offset(w, gy), strokeWidth = 0.6.dp.toPx())
        gy += step
      }

      val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
      val thick = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
      val thin = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

      when (type) {
        BlueprintType.STRUCTURAL_FRAME -> {
          val cols = listOf(w * 0.18f, w * 0.42f, w * 0.66f, w * 0.84f)
          val levels = listOf(h * 0.25f, h * 0.54f, h * 0.82f)
          levels.forEach { y ->
            drawLine(lineMain, Offset(cols.first() - 14f, y), Offset(cols.last() + 14f, y), strokeWidth = 3.dp.toPx())
          }
          cols.forEach { x ->
            drawLine(lineSub, Offset(x, levels.first()), Offset(x, levels.last() + 8f), strokeWidth = 2.8.dp.toPx())
            // Footing block
            drawRect(
              color = accent.copy(alpha = 0.35f),
              topLeft = Offset(x - 14f, levels.last() + 6f),
              size = Size(28f, 10f),
            )
            drawRect(
              color = lineMain,
              topLeft = Offset(x - 14f, levels.last() + 6f),
              size = Size(28f, 10f),
              style = thin,
            )
          }
          // Moment bending curve accent
          val moment = Path().apply {
            moveTo(cols[0], levels[1])
            quadraticTo((cols[0] + cols[1]) / 2f, levels[1] + h * 0.16f, cols[1], levels[1])
            quadraticTo((cols[1] + cols[2]) / 2f, levels[1] + h * 0.14f, cols[2], levels[1])
          }
          drawPath(moment, color = highlight.copy(alpha = 0.85f), style = Stroke(width = 1.8.dp.toPx(), pathEffect = dash))
          // Dimension line at top
          drawLine(lineSub.copy(alpha = 0.7f), Offset(cols[0], h * 0.14f), Offset(cols[3], h * 0.14f), strokeWidth = 1.dp.toPx())
          cols.forEach { x ->
            drawCircle(highlight, radius = 3.dp.toPx(), center = Offset(x, h * 0.14f))
          }
        }

        BlueprintType.EXECUTIVE_GRID -> {
          val padX = w * 0.14f
          val padY = h * 0.18f
          val bw = w - padX * 2
          val bh = h - padY * 2
          drawRoundRect(lineMain, Offset(padX, padY), Size(bw, bh), CornerRadius(4f, 4f), style = thick)
          drawLine(lineSub, Offset(padX + bw * 0.38f, padY), Offset(padX + bw * 0.38f, padY + bh), strokeWidth = 1.6.dp.toPx())
          drawLine(lineSub, Offset(padX, padY + bh * 0.56f), Offset(padX + bw, padY + bh * 0.56f), strokeWidth = 1.6.dp.toPx())
          drawLine(lineSub.copy(alpha = 0.65f), Offset(padX + bw * 0.70f, padY), Offset(padX + bw * 0.70f, padY + bh * 0.56f), strokeWidth = 1.2.dp.toPx(), pathEffect = dash)
          // Door swing arcs
          drawArc(
            color = highlight,
            startAngle = 0f,
            sweepAngle = 90f,
            useCenter = false,
            topLeft = Offset(padX + bw * 0.38f - 18f, padY + bh * 0.56f - 18f),
            size = Size(36f, 36f),
            style = thin,
          )
          // Axis bubbles
          listOf(padX, padX + bw * 0.38f, padX + bw * 0.70f, padX + bw).forEach { ax ->
            drawLine(accent.copy(alpha = 0.45f), Offset(ax, padY - 18f), Offset(ax, padY + bh + 18f), strokeWidth = 0.9.dp.toPx(), pathEffect = dash)
            drawCircle(accent, radius = 4.dp.toPx(), center = Offset(ax, padY - 18f), style = thin)
          }
        }

        BlueprintType.INSPECTION_REPORT -> {
          // Document frame with crack-inspection magnifier diagram
          val docW = w * 0.44f
          val docH = h * 0.70f
          val dx = w * 0.14f
          val dy = h * 0.15f
          drawRoundRect(Color.White.copy(alpha = 0.08f), Offset(dx, dy), Size(docW, docH), CornerRadius(6f, 6f))
          drawRoundRect(lineMain, Offset(dx, dy), Size(docW, docH), CornerRadius(6f, 6f), style = thick)
          listOf(0.22f, 0.38f, 0.54f, 0.70f, 0.84f).forEachIndexed { i, f ->
            val lineEnd = if (i == 0) dx + docW * 0.55f else dx + docW * 0.82f
            drawLine(
              if (i == 0) highlight else lineSub,
              Offset(dx + docW * 0.16f, dy + docH * f),
              Offset(lineEnd, dy + docH * f),
              strokeWidth = if (i == 0) 2.5.dp.toPx() else 1.6.dp.toPx(),
              cap = StrokeCap.Round,
            )
          }
          // Structural slab cross-section inspection ring
          val cx = w * 0.74f
          val cy = h * 0.50f
          val r = h * 0.28f
          drawCircle(accent.copy(alpha = 0.18f), radius = r, center = Offset(cx, cy))
          drawCircle(lineMain, radius = r, center = Offset(cx, cy), style = thick)
          // Diagonal fissure diagnostic path
          val crack = Path().apply {
            moveTo(cx - r * 0.52f, cy - r * 0.44f)
            lineTo(cx - r * 0.10f, cy - r * 0.08f)
            lineTo(cx + r * 0.14f, cy + r * 0.18f)
            lineTo(cx + r * 0.46f, cy + r * 0.46f)
          }
          drawPath(crack, color = highlight, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
          drawCircle(highlight, radius = 3.5.dp.toPx(), center = Offset(cx - r * 0.10f, cy - r * 0.08f))
          drawCircle(highlight, radius = 3.5.dp.toPx(), center = Offset(cx + r * 0.14f, cy + r * 0.18f))
          // Handle
          drawLine(lineMain, Offset(cx + r * 0.70f, cy + r * 0.70f), Offset(cx + r * 1.05f, cy + r * 1.05f), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
        }

        BlueprintType.REINFORCEMENT -> {
          // Industrial steel truss portal frame
          val left = w * 0.12f
          val right = w * 0.88f
          val mid = w * 0.50f
          val baseY = h * 0.82f
          val eaveY = h * 0.40f
          val ridgeY = h * 0.18f
          val frame = Path().apply {
            moveTo(left, baseY)
            lineTo(left, eaveY)
            lineTo(mid, ridgeY)
            lineTo(right, eaveY)
            lineTo(right, baseY)
          }
          drawPath(frame, color = lineMain, style = Stroke(width = 2.8.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
          // Lower chord
          drawLine(lineSub, Offset(left, eaveY), Offset(right, eaveY), strokeWidth = 2.dp.toPx())
          // Truss diagonals
          val stations = 6
          for (i in 1 until stations) {
            val t = i.toFloat() / stations
            val x = left + (right - left) * t
            val roofY = if (t <= 0.5f) {
              eaveY - (eaveY - ridgeY) * (t / 0.5f)
            } else {
              ridgeY + (eaveY - ridgeY) * ((t - 0.5f) / 0.5f)
            }
            drawLine(highlight.copy(alpha = 0.9f), Offset(x, eaveY), Offset(x, roofY), strokeWidth = 1.4.dp.toPx())
            if (i < stations - 1) {
              val nextX = left + (right - left) * ((i + 1).toFloat() / stations)
              drawLine(lineSub.copy(alpha = 0.8f), Offset(x, roofY), Offset(nextX, eaveY), strokeWidth = 1.2.dp.toPx())
            }
          }
          // Jacketing plates at column bases
          listOf(left, right).forEach { colX ->
            drawRect(highlight.copy(alpha = 0.45f), Offset(colX - 8f, baseY - 26f), Size(16f, 26f))
            drawRect(highlight, Offset(colX - 8f, baseY - 26f), Size(16f, 26f), style = thin)
          }
          drawLine(accent.copy(alpha = 0.6f), Offset(left - 24f, baseY), Offset(right + 24f, baseY), strokeWidth = 1.5.dp.toPx())
        }

        BlueprintType.COMMERCIAL_LAYOUT -> {
          val ox = w * 0.12f
          val oy = h * 0.18f
          val ow = w * 0.76f
          val oh = h * 0.64f
          drawRoundRect(lineMain, Offset(ox, oy), Size(ow, oh), CornerRadius(6f, 6f), style = thick)
          // Zones
          drawRect(accent.copy(alpha = 0.22f), Offset(ox + 8f, oy + 8f), Size(ow * 0.34f, oh - 16f))
          drawRect(highlight.copy(alpha = 0.18f), Offset(ox + ow * 0.42f, oy + 8f), Size(ow * 0.26f, oh * 0.46f))
          drawRect(accent.copy(alpha = 0.15f), Offset(ox + ow * 0.42f, oy + oh * 0.58f), Size(ow * 0.52f, oh * 0.34f))
          // Workstations / fixtures schematic
          for (i in 0..2) {
            drawRoundRect(
              lineSub,
              Offset(ox + 22f, oy + 20f + i * (oh * 0.26f)),
              Size(ow * 0.20f, oh * 0.12f),
              CornerRadius(3f, 3f),
              style = thin,
            )
          }
          drawLine(highlight, Offset(ox + ow * 0.72f, oy + 8f), Offset(ox + ow * 0.72f, oy + oh * 0.52f), strokeWidth = 1.5.dp.toPx(), pathEffect = dash)
          // HVAC/lighting circle markers
          listOf(0.55f, 0.82f).forEach { xf ->
            drawCircle(highlight, radius = 4.dp.toPx(), center = Offset(ox + ow * xf, oy + oh * 0.30f))
          }
        }
      }
    }

    if (caption != null) {
      Box(
        modifier = Modifier
          .align(Alignment.BottomStart)
          .padding(12.dp)
          .background(primary.copy(alpha = 0.82f), RoundedCornerShape(6.dp))
          .padding(horizontal = 10.dp, vertical = 4.dp),
      ) {
        Text(
          text = caption,
          style = MaterialTheme.typography.labelSmall,
          color = Color.White,
        )
      }
    }
  }
}
