
package com.example.walletmanager
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.edit
import androidx.core.graphics.createBitmap
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.UUID
import kotlin.math.abs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext// ---------------------------------------------------------------------------// Palette// ---------------------------------------------------------------------------
private 
data 
class AppPalette(    
val background: Color,    
val surface: Color,    
val ink: Color,    
val inkSoft: Color,    
val muted: Color,    
val line: Color,    
val chip: Color,    
val field: Color,    
val track: Color,    
val green: Color,    
val red: Color,    
val amber: Color,    
val blue: Color,    
val hero: Color,    
val heroText: Color,    
val heroMuted: Color,    
val accent: Color,    
val onAccent: Color,
)

private 
val LightPalette = AppPalette(    
background = Color(0xFFF6F3EC),    
surface = Color(0xFFFFFFFF),    
ink = Color(0xFF15181D),    
inkSoft = Color(0xFF2A2F37),    
muted = Color(0xFF868C96),    
line = Color(0xFFE8E3D9),    
chip = Color(0xFFF2EEE6),    
field = Color(0xFFF7F4EE),    
track = Color(0xFFEDE8DE),    
green = Color(0xFF1E8E5A),    
red = Color(0xFFD6503F),    
amber = Color(0xFFD99A2B),    
blue = Color(0xFF3A6EA5),    
hero = Color(0xFF15181D),    
heroText = Color(0xFFFFFFFF),    
heroMuted = Color(0xFF8F959E),    
accent = Color(0xFF15181D),    
onAccent = Color(0xFFFFFFFF))

private 
val DarkPalette = AppPalette(    
background = Color(0xFF101216),    
surface = Color(0xFF1A1D23),    
ink = Color(0xFFF3F4F6),    
inkSoft = Color(0xFFD3D7DE),    
muted = Color(0xFF8D94A0),    
line = Color(0xFF2B3038),    
chip = Color(0xFF262A32),    
field = Color(0xFF22262D),    
track = Color(0xFF2C313A),    
green = Color(0xFF4CC38A),    
red = Color(0xFFFF7B6B),    
amber = Color(0xFFF0B84B),    
blue = Color(0xFF6FA8DC),    
hero = Color(0xFF1E232B),    
heroText = Color(0xFFF3F4F6),    
heroMuted = Color(0xFF9AA1AD),    
accent = Color(0xFFF3F4F6),    
onAccent = Color(0xFF15181D))

private 
val OrangePalette = AppPalette(    
background = Color(0xFFFFF4EA),    
surface = Color(0xFFFFFFFF),    
ink = Color(0xFF2B1A10),    
inkSoft = Color(0xFF4A2E1E),    
muted = Color(0xFFA0765C),    
line = Color(0xFFF2D7C3),    
chip = Color(0xFFFFE4D1),    
field = Color(0xFFFFF0E5),    
track = Color(0xFFF6DCC8),    
green = Color(0xFF1E8E5A),    
red = Color(0xFFD6503F),    
amber = Color(0xFFD99A2B),    
blue = Color(0xFF3A6EA5),    
hero = Color(0xFFF26A2E),    
heroText = Color(0xFFFFFFFF),    
heroMuted = Color(0xFFFFDCC7),    
accent = Color(0xFFF26A2E),    
onAccent = Color(0xFFFFFFFF))

private 
val OceanPalette = AppPalette(    
background = Color(0xFFF3F8FC),    
surface = Color(0xFFFFFFFF),    
ink = Color(0xFF0B2436),    
inkSoft = Color(0xFF274A63),    
muted = Color(0xFF6D8DA3),    
line = Color(0xFFD7E6F0),    
chip = Color(0xFFE3F0F8),    
field = Color(0xFFEEF6FB),    
track = Color(0xFFD9E9F4),    
green = Color(0xFF1E8E5A),    
red = Color(0xFFD6503F),    
amber = Color(0xFFD99A2B),    
blue = Color(0xFF1D6FB8),    
hero = Color(0xFF14507F),    
heroText = Color(0xFFFFFFFF),    
heroMuted = Color(0xFFB9D7EC),    
accent = Color(0xFF1D6FB8),    
onAccent = Color(0xFFFFFFFF))

private 
val ForestPalette = AppPalette(    
background = Color(0xFFF4F8F2),    
surface = Color(0xFFFFFFFF),    
ink = Color(0xFF162618),    
inkSoft = Color(0xFF2E4730),    
muted = Color(0xFF78917C),    
line = Color(0xFFDCE9DA),    
chip = Color(0xFFE6F2E3),    
field = Color(0xFFF0F7EE),    
track = Color(0xFFDFEBDC),    
green = Color(0xFF1E7A46),    
red = Color(0xFFC8503F),    
amber = Color(0xFFC88A1E),    
blue = Color(0xFF3A6EA5),    
hero = Color(0xFF225C3A),    
heroText = Color(0xFFFFFFFF),    
heroMuted = Color(0xFFC3DCC8),    
accent = Color(0xFF2E8B57),    
onAccent = Color(0xFFFFFFFF))

private 
val MidnightPalette = AppPalette(    
background = Color(0xFF0A1020),    
surface = Color(0xFF131B2E),    
ink = Color(0xFFE8EEFF),    
inkSoft = Color(0xFFC4D0E8),    
muted = Color(0xFF8493B0),    
line = Color(0xFF26324B),    
chip = Color(0xFF1D2940),    
field = Color(0xFF18233A),    
track = Color(0xFF25314B),    
green = Color(0xFF4CC38A),    
red = Color(0xFFFF7B6B),    
amber = Color(0xFFF0B84B),    
blue = Color(0xFF6FA8DC),    
hero = Color(0xFF182544),    
heroText = Color(0xFFE8EEFF),    
heroMuted = Color(0xFF94A5C4),    
accent = Color(0xFF7FA8FF),    
onAccent = Color(0xFF0A1020))

private 
val RosePalette = AppPalette(    
background = Color(0xFFFFF5F8),    
surface = Color(0xFFFFFFFF),    
ink = Color(0xFF361A24),    
inkSoft = Color(0xFF5A3040),    
muted = Color(0xFFA8788A),    
line = Color(0xFFF3DDE5),    
chip = Color(0xFFFCE7EE),    
field = Color(0xFFFFF0F5),    
track = Color(0xFFF6DDE6),    
green = Color(0xFF1E8E5A),    
red = Color(0xFFC9435E),    
amber = Color(0xFFD99A2B),    
blue = Color(0xFF3A6EA5),    
hero = Color(0xFFB83A63),    
heroText = Color(0xFFFFFFFF),    
heroMuted = Color(0xFFF6C6D6),    
accent = Color(0xFFD4527A),    
onAccent = Color(0xFFFFFFFF))

private 
val PurplePalette = AppPalette(    
background = Color(0xFFF8F5FD),    
surface = Color(0xFFFFFFFF),    
ink = Color(0xFF221A35),    
inkSoft = Color(0xFF413460),    
muted = Color(0xFF8B81A8),    
line = Color(0xFFE7E0F2),    
chip = Color(0xFFEDE7F7),    
field = Color(0xFFF5F1FC),    
track = Color(0xFFE5DEF2),    
green = Color(0xFF1E8E5A),    
red = Color(0xFFD6503F),    
amber = Color(0xFFD99A2B),    
blue = Color(0xFF5B5BC8),    
hero = Color(0xFF4B3A8C),    
heroText = Color(0xFFFFFFFF),    
heroMuted = Color(0xFFCFC4EC),    
accent = Color(0xFF6D4BC4),    
onAccent = Color(0xFFFFFFFF))

private 
val LocalAppPalette = staticCompositionLocalOf { LightPalette }

private 
val Cream: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.background
private 
val SurfaceWhite: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.surface
private 
val Ink: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.ink
private 
val InkSoft: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.inkSoft
private 
val Muted: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.muted
private 
val Line: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.line
private 
val Chip: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.chip
private 
val Field: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.field
private 
val Track: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.track
private 
val Green: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.green
private 
val Red: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.red
private 
val Amber: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.amber
private 
val Blue: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.blue
private 
val Accent: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.accent
private 
val OnAccent: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.onAccent
private 
val Hero: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.hero
private 
val HeroText: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.heroText
private 
val HeroMuted: Color    
@Composable    
@ReadOnlyComposable    
get() = LocalAppPalette.current.heroMuted
private 
val categoryColors = listOf(
Color(0xFF1E8E5A),
Color(0xFFD6503F),
Color(0xFFD99A2B),
Color(0xFF3A6EA5),
Color(0xFF8A5CF6),
Color(0xFF0E9AA7),
Color(0xFFE06B9A),
Color(0xFF7A8B3B))

private 
fun categoryColor(name: String): Color =    
categoryColors[(name.hashCode() and Int.MAX_VALUE) % categoryColors.size]
private 
fun defaultCategoryIcon(name: String): String =    CATEGORY_ICONS[name] ?: name.take(1).uppercase(Locale.getDefault())
private fun isImageUri(icon: String): Boolean =
icon.startsWith("content://") || icon.startsWith("file:") || icon.startsWith("android/resource")
private 
fun defaultCategoryColorArgb(name: String): Int = categoryColor(name).toArgb()

private 
val LightScheme = lightColorScheme(    
primary = Color(0xFF15181D),    
onPrimary = Color(0xFFFFFFFF),    
secondary = Color(0xFF1E8E5A),    
onSecondary = Color(0xFFFFFFFF),    
background = Color(0xFFF6F3EC),    
onBackground = Color(0xFF15181D),    
surface = Color(0xFFFFFFFF),    
onSurface = Color(0xFF15181D),    
surfaceVariant = Color(0xFFEFEBE3),    
onSurfaceVariant = Color(0xFF2A2F37),    
outline = Color(0xFFE8E3D9),    
error = Color(0xFFD6503F))

private 
val DarkScheme = darkColorScheme(    
primary = Color(0xFFF3F4F6),    
onPrimary = Color(0xFF15181D),    
secondary = Color(0xFF4CC38A),    
onSecondary = Color(0xFF06281A),    
background = Color(0xFF101216),    
onBackground = Color(0xFFF3F4F6),    
surface = Color(0xFF1A1D23),    
onSurface = Color(0xFFF3F4F6),    
surfaceVariant = Color(0xFF262A32),    
onSurfaceVariant = Color(0xFFD3D7DE),    
outline = Color(0xFF2B3038),    
error = Color(0xFFFF7B6B))

private 
val OrangePopScheme = lightColorScheme(    
primary = Color(0xFFF26A2E),    
onPrimary = Color(0xFFFFFFFF),    
secondary = Color(0xFF1E8E5A),    
onSecondary = Color(0xFFFFFFFF),    
background = Color(0xFFFFF4EA),    
onBackground = Color(0xFF2B1A10),    
surface = Color(0xFFFFFFFF),    
onSurface = Color(0xFF2B1A10),    
surfaceVariant = Color(0xFFFFE4D1),    
onSurfaceVariant = Color(0xFF4A2E1E),    
outline = Color(0xFFF2D7C3),    
error = Color(0xFFD6503F))

private 
val OceanScheme = lightColorScheme(    
primary = Color(0xFF1D6FB8),    
onPrimary = Color(0xFFFFFFFF),    
secondary = Color(0xFF1E8E5A),    
onSecondary = Color(0xFFFFFFFF),    
background = Color(0xFFF3F8FC),    
onBackground = Color(0xFF0B2436),    
surface = Color(0xFFFFFFFF),    
onSurface = Color(0xFF0B2436),    
surfaceVariant = Color(0xFFE3F0F8),    
onSurfaceVariant = Color(0xFF274A63),    
outline = Color(0xFFD7E6F0),    
error = Color(0xFFD6503F))

private 
val ForestScheme = lightColorScheme(    
primary = Color(0xFF2E8B57),    
onPrimary = Color(0xFFFFFFFF),    
secondary = Color(0xFF1E7A46),    
onSecondary = Color(0xFFFFFFFF),    
background = Color(0xFFF4F8F2),    
onBackground = Color(0xFF162618),    
surface = Color(0xFFFFFFFF),    
onSurface = Color(0xFF162618),    
surfaceVariant = Color(0xFFE6F2E3),    
onSurfaceVariant = Color(0xFF2E4730),    
outline = Color(0xFFDCE9DA),    
error = Color(0xFFC8503F))

private 
val MidnightScheme = darkColorScheme(    
primary = Color(0xFF7FA8FF),    
onPrimary = Color(0xFF0A1020),    
secondary = Color(0xFF4CC38A),    
onSecondary = Color(0xFF06281A),    
background = Color(0xFF0A1020),    
onBackground = Color(0xFFE8EEFF),    
surface = Color(0xFF131B2E),    
onSurface = Color(0xFFE8EEFF),    
surfaceVariant = Color(0xFF1D2940),    
onSurfaceVariant = Color(0xFFC4D0E8),    
outline = Color(0xFF26324B),    
error = Color(0xFFFF7B6B))

private 
val RoseScheme = lightColorScheme(    
primary = Color(0xFFD4527A),    
onPrimary = Color(0xFFFFFFFF),    
secondary = Color(0xFF1E8E5A),    
onSecondary = Color(0xFFFFFFFF),    
background = Color(0xFFFFF5F8),    
onBackground = Color(0xFF361A24),    
surface = Color(0xFFFFFFFF),    
onSurface = Color(0xFF361A24),    
surfaceVariant = Color(0xFFFCE7EE),    
onSurfaceVariant = Color(0xFF5A3040),    
outline = Color(0xFFF3DDE5),    
error = Color(0xFFC9435E))

private 
val PurpleScheme = lightColorScheme(    
primary = Color(0xFF6D4BC4),    
onPrimary = Color(0xFFFFFFFF),    
secondary = Color(0xFF1E8E5A),    
onSecondary = Color(0xFFFFFFFF),    
background = Color(0xFFF8F5FD),    
onBackground = Color(0xFF221A35),    
surface = Color(0xFFFFFFFF),    
onSurface = Color(0xFF221A35),    
surfaceVariant = Color(0xFFEDE7F7),    
onSurfaceVariant = Color(0xFF413460),    
outline = Color(0xFFE7E0F2),    
error = Color(0xFFD6503F))

private 
val CATEGORY_ICONS = mapOf(    "Salary" to "\uD83D\uDCBC",    "Freelance" to "\uD83D\uDCBB",    "Business" to "\uD83C\uDFE2",    "Investment" to "\uD83D\uDCC8",    "Gift" to "\uD83C\uDF81",    "Other income" to "\uD83D\uDCB0",    "Food" to "\uD83C\uDF7D\uFE0F",    "Groceries" to "\uD83D\uDED2",    "Transport" to "\uD83D\uDE97",    "Shopping" to "\uD83D\uDECD\uFE0F",    "Bills" to "\uD83E\uDDFE",    "Rent" to "\uD83C\uDFE0",    "Health" to "\uD83E\uDE7A",    "Entertainment" to "\uD83C\uDFAC",    "Education" to "\uD83C\uDF93",    "Other" to "\uD83D\uDCCC")

@Composable
private 
fun CategoryBadge(    
name: String,    
icon: String = "",    
color: Color? = null,    
size: Int = 38,    
fontSize: Int = 17) {    
val badgeColor = color ?: categoryColor(name)
    
Box(        
modifier = Modifier            .size(size.dp)            .clip(RoundedCornerShape((size / 3).dp))            .background(badgeColor.copy(alpha = 0.14f)),        
contentAlignment = Alignment.Center    ) {        
if (isImageUri(icon)) {
AsyncImage(                
model = icon,                
contentDescription = name,                
modifier = Modifier                    .size(size.dp)                    .clip(RoundedCornerShape((size / 3).dp)),                
contentScale = ContentScale.Crop            )        }
else {
Text(                
icon.ifBlank { defaultCategoryIcon(name) },                
color = badgeColor,                
fontWeight = FontWeight.Bold,                
fontSize = fontSize.sp            )        }    }}
@Composable
private fun CropImageDialog(
imageUri: android.net.Uri,
onDismiss: () -> Unit,
onCropped: (String) -> Unit
) {
val context = LocalContext.current
var bitmap by remember { mutableStateOf<android.graphics.Bitmap?>(null) }
var zoom by remember { mutableFloatStateOf(1f) }
var offsetX by remember { mutableStateOf(0f) }
var offsetY by remember { mutableStateOf(0f) }
LaunchedEffect(imageUri) {
bitmap = withContext(Dispatchers.IO) {
runCatching {
context.contentResolver.openInputStream(imageUri)?.use { android.graphics.BitmapFactory.decodeStream(it) }
}.getOrNull()
}
}
Dialog(onDismissRequest = onDismiss) {
Surface(
shape = RoundedCornerShape(20.dp),
color = SurfaceWhite,
tonalElevation = 6.dp
) {
Column(
modifier = Modifier.padding(16.dp),
verticalArrangement = Arrangement.spacedBy(12.dp)
) {
Text("Crop icon", fontWeight = FontWeight.Bold, fontSize = 16.sp)
Text(
"Drag to reposition and pinch or slide to zoom. The square preview is your avatar.",
color = Muted,
fontSize = 11.sp
)
val boxPx = with(LocalDensity.current) { 280.dp.toPx() }
Box(
modifier = Modifier
.size(280.dp)
.align(Alignment.CenterHorizontally)
.clip(RoundedCornerShape(12.dp))
.background(Color.Black)
.pointerInput(Unit) {
detectTransformGestures { _, pan, gestureZoom, _ ->
zoom = (zoom * gestureZoom).coerceIn(1f, 4f)
val maxOffset = boxPx * ((zoom - 1f) / 2f)
offsetX = (offsetX + pan.x).coerceIn(-maxOffset, maxOffset)
offsetY = (offsetY + pan.y).coerceIn(-maxOffset, maxOffset)
}
},
contentAlignment = Alignment.Center
) {
bitmap?.let { bmp ->
Image(
bitmap = bmp.asImageBitmap(),
contentDescription = "Image to crop",
modifier = Modifier
.matchParentSize()
.graphicsLayer(
scaleX = zoom,
scaleY = zoom,
translationX = offsetX,
translationY = offsetY
),
contentScale = ContentScale.Crop
)
}
Box(
modifier = Modifier
.size(256.dp)
.border(2.dp, Color.White, RoundedCornerShape(10.dp))
)
}
Row(verticalAlignment = Alignment.CenterVertically) {
Text("Zoom", color = Muted, fontSize = 11.sp)
Slider(
value = zoom,
onValueChange = {
zoom = it.coerceIn(1f, 4f)
val maxOffset = boxPx * ((zoom - 1f) / 2f)
offsetX = offsetX.coerceIn(-maxOffset, maxOffset)
offsetY = offsetY.coerceIn(-maxOffset, maxOffset)
},
valueRange = 1f..4f,
modifier = Modifier.weight(1f)
)
}
Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
TextButton(modifier = Modifier.weight(1f), onClick = onDismiss) {
Text("Cancel", color = Muted)
}
Button(
modifier = Modifier.weight(1f),
enabled = bitmap != null,
onClick = {
val source = bitmap ?: return@Button
val baseScale = maxOf(boxPx / source.width, boxPx / source.height)
val effective = baseScale * zoom
val cropSize = minOf(boxPx / effective, minOf(source.width.toFloat(), source.height.toFloat()))
val left = (source.width / 2f - offsetX / effective - cropSize / 2f)
.coerceIn(0f, source.width - cropSize)
val top = (source.height / 2f - offsetY / effective - cropSize / 2f)
.coerceIn(0f, source.height - cropSize)
val out = 256
val result = createBitmap(out, out)
val matrix = android.graphics.Matrix()
val s = out / cropSize
matrix.setScale(s, s)
matrix.postTranslate(-left * s, -top * s)
android.graphics.Canvas(result).drawBitmap(source, matrix, android.graphics.Paint())
val dir = java.io.File(context.filesDir, "icons").apply { mkdirs() }
val file = java.io.File(dir, "crop_${System.currentTimeMillis()}.png")
runCatching {
java.io.FileOutputStream(file).use { result.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, it) }
onCropped(file.toURI().toString())
}
}
) {
Text("Use", fontWeight = FontWeight.SemiBold)
}
}
}
}
}
}
// ---------------------------------------------------------------------------// Model// ---------------------------------------------------------------------------
private data class Wallet(
    val id: String,    val name: String,    val initialBalance: Double,    val currency: String,    val icon: String = "",    val color: Int = 0)
private data class Tx(    
val id: String,    
val walletId: String,    
val income: Boolean,    
val amount: Double,    
val category: String,    
val subCategory: String,    
val note: String,    
val dateMillis: Long)
private data class CategoryGroup(    
val name: String,    
val income: Boolean,    
val subcategories: List<String>,    
val icon: String = "",    
val color: Int = 0,    
val subIcons: Map<String, String> = emptyMap(),    
val subColors: Map<String, Int> = emptyMap())
private data class Debt(    
val id: String,    
val name: String,    
val amount: Double,    
val settled: Boolean = false,    
val kind: DebtKind = DebtKind.BORROW,    
val dateMillis: Long = System.currentTimeMillis(),    
val walletId: String = "",    
val txId: String = "",    
val settleTxId: String = "",
val place: String = "",
val contact: String = "")
// null index = adding a new subcategory; otherwise the index being edited
private data class SubEditor(
val index: Int?,    val initial: String,    val icon: String = "",    val color: Int = 0)
private val DEFAULT_CATEGORIES = listOf(
CategoryGroup("Salary", income = true, subcategories = listOf("Monthly pay", "Bonus", "Overtime")),
CategoryGroup("Freelance", income = true, subcategories = listOf("Projects", "Consulting", "Royalties")),
CategoryGroup("Business", income = true, subcategories = listOf("Sales", "Services", "Other")),
CategoryGroup("Investment", income = true, subcategories = listOf("Dividends", "Interest", "Crypto")),
CategoryGroup("Gift", income = true, subcategories = listOf("Family", "Friends", "Other")),
CategoryGroup("Other income", income = true, subcategories = listOf("Refund", "Cashback", "Other")),
CategoryGroup("Food", income = false, subcategories = listOf("Restaurant", "Coffee", "Snacks")),
CategoryGroup("Groceries", income = false, subcategories = listOf("Supermarket", "Vegetables", "Household")),
CategoryGroup("Transport", income = false, subcategories = listOf("Fuel", "Taxi", "Public transit")),
CategoryGroup("Shopping", income = false, subcategories = listOf("Clothes", "Electronics", "Home")),
CategoryGroup("Bills", income = false, subcategories = listOf("Electricity", "Internet", "Phone")),
CategoryGroup("Rent", income = false, subcategories = listOf("Apartment", "Utilities", "Maintenance")),
CategoryGroup("Health", income = false, subcategories = listOf("Pharmacy", "Doctor", "Fitness")),
CategoryGroup("Entertainment", income = false, subcategories = listOf("Movies", "Games", "Streaming")),
CategoryGroup("Education", income = false, subcategories = listOf("Courses", "Books", "Tuition")),
CategoryGroup("Other", income = false, subcategories = listOf("Misc", "Fees", "Other")))
private enum class FilterMode(val label: String) {
ALL("All transactions"),
DAILY("Daily"),
WEEKLY("Weekly"),
MONTHLY("Monthly"),
YEARLY("Yearly")}
private enum class ThemeMode(val label: String) {
LIGHT("Light"),
DARK("Dark"),
SYSTEM("System default"),
ORANGE_POP("Orange Pop"),
OCEAN("Ocean Blue"),
FOREST("Forest Green"),
MIDNIGHT("Midnight"),
ROSE("Rose Pink"),
PURPLE("Purple Haze")}
private enum class DebtKind(val label: String) {
BORROW("Borrow"),
REPAY("Repay"),
LEND("Lend"),
LEND_COLLECTION("Collect")}
private val CURRENCIES = listOf(    "USD", "EUR", "GBP", "INR", "JPY", "AUD", "CAD", "CNY", "CHF",    "SGD", "AED", "BRL", "ZAR", "SEK", "NZD", "KRW", "MXN", "IDR", "TRY", "RUB")
private data class AppLanguage(val code: String, val name: String)
private val LANGUAGES = listOf(
AppLanguage("en", "English"),
AppLanguage("ta", "Tamil"),
AppLanguage("hi", "Hindi")
)

private val LocalLanguageCode = compositionLocalOf { "en" }

private val TAMIL_STRINGS = mapOf(
"ABOUT" to "பற்றி",
"Add" to "சேர்",
"Add category" to "வகை சேர்",
"Add icon from gallery" to "காட்சியகத்திலிருந்து ஐகான் சேர்",
"Add subcategory" to "உபவகை சேர்",
"Add transaction" to "பரிவர்த்தனை சேர்",
"Add your first income or expense to get started." to "தொடங்க உங்கள் முதல் வருமானம் அல்லது செலவை சேர்ங்கள்.",
"All persons" to "அனைத்து நபர்கள்",
"All time" to "அனைத்து நேரம்",
"All transactions" to "அனைத்து பரிவர்த்தனைகள்",
"All wallets cleared" to "அனைத்து பணப்பைகள் அழிக்கப்பட்டன",
"APPEARANCE" to "தோற்றம்",
"Apartment" to "அடுக்குமாடி குடியிருப்பு",
"Arabic" to "அரபு",
"Avatar background color" to "அவதார் பின்னணி நிறம்",
"Back" to "பின்",
"BACK UP NOW" to "இப்போது காப்பு செய்",
"BACK UP TO GOOGLE DRIVE" to "GOOGLE DRIVE இல் காப்பு செய்",
"AUTO BACKUP" to "தானியங்கி காப்பு",
"Back up to Drive automatically when you leave the app." to "பயன்பாட்டை விட்டு வெளியேறும்போது Drive இல் தானியங்கியாக காப்பு செய்யும்.",
"Back up app data to your Google Account" to "உங்கள் கூகிள் கணக்கில் பயன்பாட்டு தரவை தானியங்கியாக காப்பு செய்யும்",
"BACKUP" to "காப்புப் பிரதி",
"Backup and restore the full database, including icons and avatars" to "ஐகான்கள் மற்றும் அவதார்கள் உட்பட முழு தரவுத்தளத்தை காப்பு செய்து மீட்டெடுக்கவும்",
"BACKUP DB" to "தரவுத்தளம் காப்பு",
"Backup failed" to "காப்பு தோல்வி",
"Bengali" to "வங்காளி",
"Bills" to "கட்டணங்கள்",
"Books" to "புத்தகங்கள்",
"Bonus" to "போனஸ்",
"Borrow" to "கடன் வாங்குதல்",
"Business" to "வியாபாரம்",
"CATEGORY MANAGEMENT" to "வகை நிர்வாகம்",
"Category" to "வகை",
"Category name" to "வகை பெயர்",
"Calendar" to "காலண்டர்",
"Cancel" to "ரத்து",
"Cashback" to "கேஷ்பேக்",
"Choose a category." to "ஒரு வகையைத் தேர்ந்தெடுக்கவும்.",
"Choose your preferred language." to "உங்கள் விருப்பமான மொழியைத் தேர்ந்தெடுக்கவும்.",
"Choose the Google account used for backup and restore." to "காப்பு மற்றும் மீட்டெடுப்பிற்கான கூகிள் கணக்கைத் தேர்ந்தெடுக்கவும்.",
"CLEAR ALL WALLETS" to "அனைத்து பணப்பைகளை அழி",
"CLEAR DATA" to "தரவை அழி",
"CLEAR TRANSACTION DATA" to "பரிவர்த்தனை தரவை அழி",
"Clear all" to "அனைத்தையும் அழி",
"Clear all wallets?" to "அனைத்து பணப்பைகளை அழிப்பதா?",
"Clear data" to "தரவை அழி",
"Clear transaction data" to "பரிவர்த்தனை தரவை அழி",
"Clear transactions or remove all wallets" to "பரிவர்த்தனைகளை அழிக்க அல்லது அனைத்து பணப்பைகளையும் நீக்க",
"Close" to "மூடு",
"Clothes" to "ஆடைகள்",
"Coffee" to "காபி",
"Collect" to "வசூல்",
"Consulting" to "ஆலோசனை",
"Contact No. (optional)" to "தொடர்பு எண் (விரும்பினால்)",
"Courses" to "படிப்புகள்",
"Create" to "உருவாக்கு",
"Create a new income or expense category" to "புதிய வருமான அல்லது செலவு வகையை உருவாக்க",
"Create a wallet first." to "முதலில் ஒரு பணப்பை உருவாக்கவும்.",
"Create category" to "வகை உருவாக்கு",
"Create subcategory" to "உபவகை உருவாக்கு",
"Create wallet" to "பணப்பை உருவாக்கு",
"Create your first wallet" to "உங்கள் முதல் பணப்பையை உருவாக்குங்கள்",
"Crop icon" to "ஐகான் வெட்டு",
"Crypto" to "கிரிப்டோ",
"Chinese" to "சீனம்",
"CSV exported" to "CSV ஏற்றுமதி செய்யப்பட்டது",
"Currency" to "நாணயம்",
"Daily" to "தினசரி",
"Dark" to "இருண்ட",
"Database backup saved" to "தரவுத்தள காப்பு சேமிக்கப்பட்டது",
"Database restored" to "தரவுத்தளம் மீட்டெடுக்கப்பட்டது",
"Date" to "தேதி",
"Date & time" to "தேதி & நேரம்",
"Debt" to "கடன்",
"Debts" to "கடன்கள்",
"Debt transaction" to "கடன் பரிவர்த்தனை",
"DEFAULT CURRENCY" to "இயல்புநிலை நாணயம்",
"Delete" to "நீக்கு",
"Delete debt" to "கடன் நீக்கு",
"Delete wallet" to "பணப்பை நீக்கு",
"Delete wallet?" to "பணப்பையை நீக்கவா?",
"Description (required)" to "விவரம் (கட்டாயம்)",
"Description is required." to "விவரம் கட்டாயமாகும்.",
"Destination amount" to "இலக்கு தொகை",
"Dividends" to "பங்கு ஆதாயம்",
"Doctor" to "மருத்துவர்",
"Do you want to close Wallet Manager?" to "Wallet Manager ஐ மூட விரும்புகிறீர்களா?",
"Dutch" to "இடச்சு",
"Edit" to "திருத்து",
"Edit category" to "வகை திருத்து",
"Edit debt" to "கடன் திருத்து",
"Edit subcategory" to "உபவகை திருத்து",
"Edit transaction" to "பரிவர்த்தனை திருத்து",
"Edit wallet" to "பணப்பை திருத்து",
"Education" to "கல்வி",
"Electricity" to "மின்சாரம்",
"Electronics" to "மின்சாதனங்கள்",
"English" to "ஆங்கிலம்",
"Enter a name." to "பெயரை உள்ளிடவும்.",
"Enter a valid amount greater than 0." to "0 ஐ விட அதிகமான செல்லுபடியாகும் தொகையை உள்ளிடவும்.",
"Enter a valid amount." to "செல்லுபடியாகும் தொகையை உள்ளிடவும்.",
"Enter a valid exchange rate." to "செல்லுபடியாகும் பரிமாற்ற விகிதத்தை உள்ளிடவும்.",
"Enter a valid starting balance." to "செல்லுபடியாகும் தொடக்க இருப்பை உள்ளிடவும்.",
"Enter a wallet name." to "பணப்பை பெயரை உள்ளிடவும்.",
"Entertainment" to "பொழுதுபோக்கு",
"Excel exported" to "Excel ஏற்றுமதி செய்யப்பட்டது",
"Exchange rate" to "பரிமாற்ற விகிதம்",
"Exit" to "வெளியேறு",
"Exit app?" to "பயன்பாட்டிலிருந்து வெளியேறவா?",
"Expense" to "செலவு",
"Expense added" to "செலவு சேர்க்கப்பட்டது",
"EXPENSE CATEGORIES" to "செலவு வகைகள்",
"Expenses" to "செலவுகள்",
"Export" to "ஏற்றுமதி",
"EXPORT CSV" to "CSV ஏற்றுமதி",
"EXPORT EXCEL" to "EXCEL ஏற்றுமதி",
"Export failed" to "ஏற்றுமதி தோல்வி",
"Export transactions to Excel or CSV" to "பரிவர்த்தனைகளை Excel அல்லது CSV க்கு ஏற்றுமதி செய்",
"Family" to "குடும்பம்",
"Fees" to "கட்டணம்",
"Fitness" to "உடற்பயிற்சி",
"Fixed" to "நிலையானது",
"Food" to "உணவு",
"Forest Green" to "காட்டு பச்சை",
"Freelance" to "சுயதேவை பணி",
"French" to "பிரஞ்சு",
"Friends" to "நண்பர்கள்",
"From wallet" to "தொடக்கப் பணப்பை",
"Fuel" to "எரிபொருள்",
"Games" to "விளையாட்டுகள்",
"German" to "ஜெர்மன்",
"Gift" to "பரிசு",
"Google account linked" to "கூகிள் கணக்கு இணைக்கப்பட்டது",
"GOOGLE" to "கூகிள்",
"Google backup" to "கூகிள் காப்பு",
"Google backup requested" to "கூகிள் காப்பு கோரப்பட்டது",
"Google backup saved" to "கூகிள் காப்பு சேமிக்கப்பட்டது",
"Google restore finished" to "கூகிள் மீட்டெடுப்பு முடிந்தது",
"Google Drive Backup" to "Google Drive காப்புப் பிரதி",
"Google Drive is not installed. Redirecting to Play Store..." to "Google Drive நிறுவப்படவில்லை. Play Store-க்கு திருப்பி விடப்படுகிறது...",
"Linked Google Account" to "இணைக்கப்பட்ட Google கணக்கு",
"Auto Backup to Google Drive" to "Google Drive இல் தானியங்கி காப்பு",
"Back up app data automatically when leaving the app." to "பயன்பாட்டை விட்டு வெளியேறும்போது பயன்பாட்டு தரவை தானியங்கியாக காப்பு செய்ய.",
"Choose from Device Accounts" to "சாதன கணக்குகளிலிருந்து தேர்ந்தெடுக்கவும்",
"Link Account" to "கணக்கை இணை",
"OR RESTORE YOUR DATA" to "அல்லது தரவை மீட்டெடுக்கவும்",
"Restore from Local Backup" to "உள்ளூர் காப்பிலிருந்து மீட்டெடு",
"Restore from Google Drive" to "Google Drive இலிருந்து மீட்டெடு",
"Change" to "மாற்று",
"Unlink" to "இணைப்பை நீக்கு",
"Link" to "இணை",
"Last backup" to "கடைசி காப்புப் பிரதி",
"You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "உங்களிடம் இன்னும் எந்தப் பணப்பைகளும் இல்லை. உங்கள் முதல் பணப்பையை உருவாக்கவும் அல்லது காப்பிலிருந்து தரவை மீட்டெடுக்கவும்.",
"Greek" to "கிரேக்கம்",
"Groceries" to "மளிகை",
"Health" to "சுகாதாரம்",
"Hebrew" to "எபிரேயம்",
"Hindi" to "இந்தி",
"Home" to "வீடு",
"Household" to "வீட்டு உபயோகம்",
"In" to "உள்",
"INCOME & EXPENSE" to "வருமானம் & செலவு",
"INCOME CATEGORIES" to "வருமான வகைகள்",
"Income" to "வருமானம்",
"Income added" to "வருமானம் சேர்க்கப்பட்டது",
"Interest" to "வட்டி",
"Internet" to "இணையம்",
"Investment" to "முதலீடு",
"Italian" to "இத்தாலியம்",
"Japanese" to "ஜப்பானியம்",
"Korean" to "கொரியன்",
"LANGUAGE" to "மொழி",
"Last 6 months" to "கடந்த 6 மாதங்கள்",
"Lend" to "கடன் கொடுத்தல்",
"Light" to "வெளிர்",
"LOCAL" to "உள்ளூர்",
"Link a Google account first" to "முதலில் கூகிள் கணக்கை இணைக்கவும்",
"LINK GOOGLE ACCOUNT" to "கூகிள் கணக்கை இணை",
"Local backup" to "உள்ளூர் காப்பு",
"Maintenance" to "பராமரிப்பு",
"Malay" to "மலாய்",
"Midnight" to "நள்ளிரவு",
"Misc" to "பலவகை",
"Monthly" to "மாதாந்திர",
"Monthly pay" to "மாதாந்திர ஊதியம்",
"Monthly view" to "மாத காட்சி",
"Movies" to "திரைப்படங்கள்",
"NET AMOUNT" to "நிகர தொகை",
"New categories can have subcategories too." to "புதிய வகைகளிலும் உபவகைகள் இருக்கலாம்.",
"New category" to "புதிய வகை",
"New subcategory" to "புதிய உபவகை",
"Next month" to "அடுத்த மாதம்",
"No activity yet." to "இன்னும் செயல்பாடு இல்லை.",
"No categories yet." to "இன்னும் வகைகள் இல்லை.",
"No data yet. Add transactions to see statistics." to "இன்னும் தரவு இல்லை. புள்ளிவிவரங்களைக் காண பரிவர்த்தனைகளை சேர்ங்கள்.",
"No debt transactions for this filter." to "இந்த வடிக்கட்டலுக்கு கடன் பரிவர்த்தனைகள் இல்லை.",
"No subcategories" to "உபவகைகள் இல்லை",
"No subcategories yet" to "இன்னும் உபவகைகள் இல்லை",
"No subcategories yet." to "இன்னும் உபவகைகள் இல்லை.",
"No subcategory" to "உபவகை இல்லை",
"no conversion needed" to "மாற்றம் தேவையில்லை",
"No Google account linked" to "கூகிள் கணக்கு இணைக்கப்படவில்லை",
"No Google account on this device" to "இந்த சாதனத்தில் கூகிள் கணக்கு இல்லை",
"No transactions on this day." to "இந்த நாளில் பரிவர்த்தனைகள் இல்லை.",
"No transactions yet" to "இன்னும் பரிவர்த்தனைகள் இல்லை",
"No wallets available." to "கிடைக்கக்கூடிய பணப்பைகள் இல்லை.",
"No wallets yet." to "இன்னும் பணப்பைகள் இல்லை.",
"Note" to "குறிப்பு",
"Ocean Blue" to "கடல் நீலம்",
"Orange Pop" to "ஆரஞ்சு பாப்",
"Other" to "மற்றவை",
"Other income" to "இதர வருமானம்",
"Out" to "வெளி",
"OVERVIEW" to "கண்ணோட்டம்",
"Overtime" to "மேலதிக நேரம்",
"OWE & OWED TO YOU" to "நான் கடன்பட்டவை & எனக்கு கடன்பட்டவை",
"Person" to "நபர்",
"Pharmacy" to "மருந்தகம்",
"Phone" to "தொலைபேசி",
"Pick an emoji or add one from your gallery" to "இமோஜி தேர்ந்தெடுக்கவும் அல்லது காட்சியகத்திலிருந்து சேர்க்கவும்",
"Native Place (required)" to "சொந்த ஊர் (கட்டாயம்)",
"Native Place is required." to "சொந்த ஊர் கட்டாயமாகும்.",
"Polish" to "போலிஷ்",
"Portuguese" to "போர்ச்சுகீசி",
"Preferences" to "விருப்பங்கள்",
"Previous month" to "முந்தைய மாதம்",
"Projects" to "திட்டங்கள்",
"Public transit" to "பொதுப் போக்குவரத்து",
"Purple Haze" to "ஊதா மஞ்சள்",
"Recent activity" to "சமீபத்திய செயல்பாடு",
"Record only (no link)" to "பதிவு மட்டும் (இணைப்பு இல்லை)",
"Refund" to "திரும்பப்பெறுதல்",
"Request a backup of your data to Google Drive." to "உங்கள் தரவை Google Drive இல் காப்பு செய்யக் கோருங்கள்.",
"Save the backup file to Google Drive for your linked account." to "இணைக்கப்பட்ட கணக்கிற்கான காப்பு கோப்பை Google Drive இல் சேமிக்கவும்.",
"Choose a backup file from Google Drive to restore your data." to "உங்கள் தரவை மீட்டெடுக்க Google Drive இலிருந்து காப்பு கோப்பைத் தேர்ந்தெடுக்கவும்.",
"Select Google Drive as the location to link this backup to your Google Account." to "இந்த காப்பை உங்கள் கூகிள் கணக்குடன் இணைக்க Google Drive ஐ இடமாகத் தேர்ந்தெடுக்கவும்.",
"Request a restore of your data from Google Drive." to "Google Drive இலிருந்து உங்கள் தரவை மீட்டெடுக்கக் கோருங்கள்.",
"Removes every wallet, transaction and debt. This cannot be undone." to "அனைத்து பணப்பை, பரிவர்த்தனை மற்றும் கடன்களை நீக்கும். இதை மீண்டும் செய்ய முடியாது.",
"Removes the current wallet's transactions and all debts. Wallets are kept." to "தற்போதைய பணப்பையின் பரிவர்த்தனைகள் மற்றும் அனைத்து கடன்களையும் நீக்கும். பணப்பைகள் பாதுகாக்கப்படும்.",
"Rent" to "வாடகை",
"Repay" to "திருப்பிச் செலுத்து",
"Replace current data with a previously saved database." to "தற்போதைய தரவை முன்னர் சேமித்த தரவுத்தளத்துடன் மாற்றவும்.",
"Restaurant" to "உணவகம்",
"RESTORE DB" to "தரவுத்தளம் மீட்டெடு",
"RESTORE FROM GOOGLE" to "கூகிள் இருந்து மீட்டெடு",
"RESTORE FROM GOOGLE DRIVE" to "GOOGLE DRIVE இலிருந்து மீட்டெடு",
"Restore from Google" to "கூகிள் இலிருந்து மீட்டெடு",
"Restore failed" to "மீட்டெடுப்பு தோல்வி",
"Rose Pink" to "ரோஜா இளஞ்சிவப்பு",
"Royalties" to "உரிமைத்தொகை",
"Russian" to "ரஷ்யன்",
"Salary" to "சம்பளம்",
"Sales" to "விற்பனை",
"Same currency" to "ஒரே நாணயம்",
"Same currency · no conversion needed" to "ஒரே நாணயம் · மாற்றம் தேவையில்லை",
"Save" to "சேமி",
"Save the whole app database and all images to a file." to "முழு பயன்பாட்டு தரவுத்தளம் மற்றும் அனைத்து படங்களை ஒரு கோப்பில் சேமிக்கவும்.",
"Scroll for more" to "மேலும் காண சுருட்டவும்",
"See all" to "அனைத்தையும் காண",
"Select category" to "வகை தேர்ந்தெடு",
"Select language" to "மொழி தேர்ந்தெடு",
"Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "பரிவர்த்தனைகள் மற்றும் கடன்கள் நீக்கப்பட வேண்டிய பணப்பையைத் தேர்ந்தெடுக்கவும். பணப்பை பாதுகாக்கப்படும்.",
"Select wallet" to "பணப்பை தேர்ந்தெடு",
"Services" to "சேவைகள்",
"Settings" to "அமைப்புகள்",
"Shopping" to "கொள்முதல்",
"Snacks" to "சிற்றுண்டி",
"Spanish" to "ஸ்பானிஷ்",
"Starting balance" to "தொடக்க இருப்பு",
"STATISTICS" to "புள்ளிவிவரங்கள்",
"Streaming" to "ஸ்ட்ரீமிங்",
"Subcategories" to "உபவகைகள்",
"Subcategory" to "உபவகை",
"Subcategory icon" to "உபவகை ஐகான்",
"Subcategory name" to "உபவகை பெயர்",
"Supermarket" to "சூப்பர் மார்க்கெட்",
"Swedish" to "ஸ்வீடிஷ்",
"System default" to "கணினி இயல்புநிலை",
"Tamil" to "தமிழ்",
"Taxi" to "டாக்ஸி",
"Thai" to "தாய்",
"That name already exists." to "அந்த பெயர் ஏற்கனவே உள்ளது.",
"That subcategory already exists." to "அந்த உபவகை ஏற்கனவே உள்ளது.",
"Theme" to "தீம்",
"Theme for the app." to "பயன்பாட்டிற்கான தீம்.",
"This month" to "இந்த மாதம்",
"This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "இது அனைத்து பணப்பைகள், அவற்றின் பரிவர்த்தனைகள் மற்றும் அனைத்து கடன்களையும் நிரந்தரமாக நீக்கும். இதை மீண்டும் செய்ய முடியாது.",
"This week" to "இந்த வாரம்",
"This year" to "இந்த ஆண்டு",
"To wallet" to "இலக்கு பணப்பை",
"Today" to "இன்று",
"Top categories" to "முதன்மை வகைகள்",
"TOTAL INCOME" to "மொத்த வருமானம்",
"TOTAL SPENT" to "மொத்த செலவு",
"Transaction added" to "பரிவர்த்தனை சேர்க்கப்பட்டது",
"Transaction data cleared" to "பரிவர்த்தனை தரவு அழிக்கப்பட்டது",
"Transaction updated" to "பரிவர்த்தனை புதுப்பிக்கப்பட்டது",
"Transactions" to "பரிவர்த்தனைகள்",
"Transfer" to "மாற்றம்",
"Transfer added" to "மாற்றம் சேர்க்கப்பட்டது",
"Transport" to "போக்குவரத்து",
"Tuition" to "டியூஷன்",
"Turkish" to "துருக்கி",
"Type" to "வகை",
"Ukrainian" to "உக்ரைனியன்",
"Urdu" to "உருது",
"Use" to "பயன்படுத்து",
"Use value" to "மதிப்பைப் பயன்படுத்து",
"Used for new wallets unless you pick another currency." to "வேறு நாணயத்தை தேர்ந்தெடுக்காவிட்டால் புதிய பணப்பைகளுக்கு பயன்படுத்தப்படும்.",
"Utilities" to "பயன்பாடுகள்",
"Vegetables" to "காய்கறிகள்",
"Version" to "பதிப்பு",
"Vietnamese" to "வியட்நாமியம்",
"Wallet" to "பணப்பை",
"Wallet avatar" to "பணப்பை அவதார்",
"Wallet created" to "பணப்பை உருவாக்கப்பட்டது",
"Wallet deleted" to "பணப்பை நீக்கப்பட்டது",
"WALLET MANAGEMENT" to "பணப்பை நிர்வாகம்",
"Wallet Manager" to "பணப்பை மேலாளர்",
"Wallet name" to "பணப்பை பெயர்",
"Wallet updated" to "பணப்பை புதுப்பிக்கப்பட்டது",
"Weekly" to "வாராந்திர",
"Welcome to Wallet Manager" to "பணப்பை மேலாளருக்கு வரவேற்கிறோம்",
"Where your money goes" to "உங்கள் பணம் எங்கு செல்கிறது",
"Yearly" to "வருடாந்திர",
"Yesterday" to "நேற்று",
"You give money that should be returned." to "திருப்பி பெற வேண்டிய பணத்தை நீங்கள் கொடுக்கிறீர்கள்.",
"You pay back money you borrowed." to "நீங்கள் வாங்கிய பணத்தை திருப்பிச் செலுத்துகிறீர்கள்.",
"You receive back money you lent." to "நீங்கள் கொடுத்த பணத்தை திருப்பி பெறுகிறீர்கள்.",
"You receive money and owe it back." to "நீங்கள் பணம் பெற்று அதைத் திருப்பி செலுத்த வேண்டும்.",
"Your data is stored locally on this device." to "உங்கள் தரவு இந்த சாதனத்திலேயே சேமிக்கப்படுகிறது.",
"Your money at a glance" to "உங்கள் பணம் ஒரு பார்வையில்",
"Zoom" to "பெரிதாக்கு"
)

private val HINDI_STRINGS = mapOf(
"ABOUT" to "के बारे में",
"Add" to "जोड़ें",
"Add category" to "श्रेणी जोड़ें",
"Add icon from gallery" to "गैलरी से आइकन जोड़ें",
"Add subcategory" to "उपश्रेणी जोड़ें",
"Add transaction" to "लेन-देन जोड़ें",
"Add your first income or expense to get started." to "शुरू करने के लिए अपनी पहली आय या व्यय जोड़ें।",
"All persons" to "सभी व्यक्ति",
"All time" to "सभी समय",
"All transactions" to "सभी लेन-देन",
"All wallets cleared" to "सभी वॉलेट साफ़ कर दिए गए",
"APPEARANCE" to "उपस्थिति",
"Apartment" to "अपार्टमेंट",
"Avatar background color" to "अवतार पृष्ठभूमि रंग",
"Back" to "वापस",
"BACK UP NOW" to "अभी बैकअप करें",
"BACK UP TO GOOGLE DRIVE" to "GOOGLE DRIVE पर बैकअप करें",
"AUTO BACKUP" to "स्वतः बैकअप",
"Back up to Drive automatically when you leave the app." to "ऐप छोड़ने पर Drive पर स्वतः बैकअप करें।",
"Back up app data to your Google Account" to "ऐप डेटा का आपके Google खाते में स्वतः बैकअप",
"BACKUP" to "बैकअप",
"Backup and restore the full database, including icons and avatars" to "आइकन और अवतारों सहित पूरे डेटाबेस का बैकअप लें और पुनर्स्थापित करें",
"BACKUP DB" to "डेटाबेस बैकअप",
"Backup failed" to "बैकअप विफल रहा",
"Bills" to "बिल",
"Books" to "पुस्तकें",
"Bonus" to "बोनस",
"Borrow" to "उधार लें",
"Business" to "व्यवसाय",
"CATEGORY MANAGEMENT" to "श्रेणी प्रबंधन",
"Category" to "श्रेणी",
"Category name" to "श्रेणी का नाम",
"Calendar" to "कैलेंडर",
"Cancel" to "रद्द करें",
"Cashback" to "कैशबैक",
"Choose a category." to "एक श्रेणी चुनें।",
"Choose your preferred language." to "अपनी पसंदीदा भाषा चुनें।",
"Choose the Google account used for backup and restore." to "बैकअप और पुनर्स्थापना के लिए Google खाता चुनें।",
"CLEAR ALL WALLETS" to "सभी वॉलेट साफ़ करें",
"CLEAR DATA" to "डेटा साफ़ करें",
"CLEAR TRANSACTION DATA" to "लेन-देन डेटा साफ़ करें",
"Clear all" to "सब साफ़ करें",
"Clear all wallets?" to "सभी वॉलेट साफ़ करें?",
"Clear data" to "डेटा साफ़ करें",
"Clear transaction data" to "लेन-देन डेटा साफ़ करें",
"Clear transactions or remove all wallets" to "लेन-देन साफ़ करें या सभी वॉलेट हटाएं",
"Close" to "बंद करें",
"Clothes" to "कपड़े",
"Coffee" to "कॉफी",
"Collect" to "वसूल करें",
"Consulting" to "परामर्श",
"Contact No. (optional)" to "संपर्क नंबर (वैकल्पिक)",
"Courses" to "कोर्स",
"Create" to "बनाएं",
"Create a new income or expense category" to "एक नई आय या व्यय श्रेणी बनाएं",
"Create a wallet first." to "पहले एक वॉलेट बनाएं।",
"Create category" to "श्रेणी बनाएं",
"Create subcategory" to "उपश्रेणी बनाएं",
"Create wallet" to "वॉलेट बनाएं",
"Create your first wallet" to "अपना पहला वॉलेट बनाएं",
"Crop icon" to "आइकन क्रॉप करें",
"Crypto" to "क्रिप्टो",
"CSV exported" to "CSV निर्यात किया गया",
"Currency" to "मुद्रा",
"Daily" to "दैनिक",
"Dark" to "डार्क",
"Database backup saved" to "डेटाबेस बैकअप सहेजा गया",
"Database restored" to "डेटाबेस पुनर्स्थापित किया गया",
"Date" to "दिनांक",
"Date & time" to "दिनांक और समय",
"Debt" to "ऋण",
"Debts" to "ऋण",
"Debt transaction" to "ऋण लेन-देन",
"DEFAULT CURRENCY" to "डिफ़ॉल्ट मुद्रा",
"Delete" to "हटाएं",
"Delete debt" to "ऋण हटाएं",
"Delete wallet" to "वॉलेट हटाएं",
"Delete wallet?" to "वॉलेट हटाएं?",
"Description (required)" to "विवरण (आवश्यक)",
"Description is required." to "विवरण आवश्यक है।",
"Destination amount" to "लक्ष्य राशि",
"Dividends" to "लाभांश",
"Doctor" to "डॉक्टर",
"Do you want to close Wallet Manager?" to "क्या आप वॉलेट मैनेजर को बंद करना चाहते हैं?",
"Edit" to "संपादित करें",
"Edit category" to "श्रेणी संपादित करें",
"Edit debt" to "ऋण संपादित करें",
"Edit subcategory" to "उपश्रेणी संपादित करें",
"Edit transaction" to "लेन-देन संपादित करें",
"Edit wallet" to "वॉलेट संपादित करें",
"Education" to "शिक्षा",
"Electricity" to "बिजली",
"Electronics" to "इलेक्ट्रॉनिक्स",
"English" to "अंग्रेज़ी",
"Tamil" to "तमिल",
"Hindi" to "हिंदी",
"Enter a name." to "नाम दर्ज करें।",
"Enter a valid amount greater than 0." to "0 से अधिक मान्य राशि दर्ज करें।",
"Enter a valid amount." to "मान्य राशि दर्ज करें।",
"Enter a valid exchange rate." to "मान्य विनिमय दर दर्ज करें।",
"Enter a valid starting balance." to "मान्य शुरुआती शेष राशि दर्ज करें।",
"Enter a wallet name." to "वॉलेट का नाम दर्ज करें।",
"Entertainment" to "मनोरंजन",
"Excel exported" to "Excel निर्यात किया गया",
"Exchange rate" to "विनिमय दर",
"Exit" to "बाहर निकलें",
"Exit app?" to "ऐप से बाहर निकलें?",
"Expense" to "व्यय",
"Expense added" to "व्यय जोड़ा गया",
"EXPENSE CATEGORIES" to "व्यय श्रेणियां",
"Expenses" to "व्यय",
"Export" to "निर्यात",
"EXPORT CSV" to "CSV निर्यात करें",
"EXPORT EXCEL" to "EXCEL निर्यात करें",
"Export failed" to "निर्यात विफल रहा",
"Export transactions to Excel or CSV" to "लेन-देन को Excel या CSV में निर्यात करें",
"Family" to "परिवार",
"Fees" to "शुल्क",
"Fitness" to "फिटनेस",
"Fixed" to "स्थिर",
"Food" to "भोजन",
"Forest Green" to "फॉरेस्ट ग्रीन",
"Freelance" to "फ्रीलांस",
"Friends" to "मित्र",
"From wallet" to "वॉलेट से",
"Fuel" to "ईंधन",
"Games" to "गेम्स",
"Gift" to "उपहार",
"Google account linked" to "Google खाता लिंक हो गया",
"GOOGLE" to "गूगल",
"Google backup" to "गूगल बैकअप",
"Google backup requested" to "गूगल बैकअप अनुरोधित",
"Google backup saved" to "गूगल बैकअप सहेजा गया",
"Google restore finished" to "गूगल पुनर्स्थापना पूरी हुई",
"Google Drive Backup" to "Google Drive बैकअप",
"Linked Google Account" to "लिंक किया गया Google खाता",
"Auto Backup to Google Drive" to "Google Drive पर स्वतः बैकअप",
"Back up app data automatically when leaving the app." to "ऐप छोड़ने पर ऐप डेटा का स्वतः बैकअप लें।",
"Choose from Device Accounts" to "डिवाइस खातों से चुनें",
"Link Account" to "खाता लिंक करें",
"OR RESTORE YOUR DATA" to "या अपना डेटा पुनर्स्थापित करें",
"Restore from Local Backup" to "स्थानीय बैकअप से पुनर्स्थापित करें",
"Restore from Google Drive" to "Google Drive से पुनर्स्थापित करें",
"Google Drive is not installed. Redirecting to Play Store..." to "Google Drive इंस्टॉल नहीं है। Play Store पर रीडायरेक्ट किया जा रहा है...",
"Change" to "बदलें",
"Unlink" to "अनलिंक करें",
"Link" to "लिंक करें",
"Last backup" to "अंतिम बैकअप",
"You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "आपके पास अभी कोई वॉलेट नहीं है। अपना पहला वॉलेट बनाएं या बैकअप से डेटा पुनर्स्थापित करें।",
"Groceries" to "किराना",
"Health" to "स्वास्थ्य",
"Home" to "घर",
"Household" to "घरेलू",
"In" to "आवक",
"INCOME & EXPENSE" to "आय और व्यय",
"INCOME CATEGORIES" to "आय श्रेणियां",
"Income" to "आय",
"Income added" to "आय जोड़ी गई",
"Interest" to "ब्याज",
"Internet" to "इंटरनेट",
"Investment" to "निवेश",
"LANGUAGE" to "भाषा",
"Last 6 months" to "पिछले 6 महीने",
"Lend" to "उधार दें",
"Light" to "लाइट",
"LOCAL" to "स्थानीय",
"Link a Google account first" to "पहले Google खाता लिंक करें",
"LINK GOOGLE ACCOUNT" to "GOOGLE खाता लिंक करें",
"Local backup" to "स्थानीय बैकअप",
"Maintenance" to "रखरखाव",
"Midnight" to "मिडनाइट",
"Misc" to "विविध",
"Monthly" to "मासिक",
"Monthly pay" to "मासिक वेतन",
"Monthly view" to "मासिक दृश्य",
"Movies" to "फिल्में",
"NET AMOUNT" to "शुद्ध राशि",
"New categories can have subcategories too." to "नई श्रेणियों में उपश्रेणियां भी हो सकती हैं।",
"New category" to "नई श्रेणी",
"New subcategory" to "नई उपश्रेणी",
"Next month" to "अगला महीना",
"No activity yet." to "अभी तक कोई गतिविधि नहीं।",
"No categories yet." to "अभी तक कोई श्रेणी नहीं।",
"No data yet. Add transactions to see statistics." to "अभी तक कोई डेटा नहीं। आंकड़े देखने के लिए लेन-देन जोड़ें।",
"No debt transactions for this filter." to "इस फ़िल्टर के लिए कोई ऋण लेन-देन नहीं।",
"No subcategories" to "कोई उपश्रेणी नहीं",
"No subcategories yet" to "अभी तक कोई उपश्रेणी नहीं",
"No subcategories yet." to "अभी तक कोई उपश्रेणी नहीं।",
"No subcategory" to "कोई उपश्रेणी नहीं",
"no conversion needed" to "रूपांतरण की आवश्यकता नहीं",
"No Google account linked" to "कोई Google खाता लिंक नहीं है",
"No Google account on this device" to "इस डिवाइस पर कोई Google खाता नहीं है",
"No transactions on this day." to "इस दिन कोई लेन-देन नहीं।",
"No transactions yet" to "अभी तक कोई लेन-देन नहीं",
"No wallets available." to "कोई वॉलेट उपलब्ध नहीं।",
"No wallets yet." to "अभी तक कोई वॉलेट नहीं।",
"Note" to "नोट",
"Ocean Blue" to "ओशन ब्लू",
"Orange Pop" to "ऑरेंज पॉप",
"Other" to "अन्य",
"Other income" to "अन्य आय",
"Out" to "जावक",
"OVERVIEW" to "अवलोकन",
"Overtime" to "ओवरटाइम",
"OWE & OWED TO YOU" to "देना और लेना",
"Person" to "व्यक्ति",
"Pharmacy" to "फार्मेसी",
"Phone" to "फोन",
"Pick an emoji or add one from your gallery" to "इमोजी चुनें या गैलरी से जोड़ें",
"Native Place (required)" to "मूल स्थान (आवश्यक)",
"Native Place is required." to "मूल स्थान आवश्यक है।",
"Preferences" to "प्राथमिकताएं",
"Previous month" to "पिछला महीना",
"Projects" to "प्रोजेक्ट्स",
"Public transit" to "सार्वजनिक परिवहन",
"Purple Haze" to "पर्पल हेज़",
"Recent activity" to "हाल की गतिविधि",
"Record only (no link)" to "केवल रिकॉर्ड (कोई लिंक नहीं)",
"Refund" to "रिफंड",
"Request a backup of your data to Google Drive." to "अपने डेटा का Google Drive पर बैकअप अनुरोधित करें।",
"Save the backup file to Google Drive for your linked account." to "अपने लिंक किए गए खाते के लिए बैकअप फ़ाइल Google Drive पर सहेजें।",
"Choose a backup file from Google Drive to restore your data." to "अपना डेटा पुनर्स्थापित करने के लिए Google Drive से बैकअप फ़ाइल चुनें।",
"Select Google Drive as the location to link this backup to your Google Account." to "इस बैकअप को अपने Google खाते से लिंक करने के लिए Google Drive को स्थान चुनें।",
"Request a restore of your data from Google Drive." to "Google Drive से अपना डेटा पुनर्स्थापित करने का अनुरोध करें।",
"Removes every wallet, transaction and debt. This cannot be undone." to "सभी वॉलेट, लेन-देन और ऋण हटाता है। इसे पूर्ववत नहीं किया जा सकता।",
"Removes the current wallet's transactions and all debts. Wallets are kept." to "वर्तमान वॉलेट के लेन-देन और सभी ऋण हटाता है। वॉलेट रखे जाते हैं।",
"Rent" to "किराया",
"Repay" to "पुनर्भुगतान करें",
"Replace current data with a previously saved database." to "वर्तमान डेटा को पहले सहेजे गए डेटाबेस से बदलें।",
"Restaurant" to "रेस्तरां",
"RESTORE DB" to "डेटाबेस पुनर्स्थापित करें",
"RESTORE FROM GOOGLE" to "Google से पुनर्स्थापित करें",
"RESTORE FROM GOOGLE DRIVE" to "GOOGLE DRIVE से पुनर्स्थापित करें",
"Restore from Google" to "Google से पुनर्स्थापित करें",
"Restore failed" to "पुनर्प्राप्ति विफल रही",
"Rose Pink" to "रोज़ पिंक",
"Royalties" to "रॉयल्टी",
"Salary" to "वेतन",
"Sales" to "बिक्री",
"Same currency" to "समान मुद्रा",
"Same currency · no conversion needed" to "समान मुद्रा · रूपांतरण की आवश्यकता नहीं",
"Save" to "सहेजें",
"Save the whole app database and all images to a file." to "पूरे ऐप डेटाबेस और सभी छवियों को एक फ़ाइल में सहेजें।",
"Scroll for more" to "और देखने के लिए स्क्रॉल करें",
"See all" to "सभी देखें",
"Select category" to "श्रेणी चुनें",
"Select language" to "भाषा चुनें",
"Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "वह वॉलेट चुनें जिसके लेन-देन और ऋण हटाए जाएंगे। वॉलेट रखा जाएगा।",
"Select wallet" to "वॉलेट चुनें",
"Services" to "सेवाएं",
"Settings" to "सेटिंग्स",
"Shopping" to "खरीदारी",
"Snacks" to "स्नैक्स",
"Starting balance" to "शुरुआती शेष राशि",
"STATISTICS" to "आंकड़े",
"Streaming" to "स्ट्रीमिंग",
"Subcategories" to "उपश्रेणियां",
"Subcategory" to "उपश्रेणी",
"Subcategory icon" to "उपश्रेणी आइकन",
"Subcategory name" to "उपश्रेणी का नाम",
"Supermarket" to "सुपरमार्केट",
"System default" to "सिस्टम डिफ़ॉल्ट",
"Taxi" to "टैक्सी",
"That name already exists." to "वह नाम पहले से मौजूद है।",
"That subcategory already exists." to "वह उपश्रेणी पहले से मौजूद है।",
"Theme" to "थीम",
"Theme for the app." to "ऐप के लिए थीम।",
"This month" to "इस महीने",
"This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "यह सभी वॉलेट, उनके लेन-देन और सभी ऋण स्थायी रूप से हटा देता है। इसे पूर्ववत नहीं किया जा सकता।",
"This week" to "इस सप्ताह",
"This year" to "इस वर्ष",
"To wallet" to "वॉलेट में",
"Today" to "आज",
"Top categories" to "शीर्ष श्रेणियां",
"TOTAL INCOME" to "कुल आय",
"TOTAL SPENT" to "कुल खर्च",
"Transaction added" to "लेन-देन जोड़ा गया",
"Transaction data cleared" to "लेन-देन डेटा साफ़ किया गया",
"Transaction updated" to "लेन-देन अद्यतन किया गया",
"Transactions" to "लेन-देन",
"Transfer" to "स्थानांतरण",
"Transfer added" to "स्थानांतरण जोड़ा गया",
"Transport" to "परिवहन",
"Tuition" to "ट्यूशन",
"Type" to "प्रकार",
"Use" to "उपयोग करें",
"Use value" to "मान का उपयोग करें",
"Used for new wallets unless you pick another currency." to "जब तक आप दूसरी मुद्रा नहीं चुनते, नए वॉलेट के लिए उपयोग किया जाता है।",
"Utilities" to "उपयोगिताएं",
"Vegetables" to "सब्जियां",
"Version" to "संस्करण",
"Wallet" to "वॉलेट",
"Wallet avatar" to "वॉलेट अवतार",
"Wallet created" to "वॉलेट बनाया गया",
"Wallet deleted" to "वॉलेट हटाया गया",
"WALLET MANAGEMENT" to "वॉलेट प्रबंधन",
"Wallet Manager" to "वॉलेट मैनेजर",
"Wallet name" to "वॉलेट नाम",
"Wallet updated" to "वॉलेट अद्यतन किया गया",
"Weekly" to "साप्ताहिक",
"Welcome to Wallet Manager" to "वॉलेट मैनेजर में आपका स्वागत है",
"Where your money goes" to "आपका पैसा कहां जाता है",
"Yearly" to "वार्षिक",
"Yesterday" to "कल",
"You give money that should be returned." to "आप वह पैसा देते हैं जो वापस किया जाना चाहिए।",
"You pay back money you borrowed." to "आप अपना लिया हुआ उधार चुकाते हैं।",
"You receive back money you lent." to "आप दिया हुआ उधार वापस पाते हैं।",
"You receive money and owe it back." to "आप पैसा प्राप्त करते हैं और इसे वापस करना होता है।",
"Your data is stored locally on this device." to "आपका डेटा इस डिवाइस पर स्थानीय रूप से संग्रहीत है।",
"Your money at a glance" to "आपका पैसा एक नज़र में",
"Zoom" to "ज़ूम"
)

private fun translateText(text: String, language: String): String {
if (language == "en") return text
if (text.isBlank()) return text

val stringMap = when (language) {
"ta" -> TAMIL_STRINGS
"hi" -> HINDI_STRINGS
else -> return text
}

stringMap[text]?.let { return it }

val lower = text.lowercase()
val caseMatch = stringMap.entries.firstOrNull { (key, _) -> key.lowercase() == lower }?.value
caseMatch?.let { return it }

if (text.contains(" · ")) {
val parts = text.split(" · ")
return parts.joinToString(" · ") { translateText(it.trim(), language) }
}

return when (language) {
"ta" -> when {
text.startsWith("Amount (") -> "தொகை (" + text.removePrefix("Amount (")
text.startsWith("Starting balance (") -> "தொடக்க இருப்பு (" + text.removePrefix("Starting balance (")
text.startsWith("Destination amount (") -> "இலக்கு தொகை (" + text.removePrefix("Destination amount (")
text.startsWith("Owe: ") -> "கடன்பட்டது: " + text.removePrefix("Owe: ")
text.startsWith("Owed to you: ") -> "எனக்கு கடன்பட்டது: " + text.removePrefix("Owed to you: ")
text.startsWith("Transfer: ") -> "மாற்றம்: " + text.removePrefix("Transfer: ")
text.startsWith("Icon background color: ") -> "ஐகான் பின்னணி நிறம்: " + text.removePrefix("Icon background color: ")
text.startsWith("Rate: 1 ") -> "விகிதம்: 1 " + text.removePrefix("Rate: 1 ")
text.startsWith("Rate: ") -> "விகிதம்: " + text.removePrefix("Rate: ")
text.startsWith("Link to ") -> "இணைப்பு: " + text.removePrefix("Link to ")
text.startsWith("Today · ") -> "இன்று · " + text.removePrefix("Today · ")
text.startsWith("Yesterday · ") -> "நேற்று · " + text.removePrefix("Yesterday · ")
text.startsWith("+ ") -> "+ " + translateText(text.removePrefix("+ "), language)
text.startsWith("Clear ") && text.endsWith("?") -> {
val name = text.removePrefix("Clear ").removeSuffix("?")
"$name-ஐ அழிக்கவா?"
}
text.startsWith("This removes \"") && text.endsWith("\" and all of its transactions.") -> {
val name = text.substringAfter("This removes \"").substringBefore("\" and all of its transactions.")
"இது \"$name\" மற்றும் அதன் அனைத்து பரிவர்த்தனைகளையும் நீக்கும்."
}
text.startsWith("This permanently deletes all transactions of \"") -> {
val name = text.substringAfter("This permanently deletes all transactions of \"").substringBefore("\" and all debts")
"இது \"$name\"-ன் அனைத்து பரிவர்த்தனைகள் மற்றும் கடன்களை நிரந்தரமாக நீக்கும். பணப்பை பாதுகாக்கப்படும்."
}
else -> text
}
"hi" -> when {
text.startsWith("Amount (") -> "राशि (" + text.removePrefix("Amount (")
text.startsWith("Starting balance (") -> "शुरुआती शेष (" + text.removePrefix("Starting balance (")
text.startsWith("Destination amount (") -> "लक्ष्य राशि (" + text.removePrefix("Destination amount (")
text.startsWith("Owe: ") -> "देना: " + text.removePrefix("Owe: ")
text.startsWith("Owed to you: ") -> "लेना: " + text.removePrefix("Owed to you: ")
text.startsWith("Transfer: ") -> "स्थानांतरण: " + text.removePrefix("Transfer: ")
text.startsWith("Icon background color: ") -> "आइकन पृष्ठभूमि रंग: " + text.removePrefix("Icon background color: ")
text.startsWith("Rate: 1 ") -> "दर: 1 " + text.removePrefix("Rate: 1 ")
text.startsWith("Rate: ") -> "दर: " + text.removePrefix("Rate: ")
text.startsWith("Link to ") -> "लिंक करें: " + text.removePrefix("Link to ")
text.startsWith("Today · ") -> "आज · " + text.removePrefix("Today · ")
text.startsWith("Yesterday · ") -> "कल · " + text.removePrefix("Yesterday · ")
text.startsWith("+ ") -> "+ " + translateText(text.removePrefix("+ "), language)
text.startsWith("Clear ") && text.endsWith("?") -> {
val name = text.removePrefix("Clear ").removeSuffix("?")
"क्या $name साफ़ करें?"
}
text.startsWith("This removes \"") && text.endsWith("\" and all of its transactions.") -> {
val name = text.substringAfter("This removes \"").substringBefore("\" and all of its transactions.")
"यह \"$name\" और इसके सभी लेन-देन हटाता है।"
}
text.startsWith("This permanently deletes all transactions of \"") -> {
val name = text.substringAfter("This permanently deletes all transactions of \"").substringBefore("\" and all debts")
"यह \"$name\" के सभी लेन-देन और ऋण स्थायी रूप से हटा देता है। वॉलेट रखा जाएगा।"
}
else -> text
}
else -> text
}
}

@Composable
private fun Text(
text: String,
modifier: Modifier = Modifier,
color: Color = Color.Unspecified,
fontSize: TextUnit = TextUnit.Unspecified,
fontStyle: FontStyle? = null,
fontWeight: FontWeight? = null,
fontFamily: FontFamily? = null,
letterSpacing: TextUnit = TextUnit.Unspecified,
textDecoration: TextDecoration? = null,
textAlign: TextAlign? = null,
lineHeight: TextUnit = TextUnit.Unspecified,
overflow: TextOverflow = TextOverflow.Clip,
softWrap: Boolean = true,
maxLines: Int = Int.MAX_VALUE,
minLines: Int = 1,
onTextLayout: (TextLayoutResult) -> Unit = {},
style: TextStyle = LocalTextStyle.current
) {
val language = LocalLanguageCode.current
androidx.compose.material3.Text(
text = translateText(text, language),
modifier = modifier,
color = color,
fontSize = fontSize,
fontStyle = fontStyle,
fontWeight = fontWeight,
fontFamily = fontFamily,
letterSpacing = letterSpacing,
textDecoration = textDecoration,
textAlign = textAlign,
lineHeight = lineHeight,
overflow = overflow,
softWrap = softWrap,
maxLines = maxLines,
minLines = minLines,
onTextLayout = onTextLayout,
style = style
)
}

private val CURRENCY_SYMBOLS = mapOf(    "USD" to "$",    "EUR" to "\u20AC",    "GBP" to "\u00A3",    "INR" to "\u20B9",    "JPY" to "\u00A5",    "AUD" to "A$",    "CAD" to "C$",    "CNY" to "\u00A5",    "CHF" to "CHF ",    "SGD" to "S$",    "AED" to "AED ",    "BRL" to "R$",    "ZAR" to "R ",    "SEK" to "kr ",    "NZD" to "NZ$",    "KRW" to "\u20A9",    "MXN" to "MX$",    "IDR" to "Rp ",    "TRY" to "\u20BA",    "RUB" to "\u20BD")
private fun money(amount: Double, currency: String): String {
val symbol = CURRENCY_SYMBOLS[currency] ?: "$currency "    
val text = String.format(Locale.US, "%,.2f", abs(amount))
return if (amount < 0) "-$symbol$text" else "$symbol$text"}
private fun signedMoney(amount: Double, currency: String, income: Boolean): String {
val symbol = CURRENCY_SYMBOLS[currency] ?: "$currency "    
return (if (income) "+" else "-") + symbol + String.format(Locale.US, "%,.2f", amount)}
// Simple in-built calculator: "100+50*2" becomes "200" as the user types.
private class AmountExpressionParser(private val text: String) {    
private var pos = 0    
fun evaluate(): Double {
val value = sum()
if (pos != text.length) throw IllegalArgumentException("Trailing input")
return value    }
private fun sum(): Double {
var value = product()
while (pos < text.length && (text[pos] == '+' || text[pos] == '-')) {
val op = text[pos++]            
val right = product()            
value = if (op == '+') value + right else value - right        }
return value    }
private fun product(): Double {
var value = unary()
while (pos < text.length && (text[pos] == '*' || text[pos] == '/')) {
val op = text[pos++]            
val right = unary()            
value = if (op == '*') value * right else {
if (right == 0.0) throw IllegalArgumentException("Divide by zero")                
value / right            }        }
return value    }
private fun unary(): Double {
if (pos < text.length && text[pos] == '-') { pos++
return -unary() }
if (pos < text.length && text[pos] == '+') { pos++
return unary() }
return atom()    }
private fun atom(): Double {
if (pos < text.length && text[pos] == '(') {            
pos++            
val value = sum()
if (pos >= text.length || text[pos] != ')') throw IllegalArgumentException("Missing parenthesis")            
pos++            
return value        }
val start = pos        
while (pos < text.length && (text[pos].isDigit() || text[pos] == '.')) pos++        
if (start == pos) throw IllegalArgumentException("Expected number")
return text.substring(start, pos).toDoubleOrNull() ?: throw IllegalArgumentException("Bad number")    }}
private fun normalizeAmountInput(input: String): String {
val cleaned = input.trim().replace(',', '.').replace(" ", "").trimEnd('=')
if (cleaned.isBlank())
return ""    
if (cleaned.none { it in "+-*/()" })
return cleaned    
if (cleaned.lastOrNull()?.isDigit() != true)
return cleaned    
return runCatching {
val value = AmountExpressionParser(cleaned).evaluate()
if (value.isFinite() && value >= 0.0) {
if (value == value.toLong().toDouble()) value.toLong().toString()
else String.format(Locale.US, "%.4f", value).trimEnd('0').trimEnd('.')        }
else cleaned    }.getOrDefault(cleaned)}
private fun formatCalculated(value: Double): String {
if (!value.isFinite() || value < 0.0) return ""
val text = String.format(Locale.US, "%.6f", value).trimEnd('0').trimEnd('.')
return if (text.isEmpty() || text == "-0") "0" else text
}
private fun capitalizeWords(value: String): String =
value.trim().split(Regex("\\s+")).asSequence().filter { it.isNotBlank() }.joinToString(" ") { word ->
word.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }
}
private fun capitalizeFirst(value: String): String =
value.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }
@Composable
private fun CalcKey(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
val isOperator = label in listOf("+", "-", "*", "/", "(", ")")
Box(        
modifier = modifier            .clip(RoundedCornerShape(12.dp))            .background(if (isOperator) Accent.copy(alpha = 0.18f)
else Field)            .border(1.dp, Line, RoundedCornerShape(12.dp))            .clickable(onClick = onClick)            .padding(vertical = 12.dp),        
contentAlignment = Alignment.Center    ) {
Text(            
label,            
color = if (isOperator) Accent else Ink,            
fontSize = 16.sp,            
fontWeight = FontWeight.Bold        )    }}
@Composable
private fun CalculatorDialog(    
title: String,    
value: String,    
onValueChange: (String) -> Unit,    
onDismiss: () -> Unit) {
var current by remember { mutableStateOf(value) }
Dialog(onDismissRequest = onDismiss) {
Surface(            
shape = RoundedCornerShape(20.dp),            
color = SurfaceWhite,            
tonalElevation = 6.dp        ) {
Column(                
modifier = Modifier.padding(16.dp),                
verticalArrangement = Arrangement.spacedBy(8.dp)            ) {
Text(title, fontWeight = FontWeight.Bold)
OutlinedTextField(                    
value = current,                    
onValueChange = {},                    
readOnly = true,                    
singleLine = true,                    
modifier = Modifier.fillMaxWidth()                )
val rows = listOf(                    
listOf("7", "8", "9", "/", "C"),                    
listOf("4", "5", "6", "*", "("),                    
listOf("1", "2", "3", "-", ")"),                    
listOf("0", ".", "=", "+", "\u232B")                )                
rows.forEach { row ->                    
Row(                        
modifier = Modifier.fillMaxWidth(),                        
horizontalArrangement = Arrangement.spacedBy(6.dp)                    ) {                        
row.forEach { key ->
CalcKey(                                
label = key,                                
modifier = Modifier.weight(1f),                                
onClick = {                                    
current = when (key) {                                        "C" -> ""                                        "\u232B" -> current.dropLast(1)
"=" -> normalizeAmountInput(current)
else -> current + key                                    }                                }                            )                        }                    }                }
Row(                    
modifier = Modifier.fillMaxWidth(),                    
horizontalArrangement = Arrangement.spacedBy(8.dp)                ) {
TextButton(                        
modifier = Modifier.weight(1f),                        
onClick = onDismiss                    ) {
Text("Cancel", color = Muted) }
Button(                        
modifier = Modifier.weight(1f),                        
onClick = {                            
onValueChange(normalizeAmountInput(current))                            
onDismiss()                        }                    ) {
Text("Use value") }                }            }        }    }}
private fun periodStart(mode: FilterMode): Long {
if (mode == FilterMode.ALL)
return 0L    
val cal = Calendar.getInstance()
when (mode) {
FilterMode.DAILY -> {            
cal[Calendar.HOUR_OF_DAY] = 0            
cal[Calendar.MINUTE] = 0            
cal[Calendar.SECOND] = 0            
cal[Calendar.MILLISECOND] = 0        }
FilterMode.WEEKLY -> {            
cal[Calendar.DAY_OF_WEEK] = cal.firstDayOfWeek            
cal[Calendar.HOUR_OF_DAY] = 0            
cal[Calendar.MINUTE] = 0            
cal[Calendar.SECOND] = 0            
cal[Calendar.MILLISECOND] = 0        }
FilterMode.MONTHLY -> {            
cal[Calendar.DAY_OF_MONTH] = 1            
cal[Calendar.HOUR_OF_DAY] = 0            
cal[Calendar.MINUTE] = 0            
cal[Calendar.SECOND] = 0            
cal[Calendar.MILLISECOND] = 0        }
FilterMode.YEARLY -> {            
cal[Calendar.DAY_OF_YEAR] = 1            
cal[Calendar.HOUR_OF_DAY] = 0            
cal[Calendar.MINUTE] = 0            
cal[Calendar.SECOND] = 0            
cal[Calendar.MILLISECOND] = 0        }
FilterMode.ALL -> return 0L    }
return cal.timeInMillis}
private fun periodLabel(mode: FilterMode): String = when (mode) {

FilterMode.ALL -> "All time"

FilterMode.DAILY -> "Today"

FilterMode.WEEKLY -> "This week"

FilterMode.MONTHLY -> "This month"

FilterMode.YEARLY -> "This year"
}
private fun dayFormat() = SimpleDateFormat("EEEE, MMM d", Locale.getDefault())
private fun monthYearFormat() = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
private fun shortMonthFormat() = SimpleDateFormat("MMM", Locale.getDefault())
private fun friendlyDay(millis: Long): String {
val target = Calendar.getInstance().apply { timeInMillis = millis }
val now = Calendar.getInstance()
val sameYear = target[Calendar.YEAR] == now[Calendar.YEAR]
val sameDay = sameYear && target[Calendar.DAY_OF_YEAR] == now[Calendar.DAY_OF_YEAR]
if (sameDay)
return "Today \u00B7 " + dayFormat().format(Date(millis))
val yesterday = (now.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -1) }
val isYesterday = sameYear && target.get(Calendar.DAY_OF_YEAR) == yesterday.get(Calendar.DAY_OF_YEAR)
if (isYesterday)
return "Yesterday \u00B7 " + dayFormat().format(Date(millis))
return dayFormat().format(Date(millis))}
private fun dayOfMonth(millis: Long): Int =    
Calendar.getInstance().apply { timeInMillis = millis }.get(Calendar.DAY_OF_MONTH)
// ---------------------------------------------------------------------------// ViewModel// ---------------------------------------------------------------------------
private class WalletViewModel(private val prefs: SharedPreferences) : ViewModel() {
val wallets = mutableStateListOf<Wallet>()
val transactions = mutableStateListOf<Tx>()
val categories = mutableStateListOf<CategoryGroup>()
val debts = mutableStateListOf<Debt>()
var currency by mutableStateOf("AED")
private set    
var selectedWalletId by mutableStateOf<String?>(null)
var themeMode by mutableStateOf(ThemeMode.SYSTEM)
private set
var languageCode by mutableStateOf("en")
private set
var linkedGoogleAccount by mutableStateOf<String?>(null)
private set
var autoBackupEnabled by mutableStateOf(false)
private set
var lastAutoBackupTime by mutableStateOf(0L)
private set
init {        
load()
if (selectedWalletId == null || wallets.none { it.id == selectedWalletId }) {            
selectedWalletId = wallets.firstOrNull()?.id        }        
ensureSystemCategories()    }
fun reload() {
wallets.clear()
transactions.clear()
categories.clear()
debts.clear()
load()
if (selectedWalletId == null || wallets.none { it.id == selectedWalletId }) {
selectedWalletId = wallets.firstOrNull()?.id
}
ensureSystemCategories()
}
fun setGoogleAccount(email: String?) {
linkedGoogleAccount = email
prefs.edit {
if (email != null) putString("google_account", email) else remove("google_account")
}
}
fun setAutoBackup(enabled: Boolean) {
autoBackupEnabled = enabled
prefs.edit { putBoolean("auto_backup_enabled", enabled) }
}
fun updateLastAutoBackupTime(time: Long = System.currentTimeMillis()) {
lastAutoBackupTime = time
prefs.edit { putLong("last_auto_backup_time", time) }
}
fun triggerAutoBackupIfEnabled(context: Context) {
if (autoBackupEnabled && !linkedGoogleAccount.isNullOrBlank()) {
runCatching {
val autoBackupFile = java.io.File(context.filesDir, "google_auto_backup.db")
BackupManager.backupToUri(context, android.net.Uri.fromFile(autoBackupFile))
updateLastAutoBackupTime()
}
}
}
private fun ensureSystemCategories() {
val removed = categories.removeAll { it.name == "Debt" || it.name == "Transfer" }
if (removed) save()
}
private fun load() {        
currency = prefs.getString("currency", "AED") ?: "AED"        
runCatching {
val walletArray = JSONArray(prefs.getString("wallets", "[]") ?: "[]")
for (i in 0 until walletArray.length()) {
val obj = walletArray.getJSONObject(i)                
wallets.add(
Wallet(                        
id = obj.getString("id"),                        
name = obj.getString("name"),                        
initialBalance = obj.optDouble("initial", 0.0),                        
currency = obj.optString("currency", currency),                        
icon = obj.optString("icon", ""),                        
color = obj.optInt("color", 0)                    )                )            }        }        
runCatching {
val txArray = JSONArray(prefs.getString("transactions", "[]") ?: "[]")
for (i in 0 until txArray.length()) {
val obj = txArray.getJSONObject(i)                
transactions.add(
Tx(                        
id = obj.getString("id"),                        
walletId = obj.getString("wallet"),                        
income = obj.optBoolean("income", false),                        
amount = obj.optDouble("amount", 0.0),                        
category = obj.optString("category", "Other"),                        
subCategory = obj.optString("subcategory", ""),                        
note = obj.optString("note", ""),                        
dateMillis = obj.optLong("date", System.currentTimeMillis())                    )                )            }        }        
runCatching {
val stored = prefs.getString("categories", null)
if (stored != null) {
val catArray = JSONArray(stored)
for (i in 0 until catArray.length()) {
val obj = catArray.getJSONObject(i)
val subs = mutableListOf<String>()
val subArray = obj.optJSONArray("subcategories") ?: JSONArray()
for (j in 0 until subArray.length()) subs.add(subArray.getString(j))
val subIcons = mutableMapOf<String, String>()
val subColors = mutableMapOf<String, Int>()
val iconsObj = obj.optJSONObject("subIcons")
if (iconsObj != null) {
val keys = iconsObj.keys()
while (keys.hasNext()) {
val key = keys.next()                            
subIcons[key] = iconsObj.optString(key)                        }                    }
val colorsObj = obj.optJSONObject("subColors")
if (colorsObj != null) {
val keys = colorsObj.keys()
while (keys.hasNext()) {
val key = keys.next()                            
subColors[key] = colorsObj.optInt(key)                        }                    }                    
categories.add(
CategoryGroup(                            
name = obj.getString("name"),                            
income = obj.optBoolean("income", false),                            
subcategories = subs,                            
icon = obj.optString("icon", ""),                            
color = obj.optInt("color", defaultCategoryColorArgb(obj.getString("name"))),                            
subIcons = subIcons,                            
subColors = subColors                        )                    )                }            }        }        
runCatching {
val debtArray = JSONArray(prefs.getString("debts", null) ?: "[]")
for (i in 0 until debtArray.length()) {
val obj = debtArray.getJSONObject(i)                
debts.add(
Debt(                        
id = obj.optString("id", UUID.randomUUID().toString()),                        
name = obj.optString("name", "Debt"),                        
amount = obj.optDouble("amount", 0.0),                        
settled = obj.optBoolean("settled", false),                        
kind = runCatching { DebtKind.valueOf(obj.optString("kind", "BORROW")) }                            .getOrDefault(DebtKind.BORROW),                        
dateMillis = obj.optLong("dateMillis", System.currentTimeMillis()),                        
walletId = obj.optString("walletId", ""),                        
txId = obj.optString("txId", ""),                        
settleTxId = obj.optString("settleTxId", ""),
place = obj.optString("place", ""),
contact = obj.optString("contact", "")                    )                )            }        }
if (categories.isEmpty()) categories.addAll(DEFAULT_CATEGORIES)
val storedTheme = prefs.getString("theme", ThemeMode.SYSTEM.name)        
themeMode = runCatching { ThemeMode.valueOf(storedTheme ?: ThemeMode.SYSTEM.name) }.getOrDefault(ThemeMode.SYSTEM)
languageCode = prefs.getString("language", "en") ?: "en"
linkedGoogleAccount = prefs.getString("google_account", null)
autoBackupEnabled = prefs.getBoolean("auto_backup_enabled", false)
lastAutoBackupTime = prefs.getLong("last_auto_backup_time", 0L)
val storedSelection = prefs.getString("selected_wallet", null)
selectedWalletId = storedSelection    }
private fun save() {
val walletArray = JSONArray()        
wallets.forEach { wallet ->            
walletArray.put(
JSONObject()                    .put("id", wallet.id)                    .put("name", wallet.name)                    .put("initial", wallet.initialBalance)                    .put("currency", wallet.currency)                    .put("icon", wallet.icon)                    .put("color", wallet.color)            )        }
val txArray = JSONArray()        
transactions.forEach { tx ->            
txArray.put(
JSONObject()                    .put("id", tx.id)                    .put("wallet", tx.walletId)                    .put("income", tx.income)                    .put("amount", tx.amount)                    .put("category", tx.category)                    .put("subcategory", tx.subCategory)                    .put("note", tx.note)                    .put("date", tx.dateMillis)            )        }
val catArray = JSONArray()        
categories.forEach { group ->            
val subArray = JSONArray()            
group.subcategories.forEach { subArray.put(it) }
val subIconsObj = JSONObject()            
group.subIcons.forEach { (key, value) -> subIconsObj.put(key, value) }
val subColorsObj = JSONObject()            
group.subColors.forEach { (key, value) -> subColorsObj.put(key, value) }            
catArray.put(
JSONObject()                    .put("name", group.name)                    .put("income", group.income)                    .put("subcategories", subArray)                    .put("icon", group.icon.ifBlank { defaultCategoryIcon(group.name) })                    .put("color", if (group.color == 0) defaultCategoryColorArgb(group.name)
else group.color)                    .put("subIcons", subIconsObj)                    .put("subColors", subColorsObj)            )        }        
prefs.edit {
putString("wallets", walletArray.toString())
putString("transactions", txArray.toString())
putString("categories", catArray.toString())
putString("currency", currency)
putString("theme", themeMode.name)
putString("selected_wallet", selectedWalletId)
putString("debts", debtsToJson())
}    }
private fun debtsToJson(): String {
val array = JSONArray()        
debts.forEach { debt ->            
array.put(
JSONObject()                    .put("id", debt.id)                    .put("name", debt.name)                    .put("amount", debt.amount)                    .put("settled", debt.settled)                    .put("kind", debt.kind.name)                    .put("dateMillis", debt.dateMillis)                    .put("walletId", debt.walletId)                    .put("txId", debt.txId)                    .put("settleTxId", debt.settleTxId)                    .put("place", debt.place)                    .put("contact", debt.contact)            )        }
return array.toString()    }
fun selectWallet(id: String) {        
selectedWalletId = id        
prefs.edit { putString("selected_wallet", id) }    }
fun walletBalance(id: String): Double {
val wallet = wallets.firstOrNull { it.id == id } ?: return 0.0        
var balance = wallet.initialBalance        
transactions.forEach { tx ->            
if (tx.walletId == id) balance += if (tx.income) tx.amount else -tx.amount        }
return balance    }
fun addWallet(        
name: String,        
initial: Double,        
walletCurrency: String,        
icon: String = "",        
color: Int = 0    ): String {
val wallet = Wallet(UUID.randomUUID().toString(), name, initial, walletCurrency, icon, color)        
wallets.add(wallet)        
selectedWalletId = wallet.id        
save()
return wallet.id    }
fun updateWallet(        
id: String,        
name: String,        
walletCurrency: String,        
icon: String,        
color: Int    ) {
val index = wallets.indexOfFirst { it.id == id }
if (index >= 0) {            
wallets[index] = wallets[index].copy(name = name, currency = walletCurrency, icon = icon, color = color)            
save()        }    }
fun updateWalletCurrency(id: String, code: String) {
val index = wallets.indexOfFirst { it.id == id }
if (index >= 0) {            
wallets[index] = wallets[index].copy(currency = code)            
save()        }    }
fun walletCurrency(id: String): String =        
wallets.firstOrNull { it.id == id }?.currency ?: currency    
fun deleteWallet(id: String) {        
wallets.removeAll { it.id == id }        
transactions.removeAll { it.walletId == id }
if (selectedWalletId == id) selectedWalletId = wallets.firstOrNull()?.id        
save()    }
fun addTransaction(        
walletId: String,        
income: Boolean,        
amount: Double,        
category: String,        
subCategory: String,        
note: String,        
dateMillis: Long    ) {        
transactions.add(
Tx(                
id = UUID.randomUUID().toString(),                
walletId = walletId,                
income = income,                
amount = amount,                
category = category,                
subCategory = subCategory,                
note = note,                
dateMillis = dateMillis            )        )        
save()    }
fun updateTransaction(
id: String,
walletId: String,
income: Boolean,
amount: Double,
category: String,
subCategory: String,
note: String,
dateMillis: Long
) {
val index = transactions.indexOfFirst { it.id == id }
if (index < 0) return
transactions[index] = transactions[index].copy(
walletId = walletId,
income = income,
amount = amount,
category = category,
subCategory = subCategory,
note = note,
dateMillis = dateMillis
)
save()
}
fun categoriesFor(income: Boolean): List<CategoryGroup> =        
categories.filter { it.income == income }
fun categoryFor(name: String, income: Boolean): CategoryGroup? =        
categories.firstOrNull { it.name == name && it.income == income }
fun addCategory(        
name: String,        
income: Boolean,        
icon: String = "",        
color: Int = 0    ): Boolean {
if (name.equals("Debt", ignoreCase = true) || name.equals("Transfer", ignoreCase = true)) {
return false
}
if (categories.any { it.income == income && it.name.equals(name, ignoreCase = true) }) {
return false        }
val finalIcon = icon.ifBlank { defaultCategoryIcon(name) }
val finalColor = if (color == 0) defaultCategoryColorArgb(name)
else color        
categories.add(CategoryGroup(name = name, income = income, subcategories = emptyList(), icon = finalIcon, color = finalColor))        
save()
return true    }
fun updateCategory(        
name: String,        
income: Boolean,        
icon: String,        
color: Int,        
subcategories: List<String>? = null,        
newName: String? = null    ): Boolean {
val index = categories.indexOfFirst { it.income == income && it.name == name }
if (index < 0)
return false
if (name.equals("Debt", ignoreCase = true) || name.equals("Transfer", ignoreCase = true))
return false
val group = categories[index]        
val renamed = newName?.trim()
if (!renamed.isNullOrBlank() && renamed != name &&            
categories.any { it.income == income && it.name.equals(renamed, ignoreCase = true) }        )
return false        
val finalName = if (renamed.isNullOrBlank()) name else renamed        
val newSubs = (subcategories ?: group.subcategories)            .map { it.trim() }            .filter { it.isNotBlank() }            .distinctBy { it.lowercase(Locale.getDefault()) }        
categories[index] = group.copy(            
name = finalName,            
icon = icon,            
color = color,            
subcategories = newSubs        )        // Keep existing transactions in sync when names change.
for (i in transactions.indices) {
val tx = transactions[i]            
if (tx.income != income || tx.category != name) continue            
val oldIndex = group.subcategories.indexOf(tx.subCategory)
val newSub = if (oldIndex >= 0) newSubs.getOrElse(oldIndex) { "" }
else tx.subCategory            
transactions[i] = tx.copy(category = finalName, subCategory = newSub)        }        
save()
return true    }
fun addSubcategory(categoryName: String, income: Boolean, name: String): Boolean {
val index = categories.indexOfFirst { it.income == income && it.name == categoryName }
if (index < 0)
return false        
val group = categories[index]        
if (group.subcategories.any { it.equals(name, ignoreCase = true) })
return false        
categories[index] = group.copy(subcategories = group.subcategories + name)        
save()
return true    }
fun subIcon(categoryName: String, income: Boolean, sub: String): String =        
categories.firstOrNull { it.name == categoryName && it.income == income }?.subIcons?.get(sub) ?: ""    
fun subColorArgb(categoryName: String, income: Boolean, sub: String): Int =        
categories.firstOrNull { it.name == categoryName && it.income == income }?.subColors?.get(sub) ?: 0    
fun setSubcategoryStyles(        
categoryName: String,        
income: Boolean,        
icons: Map<String, String>,        
colors: Map<String, Int>    ) {
val index = categories.indexOfFirst { it.name == categoryName && it.income == income }
if (index >= 0) {            
categories[index] = categories[index].copy(subIcons = icons, subColors = colors)            
save()        }    }
private fun addDebtTransaction(        
walletId: String,        
income: Boolean,        
amount: Double,        
sub: String,        
note: String,        
dateMillis: Long    ): String {
val id = UUID.randomUUID().toString()        
transactions.add(Tx(id, walletId, income, amount, "Debt", sub, note, dateMillis))
return id    }
fun addDebt(        
name: String,        
amount: Double,        
kind: DebtKind,        
linkedId: String? = null,        
dateMillis: Long = System.currentTimeMillis(),        
walletId: String? = null,
place: String = "",
contact: String = "") {
val targetWallet = walletId ?: selectedWalletId ?: wallets.firstOrNull()?.id ?: return        
if (linkedId != null) {            
settleDebt(linkedId)
return        }
val settled = kind == DebtKind.REPAY || kind == DebtKind.LEND_COLLECTION        
val sub = when (kind) {
DebtKind.BORROW -> "Borrow"
DebtKind.REPAY -> "Repay"
DebtKind.LEND -> "Lend"
DebtKind.LEND_COLLECTION -> "Collect"        }
val txId = addDebtTransaction(            
targetWallet,            
kind == DebtKind.BORROW || kind == DebtKind.LEND_COLLECTION,            
amount, sub, capitalizeWords(name), dateMillis        )        
debts.add(
Debt(                
id = UUID.randomUUID().toString(),                
name = capitalizeWords(name),                
amount = amount,                
settled = settled,                
kind = kind,                
dateMillis = dateMillis,                
walletId = targetWallet,                
txId = txId,
place = capitalizeWords(place),
contact = contact.trim()            )        )        
save()    }
fun settleDebt(id: String) {
val index = debts.indexOfFirst { it.id == id }
if (index < 0)
return        
val debt = debts[index]        
if (debt.settled || debt.kind != DebtKind.BORROW)
return        
val settleTxId = addDebtTransaction(            
debt.walletId, false, debt.amount, "Repay", debt.name, System.currentTimeMillis()        )        
debts[index] = debt.copy(settled = true, settleTxId = settleTxId)        
save()    }
fun updateDebt(        
id: String,        
name: String,        
amount: Double,        
kind: DebtKind,        
dateMillis: Long,
place: String = "",
contact: String = "") {
val index = debts.indexOfFirst { it.id == id }
if (index < 0)
return        
val debt = debts[index]        
val sub = when (kind) {
DebtKind.BORROW -> "Borrow"
DebtKind.REPAY -> "Repay"
DebtKind.LEND -> "Lend"
DebtKind.LEND_COLLECTION -> "Collect"        }
val income = kind == DebtKind.BORROW || kind == DebtKind.LEND_COLLECTION        
if (debt.txId.isNotBlank()) {
val txIndex = transactions.indexOfFirst { it.id == debt.txId }
if (txIndex >= 0) {                
transactions[txIndex] = transactions[txIndex].copy(                    
income = income, amount = amount, category = "Debt",                    
subCategory = sub, note = capitalizeWords(name), dateMillis = dateMillis                )            }        }        
debts[index] = debt.copy(            
name = capitalizeWords(name), amount = amount, kind = kind, dateMillis = dateMillis,
place = capitalizeWords(place), contact = contact.trim(),
settled = kind == DebtKind.REPAY || kind == DebtKind.LEND_COLLECTION || debt.settled        )        
save()    }
fun addTransfer(fromId: String, toId: String, amount: Double, rate: Double, note: String, dateMillis: Long) {
val from = wallets.firstOrNull { it.id == fromId } ?: return        
val to = wallets.firstOrNull { it.id == toId } ?: return        
if (from.id == to.id)
return        
transactions.add(
Tx(UUID.randomUUID().toString(), from.id, false, amount, "Transfer", "To " + to.name, note.trim(), dateMillis)        )        
transactions.add(
Tx(UUID.randomUUID().toString(), to.id, true, amount * rate, "Transfer", "From " + from.name, note.trim(), dateMillis)        )        
save()    }
fun deleteDebt(id: String) {
val debt = debts.firstOrNull { it.id == id }
if (debt != null) {            
transactions.removeAll { it.id == debt.txId || it.id == debt.settleTxId }        }        
debts.removeAll { it.id == id }        
save()    }
fun deleteTransaction(id: String) {        
transactions.removeAll { it.id == id }        
save()    }
fun updateCurrency(code: String) {        
currency = code        
save()    }
fun setTheme(mode: ThemeMode) {        
themeMode = mode        
prefs.edit { putString("theme", mode.name) }    }
fun setLanguage(code: String) {
languageCode = code
prefs.edit { putString("language", code) }
}
fun filtered(walletId: String?, mode: FilterMode): List<Tx> {
val start = periodStart(mode)
return transactions            .filter { (walletId == null || it.walletId == walletId) && it.dateMillis >= start }            .sortedByDescending { it.dateMillis }    }
fun clearWalletData(walletId: String?) {
if (walletId == null)
return        
transactions.removeAll { it.walletId == walletId }        
debts.clear()        
save()    }
fun clearAllWallets() {
wallets.clear()
transactions.clear()
debts.clear()
selectedWalletId = null
save()
}}
// ---------------------------------------------------------------------------// Activity// ---------------------------------------------------------------------------
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

WalletApp()
        }
    }
}
@Composable
private fun WalletApp() {
val context = LocalContext.current    
val prefs = remember(context) {        
context.getSharedPreferences("wallet_prefs", Context.MODE_PRIVATE)    }
val vm: WalletViewModel = viewModel { WalletViewModel(prefs) }
DisposableEffect(context) {
val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
if (event == androidx.lifecycle.Lifecycle.Event.ON_PAUSE || event == androidx.lifecycle.Lifecycle.Event.ON_STOP) {
vm.triggerAutoBackupIfEnabled(context)
}
}
val lifecycle = (context as? androidx.lifecycle.LifecycleOwner)?.lifecycle
lifecycle?.addObserver(observer)
onDispose {
lifecycle?.removeObserver(observer)
}
}
val systemDark = isSystemInDarkTheme()
val palette = when (vm.themeMode) {
ThemeMode.DARK -> DarkPalette
ThemeMode.ORANGE_POP -> OrangePalette
ThemeMode.OCEAN -> OceanPalette
ThemeMode.FOREST -> ForestPalette
ThemeMode.MIDNIGHT -> MidnightPalette
ThemeMode.ROSE -> RosePalette
ThemeMode.PURPLE -> PurplePalette
ThemeMode.SYSTEM -> if (systemDark) DarkPalette else LightPalette
ThemeMode.LIGHT -> LightPalette    }
val scheme = when (vm.themeMode) {
ThemeMode.DARK -> DarkScheme
ThemeMode.ORANGE_POP -> OrangePopScheme
ThemeMode.OCEAN -> OceanScheme
ThemeMode.FOREST -> ForestScheme
ThemeMode.MIDNIGHT -> MidnightScheme
ThemeMode.ROSE -> RoseScheme
ThemeMode.PURPLE -> PurpleScheme
ThemeMode.SYSTEM -> if (systemDark) DarkScheme else LightScheme
ThemeMode.LIGHT -> LightScheme    }
CompositionLocalProvider(LocalAppPalette provides palette) {
CompositionLocalProvider(LocalLanguageCode provides vm.languageCode) {
MaterialTheme(colorScheme = scheme) {
Surface(modifier = Modifier.fillMaxSize(), color = palette.background) {
WalletContent(vm)            }        }    }}}
@Composable
private fun WalletContent(vm: WalletViewModel) {
var tab by rememberSaveable { mutableIntStateOf(0) }
var showAddTransaction by remember { mutableStateOf(false) }
var editingTx by remember { mutableStateOf<Tx?>(null) }
var showAddDebt by remember { mutableStateOf(false) }
var showCreateWallet by remember { mutableStateOf(false) }
var confirmExit by remember { mutableStateOf(false) }
if (vm.wallets.isEmpty()) {
val context = LocalContext.current
var showAccountDialog by remember { mutableStateOf(false) }

val dbRestoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
if (uri != null) {
runCatching {
BackupManager.restoreFromUri(context, uri)
vm.reload()
}
.onSuccess { Toast.makeText(context, translateText("Database restored", vm.languageCode), Toast.LENGTH_SHORT).show() }
.onFailure { Toast.makeText(context, translateText("Restore failed", vm.languageCode), Toast.LENGTH_SHORT).show() }
}
}

val accountChooserLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
if (result.resultCode == android.app.Activity.RESULT_OK && result.data != null) {
val accountName = result.data?.getStringExtra(android.accounts.AccountManager.KEY_ACCOUNT_NAME)
if (!accountName.isNullOrBlank()) {
vm.setGoogleAccount(accountName)
Toast.makeText(context, translateText("Google account linked", vm.languageCode) + ": $accountName", Toast.LENGTH_SHORT).show()
}
}
dbRestoreLauncher.launch(arrayOf("*/*"))
}

FirstWalletScreen(
vm = vm,
onCreateWallet = { showCreateWallet = true },
onRestoreLocal = { dbRestoreLauncher.launch(arrayOf("*/*")) },
onRestoreGoogle = {
if (!isGoogleDriveInstalled(context)) {
openGoogleDrivePlayStore(context, vm.languageCode)
} else if (vm.linkedGoogleAccount.isNullOrBlank()) {
runCatching {
val intent = android.accounts.AccountManager.newChooseAccountIntent(null, null, arrayOf("com.google"), null, null, null, null)
accountChooserLauncher.launch(intent)
}.onFailure {
showAccountDialog = true
}
} else {
dbRestoreLauncher.launch(arrayOf("*/*"))
}
}
)
if (showCreateWallet) {

CreateWalletDialog(                
vm = vm,                
onDismiss = {                    
showCreateWallet = false                    
if (vm.wallets.isNotEmpty()) tab = 0                }            )        }
if (showAccountDialog) {
LinkGoogleAccountDialog(
vm = vm,
onDismiss = { showAccountDialog = false },
onLinked = {
showAccountDialog = false
dbRestoreLauncher.launch(arrayOf("*/*"))
}
)
}
return
    }

val backStack = remember { mutableStateListOf<Int>() }
val activity = LocalContext.current as? android.app.Activity
fun navigateTo(next: Int) {
if (next == tab) return
backStack.add(tab)
tab = next
}
fun goBack() {
if (backStack.isNotEmpty()) {
tab = backStack.removeAt(backStack.lastIndex)
} else if (tab != 0) {
tab = 0
}
}
BackHandler(enabled = !showAddTransaction && editingTx == null && !showAddDebt && !showCreateWallet && !confirmExit) {
if (backStack.isNotEmpty() || tab != 0) {
goBack()
} else {
confirmExit = true
}
}
Scaffold(        
containerColor = Cream,        
bottomBar = { WalletBottomBar(
selected = tab,
onSelect = { navigateTo(it) },
onAdd = { showAddTransaction = true }
) }
    ) { padding ->        
Box(modifier = Modifier.fillMaxSize().padding(padding)) {
when (tab) {                0 -> TransactionsTab(                    
vm = vm,                    
onCreateWallet = { showCreateWallet = true },                    
onAddTransaction = { showAddTransaction = true },
onEditTransaction = { editingTx = it },
                )                1 -> CalendarTab(vm, onCreateWallet = { showCreateWallet = true })                2 -> StatisticsTab(vm, onCreateWallet = { showCreateWallet = true })                3 -> OverviewTab(vm, onSeeAll = { navigateTo(0) }, onCreateWallet = { showCreateWallet = true }, onSettings = { navigateTo(4) })
else -> SettingsTab(vm = vm, onBack = { goBack() })            }        }    }
if (showAddTransaction || editingTx != null) {
AddTransactionDialog(
vm = vm,
onDismiss = { showAddTransaction = false; editingTx = null },
onDebt = { showAddTransaction = false; editingTx = null; showAddDebt = true },
existing = editingTx
)    }
if (showAddDebt) {
AddDebtDialog(vm = vm, onDismiss = { showAddDebt = false })    }
if (showCreateWallet) {
CreateWalletDialog(vm = vm, onDismiss = { showCreateWallet = false })    }
if (confirmExit) {
AlertDialog(
onDismissRequest = { confirmExit = false },
containerColor = SurfaceWhite,
title = { Text("Exit app?", fontWeight = FontWeight.Bold) },
text = { Text("Do you want to close Wallet Manager?") },
confirmButton = {
TextButton(onClick = { activity?.finish() }) {
Text("Exit", color = Red, fontWeight = FontWeight.Bold)
}
},
dismissButton = {
TextButton(onClick = { confirmExit = false }) {
Text("Cancel", color = Muted)
}
}
)
}}
private fun isGoogleDriveInstalled(context: Context): Boolean {
return runCatching {
if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
context.packageManager.getPackageInfo("com.google.android.apps.docs", android.content.pm.PackageManager.PackageInfoFlags.of(0))
} else {
@Suppress("DEPRECATION")
context.packageManager.getPackageInfo("com.google.android.apps.docs", 0)
}
true
}.getOrDefault(false)
}

private fun openGoogleDrivePlayStore(context: Context, languageCode: String = "en") {
Toast.makeText(
context,
translateText("Google Drive is not installed. Redirecting to Play Store...", languageCode),
Toast.LENGTH_LONG
).show()
val playStoreIntent = android.content.Intent(
android.content.Intent.ACTION_VIEW,
android.net.Uri.parse("market://details?id=com.google.android.apps.docs")
).apply {
addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
}
runCatching {
context.startActivity(playStoreIntent)
}.onFailure {
val webIntent = android.content.Intent(
android.content.Intent.ACTION_VIEW,
android.net.Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.apps.docs")
).apply {
addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
}
runCatching { context.startActivity(webIntent) }
}
}

@Composable
private fun LinkGoogleAccountDialog(
vm: WalletViewModel,
onDismiss: () -> Unit,
onLinked: () -> Unit = {}
) {
val context = LocalContext.current
var emailInput by remember { mutableStateOf(vm.linkedGoogleAccount ?: "") }
val accountChooserLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
if (result.resultCode == android.app.Activity.RESULT_OK && result.data != null) {
val accountName = result.data?.getStringExtra(android.accounts.AccountManager.KEY_ACCOUNT_NAME)
if (!accountName.isNullOrBlank()) {
emailInput = accountName
}
}
}

AlertDialog(
onDismissRequest = onDismiss,
containerColor = SurfaceWhite,
title = {
Row(verticalAlignment = Alignment.CenterVertically) {
IconButton(onClick = onDismiss) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Ink)
}
Text(translateText("Link Google Account", vm.languageCode), fontWeight = FontWeight.Bold)
}
},
text = {
Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
Text(
translateText("Choose the Google account used for backup and restore.", vm.languageCode),
color = Muted,
fontSize = 12.sp
)
OutlinedTextField(
value = emailInput,
onValueChange = { emailInput = it },
label = { Text("Google Email") },
singleLine = true,
modifier = Modifier.fillMaxWidth()
)
Button(
onClick = {
runCatching {
val intent = android.accounts.AccountManager.newChooseAccountIntent(null, null, arrayOf("com.google"), null, null, null, null)
accountChooserLauncher.launch(intent)
}.onFailure {
Toast.makeText(context, translateText("No Google account on this device", vm.languageCode), Toast.LENGTH_SHORT).show()
}
},
modifier = Modifier.fillMaxWidth(),
colors = ButtonDefaults.buttonColors(containerColor = Field, contentColor = Ink)
) {
Icon(Icons.Filled.Star, contentDescription = null, modifier = Modifier.size(16.dp), tint = Blue)
Spacer(Modifier.width(6.dp))
Text(translateText("Choose from Device Accounts", vm.languageCode), fontSize = 12.sp)
}
}
},
confirmButton = {
Button(
onClick = {
val email = emailInput.trim()
if (email.isNotBlank()) {
vm.setGoogleAccount(email)
Toast.makeText(context, translateText("Google account linked", vm.languageCode) + ": $email", Toast.LENGTH_SHORT).show()
onLinked()
}
},
enabled = emailInput.isNotBlank()
) {
Text(translateText("Link Account", vm.languageCode), fontWeight = FontWeight.Bold)
}
},
dismissButton = {
TextButton(onClick = onDismiss) {
Text(translateText("Cancel", vm.languageCode), color = Muted)
}
}
)
}
@Composable
private fun FirstWalletScreen(
vm: WalletViewModel,
onCreateWallet: () -> Unit,
onRestoreLocal: () -> Unit,
onRestoreGoogle: () -> Unit
) {
Column(        
modifier = Modifier            .fillMaxSize()            .background(Cream)            .padding(horizontal = 28.dp)
.verticalScroll(rememberScrollState()),        
horizontalAlignment = Alignment.CenterHorizontally,        
verticalArrangement = Arrangement.Center    ) {
Box(            
modifier = Modifier                .size(84.dp)                .clip(RoundedCornerShape(26.dp))                .background(Accent),            
contentAlignment = Alignment.Center        ) {
Icon(                
Icons.AutoMirrored.Filled.List,                
contentDescription = null,                
tint = OnAccent,                
modifier = Modifier.size(38.dp)            )        }
Spacer(Modifier.height(24.dp))
Text(            translateText("Welcome to Wallet Manager", vm.languageCode),            
color = Ink,            
fontSize = 26.sp,            
fontWeight = FontWeight.Bold,            
textAlign = TextAlign.Center,            
lineHeight = 32.sp        )
Spacer(Modifier.height(10.dp))
Text(            translateText("You don't have any wallets yet. Create your first wallet or restore your data from a backup.", vm.languageCode),            
color = Muted,            
fontSize = 13.sp,            
textAlign = TextAlign.Center,            
lineHeight = 20.sp        )
Spacer(Modifier.height(28.dp))
Button(            
onClick = onCreateWallet,            
modifier = Modifier.fillMaxWidth().height(52.dp),            
shape = RoundedCornerShape(16.dp),            
colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = OnAccent)        ) {
Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
Spacer(Modifier.width(8.dp))
Text(translateText("Create your first wallet", vm.languageCode), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)        }
Spacer(Modifier.height(20.dp))
Row(
modifier = Modifier.fillMaxWidth(),
verticalAlignment = Alignment.CenterVertically
) {
HorizontalDivider(modifier = Modifier.weight(1f), color = Line)
Text(
"  " + translateText("OR RESTORE YOUR DATA", vm.languageCode) + "  ",
color = Muted,
fontSize = 11.sp,
fontWeight = FontWeight.SemiBold
)
HorizontalDivider(modifier = Modifier.weight(1f), color = Line)
}
Spacer(Modifier.height(20.dp))
OutlinedButton(
onClick = onRestoreLocal,
modifier = Modifier.fillMaxWidth().height(48.dp),
shape = RoundedCornerShape(14.dp),
colors = ButtonDefaults.outlinedButtonColors(contentColor = Ink),
border = androidx.compose.foundation.BorderStroke(1.dp, Line)
) {
Icon(Icons.Filled.DateRange, contentDescription = null, modifier = Modifier.size(18.dp), tint = Ink)
Spacer(Modifier.width(8.dp))
Text(translateText("Restore from Local Backup", vm.languageCode), fontSize = 13.sp, fontWeight = FontWeight.Medium)
}
Spacer(Modifier.height(10.dp))
OutlinedButton(
onClick = onRestoreGoogle,
modifier = Modifier.fillMaxWidth().height(48.dp),
shape = RoundedCornerShape(14.dp),
colors = ButtonDefaults.outlinedButtonColors(contentColor = Ink),
border = androidx.compose.foundation.BorderStroke(1.dp, Line)
) {
Icon(Icons.Filled.Star, contentDescription = null, modifier = Modifier.size(18.dp), tint = Blue)
Spacer(Modifier.width(8.dp))
Text(translateText("Restore from Google Drive", vm.languageCode), fontSize = 13.sp, fontWeight = FontWeight.Medium)
}
Spacer(Modifier.height(20.dp))
Text(translateText("Your data is stored locally on this device.", vm.languageCode), color = Muted, fontSize = 11.sp)    }}
@Composable
private fun RowScope.WalletNavItem(index: Int, selected: Int, onSelect: (Int) -> Unit, modifier: Modifier = Modifier) {
NavigationBarItem(
modifier = modifier,
selected = selected == index,
onClick = { onSelect(index) },
icon = {
Icon(tabIcon(index), contentDescription = null, modifier = Modifier.size(22.dp)) },
label = {
Text(
tabLabel(index),
fontSize = 10.sp,
maxLines = 1,
fontWeight = if (selected == index) FontWeight.SemiBold else FontWeight.Normal
)
},
colors = NavigationBarItemDefaults.colors(
selectedIconColor = OnAccent,
selectedTextColor = Ink,
indicatorColor = Ink,
unselectedIconColor = Muted,
unselectedTextColor = Muted
)
)
}
@Composable
private fun WalletBottomBar(selected: Int, onSelect: (Int) -> Unit, onAdd: () -> Unit) {
Column(modifier = Modifier.navigationBarsPadding().background(SurfaceWhite)) {
HorizontalDivider(color = Line, thickness = 1.dp)
Surface(color = SurfaceWhite, tonalElevation = 0.dp) {
Row(
modifier = Modifier.fillMaxWidth().height(72.dp),
verticalAlignment = Alignment.CenterVertically
) {
WalletNavItem(0, selected, onSelect, Modifier.weight(1f))
WalletNavItem(1, selected, onSelect, Modifier.weight(1f))
Box(
modifier = Modifier.weight(1f).fillMaxHeight(),
contentAlignment = Alignment.Center
) {
val fabPulse by rememberInfiniteTransition(label = "fabPulse").animateFloat(
initialValue = 1f,
targetValue = 1.09f,
animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
label = "fabScale"
)
FloatingActionButton(
onClick = onAdd,
containerColor = Accent,
contentColor = OnAccent,
elevation = FloatingActionButtonDefaults.elevation(
defaultElevation = 0.dp,
pressedElevation = 0.dp
),
modifier = Modifier
.size(46.dp)
.graphicsLayer(scaleX = fabPulse, scaleY = fabPulse)
) {
Icon(
Icons.Filled.Add,
contentDescription = "Add transaction",
modifier = Modifier.size(22.dp)
)
}
}
WalletNavItem(2, selected, onSelect, Modifier.weight(1f))
WalletNavItem(3, selected, onSelect, Modifier.weight(1f))
}
}
}}
private fun tabLabel(index: Int): String = when (index) {    0 -> "Transactions"    1 -> "Calendar"    2 -> "Statistics"    3 -> "Overview"    
else -> "Settings"}
private fun tabIcon(index: Int): ImageVector = when (index) {    0 -> Icons.AutoMirrored.Filled.List    1 -> Icons.Filled.DateRange    2 -> Icons.Filled.Star    3 -> Icons.Filled.Home    
else -> Icons.Filled.Settings}
// ---------------------------------------------------------------------------// Transactions tab// ---------------------------------------------------------------------------
private sealed interface TxRow {    data class DayHeader(val label: String, val income: Double, val expense: Double) : TxRow    data class Entry(val tx: Tx) : TxRow}
private fun buildRows(list: List<Tx>): List<TxRow> {
val rows = mutableListOf<TxRow>()
val grouped = list.groupBy {
val cal = Calendar.getInstance().apply { timeInMillis = it.dateMillis }
"${cal.get(Calendar.YEAR)}-${cal.get(Calendar.DAY_OF_YEAR)}"    }    
grouped.forEach { (_, dayTxs) ->        
val first = dayTxs.first()        
rows.add(            
TxRow.DayHeader(                
label = friendlyDay(first.dateMillis),                
income = dayTxs.filter { it.income }.sumOf { it.amount },                
expense = dayTxs.filter { !it.income }.sumOf { it.amount }            )        )        
dayTxs.forEach { rows.add(TxRow.Entry(it)) }    }
return rows}
@Composable
private fun TransactionsTab(    
vm: WalletViewModel,    
onCreateWallet: () -> Unit,    
onAddTransaction: () -> Unit,
onEditTransaction: (Tx) -> Unit) {
var filterName by rememberSaveable { mutableStateOf(FilterMode.ALL.name) }
val mode = runCatching { FilterMode.valueOf(filterName) }.getOrDefault(FilterMode.ALL)
var selectedTx by remember { mutableStateOf<Tx?>(null) }
val wallet = vm.wallets.firstOrNull { it.id == vm.selectedWalletId } ?: vm.wallets.firstOrNull()
val walletCurrency = wallet?.currency ?: vm.currency    
val filtered = vm.filtered(wallet?.id, mode)
val income = filtered.filter { it.income }.sumOf { it.amount }
val expense = filtered.filter { !it.income }.sumOf { it.amount }
val rows = buildRows(filtered)
val listState = rememberLazyListState()
val canScrollDown by animateFloatAsState(
targetValue = if (listState.canScrollForward) 1f else 0f,
animationSpec = tween(250),
label = "scrollArrowAlpha"
)

Box(modifier = Modifier.fillMaxSize()) {
Column(modifier = Modifier.fillMaxSize()) {
Column(                
modifier = Modifier                    .fillMaxWidth()                    .padding(horizontal = 16.dp, vertical = 6.dp)            ) {
NetAmountCard(                    
vm = vm,                    
currency = walletCurrency,                    
income = income,                    
expense = expense,                    
mode = mode,                    
onCreateWallet = onCreateWallet                )
Spacer(Modifier.height(6.dp))
FilterTabs(mode = mode, onSelect = { filterName = it.name })
Spacer(Modifier.height(2.dp))            }
LazyColumn(
state = listState,
modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 16.dp),
verticalArrangement = Arrangement.spacedBy(6.dp),
contentPadding = PaddingValues(top = 4.dp)        ) {
if (rows.isEmpty()) {                
item { EmptyTransactions(onAddTransaction) }            }            
items(rows) { row ->                
when (row) {                    
is TxRow.DayHeader -> DayHeaderRow(row, walletCurrency)                    
is TxRow.Entry -> TransactionRow(                        
tx = row.tx,                        
vm = vm,                        
currency = walletCurrency,
onClick = { selectedTx = row.tx }
)                }            }        }    }
if (canScrollDown > 0.01f) {
val arrowBounce by rememberInfiniteTransition(label = "scrollArrow").animateFloat(
initialValue = 0f,
targetValue = 8f,
animationSpec = infiniteRepeatable(tween(700), RepeatMode.Reverse),
label = "arrowOffset"
)
Icon(
Icons.Filled.KeyboardArrowDown,
contentDescription = "Scroll for more",
tint = Accent.copy(alpha = canScrollDown),
modifier = Modifier
.align(Alignment.BottomCenter)
.padding(bottom = 12.dp)
.offset(y = arrowBounce.dp)
.size(28.dp)
)
}
}
selectedTx?.let { tx ->
TransactionDetailDialog(            
tx = tx,            
vm = vm,            
onDismiss = { selectedTx = null },
onEdit = {
selectedTx = null
onEditTransaction(tx)
},
onDelete = {
vm.deleteTransaction(tx.id)
selectedTx = null
}        )    }}
@Composable
private fun WalletSelector(    
vm: WalletViewModel,    
onCreateWallet: () -> Unit,    
onDark: Boolean = false,    
compact: Boolean = false) {
var expanded by remember { mutableStateOf(false) }
val current = vm.wallets.firstOrNull { it.id == vm.selectedWalletId }
Box {
Row(            
modifier = Modifier                .clip(RoundedCornerShape(50))                .background(if (onDark) Color.White.copy(alpha = 0.14f)
else Hero)                .clickable { expanded = true }                .padding(                    
horizontal = if (compact) 6.dp else 12.dp,                    
vertical = if (compact) 5.dp else 7.dp                ),            
verticalAlignment = Alignment.CenterVertically        ) {
if (current != null) {
CategoryBadge(                    
current.name,                    
current.icon,                    
current.color.takeIf { it != 0 }?.let { Color(it) },                    
if (compact) 24 else 28,                    
if (compact) 11 else 13                )
Spacer(Modifier.width(4.dp))            }
Text(
current?.name ?: "Wallet",
color = HeroText,
fontSize = 12.sp,
fontWeight = FontWeight.SemiBold
)
Icon(                
Icons.Filled.KeyboardArrowDown,                
contentDescription = null,                
tint = Color.White,                
modifier = Modifier.size(18.dp)            )        }
DropdownMenu(            
expanded = expanded,            
onDismissRequest = { expanded = false },            
modifier = Modifier.background(SurfaceWhite)        ) {            
vm.wallets.forEach { wallet ->
DropdownMenuItem(                    
text = {
Row(                            
modifier = Modifier.widthIn(min = 180.dp),                            
horizontalArrangement = Arrangement.SpaceBetween,                            
verticalAlignment = Alignment.CenterVertically                        ) {
CategoryBadge(                                
wallet.name,                                
wallet.icon,                                
wallet.color.takeIf { it != 0 }?.let { Color(it) },                                28,                                13                            )
Spacer(Modifier.width(8.dp))
Text(
wallet.name,
color = Ink,
fontWeight = if (wallet.id == vm.selectedWalletId) FontWeight.Bold else FontWeight.Normal,
modifier = Modifier.weight(1f)
)
Spacer(Modifier.width(12.dp))
Text(money(vm.walletBalance(wallet.id), wallet.currency), color = Muted, fontSize = 12.sp)                        }                    },                    
onClick = {                        
vm.selectWallet(wallet.id)                        
expanded = false                    }                )            }
HorizontalDivider(color = Line)
DropdownMenuItem(                
text = {
Text("+ Create wallet", color = Green, fontWeight = FontWeight.SemiBold) },                
onClick = {                    
expanded = false                    
onCreateWallet()                }            )        }    }}
@Composable
private fun HeroMiniCard(    
label: String,    
modifier: Modifier = Modifier,    
content: @Composable RowScope.() -> Unit) {
Row(        
modifier = modifier            .clip(RoundedCornerShape(14.dp))            .background(Hero)            .padding(horizontal = 12.dp, vertical = 8.dp),        
verticalAlignment = Alignment.CenterVertically,        
horizontalArrangement = Arrangement.spacedBy(8.dp)    ) {
Text(            
label,            
color = HeroMuted,            
fontSize = 9.sp,            
letterSpacing = 0.6.sp,            
fontWeight = FontWeight.SemiBold,            
maxLines = 2,            
modifier = Modifier.widthIn(min = 86.dp)        )        
content()    }}
@Composable
private fun NetAmountCard(    
vm: WalletViewModel,    
currency: String,    
income: Double,    
expense: Double,    
mode: FilterMode,    
onCreateWallet: () -> Unit) {
val oweTotal = vm.debts.filter {        !it.settled && it.kind == DebtKind.BORROW &&            (it.walletId.isBlank() || it.walletId == vm.selectedWalletId)    }.sumOf { it.amount }
val owedToYouTotal = vm.debts.filter {        !it.settled && it.kind == DebtKind.LEND &&            (it.walletId.isBlank() || it.walletId == vm.selectedWalletId)    }.sumOf { it.amount }
val netText = money(income - expense, currency)
Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
Column(            
modifier = Modifier.fillMaxWidth(),            
verticalArrangement = Arrangement.spacedBy(4.dp)        ) {
HeroMiniCard(label = "WALLET", modifier = Modifier.fillMaxWidth()) {
WalletSelector(                    
vm = vm,                    
onCreateWallet = onCreateWallet,                    
onDark = true,                    
compact = true                )
Spacer(Modifier.weight(1f))
Text(                    
periodLabel(mode),                    
color = HeroMuted,                    
fontSize = 8.sp,                    
fontWeight = FontWeight.SemiBold                )            }
HeroMiniCard(label = "NET AMOUNT", modifier = Modifier.fillMaxWidth()) {
val glowPulse by rememberInfiniteTransition(label = "netGlow").animateFloat(
initialValue = 0.10f,
targetValue = 0.30f,
animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Reverse),
label = "glowAlpha"
)
val glowColor = Green
Box(
modifier = Modifier
.weight(1f)
.height(30.dp)
.drawBehind {
drawCircle(
brush = Brush.radialGradient(
colors = listOf(glowColor.copy(alpha = glowPulse), Color.Transparent),
center = Offset(size.width * 0.85f, size.height / 2f),
radius = size.maxDimension
),
center = Offset(size.width * 0.85f, size.height / 2f),
radius = size.maxDimension
)
},
contentAlignment = Alignment.CenterEnd
) {
Text(
netText,
color = HeroText,
fontSize = if (netText.length > 15) 16.sp else if (netText.length > 12) 19.sp else 23.sp,
fontWeight = FontWeight.Bold,
maxLines = 1,
overflow = TextOverflow.Ellipsis
)
}
}        }
Column(            
modifier = Modifier.fillMaxWidth(),            
verticalArrangement = Arrangement.spacedBy(4.dp)        ) {
            HeroMiniCard(label = "INCOME & EXPENSE", modifier = Modifier.fillMaxWidth()) {
                val incomeText = "+" + money(income, currency)
                val expenseText = "-" + money(expense, currency)
                Text(
                    incomeText,
                    color = Color(0xFF6FD3A2),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    expenseText,
                    color = Color(0xFFFF8A7A),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
            }
            HeroMiniCard(label = "OWE & OWED TO YOU", modifier = Modifier.fillMaxWidth()) {
                val oweText = money(oweTotal, currency)
                val owedText = money(owedToYouTotal, currency)
                Text(
                    oweText,
                    color = Color(0xFFFF8A7A),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    owedText,
                    color = Color(0xFF6FD3A2),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
@Composable
private fun FilterTabs(mode: FilterMode, onSelect: (FilterMode) -> Unit) {
LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {        
items(FilterMode.entries) { item ->            
val active = item == mode            
Box(                
modifier = Modifier                    .clip(RoundedCornerShape(50))                    .background(if (active) Accent else SurfaceWhite)                    .border(1.dp, if (active) Accent else Line, RoundedCornerShape(50))                    .clickable { onSelect(item) }                    .padding(horizontal = 13.dp, vertical = 5.dp)            ) {
Text(                    
item.label,                    
color = if (active) OnAccent else InkSoft,                    
fontSize = 11.sp,                    
fontWeight = FontWeight.SemiBold                )            }        }    }}
@Composable
private fun DayHeaderRow(header: TxRow.DayHeader, currency: String) {
Row(        
modifier = Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 4.dp),        
horizontalArrangement = Arrangement.SpaceBetween,        
verticalAlignment = Alignment.CenterVertically    ) {
Text(            
header.label,            
color = Muted,            
fontSize = 10.sp,            
letterSpacing = 0.8.sp,            
fontWeight = FontWeight.SemiBold,            
maxLines = 1,            
overflow = TextOverflow.Ellipsis,            
modifier = Modifier.weight(1f)        )
Text(            
money(header.income - header.expense, currency),            
color = Muted,            
fontSize = 10.sp,            
fontWeight = FontWeight.SemiBold        )    }}
@Composable
private fun TransactionRow(tx: Tx, vm: WalletViewModel, currency: String, onClick: () -> Unit) {
Row(        
modifier = Modifier            .fillMaxWidth()            .clip(RoundedCornerShape(14.dp))            .background(SurfaceWhite)            .border(1.dp, Line, RoundedCornerShape(14.dp))            .clickable(onClick = onClick)            .padding(horizontal = 12.dp, vertical = 11.dp),        
verticalAlignment = Alignment.CenterVertically    ) {
CategoryBadge(            
name = tx.category,            
icon = vm.categoryFor(tx.category, tx.income)?.icon ?: "",            
color = vm.categoryFor(tx.category, tx.income)?.color?.takeIf { it != 0 }?.let { Color(it) }        )
Spacer(Modifier.width(10.dp))
Column(modifier = Modifier.weight(1f)) {
val mainLabel = tx.note.ifBlank { tx.category }
val detailLabel = listOf(tx.subCategory, tx.category)
.filter { it.isNotBlank() && it != mainLabel }
.joinToString(" \u00B7 ")
.ifBlank { vm.wallets.firstOrNull { it.id == tx.walletId }?.name ?: "Wallet" }
Text(
mainLabel,
color = Ink,
fontSize = 14.sp,
fontWeight = FontWeight.SemiBold,
softWrap = true
)
Text(
detailLabel,
color = Muted,
fontSize = 11.sp,
softWrap = true
)
}
Spacer(Modifier.width(8.dp))
Text(
signedMoney(tx.amount, currency, tx.income),
color = if (tx.income) Green else Red,
fontSize = 13.sp,
fontWeight = FontWeight.Bold
)
}}
@Composable
private fun EmptyTransactions(onAdd: () -> Unit) {
Column(        
modifier = Modifier.fillMaxWidth().padding(top = 48.dp, bottom = 24.dp),        
horizontalAlignment = Alignment.CenterHorizontally    ) {
Box(            
modifier = Modifier.size(64.dp).clip(CircleShape).background(Track),            
contentAlignment = Alignment.Center        ) {
Icon(Icons.AutoMirrored.Filled.List, contentDescription = null, tint = Muted, modifier = Modifier.size(28.dp))        }
Spacer(Modifier.height(12.dp))
Text("No transactions yet", color = Ink, fontWeight = FontWeight.Bold, fontSize = 15.sp)
Text(            "Add your first income or expense to get started.",            
color = Muted,            
fontSize = 12.sp,            
textAlign = TextAlign.Center,            
modifier = Modifier.padding(horizontal = 32.dp, vertical = 4.dp)        )
Spacer(Modifier.height(10.dp))
Button(            
onClick = onAdd,            
colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = OnAccent),            
shape = RoundedCornerShape(50)        ) {
Text("Add transaction", fontSize = 13.sp)        }    }}
@Composable
private fun TransactionDetailDialog(
tx: Tx,
vm: WalletViewModel,
onDismiss: () -> Unit,
onEdit: () -> Unit,
onDelete: () -> Unit) {
val walletName = vm.wallets.firstOrNull { it.id == tx.walletId }?.name ?: "Wallet"
AlertDialog(        
onDismissRequest = onDismiss,        
containerColor = SurfaceWhite,        
title = {
Text(tx.category, fontWeight = FontWeight.Bold) },        
text = {
Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
Text(                    
signedMoney(tx.amount, vm.walletCurrency(tx.walletId), tx.income),                    
color = if (tx.income) Green else Red,                    
fontSize = 24.sp,                    
fontWeight = FontWeight.Bold                )
DetailLine("Type", if (tx.income) "Income" else "Expense")
if (tx.subCategory.isNotBlank()) DetailLine("Subcategory", tx.subCategory)
DetailLine("Wallet", walletName)
DetailLine("Date", dayFormat().format(Date(tx.dateMillis)) + ", " + SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(tx.dateMillis)))
if (tx.note.isNotBlank()) DetailLine("Note", tx.note)            }        },        
confirmButton = {
TextButton(onClick = onEdit) {
Icon(Icons.Filled.Edit, contentDescription = null, tint = Green, modifier = Modifier.size(18.dp))
Spacer(Modifier.width(4.dp))
Text("Edit", color = Green, fontWeight = FontWeight.SemiBold)
}
},
dismissButton = {
Row {
TextButton(onClick = onDelete) {
Icon(Icons.Filled.Delete, contentDescription = null, tint = Red, modifier = Modifier.size(18.dp))
Spacer(Modifier.width(4.dp))
Text("Delete", color = Red, fontWeight = FontWeight.SemiBold)
}
TextButton(onClick = onDismiss) {
Text("Close", color = Muted)
}
}
}    )}
@Composable
private fun DetailLine(label: String, value: String) {
Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
Text(label, color = Muted, fontSize = 12.sp)
Text(value, color = Ink, fontSize = 12.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.End)    }}
// ---------------------------------------------------------------------------// Calendar tab// ---------------------------------------------------------------------------
@Composable
private fun CalendarTab(vm: WalletViewModel, onCreateWallet: () -> Unit) {
val today = remember { Calendar.getInstance() }
var year by rememberSaveable { mutableStateOf(today.get(Calendar.YEAR)) }
var month by rememberSaveable { mutableStateOf(today.get(Calendar.MONTH)) }
var selectedDay by rememberSaveable { mutableStateOf(today.get(Calendar.DAY_OF_MONTH)) }
val wallet = vm.wallets.firstOrNull { it.id == vm.selectedWalletId } ?: vm.wallets.firstOrNull()
val walletCurrency = wallet?.currency ?: vm.currency    
val monthStartCal = remember(year, month) {        
Calendar.getInstance().apply {            
set(year, month, 1, 0, 0, 0)            
set(Calendar.MILLISECOND, 0)        }    }
val monthEndCal = remember(year, month) {        (monthStartCal.clone() as Calendar).apply { add(Calendar.MONTH, 1) }    }
val monthTxs = vm.transactions.filter {        
it.walletId == wallet?.id &&            
it.dateMillis >= monthStartCal.timeInMillis && it.dateMillis < monthEndCal.timeInMillis    }
val income = monthTxs.filter { it.income }.sumOf { it.amount }
val expense = monthTxs.filter { !it.income }.sumOf { it.amount }
val firstDayOffset = remember(year, month) {
val cal = Calendar.getInstance().apply { set(year, month, 1) }
(cal.get(Calendar.DAY_OF_WEEK) + 5) % 7    }
val daysInMonth = remember(year, month) {        
Calendar.getInstance().apply { set(year, month, 1) }.getActualMaximum(Calendar.DAY_OF_MONTH)    }
val rowCount = ((firstDayOffset + daysInMonth) + 6) / 7    
val selectedStart = remember(year, month, selectedDay) {        
Calendar.getInstance().apply {            
set(year, month, selectedDay, 0, 0, 0)            
set(Calendar.MILLISECOND, 0)        }.timeInMillis    }
val selectedEnd = remember(selectedStart) { selectedStart + 24L * 60L * 60L * 1000L }
val selectedTxs = vm.transactions        .filter { it.walletId == wallet?.id && it.dateMillis >= selectedStart && it.dateMillis < selectedEnd }        .sortedByDescending { it.dateMillis }
val shiftMonth: (Int) -> Unit = { delta ->        
val cal = Calendar.getInstance().apply {            
set(year, month, 1)            
add(Calendar.MONTH, delta)        }        
year = cal.get(Calendar.YEAR)        
month = cal.get(Calendar.MONTH)        
selectedDay = 1    }
Column(        
modifier = Modifier            .fillMaxSize()            .verticalScroll(rememberScrollState())            .padding(horizontal = 16.dp),        
verticalArrangement = Arrangement.spacedBy(12.dp)    ) {
Row(            
modifier = Modifier.fillMaxWidth().padding(top = 14.dp),            
horizontalArrangement = Arrangement.SpaceBetween,            
verticalAlignment = Alignment.CenterVertically        ) {
Column(modifier = Modifier.weight(1f)) {
Text("CALENDAR", color = Muted, fontSize = 10.sp, letterSpacing = 1.6.sp, fontWeight = FontWeight.SemiBold)
Text("Monthly view", color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)            }
Spacer(Modifier.width(8.dp))
WalletSelector(vm = vm, onCreateWallet = onCreateWallet)        }
Row(            
modifier = Modifier.fillMaxWidth(),            
horizontalArrangement = Arrangement.spacedBy(8.dp)        ) {
MiniStat("Income", money(income, walletCurrency), Green, Modifier.weight(1f))
MiniStat("Expense", money(expense, walletCurrency), Red, Modifier.weight(1f))
MiniStat("Net", money(income - expense, walletCurrency), Ink, Modifier.weight(1f))        }
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(12.dp)        ) {
Row(                
modifier = Modifier.fillMaxWidth(),                
horizontalArrangement = Arrangement.SpaceBetween,                
verticalAlignment = Alignment.CenterVertically            ) {
IconButton(onClick = { shiftMonth(-1) }, modifier = Modifier.size(32.dp)) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Previous month", tint = Ink)                }
Text(                    
monthYearFormat().format(Date(monthStartCal.timeInMillis)),                    
color = Ink,                    
fontSize = 15.sp,                    
fontWeight = FontWeight.Bold                )
IconButton(onClick = { shiftMonth(1) }, modifier = Modifier.size(32.dp)) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Next month", tint = Ink)                }            }
Row(modifier = Modifier.fillMaxWidth().padding(top = 4.dp, bottom = 2.dp)) {                
listOf("M", "T", "W", "T", "F", "S", "S").forEach { label ->                    
Text(                        
label,                        
modifier = Modifier.weight(1f),                        
textAlign = TextAlign.Center,                        
color = Muted,                        
fontSize = 10.sp,                        
fontWeight = FontWeight.SemiBold                    )                }            }
for (row in 0 until rowCount) {
Row(modifier = Modifier.fillMaxWidth()) {
for (column in 0 until 7) {
val cellIndex = row * 7 + column                        
val day = cellIndex - firstDayOffset + 1                        
Box(modifier = Modifier.weight(1f)) {
if (day in 1..daysInMonth) {
val dayTxs = monthTxs.filter { dayOfMonth(it.dateMillis) == day }
val dayIncome = dayTxs.filter { it.income }.sumOf { it.amount }
val dayExpense = dayTxs.filter { !it.income }.sumOf { it.amount }
val isToday = year == today.get(Calendar.YEAR) &&                                    
month == today.get(Calendar.MONTH) &&                                    
day == today.get(Calendar.DAY_OF_MONTH)
DayCell(                                    
day = day,                                    
selected = day == selectedDay,                                    
isToday = isToday,                                    
hasIncome = dayIncome > 0,                                    
hasExpense = dayExpense > 0,                                    
onClick = { selectedDay = day }                                )                            }                        }                    }                }            }        }
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(14.dp)        ) {
Text(                
dayFormat().format(Date(selectedStart)),                
color = Ink,                
fontSize = 14.sp,                
fontWeight = FontWeight.Bold            )
Spacer(Modifier.height(2.dp))
val dayIncome = selectedTxs.filter { it.income }.sumOf { it.amount }
val dayExpense = selectedTxs.filter { !it.income }.sumOf { it.amount }
Text(                "Income " + money(dayIncome, walletCurrency) + "   \u00B7   Expense " + money(dayExpense, walletCurrency),                
color = Muted,                
fontSize = 11.sp            )
Spacer(Modifier.height(8.dp))
if (selectedTxs.isEmpty()) {
Text("No transactions on this day.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(vertical = 10.dp))            }
else {                
selectedTxs.forEach { tx ->                    
Row(                        
modifier = Modifier.fillMaxWidth().padding(vertical = 7.dp),                        
verticalAlignment = Alignment.CenterVertically                    ) {
Box(                            
modifier = Modifier.size(8.dp).clip(CircleShape)                                .background(if (tx.income) Green else Red)                        )
Spacer(Modifier.width(10.dp))
Column(modifier = Modifier.weight(1f)) {
Text(tx.category, color = Ink, fontSize = 13.sp, fontWeight = FontWeight.Medium)
val subtitle = listOf(tx.subCategory, tx.note)                                .filter { it.isNotBlank() }                                .joinToString(" \u00B7 ")
if (subtitle.isNotBlank()) {
Text(subtitle, color = Muted, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)                            }                        }
Text(                            
signedMoney(tx.amount, walletCurrency, tx.income),                            
color = if (tx.income) Green else Red,                            
fontSize = 12.sp,                            
fontWeight = FontWeight.Bold                        )                    }                }            }        }
Spacer(Modifier.height(88.dp))    }}
@Composable
private fun DayCell(    
day: Int,    
selected: Boolean,    
isToday: Boolean,    
hasIncome: Boolean,    
hasExpense: Boolean,    
onClick: () -> Unit) {
Column(        
modifier = Modifier            .fillMaxWidth()            .padding(2.dp)            .clip(RoundedCornerShape(10.dp))            .background(if (selected) Accent else Color.Transparent)            .clickable(onClick = onClick)            .padding(vertical = 5.dp),        
horizontalAlignment = Alignment.CenterHorizontally    ) {
Text(            
day.toString(),            
fontSize = 12.sp,            
fontWeight = if (selected || isToday) FontWeight.Bold else FontWeight.Normal,            
color = if (selected) OnAccent else if (isToday) Green else Ink        )
Row(            
modifier = Modifier.height(7.dp),            
horizontalArrangement = Arrangement.spacedBy(2.dp),            
verticalAlignment = Alignment.CenterVertically        ) {
if (hasIncome) {
Box(                    
modifier = Modifier.size(4.dp).clip(CircleShape)                        .background(Green)                )            }
if (hasExpense) {
Box(                    
modifier = Modifier.size(4.dp).clip(CircleShape)                        .background(Red)                )            }        }    }}
@Composable
private fun MiniStat(label: String, value: String, valueColor: Color, modifier: Modifier = Modifier) {
Column(        
modifier = modifier            .clip(RoundedCornerShape(14.dp))            .background(SurfaceWhite)            .border(1.dp, Line, RoundedCornerShape(14.dp))            .padding(horizontal = 10.dp, vertical = 10.dp)    ) {
Text(label.uppercase(Locale.getDefault()), color = Muted, fontSize = 9.sp, letterSpacing = 0.8.sp, fontWeight = FontWeight.SemiBold)
Spacer(Modifier.height(2.dp))
Text(            
value,            
color = valueColor,            
fontSize = if (value.length > 12) 10.sp else 12.sp,            
fontWeight = FontWeight.Bold,            
softWrap = true,            
maxLines = 2,            
overflow = TextOverflow.Clip        )    }}
// ---------------------------------------------------------------------------// Statistics tab// ---------------------------------------------------------------------------
@Composable
private fun StatisticsTab(vm: WalletViewModel, onCreateWallet: () -> Unit) {
var incomeMode by rememberSaveable { mutableStateOf(false) }
val wallet = vm.wallets.firstOrNull { it.id == vm.selectedWalletId } ?: vm.wallets.firstOrNull()
val walletCurrency = wallet?.currency ?: vm.currency    
val txs = vm.transactions.filter { it.walletId == wallet?.id && it.income == incomeMode && it.category != "Debt" }
val grouped = txs        .groupBy { it.category }        .map { (category, list) -> category to list.sumOf { it.amount } }        .sortedByDescending { it.second }
val total = grouped.sumOf { it.second }
val slices = if (grouped.size > 7) {        
grouped.take(7) + ("Other" to grouped.drop(7).sumOf { it.second })    }
else {        
grouped    }
Column(        
modifier = Modifier            .fillMaxSize()            .verticalScroll(rememberScrollState())            .padding(horizontal = 16.dp),        
verticalArrangement = Arrangement.spacedBy(12.dp)    ) {
Row(            
modifier = Modifier.fillMaxWidth().padding(top = 14.dp),            
horizontalArrangement = Arrangement.SpaceBetween,            
verticalAlignment = Alignment.CenterVertically        ) {
Column(modifier = Modifier.weight(1f)) {
Text("STATISTICS", color = Muted, fontSize = 10.sp, letterSpacing = 1.6.sp, fontWeight = FontWeight.SemiBold)
Text("Where your money goes", color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)            }
Spacer(Modifier.width(8.dp))
WalletSelector(vm = vm, onCreateWallet = onCreateWallet)        }
Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
ModePill("Expenses", !incomeMode) { incomeMode = false }
ModePill("Income", incomeMode) { incomeMode = true }        }
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp),            
horizontalAlignment = Alignment.CenterHorizontally        ) {
Box(contentAlignment = Alignment.Center) {
val arcTrackColor = LocalAppPalette.current.track
Canvas(modifier = Modifier.size(190.dp)) {
val strokeWidth = 26.dp.toPx()
val inset = strokeWidth / 2f                    
val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)
if (total <= 0.0 || slices.isEmpty()) {                        
drawArc(                            
color = arcTrackColor,                            
startAngle = 0f,                            
sweepAngle = 360f,                            
useCenter = false,                            
topLeft = Offset(inset, inset),                            
size = arcSize,                            
style = Stroke(width = strokeWidth)                        )                    }
else {
var start = -90f                        
slices.forEachIndexed { index, pair ->                            
val sweep = (pair.second / total * 360.0).toFloat()                            
drawArc(                                
color = categoryColors[index % categoryColors.size],                                
startAngle = start + 1.2f,                                
sweepAngle = (sweep - 2.4f).coerceAtLeast(0.6f),                                
useCenter = false,                                
topLeft = Offset(inset, inset),                                
size = arcSize,                                
style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)                            )                            
start += sweep                        }                    }                }
Column(horizontalAlignment = Alignment.CenterHorizontally) {
Text(                        
if (incomeMode) "TOTAL INCOME" else "TOTAL SPENT",                        
color = Muted,                        
fontSize = 9.sp,                        
letterSpacing = 1.sp,                        
fontWeight = FontWeight.SemiBold                    )
Text(                        
money(total, walletCurrency),                        
color = Ink,                        
fontSize = 18.sp,                        
fontWeight = FontWeight.Bold,                        
maxLines = 1                    )                }            }
Spacer(Modifier.height(12.dp))
if (slices.isEmpty()) {
Text("No data yet. Add transactions to see statistics.", color = Muted, fontSize = 12.sp)            }
else {                
slices.forEachIndexed { index, pair ->                    
val percent = if (total > 0) (pair.second / total * 100)
else 0.0                    
Row(                        
modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),                        
verticalAlignment = Alignment.CenterVertically                    ) {
Box(                            
modifier = Modifier.size(9.dp).clip(CircleShape)                                .background(categoryColors[index % categoryColors.size])                        )
Spacer(Modifier.width(8.dp))
Text(                            
pair.first,                            
color = Ink,                            
fontSize = 12.sp,                            
modifier = Modifier.weight(1f),                            
maxLines = 1,                            
overflow = TextOverflow.Ellipsis                        )
Text(                            
String.format(Locale.US, "%.0f%%", percent),                            
color = Muted,                            
fontSize = 11.sp,                            
modifier = Modifier.width(38.dp),                            
textAlign = TextAlign.End                        )
Text(                            
money(pair.second, walletCurrency),                            
color = Ink,                            
fontSize = 12.sp,                            
fontWeight = FontWeight.SemiBold,                            
textAlign = TextAlign.End                        )                    }                }            }        }
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp)        ) {
Row(                
modifier = Modifier.fillMaxWidth(),                
horizontalArrangement = Arrangement.SpaceBetween,                
verticalAlignment = Alignment.CenterVertically            ) {
Text("Last 6 months", color = Ink, fontSize = 14.sp, fontWeight = FontWeight.Bold)
Row(verticalAlignment = Alignment.CenterVertically) {
LegendDot(Green)
Text("In", color = Muted, fontSize = 10.sp)
Spacer(Modifier.width(8.dp))
LegendDot(Red)
Text("Out", color = Muted, fontSize = 10.sp)                }            }
Spacer(Modifier.height(14.dp))
MonthlyBars(vm = vm, walletId = wallet?.id)        }
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp)        ) {
Text("Top categories", color = Ink, fontSize = 14.sp, fontWeight = FontWeight.Bold)
Spacer(Modifier.height(10.dp))
if (grouped.isEmpty()) {
Text("No categories yet.", color = Muted, fontSize = 12.sp)            }
else {                
grouped.take(6).forEachIndexed { index, pair ->                    
val fraction = if (total > 0) (pair.second / total).toFloat()
else 0f                    
Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
Row(verticalAlignment = Alignment.CenterVertically) {
Box(                                
modifier = Modifier.size(8.dp).clip(CircleShape)                                    .background(categoryColors[index % categoryColors.size])                            )
Spacer(Modifier.width(8.dp))
Text(pair.first, color = Ink, fontSize = 12.sp, modifier = Modifier.weight(1f))
Text(money(pair.second, walletCurrency), color = Muted, fontSize = 11.sp)                        }
Spacer(Modifier.height(5.dp))
Box(                            
modifier = Modifier                                .fillMaxWidth()                                .height(6.dp)                                .clip(RoundedCornerShape(3.dp))                                .background(Track)                        ) {
Box(                                
modifier = Modifier                                    .fillMaxWidth(fraction.coerceIn(0f, 1f))                                    .fillMaxHeight()                                    .clip(RoundedCornerShape(3.dp))                                    .background(categoryColors[index % categoryColors.size])                            )                        }                    }                }            }        }
Spacer(Modifier.height(88.dp))    }}
@Composable
private fun ModePill(label: String, active: Boolean, onClick: () -> Unit) {
Box(        
modifier = Modifier            .clip(RoundedCornerShape(50))            .background(if (active) Accent else SurfaceWhite)            .border(1.dp, if (active) Accent else Line, RoundedCornerShape(50))            .clickable(onClick = onClick)            .padding(horizontal = 16.dp, vertical = 8.dp)    ) {
Text(            
label,            
color = if (active) OnAccent else InkSoft,            
fontSize = 12.sp,            
fontWeight = FontWeight.SemiBold        )    }}
@Composable
private fun LegendDot(color: Color) {
Box(modifier = Modifier.size(7.dp).clip(CircleShape).background(color))
Spacer(Modifier.width(4.dp))}
private data class MonthSlice(val label: String, val income: Double, val expense: Double)
@Composable
private fun MonthlyBars(vm: WalletViewModel, walletId: String?) {
val months = run {        (5 downTo 0).map { offset ->            
val cal = Calendar.getInstance().apply {                
set(Calendar.DAY_OF_MONTH, 1)                
set(Calendar.HOUR_OF_DAY, 0)                
set(Calendar.MINUTE, 0)                
set(Calendar.SECOND, 0)                
set(Calendar.MILLISECOND, 0)                
add(Calendar.MONTH, -offset)            }
val start = cal.timeInMillis            
val end = (cal.clone() as Calendar).apply { add(Calendar.MONTH, 1) }.timeInMillis            
val monthTxs = vm.transactions.filter { it.walletId == walletId && it.dateMillis >= start && it.dateMillis < end }
MonthSlice(                
label = shortMonthFormat().format(Date(start)),                
income = monthTxs.filter { it.income }.sumOf { it.amount },                
expense = monthTxs.filter { !it.income }.sumOf { it.amount }            )        }    }
val maxValue = maxOf(months.maxOfOrNull { maxOf(it.income, it.expense) } ?: 0.0, 1.0)
Row(        
modifier = Modifier.fillMaxWidth().height(150.dp),        
horizontalArrangement = Arrangement.spacedBy(8.dp),        
verticalAlignment = Alignment.Bottom    ) {        
months.forEach { slice ->            
Column(                
modifier = Modifier.weight(1f).fillMaxHeight(),                
horizontalAlignment = Alignment.CenterHorizontally            ) {
Row(                    
modifier = Modifier.weight(1f).fillMaxWidth(),                    
horizontalArrangement = Arrangement.spacedBy(3.dp),                    
verticalAlignment = Alignment.Bottom                ) {
Box(                        
modifier = Modifier                            .weight(1f)                            .fillMaxHeight((slice.income / maxValue).toFloat().coerceIn(0.01f, 1f))                            .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))                            .background(Green)                    )
Box(                        
modifier = Modifier                            .weight(1f)                            .fillMaxHeight((slice.expense / maxValue).toFloat().coerceIn(0.01f, 1f))                            .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))                            .background(Red)                    )                }
Spacer(Modifier.height(6.dp))
Text(slice.label, color = Muted, fontSize = 9.sp, fontWeight = FontWeight.SemiBold)            }        }    }}
// ---------------------------------------------------------------------------// Overview tab// ---------------------------------------------------------------------------
@Composable
private fun OverviewTab(    
vm: WalletViewModel,    
onSeeAll: () -> Unit,    
onCreateWallet: () -> Unit,
onSettings: () -> Unit) {
val selectedWallet = vm.wallets.firstOrNull { it.id == vm.selectedWalletId } ?: vm.wallets.firstOrNull()
val selectedCurrency = selectedWallet?.currency ?: vm.currency    
val totalsByCurrency = vm.wallets        .groupBy { it.currency }        .map { (code, list) -> code to list.sumOf { vm.walletBalance(it.id) } }        .sortedBy { it.first }
val recent = vm.transactions.sortedByDescending { it.dateMillis }
var showAddDebt by remember { mutableStateOf(false) }
var walletCurrencyMenu by remember { mutableStateOf<String?>(null) }
var pendingDeleteWallet by remember { mutableStateOf<Wallet?>(null) }
var editingWallet by remember { mutableStateOf<Wallet?>(null) }
var debtPersonFilter by remember { mutableStateOf<String?>(null) }
var editingDebt by remember { mutableStateOf<Debt?>(null) }
var debtDateFilter by remember { mutableStateOf(FilterMode.ALL) }
var debtPersonMenu by remember { mutableStateOf(false) }
var debtDateMenu by remember { mutableStateOf(false) }
val context = LocalContext.current    
Column(        
modifier = Modifier            .fillMaxSize()            .verticalScroll(rememberScrollState())            .padding(horizontal = 16.dp),        
verticalArrangement = Arrangement.spacedBy(12.dp)    ) {
Row(modifier = Modifier.fillMaxWidth().padding(top = 14.dp), verticalAlignment = Alignment.CenterVertically) {
Column(modifier = Modifier.weight(1f)) {
Text("OVERVIEW", color = Muted, fontSize = 10.sp, letterSpacing = 1.6.sp, fontWeight = FontWeight.SemiBold)
Text("Your money at a glance", color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)
}
IconButton(onClick = onSettings, modifier = Modifier.size(56.dp)) {
Icon(Icons.Filled.Settings, contentDescription = "Settings", tint = Ink, modifier = Modifier.size(44.dp))
}
}
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp)        ) {
Row(                
modifier = Modifier.fillMaxWidth(),                
horizontalArrangement = Arrangement.SpaceBetween,                
verticalAlignment = Alignment.CenterVertically            ) {
Text("WALLET MANAGEMENT", color = Ink, fontSize = 14.sp, fontWeight = FontWeight.Bold)
Text(                    "+ Add",                    
color = Green,                    
fontSize = 12.sp,                    
fontWeight = FontWeight.Bold,                    
modifier = Modifier                        .clip(RoundedCornerShape(50))                        .clickable(onClick = onCreateWallet)                        .padding(horizontal = 8.dp, vertical = 4.dp)                )            }
Spacer(Modifier.height(6.dp))
if (vm.wallets.isEmpty()) {
Text("No wallets yet.", color = Muted, fontSize = 12.sp)            }
Column(                
modifier = Modifier                    .fillMaxWidth()                    .heightIn(max = 240.dp)                    .verticalScroll(rememberScrollState())            ) {                
vm.wallets.forEach { wallet ->                
val balance = vm.walletBalance(wallet.id)
val groupTotal = totalsByCurrency.firstOrNull { it.first == wallet.currency }?.second ?: 0.0                
val share = if (groupTotal > 0) (balance / groupTotal).toFloat().coerceIn(0f, 1f)
else 0f                
val isSelected = wallet.id == vm.selectedWalletId                
Column(modifier = Modifier.fillMaxWidth().padding(vertical = 7.dp)) {
Row(verticalAlignment = Alignment.CenterVertically) {
Box(                            
modifier = Modifier                                .clip(RoundedCornerShape(10.dp))                                .clickable { editingWallet = wallet }                        ) {
CategoryBadge(                                
wallet.name,                                
wallet.icon,                                
wallet.color.takeIf { it != 0 }?.let { Color(it) },                                42,                                17                            )                        }
Spacer(Modifier.width(10.dp))
Column(                            
modifier = Modifier                                .weight(1f)                                .clickable { vm.selectWallet(wallet.id) }                        ) {
Text(
wallet.name + if (isSelected) "  \u00B7  Selected" else "",
color = Ink,
fontSize = 13.sp,
fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
)
Text(money(balance, wallet.currency), color = Muted, fontSize = 11.sp)                        }
Box {
Text(                                
wallet.currency,                                
color = InkSoft,                                
fontSize = 10.sp,                                
fontWeight = FontWeight.SemiBold,                                
modifier = Modifier                                    .clip(RoundedCornerShape(50))                                    .background(Chip)                                    .clickable { walletCurrencyMenu = wallet.id }                                    .padding(horizontal = 8.dp, vertical = 4.dp)                            )
DropdownMenu(                                
expanded = walletCurrencyMenu == wallet.id,                                
onDismissRequest = { walletCurrencyMenu = null },                                
modifier = Modifier.background(SurfaceWhite)                            ) {                                
CURRENCIES.forEach { code ->
DropdownMenuItem(                                        
text = {
Text(                                                
code + "   " + (CURRENCY_SYMBOLS[code] ?: ""),                                                
color = Ink,                                                
fontWeight = if (code == wallet.currency) FontWeight.Bold else FontWeight.Normal                                            )                                        },                                        
onClick = {                                            
vm.updateWalletCurrency(wallet.id, code)                                            
walletCurrencyMenu = null                                        }                                    )                                }                            }                        }
IconButton(                                
onClick = { editingWallet = wallet },                                
modifier = Modifier.size(32.dp)                            ) {
Icon(Icons.Filled.Edit, contentDescription = "Edit wallet", tint = Ink, modifier = Modifier.size(18.dp))                            }
if (vm.wallets.size > 1) {
IconButton(                                
onClick = { pendingDeleteWallet = wallet },                                
modifier = Modifier.size(32.dp)                            ) {
Icon(Icons.Filled.Delete, contentDescription = "Delete wallet", tint = Red, modifier = Modifier.size(18.dp))                            }                        }                    }
Spacer(Modifier.height(6.dp))
Box(                        
modifier = Modifier.fillMaxWidth().height(5.dp)                            .clip(RoundedCornerShape(3.dp)).background(Track)                    ) {
Box(                            
modifier = Modifier.fillMaxWidth(share).fillMaxHeight()                                .clip(RoundedCornerShape(3.dp)).background(Green)                        )                    }                }            }            }        }
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp)        ) {
Row(                
modifier = Modifier.fillMaxWidth(),                
horizontalArrangement = Arrangement.SpaceBetween,                
verticalAlignment = Alignment.CenterVertically            ) {
Text("DEBTS", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.SemiBold)
TextButton(onClick = { showAddDebt = true }) {
Text("+ Add", color = Green, fontSize = 12.sp, fontWeight = FontWeight.Bold) }            }
Spacer(Modifier.height(8.dp))
Row(                
modifier = Modifier.fillMaxWidth(),                
horizontalArrangement = Arrangement.spacedBy(8.dp)            ) {
Box(modifier = Modifier.weight(1f)) {
SmallFilterField(                        
label = "Person",                        
value = debtPersonFilter ?: "All persons",                        
onClick = { debtPersonMenu = true }                    )
DropdownMenu(                        
expanded = debtPersonMenu,                        
onDismissRequest = { debtPersonMenu = false },                        
modifier = Modifier.background(SurfaceWhite)                    ) {
DropdownMenuItem(                            
text = {
Text("All persons", color = Ink) },                            
onClick = { debtPersonFilter = null; debtPersonMenu = false }                        )                        
vm.debts.map { it.name }.distinct().sorted().forEach { person ->
DropdownMenuItem(                                
text = {
Text(person, color = Ink) },                                
onClick = { debtPersonFilter = person; debtPersonMenu = false }                            )                        }                    }                }
Box(modifier = Modifier.weight(1f)) {
SmallFilterField(                        
label = "Date",                        
value = if (debtDateFilter == FilterMode.ALL) "All time" else debtDateFilter.label,                        
onClick = { debtDateMenu = true }                    )
DropdownMenu(                        
expanded = debtDateMenu,                        
onDismissRequest = { debtDateMenu = false },                        
modifier = Modifier.background(SurfaceWhite)                    ) {                        
FilterMode.entries.forEach { mode ->
DropdownMenuItem(                                
text = {
Text(                                        
mode.label,                                        
color = Ink,                                        
fontWeight = if (debtDateFilter == mode) FontWeight.Bold else FontWeight.Normal                                    )                                },                                
onClick = { debtDateFilter = mode; debtDateMenu = false }                            )                        }                    }                }            }
Spacer(Modifier.height(8.dp))
val filteredDebts = vm.debts                .filter { debt ->                    (debt.walletId.isBlank() || debt.walletId == selectedWallet?.id) &&                        (debtPersonFilter == null || debt.name == debtPersonFilter) &&                        
debt.dateMillis >= periodStart(debtDateFilter)                }                .sortedByDescending { it.dateMillis }
if (filteredDebts.isEmpty()) {
Text("No debt transactions for this filter.", color = Muted, fontSize = 12.sp)            }
else {
Column(                    
modifier = Modifier                        .fillMaxWidth()                        .heightIn(max = 290.dp)                        .verticalScroll(rememberScrollState())                ) {                    
filteredDebts.forEach { debt ->                        
val caption = debt.kind.label + "  \u00B7  " + friendlyDay(debt.dateMillis) +
(listOf(debt.place, debt.contact).filter { it.isNotBlank() }.joinToString("  \u00B7  ").let { if (it.isBlank()) "" else "  \u00B7  $it" }) +
(if (debt.settled) "  \u00B7  Settled" else "")
DebtRow(                            
debt = debt,                            
currency = selectedCurrency,                            
caption = caption,                            
onDelete = { vm.deleteDebt(debt.id) },                            
onEdit = { editingDebt = debt }                        )                    }                }
val owings = filteredDebts.filter { !it.settled && it.kind == DebtKind.BORROW }.sumOf { it.amount }
val receivables = filteredDebts.filter { !it.settled && it.kind == DebtKind.LEND }.sumOf { it.amount }
if (owings > 0.0 || receivables > 0.0) {
Spacer(Modifier.height(6.dp))
if (owings > 0.0) {
Text("Owe: " + money(owings, selectedCurrency), color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold)                    }
if (receivables > 0.0) {
Text("Owed to you: " + money(receivables, selectedCurrency), color = Green, fontSize = 11.sp, fontWeight = FontWeight.Bold)                    }                }            }        }
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp)        ) {
Row(                
modifier = Modifier.fillMaxWidth(),                
horizontalArrangement = Arrangement.SpaceBetween,                
verticalAlignment = Alignment.CenterVertically            ) {
Text("Recent activity", color = Ink, fontSize = 14.sp, fontWeight = FontWeight.Bold)
TextButton(onClick = onSeeAll, contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)) {
Text("See all", color = Green, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)                }            }
if (recent.isEmpty()) {
Text("No activity yet.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(vertical = 8.dp))            }
else {
Column(                    
modifier = Modifier                        .fillMaxWidth()                        .heightIn(max = 260.dp)                        .verticalScroll(rememberScrollState())                ) {                    
recent.forEach { tx ->                    
Row(                        
modifier = Modifier.fillMaxWidth().padding(vertical = 7.dp),                        
verticalAlignment = Alignment.CenterVertically                    ) {
Box(                            
modifier = Modifier.size(8.dp).clip(CircleShape)                                .background(if (tx.income) Green else Red)                        )
Spacer(Modifier.width(10.dp))
Column(modifier = Modifier.weight(1f)) {
Text(tx.category, color = Ink, fontSize = 13.sp, fontWeight = FontWeight.Medium)
Text(                                
listOf(tx.subCategory, friendlyDay(tx.dateMillis))                                    .filter { it.isNotBlank() }                                    .joinToString(" \u00B7 "),                                
color = Muted,                                
fontSize = 10.sp,                                
maxLines = 1,                                
overflow = TextOverflow.Ellipsis                            )                        }
Text(                            
signedMoney(tx.amount, vm.walletCurrency(tx.walletId), tx.income),                            
color = if (tx.income) Green else Red,                            
fontSize = 12.sp,                            
fontWeight = FontWeight.Bold                        )                    }                }                }            }        }
if (showAddDebt) {
AddDebtDialog(vm = vm, onDismiss = { showAddDebt = false })        }        
editingDebt?.let { debt ->
AddDebtDialog(vm = vm, existing = debt, onDismiss = { editingDebt = null })        }        
editingWallet?.let { wallet ->
CreateWalletDialog(                
vm = vm,                
onDismiss = { editingWallet = null },                
onDelete = { target ->                    
editingWallet = null                    
pendingDeleteWallet = target                },                
existing = wallet            )        }        
pendingDeleteWallet?.let { wallet ->
AlertDialog(                
onDismissRequest = { pendingDeleteWallet = null },                
containerColor = SurfaceWhite,                
title = {
Text("Delete wallet?", fontWeight = FontWeight.Bold) },                
text = {
Text("This removes \"" + wallet.name + "\" and all of its transactions.") },                
confirmButton = {
TextButton(onClick = {                        
vm.deleteWallet(wallet.id)                        
pendingDeleteWallet = null                        
Toast.makeText(context, translateText("Wallet deleted", vm.languageCode), Toast.LENGTH_SHORT).show()                    }) {
Text("Delete", color = Red, fontWeight = FontWeight.Bold) }                },                
dismissButton = {
TextButton(onClick = { pendingDeleteWallet = null }) {
Text("Cancel", color = Muted) }                }            )        }
Spacer(Modifier.height(88.dp))    }}
@Composable
private fun DebtRow(    
debt: Debt,    
currency: String,    
caption: String,    
onDelete: () -> Unit,    
onEdit: () -> Unit) {
Row(        
modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),        
verticalAlignment = Alignment.CenterVertically    ) {
Column(modifier = Modifier.weight(1f)) {
Text(debt.name, color = Ink, fontSize = 13.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
Text(caption, color = Muted, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)        }
Text(            
money(debt.amount, currency),            
color = when (debt.kind) {                
DebtKind.BORROW, DebtKind.LEND_COLLECTION -> Amber                
DebtKind.REPAY, DebtKind.LEND -> Blue            },            
fontSize = 13.sp,            
fontWeight = FontWeight.Bold,            
textAlign = TextAlign.End,            
modifier = Modifier.width(92.dp)        )
Spacer(Modifier.width(6.dp))
IconButton(onClick = onEdit, modifier = Modifier.size(32.dp)) {
Icon(Icons.Filled.Edit, contentDescription = "Edit debt", tint = Muted, modifier = Modifier.size(18.dp))        }
IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
Icon(Icons.Filled.Delete, contentDescription = "Delete debt", tint = Muted, modifier = Modifier.size(20.dp))        }    }}
@Composable
private fun SmallFilterField(    
label: String,    
value: String,    
onClick: () -> Unit,    
modifier: Modifier = Modifier) {
Row(        
modifier = modifier            .clip(RoundedCornerShape(8.dp))            .background(Field)            .clickable(onClick = onClick)            .padding(horizontal = 8.dp, vertical = 6.dp),        
verticalAlignment = Alignment.CenterVertically    ) {
Text("$label:", color = Muted, fontSize = 9.sp)
Spacer(Modifier.width(4.dp))
Text(            
value,            
color = Ink,            
fontSize = 11.sp,            
maxLines = 1,            
overflow = TextOverflow.Ellipsis,            
modifier = Modifier.weight(1f)        )
Icon(            
Icons.Filled.KeyboardArrowDown,            
contentDescription = null,            
tint = Muted,            
modifier = Modifier.size(14.dp)        )    }}
@Composable
private fun AddDebtDialog(    
vm: WalletViewModel,    
onDismiss: () -> Unit,    
existing: Debt? = null,
initialKind: DebtKind = DebtKind.BORROW) {
var kind by remember { mutableStateOf(existing?.kind ?: initialKind) }
var name by remember { mutableStateOf(existing?.name ?: "") }
var place by remember { mutableStateOf(existing?.place ?: "") }
var contact by remember { mutableStateOf(existing?.contact ?: "") }
var amount by remember { mutableStateOf(existing?.amount?.toString() ?: "") }
var linkedId by remember { mutableStateOf<String?>(null) }
var linkMenu by remember { mutableStateOf(false) }
var personMenu by remember { mutableStateOf(false) }
var dateMillis by remember { mutableLongStateOf(existing?.dateMillis ?: System.currentTimeMillis()) }
var calcTarget by remember { mutableStateOf(false) }
var error by remember { mutableStateOf<String?>(null) }
val context = LocalContext.current    
val linkableSource = when (kind) {
DebtKind.REPAY -> DebtKind.BORROW
DebtKind.LEND_COLLECTION -> DebtKind.LEND        
else -> null    }
val linkable = if (linkableSource == null) emptyList()
else vm.debts.filter { !it.settled && it.kind == linkableSource }
val linked = linkable.firstOrNull { it.id == linkedId }
val personSuggestions = if (linked != null || name.isBlank()) emptyList()
else vm.debts.map { it.name }.distinct().sorted()        .filter { it.contains(name.trim(), ignoreCase = true) && !it.equals(name.trim(), ignoreCase = true) }
AlertDialog(        
onDismissRequest = onDismiss,        
containerColor = SurfaceWhite,        
title = {
Text(if (existing == null) "Debt transaction" else "Edit debt", fontWeight = FontWeight.Bold) },        
text = {
Column(                
modifier = Modifier                    .verticalScroll(rememberScrollState())                    .padding(end = 4.dp),                
verticalArrangement = Arrangement.spacedBy(10.dp)            ) {
Text("TYPE", color = Muted, fontSize = 10.sp, letterSpacing = 1.sp, fontWeight = FontWeight.SemiBold)
Row(                    
modifier = Modifier                        .fillMaxWidth()                        .clip(RoundedCornerShape(50))                        .background(Chip)                        .padding(4.dp)                ) {                    
listOf(DebtKind.BORROW, DebtKind.REPAY, DebtKind.LEND, DebtKind.LEND_COLLECTION)                        .forEach { option ->                            
Box(                                
modifier = Modifier                                    .weight(1f)                                    .clip(RoundedCornerShape(50))                                    .background(if (kind == option) Accent else Color.Transparent)                                    .clickable {                                        
kind = option                                        
linkedId = null                                        
error = null                                    }                                    .padding(vertical = 8.dp),                                
contentAlignment = Alignment.Center                            ) {
Text(                                    
option.label,                                    
color = if (kind == option) OnAccent else Muted,                                    
fontSize = 9.sp,                                    
fontWeight = FontWeight.SemiBold,                                    
textAlign = TextAlign.Center                                )                            }                        }                }
if (linkableSource != null) {
Box {
OutlinedTextField(                            
value = linked?.name ?: "Record only (no link)",                            
onValueChange = {},                            
readOnly = true,                            
label = {
Text("Link to " + linkableSource.label.lowercase(Locale.getDefault())) },                            
trailingIcon = {
Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null) },                            
modifier = Modifier.fillMaxWidth()                        )
Box(Modifier.matchParentSize().clickable { linkMenu = true })
DropdownMenu(                            
expanded = linkMenu,                            
onDismissRequest = { linkMenu = false },                            
modifier = Modifier.background(SurfaceWhite)                        ) {
DropdownMenuItem(                                
text = {
Text("Record only (no link)", color = Ink) },                                
onClick = { linkedId = null; linkMenu = false }                            )                            
linkable.forEach { debt ->
DropdownMenuItem(                                    
text = {
Text(debt.name + "  \u00B7  " + money(debt.amount, vm.currency), color = Ink) },                                    
onClick = { linkedId = debt.id; linkMenu = false }                                )                            }                        }                    }                }
Box {
OutlinedTextField(                        
value = linked?.name ?: name,                        
onValueChange = { val text = capitalizeFirst(it); name = text; personMenu = text.isNotBlank(); error = null },                        
readOnly = linked != null,                        
label = {
Text("Person") },                        
singleLine = true,                        
modifier = Modifier.fillMaxWidth()                    )
DropdownMenu(                        
expanded = personMenu && personSuggestions.isNotEmpty(),                        
onDismissRequest = { personMenu = false },                        
modifier = Modifier.background(SurfaceWhite)                    ) {                        
personSuggestions.forEach { person ->
DropdownMenuItem(                                
text = {
Text(person, color = Ink) },                                
onClick = { name = person; personMenu = false }                            )                        }                    }                }
OutlinedTextField(
value = place,
onValueChange = { place = capitalizeFirst(it); error = null },
label = { Text("Native Place (required)") },
singleLine = true,
isError = error == "Native Place is required.",
modifier = Modifier.fillMaxWidth()
)
OutlinedTextField(
value = contact,
onValueChange = { contact = capitalizeFirst(it) },
label = { Text("Contact No. (optional)") },
singleLine = true,
modifier = Modifier.fillMaxWidth()
)
Box {
OutlinedTextField(                        
value = linked?.amount?.toString() ?: amount,                        
onValueChange = { amount = normalizeAmountInput(it); error = null },                        
readOnly = true,                        
label = {
Text("Amount") },                        
singleLine = true,                        
modifier = Modifier.fillMaxWidth()                    )
Box(                        Modifier                            .matchParentSize()                            .clickable(enabled = linked == null) { calcTarget = true }                    )                }
Box {
OutlinedTextField(                        
value = dayFormat().format(Date(dateMillis)) + "  " +
SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(dateMillis)),                        
onValueChange = {},                        
readOnly = true,                        
label = {
Text("Date & time") },                        
trailingIcon = {
Icon(Icons.Filled.DateRange, contentDescription = null) },                        
modifier = Modifier.fillMaxWidth()                    )
Box(                        
modifier = Modifier.matchParentSize().clickable {
val cal = Calendar.getInstance().apply { timeInMillis = dateMillis }
DatePickerDialog(                                
context,                                { _, year, month, day ->                                    
val picked = Calendar.getInstance().apply {                                        
set(year, month, day, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE))                                    }                                    
dateMillis = picked.timeInMillis
TimePickerDialog(                                        
context,                                        { _, hour, minute ->                                            
dateMillis = Calendar.getInstance().apply {                                                
timeInMillis = picked.timeInMillis                                                
set(Calendar.HOUR_OF_DAY, hour)                                                
set(Calendar.MINUTE, minute)                                            }.timeInMillis                                        },                                        
cal.get(Calendar.HOUR_OF_DAY),                                        
cal.get(Calendar.MINUTE),                                        
true                                    ).show()                                },                                
cal.get(Calendar.YEAR),                                
cal.get(Calendar.MONTH),                                
cal.get(Calendar.DAY_OF_MONTH)                            ).show()                        }                    )                }
Text(                    
when (kind) {
DebtKind.BORROW -> "You receive money and owe it back."
DebtKind.REPAY -> "You pay back money you borrowed."
DebtKind.LEND -> "You give money that should be returned."
DebtKind.LEND_COLLECTION -> "You receive back money you lent."                    },                    
color = Muted,                    
fontSize = 11.sp                )                
error?.let {
Text(it, color = Red, fontSize = 12.sp) }            }        },        
confirmButton = {
TextButton(onClick = {
if (linked != null) {                    
vm.addDebt("", 0.0, kind, linked.id, dateMillis, place = place, contact = contact)                    
onDismiss()
return@TextButton                }
val amt = amount.replace(",", ".").toDoubleOrNull()
if (name.trim().isBlank()) {                    
error = "Enter a name."                }
else if (place.trim().isBlank()) {
error = "Native Place is required."
}
else if (amt == null || amt <= 0.0) {                    
error = "Enter a valid amount."                }
else {
if (existing != null) {                        
vm.updateDebt(existing.id, name, amt, kind, dateMillis, place, contact)                    }
else {                        
vm.addDebt(name, amt, kind, dateMillis = dateMillis, place = place, contact = contact)                    }                    
onDismiss()                }            }) {
Text(if (existing == null) "Add" else "Save", color = Green, fontWeight = FontWeight.Bold) }        },        
dismissButton = {
TextButton(onClick = onDismiss) {
Text("Cancel", color = Muted) }        }    )
if (calcTarget) {
CalculatorDialog("Amount", amount, { amount = it }, { calcTarget = false })    }}
// ---------------------------------------------------------------------------// Settings tab// ---------------------------------------------------------------------------
@Composable
private fun BackupRow(title: String, subtitle: String, onClick: () -> Unit) {
Row(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(12.dp))
.background(Field)
.clickable(onClick = onClick)
.padding(horizontal = 12.dp, vertical = 10.dp),
verticalAlignment = Alignment.CenterVertically
) {
Column(modifier = Modifier.weight(1f)) {
Text(title, color = Ink, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
Text(subtitle, color = Muted, fontSize = 10.sp)
}
Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Muted)
}
}
@Composable
private fun SettingsTab(vm: WalletViewModel, onBack: () -> Unit) {
val context = LocalContext.current    
var currencyMenu by remember { mutableStateOf(false) }
var themeMenu by remember { mutableStateOf(false) }
var languageMenu by remember { mutableStateOf(false) }
var confirmClear by remember { mutableStateOf(false) }
var confirmClearAll by remember { mutableStateOf(false) }
var pendingClearWallet by remember { mutableStateOf<Wallet?>(null) }
var editingCategory by remember { mutableStateOf<CategoryGroup?>(null) }
var addingCategoryFor by remember { mutableStateOf<Boolean?>(null) }
var categoryWindowFor by remember { mutableStateOf<Boolean?>(null) }
var backupMenu by remember { mutableStateOf<String?>(null) }
val dbBackupLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/octet-stream")) { uri ->
if (uri != null) {
runCatching { BackupManager.backupToUri(context, uri) }
.onSuccess { Toast.makeText(context, translateText("Database backup saved", vm.languageCode), Toast.LENGTH_SHORT).show() }
.onFailure { Toast.makeText(context, translateText("Backup failed", vm.languageCode), Toast.LENGTH_SHORT).show() }
}
}
val dbRestoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
if (uri != null) {
runCatching {
BackupManager.restoreFromUri(context, uri)
vm.reload()
}
.onSuccess { Toast.makeText(context, translateText("Database restored", vm.languageCode), Toast.LENGTH_SHORT).show() }
.onFailure { Toast.makeText(context, translateText("Restore failed", vm.languageCode), Toast.LENGTH_SHORT).show() }
}
}
val excelLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/vnd.ms-excel")) { uri ->
if (uri != null) {
runCatching { BackupManager.exportTransactions(context, uri, true) }
.onSuccess { Toast.makeText(context, translateText("Excel exported", vm.languageCode), Toast.LENGTH_SHORT).show() }
.onFailure { Toast.makeText(context, translateText("Export failed", vm.languageCode), Toast.LENGTH_SHORT).show() }
}
}
val csvLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/csv")) { uri ->
if (uri != null) {
runCatching { BackupManager.exportTransactions(context, uri, false) }
.onSuccess { Toast.makeText(context, translateText("CSV exported", vm.languageCode), Toast.LENGTH_SHORT).show() }
.onFailure { Toast.makeText(context, translateText("Export failed", vm.languageCode), Toast.LENGTH_SHORT).show() }
}
}
Column(        
modifier = Modifier            .fillMaxSize()            .verticalScroll(rememberScrollState())            .padding(horizontal = 16.dp),        
verticalArrangement = Arrangement.spacedBy(12.dp)    ) {
Row(modifier = Modifier.fillMaxWidth().padding(top = 14.dp), verticalAlignment = Alignment.CenterVertically) {
IconButton(onClick = onBack) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Ink)
}
Column(modifier = Modifier.weight(1f)) {
Text("SETTINGS", color = Muted, fontSize = 10.sp, letterSpacing = 1.6.sp, fontWeight = FontWeight.SemiBold)
Text("Preferences", color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)
}
}
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp)        ) {
Text("DEFAULT CURRENCY", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.SemiBold)
Spacer(Modifier.height(2.dp))
Text(                "Used for new wallets unless you pick another currency.",                
color = Muted,                
fontSize = 11.sp            )
Spacer(Modifier.height(8.dp))
Box {
Row(                    
modifier = Modifier                        .fillMaxWidth()                        .clip(RoundedCornerShape(12.dp))                        .background(Field)                        .clickable { currencyMenu = true }                        .padding(horizontal = 12.dp, vertical = 12.dp),                    
horizontalArrangement = Arrangement.SpaceBetween,                    
verticalAlignment = Alignment.CenterVertically                ) {
Text(                        
vm.currency + "   " + (CURRENCY_SYMBOLS[vm.currency] ?: ""),                        
color = Ink,                        
fontSize = 14.sp,                        
fontWeight = FontWeight.SemiBold                    )
Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null, tint = Muted)                }
DropdownMenu(                    
expanded = currencyMenu,                    
onDismissRequest = { currencyMenu = false },                    
modifier = Modifier.background(SurfaceWhite)                ) {                    
CURRENCIES.forEach { code ->
DropdownMenuItem(                            
text = {
Text(                                    
code + "   " + (CURRENCY_SYMBOLS[code] ?: ""),                                    
color = Ink,                                    
fontWeight = if (code == vm.currency) FontWeight.Bold else FontWeight.Normal                                )                            },                            
onClick = {                                
vm.updateCurrency(code)                                
currencyMenu = false                            }                        )                    }                }            }        }
Column(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(18.dp))
.background(SurfaceWhite)
.border(1.dp, Line, RoundedCornerShape(18.dp))
.padding(16.dp)
) {
Text("LANGUAGE", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.SemiBold)
Spacer(Modifier.height(2.dp))
Text("Choose your preferred language.", color = Muted, fontSize = 11.sp)
Spacer(Modifier.height(8.dp))
val selectedLang = LANGUAGES.firstOrNull { it.code == vm.languageCode } ?: LANGUAGES.first()
Row(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(12.dp))
.background(Field)
.clickable { languageMenu = true }
.padding(horizontal = 12.dp, vertical = 12.dp),
horizontalArrangement = Arrangement.SpaceBetween,
verticalAlignment = Alignment.CenterVertically
) {
Column {
Text(selectedLang.code.uppercase(Locale.getDefault()), color = Ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
Text(selectedLang.name, color = Muted, fontSize = 11.sp)
}
Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null, tint = Muted)
}
}
if (languageMenu) {
AlertDialog(
onDismissRequest = { languageMenu = false },
containerColor = SurfaceWhite,
title = { Text("Select language", fontWeight = FontWeight.Bold) },
text = {
LazyColumn(modifier = Modifier.fillMaxWidth().heightIn(max = 380.dp)) {
items(LANGUAGES) { lang ->
Row(
modifier = Modifier
.fillMaxWidth()
.clickable {
vm.setLanguage(lang.code)
languageMenu = false
}
.padding(horizontal = 6.dp, vertical = 10.dp),
verticalAlignment = Alignment.CenterVertically
) {
Column(modifier = Modifier.weight(1f)) {
Text(lang.code.uppercase(Locale.getDefault()), color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
Text(lang.name, color = Muted, fontSize = 11.sp)
}
if (lang.code == vm.languageCode) {
Icon(Icons.Filled.Check, contentDescription = null, tint = Green, modifier = Modifier.size(18.dp))
}
}
}
}
},
confirmButton = {
TextButton(onClick = { languageMenu = false }) { Text("Close", color = Muted) }
}
)
}

Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp)        ) {
Text("CATEGORY MANAGEMENT", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.SemiBold)
Spacer(Modifier.height(8.dp))            
listOf(true, false).forEach { isIncome ->                
Row(                    
modifier = Modifier                        .fillMaxWidth()                        .clip(RoundedCornerShape(12.dp))                        .background(Field)                        .clickable { categoryWindowFor = isIncome }                        .padding(horizontal = 12.dp, vertical = 10.dp),                    
verticalAlignment = Alignment.CenterVertically                ) {
CategoryBadge(                        
if (isIncome) "Income" else "Expense",                        
if (isIncome) "\uD83D\uDCBC" else "\uD83D\uDED2",                        
size = 30,                        
fontSize = 14                    )
Spacer(Modifier.width(10.dp))
Column(modifier = Modifier.weight(1f)) {
Text(                            
if (isIncome) "INCOME CATEGORIES" else "EXPENSE CATEGORIES",                            
color = Ink,                            
fontSize = 12.sp,                            
fontWeight = FontWeight.SemiBold                        )
Text(                            
vm.categoriesFor(isIncome).size.toString() + " categories",                            
color = Muted,                            
fontSize = 9.sp                        )                    }
Text(                        "+ Add",                        
color = Green,                        
fontSize = 12.sp,                        
fontWeight = FontWeight.Bold,                        
modifier = Modifier                            .clip(RoundedCornerShape(50))                            .clickable { addingCategoryFor = isIncome }                            .padding(horizontal = 8.dp, vertical = 4.dp)                    )                }
if (isIncome)
Spacer(Modifier.height(10.dp))            }        }
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp)        ) {
Text("APPEARANCE", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.SemiBold)
Spacer(Modifier.height(6.dp))
Text(                "Theme for the app.",                
color = Muted,                
fontSize = 11.sp            )
Spacer(Modifier.height(8.dp))
Box {
OutlinedTextField(                    
value = vm.themeMode.label,                    
onValueChange = {},                    
readOnly = true,                    
label = {
Text("Theme") },                    
trailingIcon = {
Icon(                            
imageVector = if (themeMenu) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,                            
contentDescription = null                        )                    },                    
modifier = Modifier.fillMaxWidth()                )
Box(                    
modifier = Modifier                        .matchParentSize()                        .clickable { themeMenu = true }                )
DropdownMenu(                    
expanded = themeMenu,                    
onDismissRequest = { themeMenu = false },                    
modifier = Modifier.background(SurfaceWhite)                ) {                    
ThemeMode.entries.forEach { mode ->
DropdownMenuItem(                            
text = {
Text(                                    
mode.label,                                    
color = Ink,                                    
fontWeight = if (vm.themeMode == mode) FontWeight.Bold else FontWeight.Normal                                )                            },                            
trailingIcon = {
if (vm.themeMode == mode) {
Icon(Icons.Filled.Check, contentDescription = null, tint = Green, modifier = Modifier.size(18.dp))                                }                            },                            
onClick = {                                
vm.setTheme(mode)                                
themeMenu = false                            }                        )                    }                }            }        }
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp)        ) {
Text("BACKUP", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.SemiBold)
Spacer(Modifier.height(8.dp))
BackupRow("GOOGLE DRIVE", "Back up & restore with linked Google account") { backupMenu = "google" }
Spacer(Modifier.height(6.dp))
BackupRow("LOCAL", "Backup and restore the full database, including icons and avatars") { backupMenu = "local" }
Spacer(Modifier.height(6.dp))
BackupRow("EXPORT", "Export transactions to Excel or CSV") { backupMenu = "export" }
Spacer(Modifier.height(6.dp))
BackupRow("CLEAR DATA", "Clear transactions or remove all wallets") { backupMenu = "clear" }        }
Column(            
modifier = Modifier                .fillMaxWidth()                .clip(RoundedCornerShape(18.dp))                .background(SurfaceWhite)                .border(1.dp, Line, RoundedCornerShape(18.dp))                .padding(16.dp)        ) {
Text("ABOUT", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.SemiBold)
Spacer(Modifier.height(8.dp))
DetailLine("App", "Wallet Manager")
Spacer(Modifier.height(4.dp))
DetailLine("Version", "1.0")        }
Spacer(Modifier.height(88.dp))    }
if (confirmClear) {
AlertDialog(
onDismissRequest = { confirmClear = false },
containerColor = SurfaceWhite,
title = {
Row(verticalAlignment = Alignment.CenterVertically) {
IconButton(onClick = { confirmClear = false }) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Ink)
}
Text("Clear transaction data", fontWeight = FontWeight.Bold)
}
},
text = {
Column {
Text("Select the wallet whose transactions and debts will be deleted. The wallet itself is kept.", color = Muted, fontSize = 11.sp)
Spacer(Modifier.height(8.dp))
if (vm.wallets.isEmpty()) {
Text("No wallets available.", color = Muted, fontSize = 12.sp)
} else {
Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState())) {
vm.wallets.forEach { wallet ->
Text(
wallet.name,
color = Red,
fontSize = 13.sp,
fontWeight = FontWeight.SemiBold,
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(10.dp))
.background(Field)
.clickable {
pendingClearWallet = wallet
confirmClear = false
}
.padding(horizontal = 12.dp, vertical = 12.dp)
)
Spacer(Modifier.height(4.dp))
}
}
}
}
},
confirmButton = {
TextButton(onClick = { confirmClear = false }) { Text("Cancel", color = Muted) }
}
)
}
if (pendingClearWallet != null) {
val target = pendingClearWallet!!
AlertDialog(
onDismissRequest = { pendingClearWallet = null },
containerColor = SurfaceWhite,
title = {
Row(verticalAlignment = Alignment.CenterVertically) {
IconButton(onClick = { pendingClearWallet = null }) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Ink)
}
Text("Clear ${target.name}?", fontWeight = FontWeight.Bold)
}
},
text = { Text("This permanently deletes all transactions of \"${target.name}\" and all debts. The wallet will be kept.") },
confirmButton = {
TextButton(onClick = {
vm.clearWalletData(target.id)
pendingClearWallet = null
Toast.makeText(context, translateText("Transaction data cleared", vm.languageCode), Toast.LENGTH_SHORT).show()
}) {
Text("Clear", color = Red, fontWeight = FontWeight.Bold)
}
},
dismissButton = {
TextButton(onClick = { pendingClearWallet = null }) {
Text("Cancel", color = Muted)
}
}
)
}
if (backupMenu == "google") {
var showAccountDialogInSettings by remember { mutableStateOf(false) }

AlertDialog(
onDismissRequest = { backupMenu = null },
containerColor = SurfaceWhite,
title = {
Row(verticalAlignment = Alignment.CenterVertically) {
IconButton(onClick = { backupMenu = null }) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Ink)
}
Text(translateText("Google Drive Backup", vm.languageCode), fontWeight = FontWeight.Bold)
}
},
text = {
Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
Column(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(12.dp))
.background(Field)
.padding(12.dp)
) {
Text(translateText("Linked Google Account", vm.languageCode), color = Muted, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
Spacer(Modifier.height(4.dp))
Row(
modifier = Modifier.fillMaxWidth(),
horizontalArrangement = Arrangement.SpaceBetween,
verticalAlignment = Alignment.CenterVertically
) {
Text(
vm.linkedGoogleAccount ?: translateText("No Google account linked", vm.languageCode),
color = Ink,
fontSize = 13.sp,
fontWeight = FontWeight.Bold,
modifier = Modifier.weight(1f)
)
TextButton(onClick = { showAccountDialogInSettings = true }) {
Text(
if (vm.linkedGoogleAccount == null) translateText("Link", vm.languageCode) else translateText("Change", vm.languageCode),
color = Blue,
fontWeight = FontWeight.Bold
)
}
}
if (vm.linkedGoogleAccount != null) {
TextButton(
onClick = { vm.setGoogleAccount(null) },
modifier = Modifier.align(Alignment.End)
) {
Text(translateText("Unlink", vm.languageCode), color = Red, fontSize = 11.sp)
}
}
}

Row(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(12.dp))
.background(Field)
.padding(12.dp),
horizontalArrangement = Arrangement.SpaceBetween,
verticalAlignment = Alignment.CenterVertically
) {
Column(modifier = Modifier.weight(1f)) {
Text(translateText("Auto Backup to Google Drive", vm.languageCode), color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
Text(
translateText("Back up app data automatically when leaving the app.", vm.languageCode),
color = Muted,
fontSize = 10.sp
)
}
Switch(
checked = vm.autoBackupEnabled,
onCheckedChange = { vm.setAutoBackup(it) },
colors = SwitchDefaults.colors(checkedThumbColor = SurfaceWhite, checkedTrackColor = Green)
)
}

if (vm.lastAutoBackupTime > 0) {
val dateFmt = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
Text(
translateText("Last backup", vm.languageCode) + ": " + dateFmt.format(Date(vm.lastAutoBackupTime)),
color = Muted,
fontSize = 10.sp
)
}

Spacer(Modifier.height(4.dp))

Button(
onClick = {
if (!isGoogleDriveInstalled(context)) {
openGoogleDrivePlayStore(context, vm.languageCode)
} else if (vm.linkedGoogleAccount.isNullOrBlank()) {
showAccountDialogInSettings = true
} else {
backupMenu = null
dbBackupLauncher.launch("wallet_google_backup.db")
vm.updateLastAutoBackupTime()
}
},
modifier = Modifier.fillMaxWidth(),
colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = OnAccent)
) {
Icon(Icons.Filled.Star, contentDescription = null, modifier = Modifier.size(16.dp))
Spacer(Modifier.width(8.dp))
Text(translateText("BACK UP TO GOOGLE DRIVE", vm.languageCode), fontSize = 12.sp, fontWeight = FontWeight.Bold)
}

OutlinedButton(
onClick = {
if (!isGoogleDriveInstalled(context)) {
openGoogleDrivePlayStore(context, vm.languageCode)
} else {
backupMenu = null
dbRestoreLauncher.launch(arrayOf("*/*"))
}
},
modifier = Modifier.fillMaxWidth()
) {
Icon(Icons.Filled.DateRange, contentDescription = null, modifier = Modifier.size(16.dp))
Spacer(Modifier.width(8.dp))
Text(translateText("RESTORE FROM GOOGLE DRIVE", vm.languageCode), fontSize = 12.sp, fontWeight = FontWeight.Bold)
}
}
},
confirmButton = {
TextButton(onClick = { backupMenu = null }) { Text(translateText("Close", vm.languageCode), color = Muted) }
}
)

if (showAccountDialogInSettings) {
LinkGoogleAccountDialog(
vm = vm,
onDismiss = { showAccountDialogInSettings = false },
onLinked = { showAccountDialogInSettings = false }
)
}
}
if (backupMenu == "local") {
AlertDialog(
onDismissRequest = { backupMenu = null },
containerColor = SurfaceWhite,
title = {
Row(verticalAlignment = Alignment.CenterVertically) {
IconButton(onClick = { backupMenu = null }) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Ink)
}
Text("Local backup", fontWeight = FontWeight.Bold)
}
},
text = {
Column {
Text(
"BACKUP DB",
color = Ink,
fontSize = 14.sp,
fontWeight = FontWeight.SemiBold,
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(10.dp))
.clickable {
backupMenu = null
dbBackupLauncher.launch("wallet_backup.db")
}
.padding(vertical = 12.dp)
)
Text("Save the whole app database and all images to a file.", color = Muted, fontSize = 10.sp)
HorizontalDivider(color = Line)
Spacer(Modifier.height(6.dp))
Text(
"RESTORE DB",
color = Ink,
fontSize = 14.sp,
fontWeight = FontWeight.SemiBold,
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(10.dp))
.clickable {
backupMenu = null
dbRestoreLauncher.launch(arrayOf("*/*"))
}
.padding(vertical = 12.dp)
)
Text("Replace current data with a previously saved database.", color = Muted, fontSize = 10.sp)
}
},
confirmButton = {
TextButton(onClick = { backupMenu = null }) { Text("Close", color = Muted) }
}
)
}
if (backupMenu == "export") {
AlertDialog(
onDismissRequest = { backupMenu = null },
containerColor = SurfaceWhite,
title = {
Row(verticalAlignment = Alignment.CenterVertically) {
IconButton(onClick = { backupMenu = null }) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Ink)
}
Text("Export", fontWeight = FontWeight.Bold)
}
},
text = {
Column {
Text(
"EXPORT EXCEL",
color = Ink,
fontSize = 14.sp,
fontWeight = FontWeight.SemiBold,
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(10.dp))
.clickable {
backupMenu = null
excelLauncher.launch("transactions.xls")
}
.padding(vertical = 12.dp)
)
HorizontalDivider(color = Line)
Spacer(Modifier.height(6.dp))
Text(
"EXPORT CSV",
color = Ink,
fontSize = 14.sp,
fontWeight = FontWeight.SemiBold,
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(10.dp))
.clickable {
backupMenu = null
csvLauncher.launch("transactions.csv")
}
.padding(vertical = 12.dp)
)
}
},
confirmButton = {
TextButton(onClick = { backupMenu = null }) { Text("Close", color = Muted) }
}
)
}
if (backupMenu == "clear") {
AlertDialog(
onDismissRequest = { backupMenu = null },
containerColor = SurfaceWhite,
title = {
Row(verticalAlignment = Alignment.CenterVertically) {
IconButton(onClick = { backupMenu = null }) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Ink)
}
Text("Clear data", fontWeight = FontWeight.Bold)
}
},
text = {
Column {
Text(
"CLEAR TRANSACTION DATA",
color = Red,
fontSize = 14.sp,
fontWeight = FontWeight.SemiBold,
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(10.dp))
.clickable {
backupMenu = null
confirmClear = true
}
.padding(vertical = 12.dp)
)
Text("Removes the current wallet's transactions and all debts. Wallets are kept.", color = Muted, fontSize = 10.sp)
HorizontalDivider(color = Line)
Spacer(Modifier.height(6.dp))
Text(
"CLEAR ALL WALLETS",
color = Red,
fontSize = 14.sp,
fontWeight = FontWeight.SemiBold,
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(10.dp))
.clickable {
backupMenu = null
confirmClearAll = true
}
.padding(vertical = 12.dp)
)
Text("Removes every wallet, transaction and debt. This cannot be undone.", color = Muted, fontSize = 10.sp)
}
},
confirmButton = {
TextButton(onClick = { backupMenu = null }) { Text("Close", color = Muted) }
}
)
}
if (confirmClearAll) {
AlertDialog(
onDismissRequest = { confirmClearAll = false },
containerColor = SurfaceWhite,
title = {
Row(verticalAlignment = Alignment.CenterVertically) {
IconButton(onClick = { confirmClearAll = false }) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Ink)
}
Text("Clear all wallets?", fontWeight = FontWeight.Bold)
}
},
text = { Text("This permanently deletes all wallets, their transactions and all debts. This cannot be undone.") },
confirmButton = {
TextButton(onClick = {
vm.clearAllWallets()
confirmClearAll = false
Toast.makeText(context, translateText("All wallets cleared", vm.languageCode), Toast.LENGTH_SHORT).show()
}) {
Text("Clear all", color = Red, fontWeight = FontWeight.Bold)
}
},
dismissButton = {
TextButton(onClick = { confirmClearAll = false }) {
Text("Cancel", color = Muted)
}
}
)
}
editingCategory?.let { group ->
CategoryEditDialog(            
vm = vm,            
existing = group,            
income = group.income,            
onDismiss = { editingCategory = null }        )    }    
addingCategoryFor?.let { isIncome ->
CategoryEditDialog(            
vm = vm,            
existing = null,            
income = isIncome,            
onDismiss = { addingCategoryFor = null }        )    }    
categoryWindowFor?.let { isIncome ->
CategoryManagerDialog(            
vm = vm,            
initialIncome = isIncome,            
onDismiss = { categoryWindowFor = null }        )    }}
private val ICON_CHOICES = listOf(    "\uD83C\uDF7D\uFE0F",    "\uD83D\uDED2",    "\uD83D\uDE98",    "\uD83D\uDECD\uFE0F",    "\uD83E\uDDFE",    "\uD83C\uDFE0",    "\uD83E\uDE7A",    "\uD83C\uDFAC",    "\uD83C\uDF93",    "\uD83D\uDCCC",    "\uD83D\uDCBC",    "\uD83D\uDCBB",    "\uD83C\uDFE2",    "\uD83D\uDCC8",    "\uD83C\uDF81",    "\uD83D\uDCB0",    "\u2615",    "\u2708\uFE0F",    "\u26BD",    "\uD83D\uCF13",    "\uD83D\uDD27",    "\uD83D\uDCD6",    "\uD83C\uDDED",    "\uD83D\uDC3E")
private val ICON_COLORS = listOf(
Color(0xFF1E8E5A),
Color(0xFFD6503F),
Color(0xFFD99A2B),
Color(0xFF3A6EA5),
Color(0xFF8A5CF6),
Color(0xFF0E9AA7),
Color(0xFFE06B9A),
Color(0xFF7A8B3B),
Color(0xFF15181D),
Color(0xFFF26A2E))
@Composable
private fun CategoryManagerDialog(    
vm: WalletViewModel,    
onDismiss: () -> Unit,    
initialIncome: Boolean? = null) {
var incomeMode by remember { mutableStateOf(initialIncome ?: false) }
var editing by remember { mutableStateOf<CategoryGroup?>(null) }
var adding by remember { mutableStateOf(false) }
val groups = vm.categoriesFor(incomeMode).filter { it.name != "Transfer" }
Dialog(onDismissRequest = onDismiss) {
Surface(            
modifier = Modifier                .fillMaxWidth()                .padding(horizontal = 24.dp, vertical = 24.dp),            
shape = RoundedCornerShape(24.dp),            
color = SurfaceWhite        ) {
Column(                
modifier = Modifier                    .fillMaxWidth()                    .heightIn(max = 520.dp)                    .verticalScroll(rememberScrollState())                    .padding(20.dp),                
verticalArrangement = Arrangement.spacedBy(10.dp)            ) {
Row(                    
modifier = Modifier.fillMaxWidth(),                    
horizontalArrangement = Arrangement.SpaceBetween,                    
verticalAlignment = Alignment.CenterVertically                ) {
Text(                        
when (initialIncome) {                            
true -> "INCOME CATEGORIES"                            
false -> "EXPENSE CATEGORIES"                            
null -> "CATEGORY MANAGEMENT"                        },                        
color = Muted,                        
fontSize = 10.sp,                        
letterSpacing = 1.6.sp,                        
fontWeight = FontWeight.SemiBold                    )
IconButton(onClick = onDismiss) {
Icon(Icons.Filled.Close, contentDescription = null, tint = Muted, modifier = Modifier.size(22.dp))                    }                }
if (initialIncome == null) {
ModePill(label = "Income", active = incomeMode, onClick = { incomeMode = true })
ModePill(label = "Expense", active = !incomeMode, onClick = { incomeMode = false })                }
Row(                    
modifier = Modifier                        .fillMaxWidth()                        .clip(RoundedCornerShape(12.dp))                        .background(Field)                        .clickable { adding = true }                        .padding(horizontal = 12.dp, vertical = 12.dp),                    
verticalAlignment = Alignment.CenterVertically                ) {
Box(                        
modifier = Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(Chip),                        
contentAlignment = Alignment.Center                    ) {
Icon(Icons.Filled.Add, contentDescription = null, tint = Accent, modifier = Modifier.size(18.dp))                    }
Spacer(Modifier.width(10.dp))
Column {
Text("Add category", color = Ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
Text("Create a new income or expense category", color = Muted, fontSize = 11.sp)                    }                }
HorizontalDivider(color = Line)
if (groups.isEmpty()) {
Text("No categories yet.", color = Muted, fontSize = 12.sp)                }
else {                    
groups.forEach { group ->
val locked = group.name == "Debt"
Row(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(14.dp))
.clickable(enabled = !locked) { editing = group }
.padding(vertical = 8.dp),                            
verticalAlignment = Alignment.CenterVertically                        ) {
CategoryBadge(group.name, group.icon, Color(group.color), 36, 16)
Spacer(Modifier.width(10.dp))
Column(modifier = Modifier.weight(1f)) {
Text(group.name, color = Ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
Text(
                                    (if (group.subcategories.isEmpty()) "No subcategories" else group.subcategories.size.toString() + " subcategories") + (if (group.income) "  Ã‚Â·  Income" else "  Ã‚Â·  Expense"),
color = Muted,                                    
fontSize = 11.sp                                )                            }
if (locked) {
Text("Fixed", color = Muted, fontSize = 9.sp)
} else {
IconButton(onClick = { editing = group }) {
Icon(Icons.Filled.Edit, contentDescription = "Edit category", tint = Muted, modifier = Modifier.size(20.dp))
}
}                        }                    }                }            }        }    }    
editing?.let { group ->
CategoryEditDialog(            
vm = vm,            
existing = group,            
income = group.income,            
onDismiss = { editing = null }        )    }
if (adding) {
CategoryEditDialog(            
vm = vm,            
existing = null,            
income = incomeMode,            
onDismiss = { adding = false }        )    }}
@Composable
private fun CategoryEditDialog(    
vm: WalletViewModel,    
existing: CategoryGroup?,    
income: Boolean = false,    
onDismiss: () -> Unit) {
var name by remember { mutableStateOf(existing?.name ?: "") }
var icon by remember { mutableStateOf(existing?.icon ?: "") }
var color by remember { mutableStateOf(if (existing != null && existing.color != 0) Color(existing.color)
else categoryColors.first()) }
var error by remember { mutableStateOf<String?>(null) }
var subs by remember(existing?.name, existing?.income, existing == null) { mutableStateOf(existing?.subcategories ?: emptyList()) }
var subIcons by remember(existing?.name, existing?.income, existing == null) { mutableStateOf(existing?.subIcons ?: emptyMap()) }
var subColors by remember(existing?.name, existing?.income, existing == null) { mutableStateOf(existing?.subColors ?: emptyMap()) }
var subEditor by remember { mutableStateOf<SubEditor?>(null) }
var pendingCrop by remember { mutableStateOf<android.net.Uri?>(null) }
val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->        
uri?.let { pendingCrop = it }    }
val finalName = capitalizeWords(name)
val finalIcon = icon.ifBlank { defaultCategoryIcon(finalName.ifBlank { "Category" }) }
val finalColor = if (color.toArgb() == 0) defaultCategoryColorArgb(finalName.ifBlank { "Category" })
else color.toArgb()
val isImageIcon = isImageUri(icon)
AlertDialog(        
onDismissRequest = onDismiss,        
containerColor = SurfaceWhite,        
title = {
Text(if (existing == null) "New category" 
else "Edit category", fontWeight = FontWeight.Bold) },        
text = {
Column(                
modifier = Modifier                    .verticalScroll(rememberScrollState())                    .padding(end = 4.dp),                
verticalArrangement = Arrangement.spacedBy(10.dp)            ) {
OutlinedTextField(                    
value = name,                    
onValueChange = { name = capitalizeFirst(it); error = null },                    
label = {
Text("Category name") },                    
singleLine = true,                    
isError = error != null,                    
modifier = Modifier.fillMaxWidth()                )
if (existing != null) {
Text(                        
if (existing.income) "Income category" 
else "Expense category",                        
color = Muted,                        
fontSize = 11.sp                    )                }
HorizontalDivider(color = Line)
Row(                    
modifier = Modifier.fillMaxWidth(),                    
verticalAlignment = Alignment.CenterVertically                ) {
CategoryBadge(finalName.ifBlank { "Category" }, finalIcon, Color(finalColor), 40, 18)
Spacer(Modifier.width(10.dp))
Column {
Text("Icon", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
Text("Pick an emoji or add one from your gallery", color = Muted, fontSize = 11.sp)                    }                }
LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {                    
items(ICON_CHOICES) { choice ->                        
Box(                            
modifier = Modifier                                .size(40.dp)                                .clip(RoundedCornerShape(12.dp))                                .background(if (!isImageIcon && icon == choice) Field 
else Color.Transparent)                                .border(1.dp, if (!isImageIcon && icon == choice) Accent 
else Line, RoundedCornerShape(12.dp))                                .clickable { icon = choice },                            
contentAlignment = Alignment.Center                        ) {
Text(choice, fontSize = 18.sp)                        }                    }                }
Row(                    
modifier = Modifier.fillMaxWidth(),                    
horizontalArrangement = Arrangement.spacedBy(8.dp),                    
verticalAlignment = Alignment.CenterVertically                ) {
Icon(Icons.Filled.Add, contentDescription = null, tint = Muted, modifier = Modifier.size(18.dp))
TextButton(onClick = { galleryLauncher.launch("image/*") }) {
Text("Add icon from gallery", color = Green, fontWeight = FontWeight.SemiBold, fontSize = 12.sp) }                }
Text("Icon background color", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {                    
items(ICON_COLORS) { c ->                        
Box(                            
modifier = Modifier                                .size(30.dp)                                .clip(CircleShape)                                .background(c)                                .border(2.dp, if (color == c) Ink 
else Color.Transparent, CircleShape)                                .clickable { color = c },                            
contentAlignment = Alignment.Center                        ) {
Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))                        }                    }                }
val colorHex = String.format(Locale.US, "#%06X", color.toArgb() and 0xFFFFFF)
Text("Icon background color: $colorHex", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
HorizontalDivider(color = Line)
if (existing == null) {
Text("New categories can have subcategories too.", color = Muted, fontSize = 11.sp)                }
else {
Text("SUBCATEGORIES", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.SemiBold)                }
Spacer(Modifier.height(2.dp))
if (subs.isEmpty()) {
Text("No subcategories yet.", color = Muted, fontSize = 11.sp)                }                
subs.forEachIndexed { index, sub ->                    
Row(                        
modifier = Modifier                            .fillMaxWidth()                            .clip(RoundedCornerShape(12.dp))                            .background(Chip)                            .clickable {                                
subEditor = SubEditor(                                    
index,                                    
sub,                                    
subIcons[sub] ?: "",                                    
subColors[sub] ?: 0                                )                            }                            .padding(horizontal = 12.dp, vertical = 10.dp),                        
verticalAlignment = Alignment.CenterVertically                    ) {
CategoryBadge(                            
sub,                            
subIcons[sub] ?: "",                            
subColors[sub]?.let { Color(it) },                            28,                            13                        )
Spacer(Modifier.width(10.dp))
Text(                            
sub,                            
color = Ink,                            
fontSize = 13.sp,                            
fontWeight = FontWeight.Medium,                            
modifier = Modifier.weight(1f),                            
maxLines = 1,                            
overflow = TextOverflow.Ellipsis                        )
Icon(                            
Icons.Filled.Edit,                            
contentDescription = "Edit subcategory",                            
tint = Muted,                            
modifier = Modifier.size(18.dp)                        )                    }                }
TextButton(                    
onClick = { subEditor = SubEditor(null, "") }                ) {
Text("+ Add subcategory", color = Green, fontWeight = FontWeight.Bold) }                
error?.let {
Text(it, color = Red, fontSize = 12.sp, modifier = Modifier.padding(top = 6.dp))                }            }        },        
confirmButton = {
TextButton(onClick = {
val trimmedName = name.trim()
val finalIconValue = icon.ifBlank { defaultCategoryIcon(trimmedName) }
val finalColorValue = if (color.toArgb() == 0) defaultCategoryColorArgb(trimmedName)
else color.toArgb()
if (trimmedName.isBlank()) {                    
error = "Enter a name."                }
else if (existing == null) {
if (!vm.addCategory(trimmedName, income, finalIconValue, finalColorValue)) {                        
error = "That name already exists."                    }
else {                        
subs.forEach { vm.addSubcategory(trimmedName, income, it) }                        
vm.setSubcategoryStyles(trimmedName, income, subIcons, subColors)                        
onDismiss()                    }                }
else {
if (!vm.updateCategory(existing.name, existing.income, finalIconValue, finalColorValue, subs, trimmedName)) {                        
error = "That name already exists."                    }
else {                        
vm.setSubcategoryStyles(trimmedName, income, subIcons, subColors)                        
onDismiss()                    }                }            }) {
Text(if (existing == null) "Create" 
else "Save", color = Green, fontWeight = FontWeight.Bold) }        },        
dismissButton = {
TextButton(onClick = onDismiss) {
Text("Cancel", color = Muted) }        }    )    
subEditor?.let { editor ->
SubcategoryEditDialog(            
title = if (editor.index == null) "Add subcategory" 
else "Edit subcategory",            
initial = editor.initial,            
initialIcon = editor.icon,            
initialColor = editor.color,            
existingNames = subs.filterIndexed { i, _ -> i != editor.index },            
onDismiss = { subEditor = null },            
onConfirm = { value, subIcon, subColor ->                
val oldKey = if (editor.index == null) null 
else subs[editor.index]                
subs = if (editor.index == null) subs + value
else subs.mapIndexed { i, s -> if (i == editor.index) value else s }                
subIcons = if (oldKey != null && oldKey != value) {                    (subIcons - oldKey) + (value to subIcon)                }
else {                    
subIcons + (value to subIcon)                }                
subColors = if (oldKey != null && oldKey != value) {                    (subColors - oldKey) + (value to subColor)                }
else {                    
subColors + (value to subColor)                }                
subEditor = null            },            
onDelete = if (editor.index == null) null 
else {                {
val oldKey = subs[editor.index]                    
subs = subs.filterIndexed { i, _ -> i != editor.index }                    
subIcons -= oldKey                    
subColors = subColors - oldKey                    
subEditor = null                }            }        )    }
pendingCrop?.let { uri ->
CropImageDialog(uri, onDismiss = { pendingCrop = null }, onCropped = { icon = it; error = null; pendingCrop = null })
}
}
@Composable
private fun SubcategoryEditDialog(    
title: String,    
initial: String,    
initialIcon: String = "",    
initialColor: Int = 0,    
existingNames: List<String>,    
onDismiss: () -> Unit,    
onConfirm: (String, String, Int) -> Unit,    
onDelete: (() -> Unit)? = null) {
var name by remember { mutableStateOf(initial) }
var icon by remember { mutableStateOf(initialIcon) }
var color by remember { mutableStateOf(if (initialColor != 0) Color(initialColor)
else categoryColors.first()) }
var error by remember { mutableStateOf<String?>(null) }
var pendingCrop by remember { mutableStateOf<android.net.Uri?>(null) }
val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->        
uri?.let { pendingCrop = it }    }
val finalName = capitalizeWords(name).ifBlank { "Subcategory" }
val finalIcon = icon.ifBlank { defaultCategoryIcon(finalName) }
val finalColor = if (color.toArgb() == 0) defaultCategoryColorArgb(finalName)
else color.toArgb()
val isImageIcon = isImageUri(icon)
AlertDialog(        
onDismissRequest = onDismiss,        
containerColor = SurfaceWhite,        
title = {
Text(title, fontWeight = FontWeight.Bold) },        
text = {
Column(                
modifier = Modifier                    .verticalScroll(rememberScrollState())                    .padding(end = 4.dp),                
verticalArrangement = Arrangement.spacedBy(8.dp)            ) {
OutlinedTextField(                    
value = name,                    
onValueChange = { name = capitalizeFirst(it); error = null },                    
label = {
Text("Subcategory name") },                    
singleLine = true,                    
isError = error != null,                    
modifier = Modifier.fillMaxWidth()                )
HorizontalDivider(color = Line)
Row(verticalAlignment = Alignment.CenterVertically) {
CategoryBadge(finalName, finalIcon, Color(finalColor), 36, 16)
Spacer(Modifier.width(10.dp))
Column {
Text("Subcategory icon", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
Text("Pick an emoji or add one from your gallery", color = Muted, fontSize = 10.sp)                    }                }
LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {                    
items(ICON_CHOICES) { choice ->                        
Box(                            
modifier = Modifier                                .size(40.dp)                                .clip(RoundedCornerShape(12.dp))                                .background(if (!isImageIcon && icon == choice) Field else Color.Transparent)                                .border(1.dp, if (!isImageIcon && icon == choice) Accent else Line, RoundedCornerShape(12.dp))                                .clickable { icon = choice },                            
contentAlignment = Alignment.Center                        ) {
Text(choice, fontSize = 18.sp)                        }                    }                }
TextButton(onClick = { galleryLauncher.launch("image/*") }) {
Text("Add icon from gallery", color = Green, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)                }
Text("Icon background color", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {                    
items(ICON_COLORS) { c ->                        
Box(                            
modifier = Modifier                                .size(30.dp)                                .clip(CircleShape)                                .background(c)                                .border(2.dp, if (color == c) Ink else Color.Transparent, CircleShape)                                .clickable { color = c },                            
contentAlignment = Alignment.Center                        ) {
Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))                        }                    }                }
val colorHex = String.format(Locale.US, "#%06X", finalColor and 0xFFFFFF)
Text("Icon background color: $colorHex", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)                
error?.let {
Text(it, color = Red, fontSize = 12.sp) }            }        },        
confirmButton = {
TextButton(onClick = {
val value = name.trim()
when {                    
value.isBlank() -> error = "Enter a name."                    
existingNames.any { it.equals(value, ignoreCase = true) } -> error = "That subcategory already exists."                    
else -> onConfirm(value, finalIcon, finalColor)                }            }) {
Text("Save", color = Green, fontWeight = FontWeight.Bold) }        },        
dismissButton = {
Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
if (onDelete != null) {
TextButton(onClick = onDelete) {
Text("Delete", color = Red) }                }
TextButton(onClick = onDismiss) {
Text("Cancel", color = Muted) }            }        }    )
pendingCrop?.let { uri ->
CropImageDialog(uri, onDismiss = { pendingCrop = null }, onCropped = { icon = it; error = null; pendingCrop = null })
}
}
// ---------------------------------------------------------------------------// Dialogs// ---------------------------------------------------------------------------
@Composable
private fun CreateWalletDialog(    
vm: WalletViewModel,    
onDismiss: () -> Unit,    
onCreated: (String) -> Unit = {},    
onDelete: (Wallet) -> Unit = {},    
existing: Wallet? = null) {
val context = LocalContext.current    
var name by remember { mutableStateOf(existing?.name ?: "") }
var initial by remember { mutableStateOf("") }
var walletCurrency by remember { mutableStateOf(existing?.currency ?: vm.currency) }
var icon by remember { mutableStateOf(existing?.icon ?: "") }
var color by remember { mutableStateOf(if (existing != null && existing.color != 0) Color(existing.color)
else categoryColors.first()) }
var currencyMenu by remember { mutableStateOf(false) }
var calcTarget by remember { mutableStateOf(false) }
var error by remember { mutableStateOf<String?>(null) }
var pendingCrop by remember { mutableStateOf<android.net.Uri?>(null) }
val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->        
uri?.let { pendingCrop = it }    }
val finalName = capitalizeWords(name).ifBlank { "Wallet" }
val finalIcon = icon.ifBlank { defaultCategoryIcon(finalName) }
val finalColor = if (color.toArgb() == 0) defaultCategoryColorArgb(finalName)
else color.toArgb()
val isImageIcon = isImageUri(icon)
AlertDialog(        
onDismissRequest = onDismiss,        
containerColor = SurfaceWhite,        
title = {
Text(if (existing == null) "Create wallet" 
else "Edit wallet", fontWeight = FontWeight.Bold) },        
text = {
Column(                
modifier = Modifier.verticalScroll(rememberScrollState()),                
verticalArrangement = Arrangement.spacedBy(10.dp)            ) {
OutlinedTextField(                    
value = name,                    
onValueChange = { name = capitalizeFirst(it); error = null },                    
label = {
Text("Wallet name") },                    
singleLine = true,                    
modifier = Modifier.fillMaxWidth()                )
Row(verticalAlignment = Alignment.CenterVertically) {
CategoryBadge(finalName, finalIcon, Color(finalColor), 48, 20)
Spacer(Modifier.width(10.dp))
Column {
Text("Wallet avatar", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
Text("Pick an emoji or add one from your gallery", color = Muted, fontSize = 10.sp)                    }                }
LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {                    
items(ICON_CHOICES) { choice ->                        
Box(                            
modifier = Modifier                                .size(40.dp)                                .clip(RoundedCornerShape(12.dp))                                .background(if (!isImageIcon && icon == choice) Field 
else Color.Transparent)                                .border(1.dp, if (!isImageIcon && icon == choice) Accent 
else Line, RoundedCornerShape(12.dp))                                .clickable { icon = choice },                            
contentAlignment = Alignment.Center                        ) {
Text(choice, fontSize = 18.sp)                        }                    }                }
TextButton(onClick = { galleryLauncher.launch("image/*") }) {
Text("Add icon from gallery", color = Green, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)                }
Text("Avatar background color", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {                    
items(ICON_COLORS) { c ->                        
Box(                            
modifier = Modifier                                .size(30.dp)                                .clip(CircleShape)                                .background(c)                                .border(2.dp, if (color == c) Ink 
else Color.Transparent, CircleShape)                                .clickable { color = c },                            
contentAlignment = Alignment.Center                        ) {
Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))                        }                    }                }
Box {
OutlinedTextField(                        
value = initial,                        
onValueChange = { initial = normalizeAmountInput(it); error = null },                        
readOnly = true,                        
label = {
Text("Starting balance ($walletCurrency)") },                        
singleLine = true,                        
modifier = Modifier.fillMaxWidth()                    )
Box(Modifier.matchParentSize().clickable { calcTarget = true })                }
Box {
OutlinedTextField(                        
value = walletCurrency + "   " + (CURRENCY_SYMBOLS[walletCurrency] ?: ""),                        
onValueChange = {},                        
readOnly = true,                        
label = {
Text("Currency") },                        
trailingIcon = {
Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null) },                        
modifier = Modifier.fillMaxWidth()                    )
Box(                        
modifier = Modifier                            .matchParentSize()                            .clickable { currencyMenu = true }                    )
DropdownMenu(                        
expanded = currencyMenu,                        
onDismissRequest = { currencyMenu = false },                        
modifier = Modifier.background(SurfaceWhite)                    ) {                        
CURRENCIES.forEach { code ->
DropdownMenuItem(                                
text = {
Text(                                        
code + "   " + (CURRENCY_SYMBOLS[code] ?: ""),                                        
color = Ink,                                        
fontWeight = if (code == walletCurrency) FontWeight.Bold 
else FontWeight.Normal                                    )                                },                                
onClick = {                                    
walletCurrency = code                                    
currencyMenu = false                                }                            )                        }                    }                }                
error?.let {
Text(it, color = Red, fontSize = 12.sp) }            }        },        
confirmButton = {
TextButton(onClick = {
val trimmedName = name.trim()
if (trimmedName.isBlank()) {                    
error = "Enter a wallet name."                    
return@TextButton                }
val start = if (initial.isBlank()) 0.0 
else initial.replace(",", ".").toDoubleOrNull()
if (start == null) {                    
error = "Enter a valid starting balance."                    
return@TextButton                }
if (existing != null) {                    
vm.updateWallet(existing.id, trimmedName, walletCurrency, finalIcon, finalColor)                    
Toast.makeText(context, translateText("Wallet updated", vm.languageCode), Toast.LENGTH_SHORT).show()                    
onCreated(existing.id)                    
onDismiss()
return@TextButton                }
val createdId = vm.addWallet(trimmedName, start, walletCurrency, finalIcon, finalColor)                
Toast.makeText(context, translateText("Wallet created", vm.languageCode), Toast.LENGTH_SHORT).show()                
onCreated(createdId)                
onDismiss()            }) {
Text(if (existing == null) "Create" 
else "Save", color = Green, fontWeight = FontWeight.Bold) }        },
dismissButton = {
Row {
TextButton(onClick = onDismiss) {
Text("Cancel", color = Muted) }
if (existing != null) {
TextButton(onClick = { onDelete(existing) }) {
Text("Delete", color = Red, fontWeight = FontWeight.Bold) }
}
}        }    )
if (calcTarget) {
CalculatorDialog("Starting balance", initial, { initial = it }, { calcTarget = false })    }
pendingCrop?.let { uri ->
CropImageDialog(uri, onDismiss = { pendingCrop = null }, onCropped = { icon = it; error = null; pendingCrop = null })
}
}
@Composable
private fun AddTransactionDialog(vm: WalletViewModel, onDismiss: () -> Unit, onDebt: () -> Unit, existing: Tx? = null) {
val context = LocalContext.current
var income by remember { mutableStateOf(existing?.income ?: false) }
var txMode by remember { mutableStateOf(if (existing == null) 0 else if (existing.income) 1 else 0) } // 0 = expense, 1 = income, 2 = transfer
var toWalletId by remember { mutableStateOf<String?>(null) }
var toWalletMenu by remember { mutableStateOf(false) }
var rateText by remember { mutableStateOf("1") }
var destAmountText by remember { mutableStateOf("") }
var amountText by remember { mutableStateOf(existing?.amount?.let { formatCalculated(it) } ?: "") }
var category by remember { mutableStateOf(existing?.category ?: "") }
var subCategory by remember { mutableStateOf(existing?.subCategory ?: "") }
var note by remember { mutableStateOf(existing?.note ?: "") }
var dateMillis by remember { mutableLongStateOf(existing?.dateMillis ?: System.currentTimeMillis()) }
var walletId by remember { mutableStateOf(existing?.walletId ?: vm.selectedWalletId ?: vm.wallets.firstOrNull()?.id) }
var categoryInitialized by remember { mutableStateOf(existing == null) }
var walletMenu by remember { mutableStateOf(false) }
var categoryMenu by remember { mutableStateOf(false) }
var subCategoryMenu by remember { mutableStateOf(false) }
var showCreateCategory by remember { mutableStateOf(false) }
var showCreateSubcategory by remember { mutableStateOf(false) }
var showCreateWallet by remember { mutableStateOf(false) }
var creatingWalletFor by remember { mutableStateOf("from") }
var calcTarget by remember { mutableStateOf<String?>(null) }
var error by remember { mutableStateOf<String?>(null) }
LaunchedEffect(Unit) {
if (toWalletId == null) toWalletId = vm.wallets.firstOrNull { it.id != walletId }?.id    }
val categoryGroups = vm.categoriesFor(income)
val subcategories = categoryGroups.firstOrNull { it.name == category }?.subcategories ?: emptyList()
val selectedGroup = categoryGroups.firstOrNull { it.name == category }
LaunchedEffect(income) {
if (!categoryInitialized) {
categoryInitialized = true
return@LaunchedEffect
}
val groups = vm.categoriesFor(income)
category = groups.firstOrNull()?.name ?: ""
subCategory = groups.firstOrNull()?.subcategories?.firstOrNull() ?: ""    }
LaunchedEffect(category, income) {
val group = vm.categories.firstOrNull { it.income == income && it.name == category }
if (group != null && group.subcategories.none { it == subCategory }) {            
subCategory = group.subcategories.firstOrNull() ?: ""        }    }
fun applyAmount(value: String) {
val clean = normalizeAmountInput(value)
amountText = clean
val a = clean.replace(",", ".").toDoubleOrNull()
val r = rateText.replace(",", ".").toDoubleOrNull()
val d = destAmountText.replace(",", ".").toDoubleOrNull()
when {
a == null -> Unit
r != null && r > 0.0 -> destAmountText = formatCalculated(a * r)
d != null && a > 0.0 -> rateText = formatCalculated(d / a)
}
error = null
}
fun applyRate(value: String) {
val clean = normalizeAmountInput(value)
rateText = clean
val a = amountText.replace(",", ".").toDoubleOrNull()
val r = clean.replace(",", ".").toDoubleOrNull()
val d = destAmountText.replace(",", ".").toDoubleOrNull()
when {
r == null -> Unit
a != null -> destAmountText = formatCalculated(a * r)
d != null && r > 0.0 -> amountText = formatCalculated(d / r)
}
error = null
}
fun applyDest(value: String) {
val clean = normalizeAmountInput(value)
destAmountText = clean
val d = clean.replace(",", ".").toDoubleOrNull()
val a = amountText.replace(",", ".").toDoubleOrNull()
val r = rateText.replace(",", ".").toDoubleOrNull()
when {
d == null -> Unit
r != null && r > 0.0 -> amountText = formatCalculated(d / r)
a != null && a > 0.0 -> rateText = formatCalculated(d / a)
}
error = null
}
AlertDialog(        
onDismissRequest = onDismiss,        
containerColor = SurfaceWhite,        
title = {
Column {
Text(if (existing == null) "Add transaction" else "Edit transaction", fontWeight = FontWeight.Bold)                
error?.let {
Text(                        
it,                        
color = Red,                        
fontSize = 12.sp,                        
fontWeight = FontWeight.Normal,                        
modifier = Modifier.padding(top = 4.dp)                    )                }            }        },        
text = {
Column(                
modifier = Modifier                    .fillMaxWidth()                    .heightIn(max = 460.dp)                    .verticalScroll(rememberScrollState()),                
verticalArrangement = Arrangement.spacedBy(10.dp)            ) {
Row(                    
modifier = Modifier                        .fillMaxWidth()                        .clip(RoundedCornerShape(50))                        .background(Chip)                        .padding(4.dp)                ) {                    
listOf("Expense", "Income", "Transfer", "Debt").forEachIndexed { index, label ->
Box(
modifier = Modifier
.weight(1f)
.clip(RoundedCornerShape(50))
.background(if (txMode == index) Accent
else Color.Transparent)
.clickable {
if (index == 3) {
onDismiss()
onDebt()
} else {
txMode = index
if (index < 2) income = index == 1
error = null
}
}
.padding(vertical = 8.dp),                            
contentAlignment = Alignment.Center                        ) {
Text(                                
label,                                
color = if (txMode == index) OnAccent 
else Muted,                                
fontSize = 11.sp,                                
fontWeight = FontWeight.SemiBold                            )                        }                    }                }
Box {
OutlinedTextField(                        
value = amountText,                        
onValueChange = { applyAmount(it) },                        
readOnly = true,                        
label = {
Text("Amount (" + (walletId?.let { vm.walletCurrency(it) } ?: vm.currency) + ")")                        },                        
singleLine = true,                        
modifier = Modifier.fillMaxWidth()                    )
Box(                        
modifier = Modifier                            .matchParentSize()                            .clickable { calcTarget = "amount" }                    )                }
Box {
OutlinedTextField(                        
value = vm.wallets.firstOrNull { it.id == walletId }?.name ?: "Select wallet",                        
onValueChange = {},                        
readOnly = true,                        
label = {
Text(if (txMode == 2) "From wallet" 
else "Wallet") },                        
trailingIcon = {
Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null) },                        
modifier = Modifier                            .fillMaxWidth()                            .clickable { walletMenu = true }                    )
Box(                        
modifier = Modifier                            .matchParentSize()                            .clickable { walletMenu = true }                    )
DropdownMenu(                        
expanded = walletMenu,                        
onDismissRequest = { walletMenu = false },                        
modifier = Modifier.background(SurfaceWhite)                    ) {                        
vm.wallets.forEach { wallet ->
DropdownMenuItem(                                
text = {
Row(verticalAlignment = Alignment.CenterVertically) {
CategoryBadge(                                            
wallet.name,                                            
wallet.icon,                                            
wallet.color.takeIf { it != 0 }?.let { Color(it) },                                            22,                                            11                                        )
Spacer(Modifier.width(8.dp))
Text(wallet.name + "  \u00B7  " + wallet.currency, color = Ink)                                    }                                },                                
onClick = {                                    
walletId = wallet.id                                    
walletMenu = false                                }                            )                        }
HorizontalDivider(color = Line)
DropdownMenuItem(                            
text = {
Text("+ Create wallet", color = Green, fontWeight = FontWeight.SemiBold) },                            
onClick = { walletMenu = false; creatingWalletFor = "from"; showCreateWallet = true }                        )                    }                }
val fromCurrency = walletId?.let { vm.walletCurrency(it) } ?: vm.currency                
val toCurrency = toWalletId?.let { vm.walletCurrency(it) } ?: vm.currency                
val differentCurrency = fromCurrency != toCurrency                
val enteredAmount = amountText.replace(",", ".").toDoubleOrNull() ?: 0.0                
val enteredDest = destAmountText.replace(",", ".").toDoubleOrNull() ?: 0.0                
if (txMode == 2) {
Box {
OutlinedTextField(                            
value = vm.wallets.firstOrNull { it.id == toWalletId }?.name ?: "Select wallet",                            
onValueChange = {},                            
readOnly = true,                            
label = {
Text("To wallet") },                            
trailingIcon = {
Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null) },                            
modifier = Modifier.fillMaxWidth()                        )
Box(Modifier.matchParentSize().clickable { toWalletMenu = true })
DropdownMenu(                            
expanded = toWalletMenu,                            
onDismissRequest = { toWalletMenu = false },                            
modifier = Modifier.background(SurfaceWhite)                        ) {                            
vm.wallets.filter { it.id != walletId }.forEach { wallet ->
DropdownMenuItem(                                    
text = {
Row(verticalAlignment = Alignment.CenterVertically) {
CategoryBadge(                                            
wallet.name,                                            
wallet.icon,                                            
wallet.color.takeIf { it != 0 }?.let { Color(it) },                                            22,                                            11                                        )
Spacer(Modifier.width(8.dp))
Text(wallet.name + "  \u00B7  " + wallet.currency, color = Ink)                                    }                                },                                    
onClick = { toWalletId = wallet.id; toWalletMenu = false }                                )                            }
HorizontalDivider(color = Line)
DropdownMenuItem(                                
text = {
Text("+ Create wallet", color = Green, fontWeight = FontWeight.SemiBold) },                                
onClick = { toWalletMenu = false; creatingWalletFor = "to"; showCreateWallet = true }                            )                        }                    }
if (differentCurrency) {
Box {
OutlinedTextField(                                
value = rateText,                                
onValueChange = { applyRate(it) },                                
readOnly = true,                                
label = {
Text("Rate: 1 $fromCurrency = ? $toCurrency") },                                
singleLine = true,                                
modifier = Modifier.fillMaxWidth()                            )
Box(Modifier.matchParentSize().clickable { calcTarget = "rate" })                        }
Box {
OutlinedTextField(                                
value = destAmountText,                                
onValueChange = { applyDest(it) },                                
readOnly = true,                                
label = {
Text("Destination amount ($toCurrency)") },                                
singleLine = true,                                
modifier = Modifier.fillMaxWidth()                            )
Box(Modifier.matchParentSize().clickable { calcTarget = "dest" })                        }                    }
else {
Text("Same currency \u00B7 no conversion needed", color = Muted, fontSize = 11.sp)                    }
Text(                        "Transfer: " + money(enteredAmount, fromCurrency) + "  \u2192  " + money(enteredDest, toCurrency),                        
color = Green,                        
fontSize = 12.sp,                        
fontWeight = FontWeight.SemiBold                    )                }
if (txMode != 2) {
Box {
OutlinedTextField(                        
value = category.ifBlank { "Select category" },                        
onValueChange = {},                        
readOnly = true,                        
label = {
Text("Category") },                        
leadingIcon = {
if (category.isNotBlank()) {
CategoryBadge(                                    
category,                                    
selectedGroup?.icon ?: "",                                    
selectedGroup?.color?.takeIf { it != 0 }?.let { Color(it) },                                    28,                                    14                                )                            }
else {
Icon(Icons.Filled.Add, contentDescription = null)                            }                        },                        
trailingIcon = {
Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null) },                        
modifier = Modifier.fillMaxWidth()                    )
Box(                        
modifier = Modifier                            .matchParentSize()                            .clickable { categoryMenu = true }                    )
DropdownMenu(                        
expanded = categoryMenu,                        
onDismissRequest = { categoryMenu = false },                        
modifier = Modifier.background(SurfaceWhite)                    ) {                        
categoryGroups.forEach { group ->
DropdownMenuItem(                                
text = {
Row(verticalAlignment = Alignment.CenterVertically) {
CategoryBadge(group.name, group.icon, Color(group.color), 30, 15)
Spacer(Modifier.width(10.dp))
Column {
Text(group.name, color = Ink, fontSize = 14.sp)
Text(                                                
when (group.subcategories.size) {                                                    0 -> "No subcategories"                                                    1 -> "1 subcategory"                                                    
else -> group.subcategories.size.toString() + " subcategories"                                                },                                                
color = Muted,                                                
fontSize = 10.sp                                            )                                        }                                    }                                },                                
onClick = {                                    
category = group.name                                    
subCategory = group.subcategories.firstOrNull() ?: ""                                    
categoryMenu = false                                }                            )                        }
HorizontalDivider(color = Line)
DropdownMenuItem(                            
text = {
Row(verticalAlignment = Alignment.CenterVertically) {
Box(                                        
modifier = Modifier                                            .size(30.dp)                                            .clip(RoundedCornerShape(10.dp))                                            .background(Accent),                                        
contentAlignment = Alignment.Center                                    ) {
Icon(                                            
Icons.Filled.Add,                                            
contentDescription = null,                                            
tint = OnAccent,                                            
modifier = Modifier.size(18.dp)                                        )                                    }
Spacer(Modifier.width(10.dp))
Text(                                        "Create category",                                        
color = Green,                                        
fontSize = 13.sp,                                        
fontWeight = FontWeight.SemiBold                                    )                                }                            },                            
onClick = {                                
categoryMenu = false                                
showCreateCategory = true                            }                        )                    }                }
Box {
OutlinedTextField(                        
value = subCategory.ifBlank { "No subcategory" },                        
onValueChange = {},                        
readOnly = true,                        
label = {
Text("Subcategory") },                        
leadingIcon = {
Box(                                
modifier = Modifier                                    .size(12.dp)                                    .clip(CircleShape)                                    .background(categoryColor(category).copy(alpha = 0.35f))                            )                        },                        
trailingIcon = {
Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null) },                        
modifier = Modifier.fillMaxWidth()                    )
Box(                        
modifier = Modifier                            .matchParentSize()                            .clickable { subCategoryMenu = true }                    )
DropdownMenu(                        
expanded = subCategoryMenu,                        
onDismissRequest = { subCategoryMenu = false },                        
modifier = Modifier.background(SurfaceWhite)                    ) {                        
subcategories.forEach { option ->
DropdownMenuItem(                                
text = {
Row(verticalAlignment = Alignment.CenterVertically) {
CategoryBadge(                                            
option,                                            
vm.subIcon(category, income, option),                                            
vm.subColorArgb(category, income, option).let {
if (it != 0) Color(it)
else null },                                            26,                                            13                                        )
Spacer(Modifier.width(10.dp))
Text(option, color = Ink, fontSize = 14.sp)                                    }                                },                                
onClick = {                                    
subCategory = option                                    
subCategoryMenu = false                                }                            )                        }
if (subcategories.isEmpty()) {
DropdownMenuItem(                                
text = {
Text("No subcategories yet", color = Muted, fontSize = 12.sp) },                                
onClick = {}                            )                        }
HorizontalDivider(color = Line)
DropdownMenuItem(                            
text = {
Row(verticalAlignment = Alignment.CenterVertically) {
Box(                                        
modifier = Modifier                                            .size(22.dp)                                            .clip(RoundedCornerShape(7.dp))                                            .background(Accent),                                        
contentAlignment = Alignment.Center                                    ) {
Icon(                                            
Icons.Filled.Add,                                            
contentDescription = null,                                            
tint = OnAccent,                                            
modifier = Modifier.size(14.dp)                                        )                                    }
Spacer(Modifier.width(10.dp))
Text(                                        "Create subcategory",                                        
color = Green,                                        
fontSize = 13.sp,                                        
fontWeight = FontWeight.SemiBold                                    )                                }                            },                            
onClick = {                                
subCategoryMenu = false                                
if (category.isNotBlank()) showCreateSubcategory = true                            }                        )                    }                }                }
OutlinedTextField(                    
value = note,                    
onValueChange = {                        
note = capitalizeFirst(it)                        
if (error == "Description is required.") error = null                    },                    
label = {
Text("Description (required)") },                    
singleLine = true,                    
isError = error == "Description is required.",                    
modifier = Modifier.fillMaxWidth()                )
Box {
OutlinedTextField(                        
value = dayFormat().format(Date(dateMillis)),                        
onValueChange = {},                        
readOnly = true,                        
label = {
Text("Date") },                        
trailingIcon = {
Icon(Icons.Filled.DateRange, contentDescription = null) },                        
modifier = Modifier.fillMaxWidth()                    )
Box(                        
modifier = Modifier                            .matchParentSize()                            .clickable {
val cal = Calendar.getInstance().apply { timeInMillis = dateMillis }
DatePickerDialog(                                    
context,                                    { _, pickedYear, pickedMonth, pickedDay ->                                        
val picked = Calendar.getInstance().apply {                                            
set(pickedYear, pickedMonth, pickedDay, 12, 0, 0)                                            
set(Calendar.MILLISECOND, 0)                                        }                                        
dateMillis = picked.timeInMillis                                    },                                    
cal.get(Calendar.YEAR),                                    
cal.get(Calendar.MONTH),                                    
cal.get(Calendar.DAY_OF_MONTH)                                ).show()                            }                    )                }            }        },        
confirmButton = {
TextButton(onClick = {
if (txMode == 2) {
val from = walletId                    
val to = toWalletId                    
if (from == null || to == null) {                        
error = "Choose both wallets."                        
return@TextButton                    }
if (from == to) {                        
error = "Choose two different wallets."                        
return@TextButton                    }
if (note.isBlank()) {                        
error = "Description is required."                        
return@TextButton                    }
val source = amountText.replace(",", ".").toDoubleOrNull() ?: 0.0
if (source <= 0.0) {                        
error = "Enter a valid amount greater than 0."                        
return@TextButton                    }
val currenciesDiffer = vm.walletCurrency(from) != vm.walletCurrency(to)
val effectiveRate = if (currenciesDiffer) (rateText.replace(",", ".").toDoubleOrNull() ?: 0.0)
else 1.0                    
if (currenciesDiffer && effectiveRate <= 0.0) {                        
error = "Enter a valid exchange rate."                        
return@TextButton                    }                    
vm.addTransfer(from, to, source, effectiveRate, note.trim(), dateMillis)                    
Toast.makeText(context, translateText("Transfer added", vm.languageCode), Toast.LENGTH_SHORT).show()                    
onDismiss()
return@TextButton                }
val amount = amountText.replace(",", ".").toDoubleOrNull()
if (amount == null || amount <= 0.0) {                    
error = "Enter a valid amount greater than 0."                    
return@TextButton                }
if (category.isBlank()) {                    
error = "Choose a category."                    
return@TextButton                }
if (note.isBlank()) {                    
error = "Description is required."                    
return@TextButton                }
val targetWallet = walletId                
if (targetWallet == null) {                    
error = "Create a wallet first."                    
return@TextButton                }                
if (existing != null) {
vm.updateTransaction(existing.id, targetWallet, income, amount, category, subCategory, note.trim(), dateMillis)
Toast.makeText(context, translateText("Transaction updated", vm.languageCode), Toast.LENGTH_SHORT).show()
} else {
vm.addTransaction(targetWallet, income, amount, category, subCategory, note.trim(), dateMillis)
Toast.makeText(
context, translateText((if (income) "Income" else "Expense") + " added", vm.languageCode),
Toast.LENGTH_SHORT
).show()
}
onDismiss()            }) {
Text("Save", color = Green, fontWeight = FontWeight.Bold) }        },        
dismissButton = {
TextButton(onClick = onDismiss) {
Text("Cancel", color = Muted) }        }    )
if (showCreateCategory) {
CreateNameDialog(            
title = "New category",            
label = "Category name",            
onDismiss = { showCreateCategory = false },            
onConfirm = { name ->                
if (vm.addCategory(name, income)) {                    
category = name                    
subCategory = ""                    
showCreateCategory = false                    
showCreateSubcategory = true                    
true                }
else {                    
false                }            }        )    }
if (showCreateSubcategory) {
CreateNameDialog(            
title = "New subcategory",            
label = "Subcategory name",            
onDismiss = { showCreateSubcategory = false },            
onConfirm = { name ->                
if (vm.addSubcategory(category, income, name)) {                    
subCategory = name                    
showCreateSubcategory = false                    
true                }
else {                    
false                }            }        )    }
if (showCreateWallet) {
CreateWalletDialog(            
vm = vm,            
onDismiss = { showCreateWallet = false },            
onCreated = { id ->                
if (creatingWalletFor == "to") toWalletId = id 
else walletId = id            }        )    }
if (calcTarget == "amount") {
CalculatorDialog("Amount", amountText, { applyAmount(it) }, { calcTarget = null })    }
if (calcTarget == "rate") {
CalculatorDialog("Exchange rate", rateText, { applyRate(it) }, { calcTarget = null })    }
if (calcTarget == "dest") {
CalculatorDialog("Destination amount", destAmountText, { applyDest(it) }, { calcTarget = null })    }}
@Composable
private fun CreateNameDialog(    
title: String,    
label: String,    
onDismiss: () -> Unit,    
onConfirm: (String) -> Boolean) {
var text by remember { mutableStateOf("") }
var error by remember { mutableStateOf<String?>(null) }
AlertDialog(        
onDismissRequest = onDismiss,        
containerColor = SurfaceWhite,        
title = {
Text(title, fontWeight = FontWeight.Bold) },        
text = {
Column {
OutlinedTextField(                    
value = text,                    
onValueChange = {                        
text = it                        
error = null                    },                    
label = {
Text(label) },                    
singleLine = true,                    
isError = error != null,                    
modifier = Modifier.fillMaxWidth()                )                
error?.let {
Text(it, color = Red, fontSize = 12.sp, modifier = Modifier.padding(top = 6.dp))                }            }        },        
confirmButton = {
TextButton(onClick = {
val name = text.trim()
if (name.isBlank()) {                    
error = "Enter a name."                }
else if (!onConfirm(name)) {                    
error = "That name already exists."                }            }) {
Text("Create", color = Green, fontWeight = FontWeight.Bold) }        },        
dismissButton = {
TextButton(onClick = onDismiss) {
Text("Cancel", color = Muted) }        }    )}