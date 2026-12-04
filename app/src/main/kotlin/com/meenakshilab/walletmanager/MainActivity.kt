
package com.meenakshilab.walletmanager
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
import android.provider.ContactsContract
import androidx.core.content.ContextCompat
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
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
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
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.core.net.toUri
import androidx.compose.ui.zIndex
import androidx.compose.ui.unit.Density
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import kotlinx.coroutines.launch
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
background = Color(0xFFF5F7FF),    
surface = Color(0xFFFFFFFF),    
ink = Color(0xFF141A2E),    
inkSoft = Color(0xFF2C3553),    
muted = Color(0xFF7A849E),    
line = Color(0xFFE3E8F5),    
chip = Color(0xFFEDF1FC),    
field = Color(0xFFF7F9FF),    
track = Color(0xFFE6EBF7),    
green = Color(0xFF12B76A),    
red = Color(0xFFF04438),    
amber = Color(0xFFF79009),    
blue = Color(0xFF4E6AF3),    
hero = Color(0xFF1B2559),    
heroText = Color(0xFFFFFFFF),    
heroMuted = Color(0xFFB8C4E3),    
accent = Color(0xFF4E6AF3),    
onAccent = Color(0xFFFFFFFF))

private 
val DarkPalette = AppPalette(    
background = Color(0xFF070B14),    
surface = Color(0xFF111827),    
ink = Color(0xFFF8FAFC),    
inkSoft = Color(0xFFCBD5E1),    
muted = Color(0xFF8B9BB4),    
line = Color(0xFF1E293B),    
chip = Color(0xFF182235),    
field = Color(0xFF0F172A),    
track = Color(0xFF1E293B),    
green = Color(0xFF22C55E),    
red = Color(0xFFFB7185),    
amber = Color(0xFFFBBF24),    
blue = Color(0xFF38BDF8),    
hero = Color(0xFF0F172A),    
heroText = Color(0xFFF8FAFC),    
heroMuted = Color(0xFF94A3B8),    
accent = Color(0xFF8B5CF6),    
onAccent = Color(0xFFFFFFFF))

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
primary = Color(0xFF4E6AF3),    
onPrimary = Color(0xFFFFFFFF),    
secondary = Color(0xFF12B76A),    
onSecondary = Color(0xFFFFFFFF),    
background = Color(0xFFF5F7FF),    
onBackground = Color(0xFF141A2E),    
surface = Color(0xFFFFFFFF),    
onSurface = Color(0xFF141A2E),    
surfaceVariant = Color(0xFFEDF1FC),    
onSurfaceVariant = Color(0xFF2C3553),    
outline = Color(0xFFE3E8F5),    
error = Color(0xFFF04438))

private 
val DarkScheme = darkColorScheme(    
primary = Color(0xFF8B5CF6),    
onPrimary = Color(0xFFFFFFFF),    
secondary = Color(0xFF22C55E),    
onSecondary = Color(0xFF06281A),    
background = Color(0xFF070B14),    
onBackground = Color(0xFFF8FAFC),    
surface = Color(0xFF111827),    
onSurface = Color(0xFFF8FAFC),    
surfaceVariant = Color(0xFF182235),    
onSurfaceVariant = Color(0xFFCBD5E1),    
outline = Color(0xFF1E293B),    
error = Color(0xFFFB7185))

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
var offsetX by remember { mutableFloatStateOf(0f) }
var offsetY by remember { mutableFloatStateOf(0f) }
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
val id: String,
val name: String,
val initialBalance: Double,
val currency: String,
val icon: String = "",
val color: Int = 0,
val openingTxId: String = "")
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
val interest: Double = 0.0,
val settled: Boolean = false,
val kind: DebtKind = DebtKind.BORROW,    
val dateMillis: Long = System.currentTimeMillis(),    
val walletId: String = "",    
val txId: String = "",    
val settleTxId: String = "",
val interestTxId: String = "",
val description: String = "",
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
private data class AppLanguage(val code: String, val name: String, val englishName: String)
private val LANGUAGES = listOf(
AppLanguage("en", "English", "English"),
AppLanguage("ta", "தமிழ்", "Tamil"),
AppLanguage("hi", "हिन्दी", "Hindi"),
AppLanguage("es", "Español", "Spanish"),
AppLanguage("zh", "简体中文", "Chinese (Simplified)"),
AppLanguage("ml", "മലയാളം", "Malayalam"),
AppLanguage("te", "తెలుగు", "Telugu"),
AppLanguage("kn", "ಕನ್ನಡ", "Kannada"),
AppLanguage("mr", "मराठी", "Marathi"),
AppLanguage("bn", "বাংলা", "Bengali"),
AppLanguage("ur", "اردو", "Urdu"),
AppLanguage("ar", "العربية", "Arabic"),
AppLanguage("pt", "Português", "Portuguese"),
AppLanguage("fr", "Français", "French"),
AppLanguage("de", "Deutsch", "German"),
AppLanguage("ja", "日本語", "Japanese"),
AppLanguage("ru", "Русский", "Russian"),
AppLanguage("ko", "한국어", "Korean"),
AppLanguage("id", "Bahasa Indonesia", "Indonesian")
)

private val LocalLanguageCode = compositionLocalOf { "en" }

private val TAMIL_STRINGS: Map<String, String> by lazy { mapOf(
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
"Zoom" to "பெரிதாக்கு",
    "Text size" to "உரை அளவு",
    "Display size (DPI)" to "காட்சி அளவு (DPI)",
    "Display size" to "காட்சி அளவு",
    "Small" to "சிறியது",
    "Default" to "இயல்புநிலை",
    "Large" to "பெரியது",
    "Extra Large" to "மிகப் பெரியது",
) }

private val HINDI_STRINGS: Map<String, String> by lazy { mapOf(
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
"Zoom" to "ज़ूम",
    "Text size" to "टेक्स्ट आकार",
    "Display size (DPI)" to "डिस्प्ले आकार (DPI)",
    "Display size" to "डिस्प्ले आकार",
    "Small" to "छोटा",
    "Default" to "डिफ़ॉल्ट",
    "Large" to "बड़ा",
    "Extra Large" to "बहुत बड़ा",
) }

private val SPANISH_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "ACERCA DE",
    "Add" to "Añadir",
    "Add category" to "Añadir categoría",
    "Add icon from gallery" to "Añadir icono desde la galería",
    "Add subcategory" to "Añadir subcategoría",
    "Add transaction" to "Añadir transacción",
    "Add your first income or expense to get started." to "Añade tu primer ingreso o gasto para comenzar.",
    "All persons" to "Todas las personas",
    "All time" to "Todo el tiempo",
    "All transactions" to "Todas las transacciones",
    "All wallets cleared" to "Todas las carteras borradas",
    "APPEARANCE" to "APARIENCIA",
    "Apartment" to "Apartamento",
    "Arabic" to "Árabe",
    "Avatar background color" to "Color de fondo del avatar",
    "Back" to "Atrás",
    "BACK UP NOW" to "RESPALDAR AHORA",
    "BACK UP TO GOOGLE DRIVE" to "RESPALDAR EN GOOGLE DRIVE",
    "AUTO BACKUP" to "COPIA AUTOMÁTICA",
    "Back up to Drive automatically when you leave the app." to "Respalda en Drive automáticamente al salir de la app.",
    "Back up app data to your Google Account" to "Respaldar datos de la app en tu cuenta de Google",
    "BACKUP" to "COPIA DE SEGURIDAD",
    "Backup and restore the full database, including icons and avatars" to "Respaldar y restaurar la base de datos completa, incluidos iconos y avatares",
    "BACKUP DB" to "RESPALDAR BD",
    "Backup failed" to "Error en la copia de seguridad",
    "Bengali" to "Bengalí",
    "Bills" to "Facturas",
    "Books" to "Libros",
    "Bonus" to "Bono",
    "Borrow" to "Pedir prestado",
    "Business" to "Negocio",
    "CATEGORY MANAGEMENT" to "GESTIÓN DE CATEGORÍAS",
    "Category" to "Categoría",
    "Category name" to "Nombre de categoría",
    "Calendar" to "Calendario",
    "Cancel" to "Cancelar",
    "Cashback" to "Reembolso",
    "Choose a category." to "Elige una categoría.",
    "Choose your preferred language." to "Elige tu idioma preferido.",
    "Choose the Google account used for backup and restore." to "Elige la cuenta de Google para copia y restauración.",
    "CLEAR ALL WALLETS" to "BORRAR TODAS LAS CARTERAS",
    "CLEAR DATA" to "BORRAR DATOS",
    "CLEAR TRANSACTION DATA" to "BORRAR DATOS DE TRANSACCIONES",
    "Clear all" to "Borrar todo",
    "Clear all wallets?" to "¿Borrar todas las carteras?",
    "Clear data" to "Borrar datos",
    "Clear transaction data" to "Borrar datos de transacciones",
    "Clear transactions or remove all wallets" to "Borrar transacciones o eliminar todas las carteras",
    "Close" to "Cerrar",
    "Clothes" to "Ropa",
    "Coffee" to "Café",
    "Collect" to "Cobrar",
    "Consulting" to "Consultoría",
    "Contact No. (optional)" to "N.º de contacto (opcional)",
    "Courses" to "Cursos",
    "Create" to "Crear",
    "Create a new income or expense category" to "Crear una nueva categoría de ingreso o gasto",
    "Create a wallet first." to "Crea una cartera primero.",
    "Create category" to "Crear categoría",
    "Create subcategory" to "Crear subcategoría",
    "Create wallet" to "Crear cartera",
    "Create your first wallet" to "Crea tu primera cartera",
    "Crop icon" to "Recortar icono",
    "Crypto" to "Cripto",
    "Chinese" to "Chino",
    "CSV exported" to "CSV exportado",
    "Currency" to "Moneda",
    "Daily" to "Diario",
    "Dark" to "Oscuro",
    "Database backup saved" to "Copia de base de datos guardada",
    "Database restored" to "Base de datos restaurada",
    "Date" to "Fecha",
    "Date & time" to "Fecha y hora",
    "Debt" to "Deuda",
    "Debts" to "Deudas",
    "Debt transaction" to "Transacción de deuda",
    "DEFAULT CURRENCY" to "MONEDA PREDETERMINADA",
    "Delete" to "Eliminar",
    "Delete debt" to "Eliminar deuda",
    "Delete wallet" to "Eliminar cartera",
    "Delete wallet?" to "¿Eliminar cartera?",
    "Description (required)" to "Descripción (obligatoria)",
    "Description is required." to "La descripción es obligatoria.",
    "Destination amount" to "Monto de destino",
    "Dividends" to "Dividendos",
    "Doctor" to "Doctor",
    "Do you want to close Wallet Manager?" to "¿Quieres cerrar Wallet Manager?",
    "Dutch" to "Neerlandés",
    "Edit" to "Editar",
    "Edit category" to "Editar categoría",
    "Edit debt" to "Editar deuda",
    "Edit subcategory" to "Editar subcategoría",
    "Edit transaction" to "Editar transacción",
    "Edit wallet" to "Editar cartera",
    "Education" to "Educación",
    "Electricity" to "Electricidad",
    "Electronics" to "Electrónica",
    "English" to "Inglés",
    "Enter a name." to "Ingresa un nombre.",
    "Enter a valid amount greater than 0." to "Ingresa un monto válido mayor que 0.",
    "Enter a valid amount." to "Ingresa un monto válido.",
    "Enter a valid exchange rate." to "Ingresa un tipo de cambio válido.",
    "Enter a valid starting balance." to "Ingresa un saldo inicial válido.",
    "Enter a wallet name." to "Ingresa un nombre de cartera.",
    "Entertainment" to "Entretenimiento",
    "Excel exported" to "Excel exportado",
    "Exchange rate" to "Tipo de cambio",
    "Exit" to "Salir",
    "Exit app?" to "¿Salir de la app?",
    "Expense" to "Gasto",
    "Expense added" to "Gasto añadido",
    "EXPENSE CATEGORIES" to "CATEGORÍAS DE GASTOS",
    "Expenses" to "Gastos",
    "Export" to "Exportar",
    "EXPORT CSV" to "EXPORTAR CSV",
    "EXPORT EXCEL" to "EXPORTAR EXCEL",
    "Export failed" to "Error al exportar",
    "Export transactions to Excel or CSV" to "Exportar transacciones a Excel o CSV",
    "Family" to "Familia",
    "Fees" to "Comisiones",
    "Fitness" to "Fitness",
    "Fixed" to "Fijo",
    "Food" to "Comida",
    "Forest Green" to "Verde bosque",
    "Freelance" to "Freelance",
    "French" to "Francés",
    "Friends" to "Amigos",
    "From wallet" to "Desde cartera",
    "Fuel" to "Combustible",
    "Games" to "Juegos",
    "German" to "Alemán",
    "Gift" to "Regalo",
    "Google account linked" to "Cuenta de Google vinculada",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Copia de Google",
    "Google backup requested" to "Copia de Google solicitada",
    "Google backup saved" to "Copia de Google guardada",
    "Google restore finished" to "Restauración de Google finalizada",
    "Google Drive Backup" to "Copia en Google Drive",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive no está instalado. Redirigiendo a Play Store...",
    "Linked Google Account" to "Cuenta de Google vinculada",
    "Auto Backup to Google Drive" to "Copia automática en Google Drive",
    "Back up app data automatically when leaving the app." to "Respaldar datos automáticamente al salir de la app.",
    "Choose from Device Accounts" to "Elegir de cuentas del dispositivo",
    "Link Account" to "Vincular cuenta",
    "OR RESTORE YOUR DATA" to "O RESTAURA TUS DATOS",
    "Restore from Local Backup" to "Restaurar desde copia local",
    "Restore from Google Drive" to "Restaurar desde Google Drive",
    "Change" to "Cambiar",
    "Unlink" to "Desvincular",
    "Link" to "Vincular",
    "Last backup" to "Última copia",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "Aún no tienes carteras. Crea tu primera cartera o restaura tus datos desde una copia.",
    "Greek" to "Griego",
    "Groceries" to "Comestibles",
    "Health" to "Salud",
    "Hebrew" to "Hebreo",
    "Hindi" to "Hindi",
    "Home" to "Hogar",
    "Household" to "Hogar",
    "In" to "Entrada",
    "INCOME & EXPENSE" to "INGRESOS Y GASTOS",
    "INCOME CATEGORIES" to "CATEGORÍAS DE INGRESOS",
    "Income" to "Ingreso",
    "Income added" to "Ingreso añadido",
    "Interest" to "Interés",
    "Internet" to "Internet",
    "Investment" to "Inversión",
    "Italian" to "Italiano",
    "Japanese" to "Japonés",
    "Korean" to "Coreano",
    "LANGUAGE" to "IDIOMA",
    "Last 6 months" to "Últimos 6 meses",
    "Lend" to "Prestar",
    "Light" to "Claro",
    "LOCAL" to "LOCAL",
    "Link a Google account first" to "Vincula una cuenta de Google primero",
    "LINK GOOGLE ACCOUNT" to "VINCULAR CUENTA DE GOOGLE",
    "Local backup" to "Copia local",
    "Maintenance" to "Mantenimiento",
    "Malay" to "Malayo",
    "Midnight" to "Medianoche",
    "Misc" to "Varios",
    "Monthly" to "Mensual",
    "Monthly pay" to "Pago mensual",
    "Monthly view" to "Vista mensual",
    "Movies" to "Películas",
    "NET AMOUNT" to "MONTO NETO",
    "New categories can have subcategories too." to "Las nuevas categorías también pueden tener subcategorías.",
    "New category" to "Nueva categoría",
    "New subcategory" to "Nueva subcategoría",
    "Next month" to "Mes siguiente",
    "No activity yet." to "Sin actividad aún.",
    "No categories yet." to "Sin categorías aún.",
    "No data yet. Add transactions to see statistics." to "Sin datos aún. Añade transacciones para ver estadísticas.",
    "No debt transactions for this filter." to "No hay transacciones de deuda para este filtro.",
    "No subcategories" to "Sin subcategorías",
    "No subcategories yet" to "Sin subcategorías aún",
    "No subcategories yet." to "Sin subcategorías aún.",
    "No subcategory" to "Sin subcategoría",
    "no conversion needed" to "no se necesita conversión",
    "No Google account linked" to "No hay cuenta de Google vinculada",
    "No Google account on this device" to "No hay cuenta de Google en este dispositivo",
    "No transactions on this day." to "No hay transacciones en este día.",
    "No transactions yet" to "Sin transacciones aún",
    "No wallets available." to "No hay carteras disponibles.",
    "No wallets yet." to "Sin carteras aún.",
    "Note" to "Nota",
    "Ocean Blue" to "Azul océano",
    "Orange Pop" to "Naranja vivo",
    "Other" to "Otro",
    "Other income" to "Otros ingresos",
    "Out" to "Salida",
    "OVERVIEW" to "RESUMEN",
    "Overtime" to "Horas extra",
    "OWE & OWED TO YOU" to "DEBES Y TE DEBEN",
    "Person" to "Persona",
    "Pharmacy" to "Farmacia",
    "Phone" to "Teléfono",
    "Pick an emoji or add one from your gallery" to "Elige un emoji o añade uno desde tu galería",
    "Native Place (required)" to "Lugar de origen (obligatorio)",
    "Native Place is required." to "El lugar de origen es obligatorio.",
    "Polish" to "Polaco",
    "Portuguese" to "Portugués",
    "Preferences" to "Preferencias",
    "Previous month" to "Mes anterior",
    "Projects" to "Proyectos",
    "Public transit" to "Transporte público",
    "Purple Haze" to "Púrpura",
    "Recent activity" to "Actividad reciente",
    "Record only (no link)" to "Solo registrar (sin vínculo)",
    "Refund" to "Reembolso",
    "Request a backup of your data to Google Drive." to "Solicitar una copia de tus datos en Google Drive.",
    "Save the backup file to Google Drive for your linked account." to "Guardar el archivo de copia en Google Drive para tu cuenta vinculada.",
    "Choose a backup file from Google Drive to restore your data." to "Elige un archivo de copia de Google Drive para restaurar tus datos.",
    "Select Google Drive as the location to link this backup to your Google Account." to "Selecciona Google Drive como ubicación para vincular esta copia a tu cuenta de Google.",
    "Request a restore of your data from Google Drive." to "Solicitar restauración de tus datos desde Google Drive.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "Elimina todas las carteras, transacciones y deudas. Esto no se puede deshacer.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "Elimina las transacciones de la cartera actual y todas las deudas. Las carteras se conservan.",
    "Rent" to "Alquiler",
    "Repay" to "Pagar",
    "Replace current data with a previously saved database." to "Reemplazar datos actuales con una base de datos guardada previamente.",
    "Restaurant" to "Restaurante",
    "RESTORE DB" to "RESTAURAR BD",
    "RESTORE FROM GOOGLE" to "RESTAURAR DESDE GOOGLE",
    "RESTORE FROM GOOGLE DRIVE" to "RESTAURAR DESDE GOOGLE DRIVE",
    "Restore from Google" to "Restaurar desde Google",
    "Restore failed" to "Error al restaurar",
    "Rose Pink" to "Rosa",
    "Royalties" to "Regalías",
    "Russian" to "Ruso",
    "Salary" to "Salario",
    "Sales" to "Ventas",
    "Same currency" to "Misma moneda",
    "Same currency · no conversion needed" to "Misma moneda · no se necesita conversión",
    "Save" to "Guardar",
    "Save the whole app database and all images to a file." to "Guardar toda la base de datos e imágenes en un archivo.",
    "Scroll for more" to "Desplázate para ver más",
    "See all" to "Ver todo",
    "Select category" to "Seleccionar categoría",
    "Select language" to "Seleccionar idioma",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "Selecciona la cartera cuyas transacciones y deudas se eliminarán. La cartera se conserva.",
    "Select wallet" to "Seleccionar cartera",
    "Services" to "Servicios",
    "Settings" to "Ajustes",
    "Shopping" to "Compras",
    "Snacks" to "Aperitivos",
    "Spanish" to "Español",
    "Starting balance" to "Saldo inicial",
    "STATISTICS" to "ESTADÍSTICAS",
    "Streaming" to "Streaming",
    "Subcategories" to "Subcategorías",
    "Subcategory" to "Subcategoría",
    "Subcategory icon" to "Icono de subcategoría",
    "Subcategory name" to "Nombre de subcategoría",
    "Supermarket" to "Supermercado",
    "Swedish" to "Sueco",
    "System default" to "Predeterminado del sistema",
    "Tamil" to "Tamil",
    "Taxi" to "Taxi",
    "Thai" to "Tailandés",
    "That name already exists." to "Ese nombre ya existe.",
    "That subcategory already exists." to "Esa subcategoría ya existe.",
    "Theme" to "Tema",
    "Theme for the app." to "Tema de la app.",
    "This month" to "Este mes",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "Esto elimina permanentemente todas las carteras, sus transacciones y todas las deudas. No se puede deshacer.",
    "This week" to "Esta semana",
    "This year" to "Este año",
    "To wallet" to "A cartera",
    "Today" to "Hoy",
    "Top categories" to "Categorías principales",
    "TOTAL INCOME" to "INGRESO TOTAL",
    "TOTAL SPENT" to "TOTAL GASTADO",
    "Transaction added" to "Transacción añadida",
    "Transaction data cleared" to "Datos de transacciones borrados",
    "Transaction updated" to "Transacción actualizada",
    "Transactions" to "Transacciones",
    "Transfer" to "Transferencia",
    "Transfer added" to "Transferencia añadida",
    "Transport" to "Transporte",
    "Tuition" to "Matrícula",
    "Turkish" to "Turco",
    "Type" to "Tipo",
    "Ukrainian" to "Ucraniano",
    "Urdu" to "Urdu",
    "Use" to "Usar",
    "Use value" to "Usar valor",
    "Used for new wallets unless you pick another currency." to "Se usa para nuevas carteras a menos que elijas otra moneda.",
    "Utilities" to "Servicios públicos",
    "Vegetables" to "Verduras",
    "Version" to "Versión",
    "Vietnamese" to "Vietnamita",
    "Wallet" to "Cartera",
    "Wallet avatar" to "Avatar de cartera",
    "Wallet created" to "Cartera creada",
    "Wallet deleted" to "Cartera eliminada",
    "WALLET MANAGEMENT" to "GESTIÓN DE CARTERAS",
    "Wallet Manager" to "Gestor de carteras",
    "Wallet name" to "Nombre de cartera",
    "Wallet updated" to "Cartera actualizada",
    "Weekly" to "Semanal",
    "Welcome to Wallet Manager" to "Bienvenido a Gestor de carteras",
    "Where your money goes" to "A dónde va tu dinero",
    "Yearly" to "Anual",
    "Yesterday" to "Ayer",
    "You give money that should be returned." to "Das dinero que debe ser devuelto.",
    "You pay back money you borrowed." to "Devuelves el dinero que pediste prestado.",
    "You receive back money you lent." to "Recibes el dinero que prestaste.",
    "You receive money and owe it back." to "Recibes dinero y lo debes devolver.",
    "Your data is stored locally on this device." to "Tus datos se almacenan localmente en este dispositivo.",
    "Your money at a glance" to "Tu dinero de un vistazo",
    "Zoom" to "Zoom",
    "Text size" to "Tamaño de texto",
    "Display size (DPI)" to "Tamaño de pantalla (DPI)",
    "Display size" to "Tamaño de pantalla",
    "Small" to "Pequeño",
    "Default" to "Predeterminado",
    "Large" to "Grande",
    "Extra Large" to "Muy grande",
) }

private val FRENCH_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "À PROPOS",
    "Add" to "Ajouter",
    "Add category" to "Ajouter une catégorie",
    "Add icon from gallery" to "Ajouter une icône depuis la galerie",
    "Add subcategory" to "Ajouter une sous-catégorie",
    "Add transaction" to "Ajouter une transaction",
    "Add your first income or expense to get started." to "Ajoutez votre premier revenu ou dépense pour commencer.",
    "All persons" to "Toutes les personnes",
    "All time" to "Tout le temps",
    "All transactions" to "Toutes les transactions",
    "All wallets cleared" to "Tous les portefeuilles effacés",
    "APPEARANCE" to "APPARENCE",
    "Apartment" to "Appartement",
    "Arabic" to "Arabe",
    "Avatar background color" to "Couleur de fond de l'avatar",
    "Back" to "Retour",
    "BACK UP NOW" to "SAUVEGARDER MAINTENANT",
    "BACK UP TO GOOGLE DRIVE" to "SAUVEGARDER SUR GOOGLE DRIVE",
    "AUTO BACKUP" to "SAUVEGARDE AUTO",
    "Back up to Drive automatically when you leave the app." to "Sauvegarder automatiquement sur Drive en quittant l'app.",
    "Back up app data to your Google Account" to "Sauvegarder les données de l'app sur votre compte Google",
    "BACKUP" to "SAUVEGARDE",
    "Backup and restore the full database, including icons and avatars" to "Sauvegarder et restaurer la base complète, y compris icônes et avatars",
    "BACKUP DB" to "SAUVEGARDER BD",
    "Backup failed" to "Échec de la sauvegarde",
    "Bengali" to "Bengali",
    "Bills" to "Factures",
    "Books" to "Livres",
    "Bonus" to "Bonus",
    "Borrow" to "Emprunter",
    "Business" to "Affaires",
    "CATEGORY MANAGEMENT" to "GESTION DES CATÉGORIES",
    "Category" to "Catégorie",
    "Category name" to "Nom de catégorie",
    "Calendar" to "Calendrier",
    "Cancel" to "Annuler",
    "Cashback" to "Cashback",
    "Choose a category." to "Choisissez une catégorie.",
    "Choose your preferred language." to "Choisissez votre langue préférée.",
    "Choose the Google account used for backup and restore." to "Choisissez le compte Google utilisé pour la sauvegarde et la restauration.",
    "CLEAR ALL WALLETS" to "EFFACER TOUS LES PORTEFEUILLES",
    "CLEAR DATA" to "EFFACER LES DONNÉES",
    "CLEAR TRANSACTION DATA" to "EFFACER LES TRANSACTIONS",
    "Clear all" to "Tout effacer",
    "Clear all wallets?" to "Effacer tous les portefeuilles ?",
    "Clear data" to "Effacer les données",
    "Clear transaction data" to "Effacer les données de transaction",
    "Clear transactions or remove all wallets" to "Effacer les transactions ou supprimer tous les portefeuilles",
    "Close" to "Fermer",
    "Clothes" to "Vêtements",
    "Coffee" to "Café",
    "Collect" to "Encaisser",
    "Consulting" to "Conseil",
    "Contact No. (optional)" to "N° de contact (facultatif)",
    "Courses" to "Cours",
    "Create" to "Créer",
    "Create a new income or expense category" to "Créer une nouvelle catégorie de revenu ou dépense",
    "Create a wallet first." to "Créez d'abord un portefeuille.",
    "Create category" to "Créer une catégorie",
    "Create subcategory" to "Créer une sous-catégorie",
    "Create wallet" to "Créer un portefeuille",
    "Create your first wallet" to "Créez votre premier portefeuille",
    "Crop icon" to "Recadrer l'icône",
    "Crypto" to "Crypto",
    "Chinese" to "Chinois",
    "CSV exported" to "CSV exporté",
    "Currency" to "Devise",
    "Daily" to "Quotidien",
    "Dark" to "Sombre",
    "Database backup saved" to "Sauvegarde de la base enregistrée",
    "Database restored" to "Base de données restaurée",
    "Date" to "Date",
    "Date & time" to "Date et heure",
    "Debt" to "Dette",
    "Debts" to "Dettes",
    "Debt transaction" to "Transaction de dette",
    "DEFAULT CURRENCY" to "DEVISE PAR DÉFAUT",
    "Delete" to "Supprimer",
    "Delete debt" to "Supprimer la dette",
    "Delete wallet" to "Supprimer le portefeuille",
    "Delete wallet?" to "Supprimer le portefeuille ?",
    "Description (required)" to "Description (obligatoire)",
    "Description is required." to "La description est obligatoire.",
    "Destination amount" to "Montant de destination",
    "Dividends" to "Dividendes",
    "Doctor" to "Médecin",
    "Do you want to close Wallet Manager?" to "Voulez-vous fermer Wallet Manager ?",
    "Dutch" to "Néerlandais",
    "Edit" to "Modifier",
    "Edit category" to "Modifier la catégorie",
    "Edit debt" to "Modifier la dette",
    "Edit subcategory" to "Modifier la sous-catégorie",
    "Edit transaction" to "Modifier la transaction",
    "Edit wallet" to "Modifier le portefeuille",
    "Education" to "Éducation",
    "Electricity" to "Électricité",
    "Electronics" to "Électronique",
    "English" to "Anglais",
    "Enter a name." to "Entrez un nom.",
    "Enter a valid amount greater than 0." to "Entrez un montant valide supérieur à 0.",
    "Enter a valid amount." to "Entrez un montant valide.",
    "Enter a valid exchange rate." to "Entrez un taux de change valide.",
    "Enter a valid starting balance." to "Entrez un solde initial valide.",
    "Enter a wallet name." to "Entrez un nom de portefeuille.",
    "Entertainment" to "Divertissement",
    "Excel exported" to "Excel exporté",
    "Exchange rate" to "Taux de change",
    "Exit" to "Quitter",
    "Exit app?" to "Quitter l'application ?",
    "Expense" to "Dépense",
    "Expense added" to "Dépense ajoutée",
    "EXPENSE CATEGORIES" to "CATÉGORIES DE DÉPENSES",
    "Expenses" to "Dépenses",
    "Export" to "Exporter",
    "EXPORT CSV" to "EXPORTER CSV",
    "EXPORT EXCEL" to "EXPORTER EXCEL",
    "Export failed" to "Échec de l'exportation",
    "Export transactions to Excel or CSV" to "Exporter les transactions vers Excel ou CSV",
    "Family" to "Famille",
    "Fees" to "Frais",
    "Fitness" to "Fitness",
    "Fixed" to "Fixe",
    "Food" to "Nourriture",
    "Forest Green" to "Vert forêt",
    "Freelance" to "Freelance",
    "French" to "Français",
    "Friends" to "Amis",
    "From wallet" to "Du portefeuille",
    "Fuel" to "Carburant",
    "Games" to "Jeux",
    "German" to "Allemand",
    "Gift" to "Cadeau",
    "Google account linked" to "Compte Google lié",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Sauvegarde Google",
    "Google backup requested" to "Sauvegarde Google demandée",
    "Google backup saved" to "Sauvegarde Google enregistrée",
    "Google restore finished" to "Restauration Google terminée",
    "Google Drive Backup" to "Sauvegarde Google Drive",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive n'est pas installé. Redirection vers le Play Store...",
    "Linked Google Account" to "Compte Google lié",
    "Auto Backup to Google Drive" to "Sauvegarde auto sur Google Drive",
    "Back up app data automatically when leaving the app." to "Sauvegarder automatiquement les données en quittant l'app.",
    "Choose from Device Accounts" to "Choisir parmi les comptes de l'appareil",
    "Link Account" to "Lier le compte",
    "OR RESTORE YOUR DATA" to "OU RESTAURER VOS DONNÉES",
    "Restore from Local Backup" to "Restaurer depuis une sauvegarde locale",
    "Restore from Google Drive" to "Restaurer depuis Google Drive",
    "Change" to "Modifier",
    "Unlink" to "Dissocier",
    "Link" to "Lier",
    "Last backup" to "Dernière sauvegarde",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "Vous n'avez pas encore de portefeuille. Créez votre premier portefeuille ou restaurez vos données depuis une sauvegarde.",
    "Greek" to "Grec",
    "Groceries" to "Épicerie",
    "Health" to "Santé",
    "Hebrew" to "Hébreu",
    "Hindi" to "Hindi",
    "Home" to "Maison",
    "Household" to "Ménage",
    "In" to "Entrée",
    "INCOME & EXPENSE" to "REVENUS ET DÉPENSES",
    "INCOME CATEGORIES" to "CATÉGORIES DE REVENUS",
    "Income" to "Revenu",
    "Income added" to "Revenu ajouté",
    "Interest" to "Intérêts",
    "Internet" to "Internet",
    "Investment" to "Investissement",
    "Italian" to "Italien",
    "Japanese" to "Japonais",
    "Korean" to "Coréen",
    "LANGUAGE" to "LANGUE",
    "Last 6 months" to "6 derniers mois",
    "Lend" to "Prêter",
    "Light" to "Clair",
    "LOCAL" to "LOCAL",
    "Link a Google account first" to "Liez d'abord un compte Google",
    "LINK GOOGLE ACCOUNT" to "LIER UN COMPTE GOOGLE",
    "Local backup" to "Sauvegarde locale",
    "Maintenance" to "Entretien",
    "Malay" to "Malais",
    "Midnight" to "Minuit",
    "Misc" to "Divers",
    "Monthly" to "Mensuel",
    "Monthly pay" to "Salaire mensuel",
    "Monthly view" to "Vue mensuelle",
    "Movies" to "Films",
    "NET AMOUNT" to "MONTANT NET",
    "New categories can have subcategories too." to "Les nouvelles catégories peuvent aussi avoir des sous-catégories.",
    "New category" to "Nouvelle catégorie",
    "New subcategory" to "Nouvelle sous-catégorie",
    "Next month" to "Mois prochain",
    "No activity yet." to "Aucune activité pour l'instant.",
    "No categories yet." to "Aucune catégorie pour l'instant.",
    "No data yet. Add transactions to see statistics." to "Pas encore de données. Ajoutez des transactions pour voir les statistiques.",
    "No debt transactions for this filter." to "Aucune transaction de dette pour ce filtre.",
    "No subcategories" to "Aucune sous-catégorie",
    "No subcategories yet" to "Aucune sous-catégorie pour l'instant",
    "No subcategories yet." to "Aucune sous-catégorie pour l'instant.",
    "No subcategory" to "Aucune sous-catégorie",
    "no conversion needed" to "aucune conversion nécessaire",
    "No Google account linked" to "Aucun compte Google lié",
    "No Google account on this device" to "Aucun compte Google sur cet appareil",
    "No transactions on this day." to "Aucune transaction ce jour.",
    "No transactions yet" to "Aucune transaction pour l'instant",
    "No wallets available." to "Aucun portefeuille disponible.",
    "No wallets yet." to "Aucun portefeuille pour l'instant.",
    "Note" to "Note",
    "Ocean Blue" to "Bleu océan",
    "Orange Pop" to "Orange vif",
    "Other" to "Autre",
    "Other income" to "Autres revenus",
    "Out" to "Sortie",
    "OVERVIEW" to "APERÇU",
    "Overtime" to "Heures supplémentaires",
    "OWE & OWED TO YOU" to "VOUS DEVEZ ET ON VOUS DOIT",
    "Person" to "Personne",
    "Pharmacy" to "Pharmacie",
    "Phone" to "Téléphone",
    "Pick an emoji or add one from your gallery" to "Choisissez un emoji ou ajoutez-en un depuis votre galerie",
    "Native Place (required)" to "Lieu d'origine (obligatoire)",
    "Native Place is required." to "Le lieu d'origine est obligatoire.",
    "Polish" to "Polonais",
    "Portuguese" to "Portugais",
    "Preferences" to "Préférences",
    "Previous month" to "Mois précédent",
    "Projects" to "Projets",
    "Public transit" to "Transports en commun",
    "Purple Haze" to "Violet",
    "Recent activity" to "Activité récente",
    "Record only (no link)" to "Enregistrer uniquement (sans lien)",
    "Refund" to "Remboursement",
    "Request a backup of your data to Google Drive." to "Demander une sauvegarde de vos données sur Google Drive.",
    "Save the backup file to Google Drive for your linked account." to "Enregistrer la sauvegarde sur Google Drive pour votre compte lié.",
    "Choose a backup file from Google Drive to restore your data." to "Choisissez un fichier de sauvegarde depuis Google Drive pour restaurer vos données.",
    "Select Google Drive as the location to link this backup to your Google Account." to "Sélectionnez Google Drive comme emplacement pour lier cette sauvegarde à votre compte Google.",
    "Request a restore of your data from Google Drive." to "Demander la restauration de vos données depuis Google Drive.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "Supprime tous les portefeuilles, transactions et dettes. Action irréversible.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "Supprime les transactions du portefeuille actuel et toutes les dettes. Les portefeuilles sont conservés.",
    "Rent" to "Loyer",
    "Repay" to "Rembourser",
    "Replace current data with a previously saved database." to "Remplacer les données actuelles par une base sauvegardée.",
    "Restaurant" to "Restaurant",
    "RESTORE DB" to "RESTAURER BD",
    "RESTORE FROM GOOGLE" to "RESTAURER DEPUIS GOOGLE",
    "RESTORE FROM GOOGLE DRIVE" to "RESTAURER DEPUIS GOOGLE DRIVE",
    "Restore from Google" to "Restaurer depuis Google",
    "Restore failed" to "Échec de la restauration",
    "Rose Pink" to "Rose",
    "Royalties" to "Redevances",
    "Russian" to "Russe",
    "Salary" to "Salaire",
    "Sales" to "Ventes",
    "Same currency" to "Même devise",
    "Same currency · no conversion needed" to "Même devise · aucune conversion nécessaire",
    "Save" to "Enregistrer",
    "Save the whole app database and all images to a file." to "Enregistrer toute la base de données et les images dans un fichier.",
    "Scroll for more" to "Faites défiler pour plus",
    "See all" to "Voir tout",
    "Select category" to "Sélectionner une catégorie",
    "Select language" to "Sélectionner la langue",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "Sélectionnez le portefeuille dont les transactions et dettes seront supprimées. Le portefeuille est conservé.",
    "Select wallet" to "Sélectionner un portefeuille",
    "Services" to "Services",
    "Settings" to "Paramètres",
    "Shopping" to "Shopping",
    "Snacks" to "Collations",
    "Spanish" to "Espagnol",
    "Starting balance" to "Solde initial",
    "STATISTICS" to "STATISTIQUES",
    "Streaming" to "Streaming",
    "Subcategories" to "Sous-catégories",
    "Subcategory" to "Sous-catégorie",
    "Subcategory icon" to "Icône de sous-catégorie",
    "Subcategory name" to "Nom de sous-catégorie",
    "Supermarket" to "Supermarché",
    "Swedish" to "Suédois",
    "System default" to "Par défaut du système",
    "Tamil" to "Tamoul",
    "Taxi" to "Taxi",
    "Thai" to "Thaï",
    "That name already exists." to "Ce nom existe déjà.",
    "That subcategory already exists." to "Cette sous-catégorie existe déjà.",
    "Theme" to "Thème",
    "Theme for the app." to "Thème de l'application.",
    "This month" to "Ce mois-ci",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "Cela supprime définitivement tous les portefeuilles, leurs transactions et toutes les dettes. Action irréversible.",
    "This week" to "Cette semaine",
    "This year" to "Cette année",
    "To wallet" to "Vers le portefeuille",
    "Today" to "Aujourd'hui",
    "Top categories" to "Catégories principales",
    "TOTAL INCOME" to "REVENU TOTAL",
    "TOTAL SPENT" to "TOTAL DÉPENSÉ",
    "Transaction added" to "Transaction ajoutée",
    "Transaction data cleared" to "Données de transaction effacées",
    "Transaction updated" to "Transaction mise à jour",
    "Transactions" to "Transactions",
    "Transfer" to "Transfert",
    "Transfer added" to "Transfert ajouté",
    "Transport" to "Transport",
    "Tuition" to "Frais de scolarité",
    "Turkish" to "Turc",
    "Type" to "Type",
    "Ukrainian" to "Ukrainien",
    "Urdu" to "Ourdou",
    "Use" to "Utiliser",
    "Use value" to "Utiliser la valeur",
    "Used for new wallets unless you pick another currency." to "Utilisé pour les nouveaux portefeuilles sauf si vous choisissez une autre devise.",
    "Utilities" to "Services publics",
    "Vegetables" to "Légumes",
    "Version" to "Version",
    "Vietnamese" to "Vietnamien",
    "Wallet" to "Portefeuille",
    "Wallet avatar" to "Avatar du portefeuille",
    "Wallet created" to "Portefeuille créé",
    "Wallet deleted" to "Portefeuille supprimé",
    "WALLET MANAGEMENT" to "GESTION DES PORTEFEUILLES",
    "Wallet Manager" to "Gestionnaire de portefeuille",
    "Wallet name" to "Nom du portefeuille",
    "Wallet updated" to "Portefeuille mis à jour",
    "Weekly" to "Hebdomadaire",
    "Welcome to Wallet Manager" to "Bienvenue dans Wallet Manager",
    "Where your money goes" to "Où va votre argent",
    "Yearly" to "Annuel",
    "Yesterday" to "Hier",
    "You give money that should be returned." to "Vous donnez de l'argent qui doit être rendu.",
    "You pay back money you borrowed." to "Vous remboursez l'argent emprunté.",
    "You receive back money you lent." to "Vous récupérez l'argent prêté.",
    "You receive money and owe it back." to "Vous recevez de l'argent et devez le rendre.",
    "Your data is stored locally on this device." to "Vos données sont stockées localement sur cet appareil.",
    "Your money at a glance" to "Votre argent en un coup d'œil",
    "Zoom" to "Zoom",
    "Text size" to "Taille du texte",
    "Display size (DPI)" to "Taille d'affichage (DPI)",
    "Display size" to "Taille d'affichage",
    "Small" to "Petit",
    "Default" to "Par défaut",
    "Large" to "Grand",
    "Extra Large" to "Très grand",
) }

private val GERMAN_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "ÜBER",
    "Add" to "Hinzufügen",
    "Add category" to "Kategorie hinzufügen",
    "Add icon from gallery" to "Symbol aus Galerie hinzufügen",
    "Add subcategory" to "Unterkategorie hinzufügen",
    "Add transaction" to "Transaktion hinzufügen",
    "Add your first income or expense to get started." to "Fügen Sie Ihre erste Einnahme oder Ausgabe hinzu, um zu beginnen.",
    "All persons" to "Alle Personen",
    "All time" to "Gesamte Zeit",
    "All transactions" to "Alle Transaktionen",
    "All wallets cleared" to "Alle Wallets gelöscht",
    "APPEARANCE" to "DARSTELLUNG",
    "Apartment" to "Wohnung",
    "Arabic" to "Arabisch",
    "Avatar background color" to "Avatar-Hintergrundfarbe",
    "Back" to "Zurück",
    "BACK UP NOW" to "JETZT SICHERN",
    "BACK UP TO GOOGLE DRIVE" to "AUF GOOGLE DRIVE SICHERN",
    "AUTO BACKUP" to "AUTOMATISCHE SICHERUNG",
    "Back up to Drive automatically when you leave the app." to "Beim Verlassen der App automatisch auf Drive sichern.",
    "Back up app data to your Google Account" to "App-Daten in Ihrem Google-Konto sichern",
    "BACKUP" to "SICHERUNG",
    "Backup and restore the full database, including icons and avatars" to "Vollständige Datenbank mit Symbolen und Avataren sichern und wiederherstellen",
    "BACKUP DB" to "DB SICHERN",
    "Backup failed" to "Sicherung fehlgeschlagen",
    "Bengali" to "Bengalisch",
    "Bills" to "Rechnungen",
    "Books" to "Bücher",
    "Bonus" to "Bonus",
    "Borrow" to "Leihen",
    "Business" to "Geschäft",
    "CATEGORY MANAGEMENT" to "KATEGORIEVERWALTUNG",
    "Category" to "Kategorie",
    "Category name" to "Kategoriename",
    "Calendar" to "Kalender",
    "Cancel" to "Abbrechen",
    "Cashback" to "Cashback",
    "Choose a category." to "Wählen Sie eine Kategorie.",
    "Choose your preferred language." to "Wählen Sie Ihre bevorzugte Sprache.",
    "Choose the Google account used for backup and restore." to "Wählen Sie das Google-Konto für Sicherung und Wiederherstellung.",
    "CLEAR ALL WALLETS" to "ALLE WALLETS LÖSCHEN",
    "CLEAR DATA" to "DATEN LÖSCHEN",
    "CLEAR TRANSACTION DATA" to "TRANSAKTIONSDATEN LÖSCHEN",
    "Clear all" to "Alles löschen",
    "Clear all wallets?" to "Alle Wallets löschen?",
    "Clear data" to "Daten löschen",
    "Clear transaction data" to "Transaktionsdaten löschen",
    "Clear transactions or remove all wallets" to "Transaktionen löschen oder alle Wallets entfernen",
    "Close" to "Schließen",
    "Clothes" to "Kleidung",
    "Coffee" to "Kaffee",
    "Collect" to "Einziehen",
    "Consulting" to "Beratung",
    "Contact No. (optional)" to "Kontaktnr. (optional)",
    "Courses" to "Kurse",
    "Create" to "Erstellen",
    "Create a new income or expense category" to "Neue Einnahmen- oder Ausgabenkategorie erstellen",
    "Create a wallet first." to "Erstellen Sie zuerst ein Wallet.",
    "Create category" to "Kategorie erstellen",
    "Create subcategory" to "Unterkategorie erstellen",
    "Create wallet" to "Wallet erstellen",
    "Create your first wallet" to "Erstellen Sie Ihr erstes Wallet",
    "Crop icon" to "Symbol zuschneiden",
    "Crypto" to "Krypto",
    "Chinese" to "Chinesisch",
    "CSV exported" to "CSV exportiert",
    "Currency" to "Währung",
    "Daily" to "Täglich",
    "Dark" to "Dunkel",
    "Database backup saved" to "Datenbanksicherung gespeichert",
    "Database restored" to "Datenbank wiederhergestellt",
    "Date" to "Datum",
    "Date & time" to "Datum & Uhrzeit",
    "Debt" to "Schuld",
    "Debts" to "Schulden",
    "Debt transaction" to "Schuldentransaktion",
    "DEFAULT CURRENCY" to "STANDARDWÄHRUNG",
    "Delete" to "Löschen",
    "Delete debt" to "Schuld löschen",
    "Delete wallet" to "Wallet löschen",
    "Delete wallet?" to "Wallet löschen?",
    "Description (required)" to "Beschreibung (erforderlich)",
    "Description is required." to "Beschreibung ist erforderlich.",
    "Destination amount" to "Zielbetrag",
    "Dividends" to "Dividenden",
    "Doctor" to "Arzt",
    "Do you want to close Wallet Manager?" to "Möchten Sie Wallet Manager schließen?",
    "Dutch" to "Niederländisch",
    "Edit" to "Bearbeiten",
    "Edit category" to "Kategorie bearbeiten",
    "Edit debt" to "Schuld bearbeiten",
    "Edit subcategory" to "Unterkategorie bearbeiten",
    "Edit transaction" to "Transaktion bearbeiten",
    "Edit wallet" to "Wallet bearbeiten",
    "Education" to "Bildung",
    "Electricity" to "Strom",
    "Electronics" to "Elektronik",
    "English" to "Englisch",
    "Enter a name." to "Namen eingeben.",
    "Enter a valid amount greater than 0." to "Geben Sie einen gültigen Betrag größer als 0 ein.",
    "Enter a valid amount." to "Geben Sie einen gültigen Betrag ein.",
    "Enter a valid exchange rate." to "Geben Sie einen gültigen Wechselkurs ein.",
    "Enter a valid starting balance." to "Geben Sie einen gültigen Startsaldo ein.",
    "Enter a wallet name." to "Geben Sie einen Wallet-Namen ein.",
    "Entertainment" to "Unterhaltung",
    "Excel exported" to "Excel exportiert",
    "Exchange rate" to "Wechselkurs",
    "Exit" to "Beenden",
    "Exit app?" to "App beenden?",
    "Expense" to "Ausgabe",
    "Expense added" to "Ausgabe hinzugefügt",
    "EXPENSE CATEGORIES" to "AUSGABENKATEGORIEN",
    "Expenses" to "Ausgaben",
    "Export" to "Exportieren",
    "EXPORT CSV" to "CSV EXPORTIEREN",
    "EXPORT EXCEL" to "EXCEL EXPORTIEREN",
    "Export failed" to "Export fehlgeschlagen",
    "Export transactions to Excel or CSV" to "Transaktionen nach Excel oder CSV exportieren",
    "Family" to "Familie",
    "Fees" to "Gebühren",
    "Fitness" to "Fitness",
    "Fixed" to "Fest",
    "Food" to "Essen",
    "Forest Green" to "Waldgrün",
    "Freelance" to "Freiberuflich",
    "French" to "Französisch",
    "Friends" to "Freunde",
    "From wallet" to "Von Wallet",
    "Fuel" to "Kraftstoff",
    "Games" to "Spiele",
    "German" to "Deutsch",
    "Gift" to "Geschenk",
    "Google account linked" to "Google-Konto verknüpft",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Google-Sicherung",
    "Google backup requested" to "Google-Sicherung angefordert",
    "Google backup saved" to "Google-Sicherung gespeichert",
    "Google restore finished" to "Google-Wiederherstellung abgeschlossen",
    "Google Drive Backup" to "Google Drive-Sicherung",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive ist nicht installiert. Weiterleitung zum Play Store...",
    "Linked Google Account" to "Verknüpftes Google-Konto",
    "Auto Backup to Google Drive" to "Automatische Sicherung auf Google Drive",
    "Back up app data automatically when leaving the app." to "App-Daten beim Verlassen automatisch sichern.",
    "Choose from Device Accounts" to "Aus Gerätekonten wählen",
    "Link Account" to "Konto verknüpfen",
    "OR RESTORE YOUR DATA" to "ODER DATEN WIEDERHERSTELLEN",
    "Restore from Local Backup" to "Aus lokaler Sicherung wiederherstellen",
    "Restore from Google Drive" to "Aus Google Drive wiederherstellen",
    "Change" to "Ändern",
    "Unlink" to "Trennen",
    "Link" to "Verknüpfen",
    "Last backup" to "Letzte Sicherung",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "Sie haben noch keine Wallets. Erstellen Sie Ihr erstes Wallet oder stellen Sie Daten aus einer Sicherung wieder her.",
    "Greek" to "Griechisch",
    "Groceries" to "Lebensmittel",
    "Health" to "Gesundheit",
    "Hebrew" to "Hebräisch",
    "Hindi" to "Hindi",
    "Home" to "Zuhause",
    "Household" to "Haushalt",
    "In" to "Eingang",
    "INCOME & EXPENSE" to "EINNAHMEN & AUSGABEN",
    "INCOME CATEGORIES" to "EINNAHMENKATEGORIEN",
    "Income" to "Einnahme",
    "Income added" to "Einnahme hinzugefügt",
    "Interest" to "Zinsen",
    "Internet" to "Internet",
    "Investment" to "Investition",
    "Italian" to "Italienisch",
    "Japanese" to "Japanisch",
    "Korean" to "Koreanisch",
    "LANGUAGE" to "SPRACHE",
    "Last 6 months" to "Letzte 6 Monate",
    "Lend" to "Verleihen",
    "Light" to "Hell",
    "LOCAL" to "LOKAL",
    "Link a Google account first" to "Verknüpfen Sie zuerst ein Google-Konto",
    "LINK GOOGLE ACCOUNT" to "GOOGLE-KONTO VERKNÜPFEN",
    "Local backup" to "Lokale Sicherung",
    "Maintenance" to "Wartung",
    "Malay" to "Malaiisch",
    "Midnight" to "Mitternacht",
    "Misc" to "Sonstiges",
    "Monthly" to "Monatlich",
    "Monthly pay" to "Monatsgehalt",
    "Monthly view" to "Monatsansicht",
    "Movies" to "Filme",
    "NET AMOUNT" to "NETTOBETRAG",
    "New categories can have subcategories too." to "Neue Kategorien können auch Unterkategorien haben.",
    "New category" to "Neue Kategorie",
    "New subcategory" to "Neue Unterkategorie",
    "Next month" to "Nächster Monat",
    "No activity yet." to "Noch keine Aktivität.",
    "No categories yet." to "Noch keine Kategorien.",
    "No data yet. Add transactions to see statistics." to "Noch keine Daten. Fügen Sie Transaktionen hinzu, um Statistiken zu sehen.",
    "No debt transactions for this filter." to "Keine Schuldentransaktionen für diesen Filter.",
    "No subcategories" to "Keine Unterkategorien",
    "No subcategories yet" to "Noch keine Unterkategorien",
    "No subcategories yet." to "Noch keine Unterkategorien.",
    "No subcategory" to "Keine Unterkategorie",
    "no conversion needed" to "keine Umrechnung nötig",
    "No Google account linked" to "Kein Google-Konto verknüpft",
    "No Google account on this device" to "Kein Google-Konto auf diesem Gerät",
    "No transactions on this day." to "Keine Transaktionen an diesem Tag.",
    "No transactions yet" to "Noch keine Transaktionen",
    "No wallets available." to "Keine Wallets verfügbar.",
    "No wallets yet." to "Noch keine Wallets.",
    "Note" to "Notiz",
    "Ocean Blue" to "Ozeanblau",
    "Orange Pop" to "Orange",
    "Other" to "Sonstiges",
    "Other income" to "Sonstige Einnahmen",
    "Out" to "Ausgang",
    "OVERVIEW" to "ÜBERSICHT",
    "Overtime" to "Überstunden",
    "OWE & OWED TO YOU" to "SCHULDEN & FORDERUNGEN",
    "Person" to "Person",
    "Pharmacy" to "Apotheke",
    "Phone" to "Telefon",
    "Pick an emoji or add one from your gallery" to "Wählen Sie ein Emoji oder fügen Sie eines aus Ihrer Galerie hinzu",
    "Native Place (required)" to "Heimatort (erforderlich)",
    "Native Place is required." to "Heimatort ist erforderlich.",
    "Polish" to "Polnisch",
    "Portuguese" to "Portugiesisch",
    "Preferences" to "Einstellungen",
    "Previous month" to "Vorheriger Monat",
    "Projects" to "Projekte",
    "Public transit" to "Öffentliche Verkehrsmittel",
    "Purple Haze" to "Lila",
    "Recent activity" to "Letzte Aktivität",
    "Record only (no link)" to "Nur erfassen (keine Verknüpfung)",
    "Refund" to "Rückerstattung",
    "Request a backup of your data to Google Drive." to "Sicherung Ihrer Daten auf Google Drive anfordern.",
    "Save the backup file to Google Drive for your linked account." to "Sicherungsdatei auf Google Drive für Ihr verknüpftes Konto speichern.",
    "Choose a backup file from Google Drive to restore your data." to "Wählen Sie eine Sicherungsdatei von Google Drive zum Wiederherstellen.",
    "Select Google Drive as the location to link this backup to your Google Account." to "Wählen Sie Google Drive als Speicherort, um diese Sicherung mit Ihrem Google-Konto zu verknüpfen.",
    "Request a restore of your data from Google Drive." to "Wiederherstellung Ihrer Daten von Google Drive anfordern.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "Entfernt alle Wallets, Transaktionen und Schulden. Dies kann nicht rückgängig gemacht werden.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "Entfernt Transaktionen des aktuellen Wallets und alle Schulden. Wallets bleiben erhalten.",
    "Rent" to "Miete",
    "Repay" to "Zurückzahlen",
    "Replace current data with a previously saved database." to "Aktuelle Daten durch eine zuvor gespeicherte Datenbank ersetzen.",
    "Restaurant" to "Restaurant",
    "RESTORE DB" to "DB WIEDERHERSTELLEN",
    "RESTORE FROM GOOGLE" to "VON GOOGLE WIEDERHERSTELLEN",
    "RESTORE FROM GOOGLE DRIVE" to "VON GOOGLE DRIVE WIEDERHERSTELLEN",
    "Restore from Google" to "Von Google wiederherstellen",
    "Restore failed" to "Wiederherstellung fehlgeschlagen",
    "Rose Pink" to "Rosarot",
    "Royalties" to "Lizenzgebühren",
    "Russian" to "Russisch",
    "Salary" to "Gehalt",
    "Sales" to "Verkäufe",
    "Same currency" to "Gleiche Währung",
    "Same currency · no conversion needed" to "Gleiche Währung · keine Umrechnung nötig",
    "Save" to "Speichern",
    "Save the whole app database and all images to a file." to "Die gesamte App-Datenbank und alle Bilder in einer Datei speichern.",
    "Scroll for more" to "Scrollen für mehr",
    "See all" to "Alle anzeigen",
    "Select category" to "Kategorie auswählen",
    "Select language" to "Sprache auswählen",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "Wählen Sie das Wallet, dessen Transaktionen und Schulden gelöscht werden. Das Wallet bleibt erhalten.",
    "Select wallet" to "Wallet auswählen",
    "Services" to "Dienstleistungen",
    "Settings" to "Einstellungen",
    "Shopping" to "Einkaufen",
    "Snacks" to "Snacks",
    "Spanish" to "Spanisch",
    "Starting balance" to "Anfangssaldo",
    "STATISTICS" to "STATISTIKEN",
    "Streaming" to "Streaming",
    "Subcategories" to "Unterkategorien",
    "Subcategory" to "Unterkategorie",
    "Subcategory icon" to "Unterkategorie-Symbol",
    "Subcategory name" to "Unterkategoriename",
    "Supermarket" to "Supermarkt",
    "Swedish" to "Schwedisch",
    "System default" to "Systemstandard",
    "Tamil" to "Tamil",
    "Taxi" to "Taxi",
    "Thai" to "Thailändisch",
    "That name already exists." to "Dieser Name existiert bereits.",
    "That subcategory already exists." to "Diese Unterkategorie existiert bereits.",
    "Theme" to "Design",
    "Theme for the app." to "Design der App.",
    "This month" to "Dieser Monat",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "Dies löscht dauerhaft alle Wallets, deren Transaktionen und alle Schulden. Dies kann nicht rückgängig gemacht werden.",
    "This week" to "Diese Woche",
    "This year" to "Dieses Jahr",
    "To wallet" to "Zu Wallet",
    "Today" to "Heute",
    "Top categories" to "Top-Kategorien",
    "TOTAL INCOME" to "GESAMTEINNAHMEN",
    "TOTAL SPENT" to "GESAMTAUSGABEN",
    "Transaction added" to "Transaktion hinzugefügt",
    "Transaction data cleared" to "Transaktionsdaten gelöscht",
    "Transaction updated" to "Transaktion aktualisiert",
    "Transactions" to "Transaktionen",
    "Transfer" to "Überweisung",
    "Transfer added" to "Überweisung hinzugefügt",
    "Transport" to "Transport",
    "Tuition" to "Unterricht",
    "Turkish" to "Türkisch",
    "Type" to "Typ",
    "Ukrainian" to "Ukrainisch",
    "Urdu" to "Urdu",
    "Use" to "Verwenden",
    "Use value" to "Wert verwenden",
    "Used for new wallets unless you pick another currency." to "Wird für neue Wallets verwendet, sofern keine andere Währung gewählt wird.",
    "Utilities" to "Nebenkosten",
    "Vegetables" to "Gemüse",
    "Version" to "Version",
    "Vietnamese" to "Vietnamesisch",
    "Wallet" to "Wallet",
    "Wallet avatar" to "Wallet-Avatar",
    "Wallet created" to "Wallet erstellt",
    "Wallet deleted" to "Wallet gelöscht",
    "WALLET MANAGEMENT" to "WALLET-VERWALTUNG",
    "Wallet Manager" to "Wallet Manager",
    "Wallet name" to "Wallet-Name",
    "Wallet updated" to "Wallet aktualisiert",
    "Weekly" to "Wöchentlich",
    "Welcome to Wallet Manager" to "Willkommen bei Wallet Manager",
    "Where your money goes" to "Wohin Ihr Geld geht",
    "Yearly" to "Jährlich",
    "Yesterday" to "Gestern",
    "You give money that should be returned." to "Sie geben Geld, das zurückgegeben werden soll.",
    "You pay back money you borrowed." to "Sie zahlen geliehenes Geld zurück.",
    "You receive back money you lent." to "Sie erhalten verliehenes Geld zurück.",
    "You receive money and owe it back." to "Sie erhalten Geld und schulden es zurück.",
    "Your data is stored locally on this device." to "Ihre Daten werden lokal auf diesem Gerät gespeichert.",
    "Your money at a glance" to "Ihr Geld auf einen Blick",
    "Zoom" to "Zoom",
    "Text size" to "Textgröße",
    "Display size (DPI)" to "Anzeigegröße (DPI)",
    "Display size" to "Anzeigegröße",
    "Small" to "Klein",
    "Default" to "Standard",
    "Large" to "Groß",
    "Extra Large" to "Sehr groß",
) }

private val PORTUGUESE_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "SOBRE",
    "Add" to "Adicionar",
    "Add category" to "Adicionar categoria",
    "Add icon from gallery" to "Adicionar ícone da galeria",
    "Add subcategory" to "Adicionar subcategoria",
    "Add transaction" to "Adicionar transação",
    "Add your first income or expense to get started." to "Adicione sua primeira receita ou despesa para começar.",
    "All persons" to "Todas as pessoas",
    "All time" to "Todo o período",
    "All transactions" to "Todas as transações",
    "All wallets cleared" to "Todas as carteiras limpas",
    "APPEARANCE" to "APARÊNCIA",
    "Apartment" to "Apartamento",
    "Arabic" to "Árabe",
    "Avatar background color" to "Cor de fundo do avatar",
    "Back" to "Voltar",
    "BACK UP NOW" to "FAZER BACKUP AGORA",
    "BACK UP TO GOOGLE DRIVE" to "FAZER BACKUP NO GOOGLE DRIVE",
    "AUTO BACKUP" to "BACKUP AUTOMÁTICO",
    "Back up to Drive automatically when you leave the app." to "Fazer backup no Drive automaticamente ao sair do app.",
    "Back up app data to your Google Account" to "Fazer backup dos dados no seu Google Account",
    "BACKUP" to "BACKUP",
    "Backup and restore the full database, including icons and avatars" to "Fazer backup e restaurar o banco de dados completo, incluindo ícones e avatares",
    "BACKUP DB" to "BACKUP BD",
    "Backup failed" to "Falha no backup",
    "Bengali" to "Bengali",
    "Bills" to "Contas",
    "Books" to "Livros",
    "Bonus" to "Bônus",
    "Borrow" to "Pedir emprestado",
    "Business" to "Negócios",
    "CATEGORY MANAGEMENT" to "GERENCIAMENTO DE CATEGORIAS",
    "Category" to "Categoria",
    "Category name" to "Nome da categoria",
    "Calendar" to "Calendário",
    "Cancel" to "Cancelar",
    "Cashback" to "Cashback",
    "Choose a category." to "Escolha uma categoria.",
    "Choose your preferred language." to "Escolha seu idioma preferido.",
    "Choose the Google account used for backup and restore." to "Escolha a conta Google usada para backup e restauração.",
    "CLEAR ALL WALLETS" to "LIMPAR TODAS AS CARTEIRAS",
    "CLEAR DATA" to "LIMPAR DADOS",
    "CLEAR TRANSACTION DATA" to "LIMPAR DADOS DE TRANSAÇÕES",
    "Clear all" to "Limpar tudo",
    "Clear all wallets?" to "Limpar todas as carteiras?",
    "Clear data" to "Limpar dados",
    "Clear transaction data" to "Limpar dados de transações",
    "Clear transactions or remove all wallets" to "Limpar transações ou remover todas as carteiras",
    "Close" to "Fechar",
    "Clothes" to "Roupas",
    "Coffee" to "Café",
    "Collect" to "Receber",
    "Consulting" to "Consultoria",
    "Contact No. (optional)" to "Nº de contato (opcional)",
    "Courses" to "Cursos",
    "Create" to "Criar",
    "Create a new income or expense category" to "Criar uma nova categoria de receita ou despesa",
    "Create a wallet first." to "Crie uma carteira primeiro.",
    "Create category" to "Criar categoria",
    "Create subcategory" to "Criar subcategoria",
    "Create wallet" to "Criar carteira",
    "Create your first wallet" to "Crie sua primeira carteira",
    "Crop icon" to "Recortar ícone",
    "Crypto" to "Cripto",
    "Chinese" to "Chinês",
    "CSV exported" to "CSV exportado",
    "Currency" to "Moeda",
    "Daily" to "Diário",
    "Dark" to "Escuro",
    "Database backup saved" to "Backup do banco salvo",
    "Database restored" to "Banco de dados restaurado",
    "Date" to "Data",
    "Date & time" to "Data e hora",
    "Debt" to "Dívida",
    "Debts" to "Dívidas",
    "Debt transaction" to "Transação de dívida",
    "DEFAULT CURRENCY" to "MOEDA PADRÃO",
    "Delete" to "Excluir",
    "Delete debt" to "Excluir dívida",
    "Delete wallet" to "Excluir carteira",
    "Delete wallet?" to "Excluir carteira?",
    "Description (required)" to "Descrição (obrigatória)",
    "Description is required." to "A descrição é obrigatória.",
    "Destination amount" to "Valor de destino",
    "Dividends" to "Dividendos",
    "Doctor" to "Médico",
    "Do you want to close Wallet Manager?" to "Deseja fechar o Wallet Manager?",
    "Dutch" to "Holandês",
    "Edit" to "Editar",
    "Edit category" to "Editar categoria",
    "Edit debt" to "Editar dívida",
    "Edit subcategory" to "Editar subcategoria",
    "Edit transaction" to "Editar transação",
    "Edit wallet" to "Editar carteira",
    "Education" to "Educação",
    "Electricity" to "Eletricidade",
    "Electronics" to "Eletrônicos",
    "English" to "Inglês",
    "Enter a name." to "Digite um nome.",
    "Enter a valid amount greater than 0." to "Digite um valor válido maior que 0.",
    "Enter a valid amount." to "Digite um valor válido.",
    "Enter a valid exchange rate." to "Digite uma taxa de câmbio válida.",
    "Enter a valid starting balance." to "Digite um saldo inicial válido.",
    "Enter a wallet name." to "Digite um nome de carteira.",
    "Entertainment" to "Entretenimento",
    "Excel exported" to "Excel exportado",
    "Exchange rate" to "Taxa de câmbio",
    "Exit" to "Sair",
    "Exit app?" to "Sair do app?",
    "Expense" to "Despesa",
    "Expense added" to "Despesa adicionada",
    "EXPENSE CATEGORIES" to "CATEGORIAS DE DESPESAS",
    "Expenses" to "Despesas",
    "Export" to "Exportar",
    "EXPORT CSV" to "EXPORTAR CSV",
    "EXPORT EXCEL" to "EXPORTAR EXCEL",
    "Export failed" to "Falha na exportação",
    "Export transactions to Excel or CSV" to "Exportar transações para Excel ou CSV",
    "Family" to "Família",
    "Fees" to "Taxas",
    "Fitness" to "Fitness",
    "Fixed" to "Fixo",
    "Food" to "Comida",
    "Forest Green" to "Verde floresta",
    "Freelance" to "Freelance",
    "French" to "Francês",
    "Friends" to "Amigos",
    "From wallet" to "Da carteira",
    "Fuel" to "Combustível",
    "Games" to "Jogos",
    "German" to "Alemão",
    "Gift" to "Presente",
    "Google account linked" to "Conta Google vinculada",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Backup do Google",
    "Google backup requested" to "Backup do Google solicitado",
    "Google backup saved" to "Backup do Google salvo",
    "Google restore finished" to "Restauração do Google concluída",
    "Google Drive Backup" to "Backup do Google Drive",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive não está instalado. Redirecionando para a Play Store...",
    "Linked Google Account" to "Conta Google vinculada",
    "Auto Backup to Google Drive" to "Backup automático no Google Drive",
    "Back up app data automatically when leaving the app." to "Fazer backup automático ao sair do app.",
    "Choose from Device Accounts" to "Escolher das contas do dispositivo",
    "Link Account" to "Vincular conta",
    "OR RESTORE YOUR DATA" to "OU RESTAURE SEUS DADOS",
    "Restore from Local Backup" to "Restaurar do backup local",
    "Restore from Google Drive" to "Restaurar do Google Drive",
    "Change" to "Alterar",
    "Unlink" to "Desvincular",
    "Link" to "Vincular",
    "Last backup" to "Último backup",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "Você ainda não tem carteiras. Crie sua primeira carteira ou restaure seus dados de um backup.",
    "Greek" to "Grego",
    "Groceries" to "Mantimentos",
    "Health" to "Saúde",
    "Hebrew" to "Hebraico",
    "Hindi" to "Hindi",
    "Home" to "Casa",
    "Household" to "Doméstico",
    "In" to "Entrada",
    "INCOME & EXPENSE" to "RECEITA E DESPESA",
    "INCOME CATEGORIES" to "CATEGORIAS DE RECEITA",
    "Income" to "Receita",
    "Income added" to "Receita adicionada",
    "Interest" to "Juros",
    "Internet" to "Internet",
    "Investment" to "Investimento",
    "Italian" to "Italiano",
    "Japanese" to "Japonês",
    "Korean" to "Coreano",
    "LANGUAGE" to "IDIOMA",
    "Last 6 months" to "Últimos 6 meses",
    "Lend" to "Emprestar",
    "Light" to "Claro",
    "LOCAL" to "LOCAL",
    "Link a Google account first" to "Vincule uma conta Google primeiro",
    "LINK GOOGLE ACCOUNT" to "VINCULAR CONTA GOOGLE",
    "Local backup" to "Backup local",
    "Maintenance" to "Manutenção",
    "Malay" to "Malaio",
    "Midnight" to "Meia-noite",
    "Misc" to "Diversos",
    "Monthly" to "Mensal",
    "Monthly pay" to "Pagamento mensal",
    "Monthly view" to "Visão mensal",
    "Movies" to "Filmes",
    "NET AMOUNT" to "VALOR LÍQUIDO",
    "New categories can have subcategories too." to "Novas categorias também podem ter subcategorias.",
    "New category" to "Nova categoria",
    "New subcategory" to "Nova subcategoria",
    "Next month" to "Próximo mês",
    "No activity yet." to "Sem atividade ainda.",
    "No categories yet." to "Sem categorias ainda.",
    "No data yet. Add transactions to see statistics." to "Sem dados ainda. Adicione transações para ver estatísticas.",
    "No debt transactions for this filter." to "Sem transações de dívida para este filtro.",
    "No subcategories" to "Sem subcategorias",
    "No subcategories yet" to "Sem subcategorias ainda",
    "No subcategories yet." to "Sem subcategorias ainda.",
    "No subcategory" to "Sem subcategoria",
    "no conversion needed" to "sem necessidade de conversão",
    "No Google account linked" to "Nenhuma conta Google vinculada",
    "No Google account on this device" to "Nenhuma conta Google neste dispositivo",
    "No transactions on this day." to "Sem transações neste dia.",
    "No transactions yet" to "Sem transações ainda",
    "No wallets available." to "Nenhuma carteira disponível.",
    "No wallets yet." to "Sem carteiras ainda.",
    "Note" to "Nota",
    "Ocean Blue" to "Azul oceano",
    "Orange Pop" to "Laranja",
    "Other" to "Outro",
    "Other income" to "Outras receitas",
    "Out" to "Saída",
    "OVERVIEW" to "VISÃO GERAL",
    "Overtime" to "Hora extra",
    "OWE & OWED TO YOU" to "VOCÊ DEVE E DEVEM A VOCÊ",
    "Person" to "Pessoa",
    "Pharmacy" to "Farmácia",
    "Phone" to "Telefone",
    "Pick an emoji or add one from your gallery" to "Escolha um emoji ou adicione um da sua galeria",
    "Native Place (required)" to "Local de origem (obrigatório)",
    "Native Place is required." to "O local de origem é obrigatório.",
    "Polish" to "Polonês",
    "Portuguese" to "Português",
    "Preferences" to "Preferências",
    "Previous month" to "Mês anterior",
    "Projects" to "Projetos",
    "Public transit" to "Transporte público",
    "Purple Haze" to "Roxo",
    "Recent activity" to "Atividade recente",
    "Record only (no link)" to "Apenas registrar (sem vínculo)",
    "Refund" to "Reembolso",
    "Request a backup of your data to Google Drive." to "Solicitar backup dos seus dados no Google Drive.",
    "Save the backup file to Google Drive for your linked account." to "Salvar o arquivo de backup no Google Drive para sua conta vinculada.",
    "Choose a backup file from Google Drive to restore your data." to "Escolha um arquivo de backup do Google Drive para restaurar seus dados.",
    "Select Google Drive as the location to link this backup to your Google Account." to "Selecione o Google Drive como local para vincular este backup à sua conta Google.",
    "Request a restore of your data from Google Drive." to "Solicitar restauração dos seus dados do Google Drive.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "Remove todas as carteiras, transações e dívidas. Isso não pode ser desfeito.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "Remove as transações da carteira atual e todas as dívidas. As carteiras são mantidas.",
    "Rent" to "Aluguel",
    "Repay" to "Pagar",
    "Replace current data with a previously saved database." to "Substituir dados atuais por um banco salvo anteriormente.",
    "Restaurant" to "Restaurante",
    "RESTORE DB" to "RESTAURAR BD",
    "RESTORE FROM GOOGLE" to "RESTAURAR DO GOOGLE",
    "RESTORE FROM GOOGLE DRIVE" to "RESTAURAR DO GOOGLE DRIVE",
    "Restore from Google" to "Restaurar do Google",
    "Restore failed" to "Falha na restauração",
    "Rose Pink" to "Rosa",
    "Royalties" to "Royalties",
    "Russian" to "Russo",
    "Salary" to "Salário",
    "Sales" to "Vendas",
    "Same currency" to "Mesma moeda",
    "Same currency · no conversion needed" to "Mesma moeda · sem necessidade de conversão",
    "Save" to "Salvar",
    "Save the whole app database and all images to a file." to "Salvar todo o banco de dados e imagens em um arquivo.",
    "Scroll for more" to "Role para ver mais",
    "See all" to "Ver tudo",
    "Select category" to "Selecionar categoria",
    "Select language" to "Selecionar idioma",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "Selecione a carteira cujas transações e dívidas serão excluídas. A carteira será mantida.",
    "Select wallet" to "Selecionar carteira",
    "Services" to "Serviços",
    "Settings" to "Configurações",
    "Shopping" to "Compras",
    "Snacks" to "Lanches",
    "Spanish" to "Espanhol",
    "Starting balance" to "Saldo inicial",
    "STATISTICS" to "ESTATÍSTICAS",
    "Streaming" to "Streaming",
    "Subcategories" to "Subcategorias",
    "Subcategory" to "Subcategoria",
    "Subcategory icon" to "Ícone da subcategoria",
    "Subcategory name" to "Nome da subcategoria",
    "Supermarket" to "Supermercado",
    "Swedish" to "Sueco",
    "System default" to "Padrão do sistema",
    "Tamil" to "Tâmil",
    "Taxi" to "Táxi",
    "Thai" to "Tailandês",
    "That name already exists." to "Esse nome já existe.",
    "That subcategory already exists." to "Essa subcategoria já existe.",
    "Theme" to "Tema",
    "Theme for the app." to "Tema do app.",
    "This month" to "Este mês",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "Isso exclui permanentemente todas as carteiras, suas transações e todas as dívidas. Não pode ser desfeito.",
    "This week" to "Esta semana",
    "This year" to "Este ano",
    "To wallet" to "Para carteira",
    "Today" to "Hoje",
    "Top categories" to "Principais categorias",
    "TOTAL INCOME" to "RECEITA TOTAL",
    "TOTAL SPENT" to "TOTAL GASTO",
    "Transaction added" to "Transação adicionada",
    "Transaction data cleared" to "Dados de transações limpos",
    "Transaction updated" to "Transação atualizada",
    "Transactions" to "Transações",
    "Transfer" to "Transferência",
    "Transfer added" to "Transferência adicionada",
    "Transport" to "Transporte",
    "Tuition" to "Mensalidade",
    "Turkish" to "Turco",
    "Type" to "Tipo",
    "Ukrainian" to "Ucraniano",
    "Urdu" to "Urdu",
    "Use" to "Usar",
    "Use value" to "Usar valor",
    "Used for new wallets unless you pick another currency." to "Usado para novas carteiras, a menos que você escolha outra moeda.",
    "Utilities" to "Utilidades",
    "Vegetables" to "Legumes",
    "Version" to "Versão",
    "Vietnamese" to "Vietnamita",
    "Wallet" to "Carteira",
    "Wallet avatar" to "Avatar da carteira",
    "Wallet created" to "Carteira criada",
    "Wallet deleted" to "Carteira excluída",
    "WALLET MANAGEMENT" to "GERENCIAMENTO DE CARTEIRAS",
    "Wallet Manager" to "Gerenciador de Carteiras",
    "Wallet name" to "Nome da carteira",
    "Wallet updated" to "Carteira atualizada",
    "Weekly" to "Semanal",
    "Welcome to Wallet Manager" to "Bem-vindo ao Gerenciador de Carteiras",
    "Where your money goes" to "Para onde vai seu dinheiro",
    "Yearly" to "Anual",
    "Yesterday" to "Ontem",
    "You give money that should be returned." to "Você dá dinheiro que deve ser devolvido.",
    "You pay back money you borrowed." to "Você devolve o dinheiro que pediu emprestado.",
    "You receive back money you lent." to "Você recebe de volta o dinheiro que emprestou.",
    "You receive money and owe it back." to "Você recebe dinheiro e deve devolvê-lo.",
    "Your data is stored locally on this device." to "Seus dados são armazenados localmente neste dispositivo.",
    "Your money at a glance" to "Seu dinheiro de relance",
    "Zoom" to "Zoom",
    "Text size" to "Tamanho do texto",
    "Display size (DPI)" to "Tamanho da tela (DPI)",
    "Display size" to "Tamanho da tela",
    "Small" to "Pequeno",
    "Default" to "Padrão",
    "Large" to "Grande",
    "Extra Large" to "Extra grande",
) }

private val CHINESE_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "关于",
    "Add" to "添加",
    "Add category" to "添加类别",
    "Add icon from gallery" to "从图库添加图标",
    "Add subcategory" to "添加子类别",
    "Add transaction" to "添加交易",
    "Add your first income or expense to get started." to "添加您的第一笔收入或支出以开始使用。",
    "All persons" to "所有人",
    "All time" to "全部时间",
    "All transactions" to "所有交易",
    "All wallets cleared" to "已清除所有钱包",
    "APPEARANCE" to "外观",
    "Apartment" to "公寓",
    "Arabic" to "阿拉伯语",
    "Avatar background color" to "头像背景颜色",
    "Back" to "返回",
    "BACK UP NOW" to "立即备份",
    "BACK UP TO GOOGLE DRIVE" to "备份到 GOOGLE DRIVE",
    "AUTO BACKUP" to "自动备份",
    "Back up to Drive automatically when you leave the app." to "离开应用时自动备份到 Drive。",
    "Back up app data to your Google Account" to "将应用数据备份到您的 Google 账号",
    "BACKUP" to "备份",
    "Backup and restore the full database, including icons and avatars" to "备份和恢复完整数据库，包括图标和头像",
    "BACKUP DB" to "备份数据库",
    "Backup failed" to "备份失败",
    "Bengali" to "孟加拉语",
    "Bills" to "账单",
    "Books" to "书籍",
    "Bonus" to "奖金",
    "Borrow" to "借入",
    "Business" to "商业",
    "CATEGORY MANAGEMENT" to "类别管理",
    "Category" to "类别",
    "Category name" to "类别名称",
    "Calendar" to "日历",
    "Cancel" to "取消",
    "Cashback" to "返现",
    "Choose a category." to "选择一个类别。",
    "Choose your preferred language." to "选择您的首选语言。",
    "Choose the Google account used for backup and restore." to "选择用于备份和恢复的 Google 账号。",
    "CLEAR ALL WALLETS" to "清除所有钱包",
    "CLEAR DATA" to "清除数据",
    "CLEAR TRANSACTION DATA" to "清除交易数据",
    "Clear all" to "全部清除",
    "Clear all wallets?" to "清除所有钱包？",
    "Clear data" to "清除数据",
    "Clear transaction data" to "清除交易数据",
    "Clear transactions or remove all wallets" to "清除交易或删除所有钱包",
    "Close" to "关闭",
    "Clothes" to "衣物",
    "Coffee" to "咖啡",
    "Collect" to "收回",
    "Consulting" to "咨询",
    "Contact No. (optional)" to "联系电话（可选）",
    "Courses" to "课程",
    "Create" to "创建",
    "Create a new income or expense category" to "创建新的收入或支出类别",
    "Create a wallet first." to "请先创建一个钱包。",
    "Create category" to "创建类别",
    "Create subcategory" to "创建子类别",
    "Create wallet" to "创建钱包",
    "Create your first wallet" to "创建您的第一个钱包",
    "Crop icon" to "裁剪图标",
    "Crypto" to "加密货币",
    "Chinese" to "中文",
    "CSV exported" to "CSV 已导出",
    "Currency" to "货币",
    "Daily" to "每日",
    "Dark" to "深色",
    "Database backup saved" to "数据库备份已保存",
    "Database restored" to "数据库已恢复",
    "Date" to "日期",
    "Date & time" to "日期和时间",
    "Debt" to "债务",
    "Debts" to "债务",
    "Debt transaction" to "债务交易",
    "DEFAULT CURRENCY" to "默认货币",
    "Delete" to "删除",
    "Delete debt" to "删除债务",
    "Delete wallet" to "删除钱包",
    "Delete wallet?" to "删除钱包？",
    "Description (required)" to "描述（必填）",
    "Description is required." to "描述为必填项。",
    "Destination amount" to "目标金额",
    "Dividends" to "股息",
    "Doctor" to "医生",
    "Do you want to close Wallet Manager?" to "您要关闭 Wallet Manager 吗？",
    "Dutch" to "荷兰语",
    "Edit" to "编辑",
    "Edit category" to "编辑类别",
    "Edit debt" to "编辑债务",
    "Edit subcategory" to "编辑子类别",
    "Edit transaction" to "编辑交易",
    "Edit wallet" to "编辑钱包",
    "Education" to "教育",
    "Electricity" to "电费",
    "Electronics" to "电子产品",
    "English" to "英语",
    "Enter a name." to "请输入名称。",
    "Enter a valid amount greater than 0." to "请输入大于 0 的有效金额。",
    "Enter a valid amount." to "请输入有效金额。",
    "Enter a valid exchange rate." to "请输入有效汇率。",
    "Enter a valid starting balance." to "请输入有效的起始余额。",
    "Enter a wallet name." to "请输入钱包名称。",
    "Entertainment" to "娱乐",
    "Excel exported" to "Excel 已导出",
    "Exchange rate" to "汇率",
    "Exit" to "退出",
    "Exit app?" to "退出应用？",
    "Expense" to "支出",
    "Expense added" to "已添加支出",
    "EXPENSE CATEGORIES" to "支出类别",
    "Expenses" to "支出",
    "Export" to "导出",
    "EXPORT CSV" to "导出 CSV",
    "EXPORT EXCEL" to "导出 EXCEL",
    "Export failed" to "导出失败",
    "Export transactions to Excel or CSV" to "将交易导出为 Excel 或 CSV",
    "Family" to "家庭",
    "Fees" to "费用",
    "Fitness" to "健身",
    "Fixed" to "固定",
    "Food" to "餐饮",
    "Forest Green" to "森林绿",
    "Freelance" to "自由职业",
    "French" to "法语",
    "Friends" to "朋友",
    "From wallet" to "从钱包",
    "Fuel" to "燃油",
    "Games" to "游戏",
    "German" to "德语",
    "Gift" to "礼物",
    "Google account linked" to "已关联 Google 账号",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Google 备份",
    "Google backup requested" to "已请求 Google 备份",
    "Google backup saved" to "Google 备份已保存",
    "Google restore finished" to "Google 恢复完成",
    "Google Drive Backup" to "Google Drive 备份",
    "Google Drive is not installed. Redirecting to Play Store..." to "未安装 Google Drive。正在跳转到 Play 商店...",
    "Linked Google Account" to "已关联的 Google 账号",
    "Auto Backup to Google Drive" to "自动备份到 Google Drive",
    "Back up app data automatically when leaving the app." to "离开应用时自动备份应用数据。",
    "Choose from Device Accounts" to "从设备账号中选择",
    "Link Account" to "关联账号",
    "OR RESTORE YOUR DATA" to "或恢复您的数据",
    "Restore from Local Backup" to "从本地备份恢复",
    "Restore from Google Drive" to "从 Google Drive 恢复",
    "Change" to "更改",
    "Unlink" to "取消关联",
    "Link" to "关联",
    "Last backup" to "上次备份",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "您还没有钱包。创建您的第一个钱包或从备份恢复数据。",
    "Greek" to "希腊语",
    "Groceries" to "杂货",
    "Health" to "健康",
    "Hebrew" to "希伯来语",
    "Hindi" to "印地语",
    "Home" to "家",
    "Household" to "家居",
    "In" to "收入",
    "INCOME & EXPENSE" to "收入与支出",
    "INCOME CATEGORIES" to "收入类别",
    "Income" to "收入",
    "Income added" to "已添加收入",
    "Interest" to "利息",
    "Internet" to "互联网",
    "Investment" to "投资",
    "Italian" to "意大利语",
    "Japanese" to "日语",
    "Korean" to "韩语",
    "LANGUAGE" to "语言",
    "Last 6 months" to "最近6个月",
    "Lend" to "借出",
    "Light" to "浅色",
    "LOCAL" to "本地",
    "Link a Google account first" to "请先关联 Google 账号",
    "LINK GOOGLE ACCOUNT" to "关联 GOOGLE 账号",
    "Local backup" to "本地备份",
    "Maintenance" to "维护",
    "Malay" to "马来语",
    "Midnight" to "午夜",
    "Misc" to "杂项",
    "Monthly" to "每月",
    "Monthly pay" to "月薪",
    "Monthly view" to "月视图",
    "Movies" to "电影",
    "NET AMOUNT" to "净额",
    "New categories can have subcategories too." to "新类别也可以有子类别。",
    "New category" to "新类别",
    "New subcategory" to "新子类别",
    "Next month" to "下个月",
    "No activity yet." to "暂无活动。",
    "No categories yet." to "暂无类别。",
    "No data yet. Add transactions to see statistics." to "暂无数据。添加交易以查看统计。",
    "No debt transactions for this filter." to "此筛选条件下无债务交易。",
    "No subcategories" to "无子类别",
    "No subcategories yet" to "暂无子类别",
    "No subcategories yet." to "暂无子类别。",
    "No subcategory" to "无子类别",
    "no conversion needed" to "无需转换",
    "No Google account linked" to "未关联 Google 账号",
    "No Google account on this device" to "此设备上没有 Google 账号",
    "No transactions on this day." to "当天无交易。",
    "No transactions yet" to "暂无交易",
    "No wallets available." to "没有可用的钱包。",
    "No wallets yet." to "暂无钱包。",
    "Note" to "备注",
    "Ocean Blue" to "海洋蓝",
    "Orange Pop" to "活力橙",
    "Other" to "其他",
    "Other income" to "其他收入",
    "Out" to "支出",
    "OVERVIEW" to "概览",
    "Overtime" to "加班",
    "OWE & OWED TO YOU" to "欠款与应收",
    "Person" to "人物",
    "Pharmacy" to "药店",
    "Phone" to "电话",
    "Pick an emoji or add one from your gallery" to "选择一个表情符号或从图库添加",
    "Native Place (required)" to "籍贯（必填）",
    "Native Place is required." to "籍贯为必填项。",
    "Polish" to "波兰语",
    "Portuguese" to "葡萄牙语",
    "Preferences" to "偏好设置",
    "Previous month" to "上个月",
    "Projects" to "项目",
    "Public transit" to "公共交通",
    "Purple Haze" to "紫雾",
    "Recent activity" to "最近活动",
    "Record only (no link)" to "仅记录（无关联）",
    "Refund" to "退款",
    "Request a backup of your data to Google Drive." to "请求将数据备份到 Google Drive。",
    "Save the backup file to Google Drive for your linked account." to "将备份文件保存到已关联账号的 Google Drive。",
    "Choose a backup file from Google Drive to restore your data." to "从 Google Drive 选择备份文件以恢复数据。",
    "Select Google Drive as the location to link this backup to your Google Account." to "选择 Google Drive 作为位置，将此备份关联到您的 Google 账号。",
    "Request a restore of your data from Google Drive." to "请求从 Google Drive 恢复您的数据。",
    "Removes every wallet, transaction and debt. This cannot be undone." to "删除所有钱包、交易和债务。此操作无法撤销。",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "删除当前钱包的交易和所有债务。钱包将保留。",
    "Rent" to "租金",
    "Repay" to "偿还",
    "Replace current data with a previously saved database." to "用之前保存的数据库替换当前数据。",
    "Restaurant" to "餐厅",
    "RESTORE DB" to "恢复数据库",
    "RESTORE FROM GOOGLE" to "从 GOOGLE 恢复",
    "RESTORE FROM GOOGLE DRIVE" to "从 GOOGLE DRIVE 恢复",
    "Restore from Google" to "从 Google 恢复",
    "Restore failed" to "恢复失败",
    "Rose Pink" to "玫瑰粉",
    "Royalties" to "版税",
    "Russian" to "俄语",
    "Salary" to "工资",
    "Sales" to "销售",
    "Same currency" to "相同货币",
    "Same currency · no conversion needed" to "相同货币 · 无需转换",
    "Save" to "保存",
    "Save the whole app database and all images to a file." to "将整个应用数据库和所有图片保存到文件。",
    "Scroll for more" to "滚动查看更多",
    "See all" to "查看全部",
    "Select category" to "选择类别",
    "Select language" to "选择语言",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "选择要删除其交易和债务的钱包。钱包本身将保留。",
    "Select wallet" to "选择钱包",
    "Services" to "服务",
    "Settings" to "设置",
    "Shopping" to "购物",
    "Snacks" to "零食",
    "Spanish" to "西班牙语",
    "Starting balance" to "起始余额",
    "STATISTICS" to "统计",
    "Streaming" to "流媒体",
    "Subcategories" to "子类别",
    "Subcategory" to "子类别",
    "Subcategory icon" to "子类别图标",
    "Subcategory name" to "子类别名称",
    "Supermarket" to "超市",
    "Swedish" to "瑞典语",
    "System default" to "系统默认",
    "Tamil" to "泰米尔语",
    "Taxi" to "出租车",
    "Thai" to "泰语",
    "That name already exists." to "该名称已存在。",
    "That subcategory already exists." to "该子类别已存在。",
    "Theme" to "主题",
    "Theme for the app." to "应用主题。",
    "This month" to "本月",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "这将永久删除所有钱包、其交易和所有债务。此操作无法撤销。",
    "This week" to "本周",
    "This year" to "今年",
    "To wallet" to "到钱包",
    "Today" to "今天",
    "Top categories" to "热门类别",
    "TOTAL INCOME" to "总收入",
    "TOTAL SPENT" to "总支出",
    "Transaction added" to "已添加交易",
    "Transaction data cleared" to "交易数据已清除",
    "Transaction updated" to "交易已更新",
    "Transactions" to "交易",
    "Transfer" to "转账",
    "Transfer added" to "已添加转账",
    "Transport" to "交通",
    "Tuition" to "学费",
    "Turkish" to "土耳其语",
    "Type" to "类型",
    "Ukrainian" to "乌克兰语",
    "Urdu" to "乌尔都语",
    "Use" to "使用",
    "Use value" to "使用值",
    "Used for new wallets unless you pick another currency." to "用于新钱包，除非您选择其他货币。",
    "Utilities" to "公用事业",
    "Vegetables" to "蔬菜",
    "Version" to "版本",
    "Vietnamese" to "越南语",
    "Wallet" to "钱包",
    "Wallet avatar" to "钱包头像",
    "Wallet created" to "钱包已创建",
    "Wallet deleted" to "钱包已删除",
    "WALLET MANAGEMENT" to "钱包管理",
    "Wallet Manager" to "钱包管理器",
    "Wallet name" to "钱包名称",
    "Wallet updated" to "钱包已更新",
    "Weekly" to "每周",
    "Welcome to Wallet Manager" to "欢迎使用钱包管理器",
    "Where your money goes" to "你的钱花在哪里",
    "Yearly" to "每年",
    "Yesterday" to "昨天",
    "You give money that should be returned." to "您借出应归还的钱。",
    "You pay back money you borrowed." to "您偿还借入的钱。",
    "You receive back money you lent." to "您收回借出的钱。",
    "You receive money and owe it back." to "您收到钱并需要归还。",
    "Your data is stored locally on this device." to "您的数据存储在此设备本地。",
    "Your money at a glance" to "一目了然的财务",
    "Zoom" to "缩放",
    "Text size" to "文字大小",
    "Display size (DPI)" to "显示大小 (DPI)",
    "Display size" to "显示大小",
    "Small" to "小",
    "Default" to "默认",
    "Large" to "大",
    "Extra Large" to "特大",
) }

private val JAPANESE_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "概要",
    "Add" to "追加",
    "Add category" to "カテゴリを追加",
    "Add icon from gallery" to "ギャラリーからアイコンを追加",
    "Add subcategory" to "サブカテゴリを追加",
    "Add transaction" to "取引を追加",
    "Add your first income or expense to get started." to "最初の収入または支出を追加して始めましょう。",
    "All persons" to "すべての人",
    "All time" to "全期間",
    "All transactions" to "すべての取引",
    "All wallets cleared" to "すべてのウォレットを消去しました",
    "APPEARANCE" to "外観",
    "Apartment" to "アパート",
    "Arabic" to "アラビア語",
    "Avatar background color" to "アバターの背景色",
    "Back" to "戻る",
    "BACK UP NOW" to "今すぐバックアップ",
    "BACK UP TO GOOGLE DRIVE" to "GOOGLE DRIVE にバックアップ",
    "AUTO BACKUP" to "自動バックアップ",
    "Back up to Drive automatically when you leave the app." to "アプリを離れるときに自動で Drive にバックアップします。",
    "Back up app data to your Google Account" to "アプリデータを Google アカウントにバックアップ",
    "BACKUP" to "バックアップ",
    "Backup and restore the full database, including icons and avatars" to "アイコンやアバターを含むデータベース全体をバックアップ・復元",
    "BACKUP DB" to "DBバックアップ",
    "Backup failed" to "バックアップに失敗しました",
    "Bengali" to "ベンガル語",
    "Bills" to "請求書",
    "Books" to "本",
    "Bonus" to "ボーナス",
    "Borrow" to "借りる",
    "Business" to "ビジネス",
    "CATEGORY MANAGEMENT" to "カテゴリ管理",
    "Category" to "カテゴリ",
    "Category name" to "カテゴリ名",
    "Calendar" to "カレンダー",
    "Cancel" to "キャンセル",
    "Cashback" to "キャッシュバック",
    "Choose a category." to "カテゴリを選択してください。",
    "Choose your preferred language." to "希望の言語を選択してください。",
    "Choose the Google account used for backup and restore." to "バックアップと復元に使用する Google アカウントを選択してください。",
    "CLEAR ALL WALLETS" to "すべてのウォレットを消去",
    "CLEAR DATA" to "データを消去",
    "CLEAR TRANSACTION DATA" to "取引データを消去",
    "Clear all" to "すべて消去",
    "Clear all wallets?" to "すべてのウォレットを消去しますか？",
    "Clear data" to "データを消去",
    "Clear transaction data" to "取引データを消去",
    "Clear transactions or remove all wallets" to "取引を消去するか、すべてのウォレットを削除",
    "Close" to "閉じる",
    "Clothes" to "衣類",
    "Coffee" to "コーヒー",
    "Collect" to "回収",
    "Consulting" to "コンサルティング",
    "Contact No. (optional)" to "連絡先番号（任意）",
    "Courses" to "コース",
    "Create" to "作成",
    "Create a new income or expense category" to "新しい収入または支出カテゴリを作成",
    "Create a wallet first." to "まずウォレットを作成してください。",
    "Create category" to "カテゴリを作成",
    "Create subcategory" to "サブカテゴリを作成",
    "Create wallet" to "ウォレットを作成",
    "Create your first wallet" to "最初のウォレットを作成",
    "Crop icon" to "アイコンを切り抜く",
    "Crypto" to "暗号資産",
    "Chinese" to "中国語",
    "CSV exported" to "CSVをエクスポートしました",
    "Currency" to "通貨",
    "Daily" to "毎日",
    "Dark" to "ダーク",
    "Database backup saved" to "データベースのバックアップを保存しました",
    "Database restored" to "データベースを復元しました",
    "Date" to "日付",
    "Date & time" to "日時",
    "Debt" to "借金",
    "Debts" to "借金",
    "Debt transaction" to "借金取引",
    "DEFAULT CURRENCY" to "デフォルト通貨",
    "Delete" to "削除",
    "Delete debt" to "借金を削除",
    "Delete wallet" to "ウォレットを削除",
    "Delete wallet?" to "ウォレットを削除しますか？",
    "Description (required)" to "説明（必須）",
    "Description is required." to "説明は必須です。",
    "Destination amount" to "送金先金額",
    "Dividends" to "配当",
    "Doctor" to "医者",
    "Do you want to close Wallet Manager?" to "Wallet Manager を閉じますか？",
    "Dutch" to "オランダ語",
    "Edit" to "編集",
    "Edit category" to "カテゴリを編集",
    "Edit debt" to "借金を編集",
    "Edit subcategory" to "サブカテゴリを編集",
    "Edit transaction" to "取引を編集",
    "Edit wallet" to "ウォレットを編集",
    "Education" to "教育",
    "Electricity" to "電気",
    "Electronics" to "電子機器",
    "English" to "英語",
    "Enter a name." to "名前を入力してください。",
    "Enter a valid amount greater than 0." to "0より大きい有効な金額を入力してください。",
    "Enter a valid amount." to "有効な金額を入力してください。",
    "Enter a valid exchange rate." to "有効な為替レートを入力してください。",
    "Enter a valid starting balance." to "有効な開始残高を入力してください。",
    "Enter a wallet name." to "ウォレット名を入力してください。",
    "Entertainment" to "エンターテイメント",
    "Excel exported" to "Excelをエクスポートしました",
    "Exchange rate" to "為替レート",
    "Exit" to "終了",
    "Exit app?" to "アプリを終了しますか？",
    "Expense" to "支出",
    "Expense added" to "支出を追加しました",
    "EXPENSE CATEGORIES" to "支出カテゴリ",
    "Expenses" to "支出",
    "Export" to "エクスポート",
    "EXPORT CSV" to "CSVエクスポート",
    "EXPORT EXCEL" to "EXCELエクスポート",
    "Export failed" to "エクスポートに失敗しました",
    "Export transactions to Excel or CSV" to "取引をExcelまたはCSVにエクスポート",
    "Family" to "家族",
    "Fees" to "手数料",
    "Fitness" to "フィットネス",
    "Fixed" to "固定",
    "Food" to "食費",
    "Forest Green" to "フォレストグリーン",
    "Freelance" to "フリーランス",
    "French" to "フランス語",
    "Friends" to "友達",
    "From wallet" to "送金元ウォレット",
    "Fuel" to "燃料",
    "Games" to "ゲーム",
    "German" to "ドイツ語",
    "Gift" to "ギフト",
    "Google account linked" to "Google アカウントを連携しました",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Googleバックアップ",
    "Google backup requested" to "Googleバックアップをリクエストしました",
    "Google backup saved" to "Googleバックアップを保存しました",
    "Google restore finished" to "Google復元が完了しました",
    "Google Drive Backup" to "Google Drive バックアップ",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive がインストールされていません。Play ストアに移動します...",
    "Linked Google Account" to "連携済み Google アカウント",
    "Auto Backup to Google Drive" to "Google Drive へ自動バックアップ",
    "Back up app data automatically when leaving the app." to "アプリ終了時にデータを自動バックアップします。",
    "Choose from Device Accounts" to "端末のアカウントから選択",
    "Link Account" to "アカウントを連携",
    "OR RESTORE YOUR DATA" to "またはデータを復元",
    "Restore from Local Backup" to "ローカルバックアップから復元",
    "Restore from Google Drive" to "Google Drive から復元",
    "Change" to "変更",
    "Unlink" to "連携解除",
    "Link" to "連携",
    "Last backup" to "最終バックアップ",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "まだウォレットがありません。最初のウォレットを作成するか、バックアップからデータを復元してください。",
    "Greek" to "ギリシャ語",
    "Groceries" to "食料品",
    "Health" to "健康",
    "Hebrew" to "ヘブライ語",
    "Hindi" to "ヒンディー語",
    "Home" to "家",
    "Household" to "家庭",
    "In" to "入金",
    "INCOME & EXPENSE" to "収入と支出",
    "INCOME CATEGORIES" to "収入カテゴリ",
    "Income" to "収入",
    "Income added" to "収入を追加しました",
    "Interest" to "利息",
    "Internet" to "インターネット",
    "Investment" to "投資",
    "Italian" to "イタリア語",
    "Japanese" to "日本語",
    "Korean" to "韓国語",
    "LANGUAGE" to "言語",
    "Last 6 months" to "過去6か月",
    "Lend" to "貸す",
    "Light" to "ライト",
    "LOCAL" to "ローカル",
    "Link a Google account first" to "まず Google アカウントを連携してください",
    "LINK GOOGLE ACCOUNT" to "GOOGLE アカウントを連携",
    "Local backup" to "ローカルバックアップ",
    "Maintenance" to "メンテナンス",
    "Malay" to "マレー語",
    "Midnight" to "ミッドナイト",
    "Misc" to "その他",
    "Monthly" to "月次",
    "Monthly pay" to "月給",
    "Monthly view" to "月表示",
    "Movies" to "映画",
    "NET AMOUNT" to "純額",
    "New categories can have subcategories too." to "新しいカテゴリにもサブカテゴリを追加できます。",
    "New category" to "新しいカテゴリ",
    "New subcategory" to "新しいサブカテゴリ",
    "Next month" to "来月",
    "No activity yet." to "まだアクティビティはありません。",
    "No categories yet." to "まだカテゴリはありません。",
    "No data yet. Add transactions to see statistics." to "まだデータがありません。取引を追加して統計を表示してください。",
    "No debt transactions for this filter." to "このフィルターに該当する借金取引はありません。",
    "No subcategories" to "サブカテゴリなし",
    "No subcategories yet" to "まだサブカテゴリはありません",
    "No subcategories yet." to "まだサブカテゴリはありません。",
    "No subcategory" to "サブカテゴリなし",
    "no conversion needed" to "換算不要",
    "No Google account linked" to "Google アカウントが連携されていません",
    "No Google account on this device" to "この端末に Google アカウントがありません",
    "No transactions on this day." to "この日の取引はありません。",
    "No transactions yet" to "まだ取引はありません",
    "No wallets available." to "利用可能なウォレットがありません。",
    "No wallets yet." to "まだウォレットはありません。",
    "Note" to "メモ",
    "Ocean Blue" to "オーシャンブルー",
    "Orange Pop" to "オレンジ",
    "Other" to "その他",
    "Other income" to "その他の収入",
    "Out" to "出金",
    "OVERVIEW" to "概要",
    "Overtime" to "残業",
    "OWE & OWED TO YOU" to "借り・貸し",
    "Person" to "人",
    "Pharmacy" to "薬局",
    "Phone" to "電話",
    "Pick an emoji or add one from your gallery" to "絵文字を選ぶか、ギャラリーから追加してください",
    "Native Place (required)" to "出身地（必須）",
    "Native Place is required." to "出身地は必須です。",
    "Polish" to "ポーランド語",
    "Portuguese" to "ポルトガル語",
    "Preferences" to "設定",
    "Previous month" to "先月",
    "Projects" to "プロジェクト",
    "Public transit" to "公共交通機関",
    "Purple Haze" to "パープル",
    "Recent activity" to "最近のアクティビティ",
    "Record only (no link)" to "記録のみ（リンクなし）",
    "Refund" to "返金",
    "Request a backup of your data to Google Drive." to "Google Drive へのデータバックアップをリクエストします。",
    "Save the backup file to Google Drive for your linked account." to "連携アカウントの Google Drive にバックアップファイルを保存します。",
    "Choose a backup file from Google Drive to restore your data." to "Google Drive からバックアップファイルを選択してデータを復元します。",
    "Select Google Drive as the location to link this backup to your Google Account." to "このバックアップを Google アカウントにリンクする場所として Google Drive を選択してください。",
    "Request a restore of your data from Google Drive." to "Google Drive からのデータ復元をリクエストします。",
    "Removes every wallet, transaction and debt. This cannot be undone." to "すべてのウォレット、取引、借金を削除します。この操作は元に戻せません。",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "現在のウォレットの取引とすべての借金を削除します。ウォレットは保持されます。",
    "Rent" to "家賃",
    "Repay" to "返済",
    "Replace current data with a previously saved database." to "現在のデータを以前保存したデータベースに置き換えます。",
    "Restaurant" to "レストラン",
    "RESTORE DB" to "DB復元",
    "RESTORE FROM GOOGLE" to "GOOGLEから復元",
    "RESTORE FROM GOOGLE DRIVE" to "GOOGLE DRIVEから復元",
    "Restore from Google" to "Googleから復元",
    "Restore failed" to "復元に失敗しました",
    "Rose Pink" to "ローズピンク",
    "Royalties" to "ロイヤリティ",
    "Russian" to "ロシア語",
    "Salary" to "給料",
    "Sales" to "売上",
    "Same currency" to "同じ通貨",
    "Same currency · no conversion needed" to "同じ通貨 · 換算不要",
    "Save" to "保存",
    "Save the whole app database and all images to a file." to "アプリのデータベース全体とすべての画像をファイルに保存します。",
    "Scroll for more" to "スクロールしてもっと見る",
    "See all" to "すべて見る",
    "Select category" to "カテゴリを選択",
    "Select language" to "言語を選択",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "取引と借金を削除するウォレットを選択してください。ウォレット自体は保持されます。",
    "Select wallet" to "ウォレットを選択",
    "Services" to "サービス",
    "Settings" to "設定",
    "Shopping" to "買い物",
    "Snacks" to "スナック",
    "Spanish" to "スペイン語",
    "Starting balance" to "開始残高",
    "STATISTICS" to "統計",
    "Streaming" to "ストリーミング",
    "Subcategories" to "サブカテゴリ",
    "Subcategory" to "サブカテゴリ",
    "Subcategory icon" to "サブカテゴリアイコン",
    "Subcategory name" to "サブカテゴリ名",
    "Supermarket" to "スーパーマーケット",
    "Swedish" to "スウェーデン語",
    "System default" to "システムデフォルト",
    "Tamil" to "タミル語",
    "Taxi" to "タクシー",
    "Thai" to "タイ語",
    "That name already exists." to "その名前は既に存在します。",
    "That subcategory already exists." to "そのサブカテゴリは既に存在します。",
    "Theme" to "テーマ",
    "Theme for the app." to "アプリのテーマ。",
    "This month" to "今月",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "すべてのウォレット、取引、借金を完全に削除します。この操作は元に戻せません。",
    "This week" to "今週",
    "This year" to "今年",
    "To wallet" to "送金先ウォレット",
    "Today" to "今日",
    "Top categories" to "上位カテゴリ",
    "TOTAL INCOME" to "総収入",
    "TOTAL SPENT" to "総支出",
    "Transaction added" to "取引を追加しました",
    "Transaction data cleared" to "取引データを消去しました",
    "Transaction updated" to "取引を更新しました",
    "Transactions" to "取引",
    "Transfer" to "振替",
    "Transfer added" to "振替を追加しました",
    "Transport" to "交通",
    "Tuition" to "授業料",
    "Turkish" to "トルコ語",
    "Type" to "種類",
    "Ukrainian" to "ウクライナ語",
    "Urdu" to "ウルドゥー語",
    "Use" to "使用",
    "Use value" to "値を使用",
    "Used for new wallets unless you pick another currency." to "別の通貨を選択しない限り、新しいウォレットに使用されます。",
    "Utilities" to "公共料金",
    "Vegetables" to "野菜",
    "Version" to "バージョン",
    "Vietnamese" to "ベトナム語",
    "Wallet" to "ウォレット",
    "Wallet avatar" to "ウォレットアバター",
    "Wallet created" to "ウォレットを作成しました",
    "Wallet deleted" to "ウォレットを削除しました",
    "WALLET MANAGEMENT" to "ウォレット管理",
    "Wallet Manager" to "ウォレットマネージャー",
    "Wallet name" to "ウォレット名",
    "Wallet updated" to "ウォレットを更新しました",
    "Weekly" to "週次",
    "Welcome to Wallet Manager" to "ウォレットマネージャーへようこそ",
    "Where your money goes" to "お金の使い道",
    "Yearly" to "年次",
    "Yesterday" to "昨日",
    "You give money that should be returned." to "返してもらうお金を渡します。",
    "You pay back money you borrowed." to "借りたお金を返します。",
    "You receive back money you lent." to "貸したお金が返ってきます。",
    "You receive money and owe it back." to "お金を受け取り、返す必要があります。",
    "Your data is stored locally on this device." to "データはこの端末にローカル保存されます。",
    "Your money at a glance" to "お金をひと目で",
    "Zoom" to "ズーム",
    "Text size" to "文字サイズ",
    "Display size (DPI)" to "表示サイズ (DPI)",
    "Display size" to "表示サイズ",
    "Small" to "小",
    "Default" to "デフォルト",
    "Large" to "大",
    "Extra Large" to "特大",
) }

private val KOREAN_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "정보",
    "Add" to "추가",
    "Add category" to "카테고리 추가",
    "Add icon from gallery" to "갤러리에서 아이콘 추가",
    "Add subcategory" to "하위 카테고리 추가",
    "Add transaction" to "거래 추가",
    "Add your first income or expense to get started." to "첫 수입 또는 지출을 추가하여 시작하세요.",
    "All persons" to "모든 사람",
    "All time" to "전체 기간",
    "All transactions" to "모든 거래",
    "All wallets cleared" to "모든 지갑이 삭제됨",
    "APPEARANCE" to "모양",
    "Apartment" to "아파트",
    "Arabic" to "아랍어",
    "Avatar background color" to "아바타 배경색",
    "Back" to "뒤로",
    "BACK UP NOW" to "지금 백업",
    "BACK UP TO GOOGLE DRIVE" to "GOOGLE DRIVE에 백업",
    "AUTO BACKUP" to "자동 백업",
    "Back up to Drive automatically when you leave the app." to "앱을 나갈 때 자동으로 Drive에 백업합니다.",
    "Back up app data to your Google Account" to "앱 데이터를 Google 계정에 백업",
    "BACKUP" to "백업",
    "Backup and restore the full database, including icons and avatars" to "아이콘과 아바타를 포함한 전체 데이터베이스 백업 및 복원",
    "BACKUP DB" to "DB 백업",
    "Backup failed" to "백업 실패",
    "Bengali" to "벵골어",
    "Bills" to "청구서",
    "Books" to "책",
    "Bonus" to "보너스",
    "Borrow" to "빌리기",
    "Business" to "사업",
    "CATEGORY MANAGEMENT" to "카테고리 관리",
    "Category" to "카테고리",
    "Category name" to "카테고리 이름",
    "Calendar" to "캘린더",
    "Cancel" to "취소",
    "Cashback" to "캐시백",
    "Choose a category." to "카테고리를 선택하세요.",
    "Choose your preferred language." to "선호하는 언어를 선택하세요.",
    "Choose the Google account used for backup and restore." to "백업 및 복원에 사용할 Google 계정을 선택하세요.",
    "CLEAR ALL WALLETS" to "모든 지갑 삭제",
    "CLEAR DATA" to "데이터 삭제",
    "CLEAR TRANSACTION DATA" to "거래 데이터 삭제",
    "Clear all" to "모두 삭제",
    "Clear all wallets?" to "모든 지갑을 삭제하시겠습니까?",
    "Clear data" to "데이터 삭제",
    "Clear transaction data" to "거래 데이터 삭제",
    "Clear transactions or remove all wallets" to "거래 삭제 또는 모든 지갑 제거",
    "Close" to "닫기",
    "Clothes" to "의류",
    "Coffee" to "커피",
    "Collect" to "받기",
    "Consulting" to "컨설팅",
    "Contact No. (optional)" to "연락처(선택)",
    "Courses" to "강좌",
    "Create" to "생성",
    "Create a new income or expense category" to "새 수입 또는 지출 카테고리 만들기",
    "Create a wallet first." to "먼저 지갑을 만드세요.",
    "Create category" to "카테고리 만들기",
    "Create subcategory" to "하위 카테고리 만들기",
    "Create wallet" to "지갑 만들기",
    "Create your first wallet" to "첫 지갑 만들기",
    "Crop icon" to "아이콘 자르기",
    "Crypto" to "암호화폐",
    "Chinese" to "중국어",
    "CSV exported" to "CSV 내보내기 완료",
    "Currency" to "통화",
    "Daily" to "일간",
    "Dark" to "다크",
    "Database backup saved" to "데이터베이스 백업 저장됨",
    "Database restored" to "데이터베이스 복원됨",
    "Date" to "날짜",
    "Date & time" to "날짜 및 시간",
    "Debt" to "부채",
    "Debts" to "부채",
    "Debt transaction" to "부채 거래",
    "DEFAULT CURRENCY" to "기본 통화",
    "Delete" to "삭제",
    "Delete debt" to "부채 삭제",
    "Delete wallet" to "지갑 삭제",
    "Delete wallet?" to "지갑을 삭제하시겠습니까?",
    "Description (required)" to "설명(필수)",
    "Description is required." to "설명은 필수입니다.",
    "Destination amount" to "대상 금액",
    "Dividends" to "배당금",
    "Doctor" to "의사",
    "Do you want to close Wallet Manager?" to "Wallet Manager를 닫으시겠습니까?",
    "Dutch" to "네덜란드어",
    "Edit" to "편집",
    "Edit category" to "카테고리 편집",
    "Edit debt" to "부채 편집",
    "Edit subcategory" to "하위 카테고리 편집",
    "Edit transaction" to "거래 편집",
    "Edit wallet" to "지갑 편집",
    "Education" to "교육",
    "Electricity" to "전기",
    "Electronics" to "전자제품",
    "English" to "영어",
    "Enter a name." to "이름을 입력하세요.",
    "Enter a valid amount greater than 0." to "0보다 큰 유효한 금액을 입력하세요.",
    "Enter a valid amount." to "유효한 금액을 입력하세요.",
    "Enter a valid exchange rate." to "유효한 환율을 입력하세요.",
    "Enter a valid starting balance." to "유효한 시작 잔액을 입력하세요.",
    "Enter a wallet name." to "지갑 이름을 입력하세요.",
    "Entertainment" to "엔터테인먼트",
    "Excel exported" to "Excel 내보내기 완료",
    "Exchange rate" to "환율",
    "Exit" to "종료",
    "Exit app?" to "앱을 종료하시겠습니까?",
    "Expense" to "지출",
    "Expense added" to "지출 추가됨",
    "EXPENSE CATEGORIES" to "지출 카테고리",
    "Expenses" to "지출",
    "Export" to "내보내기",
    "EXPORT CSV" to "CSV 내보내기",
    "EXPORT EXCEL" to "EXCEL 내보내기",
    "Export failed" to "내보내기 실패",
    "Export transactions to Excel or CSV" to "거래를 Excel 또는 CSV로 내보내기",
    "Family" to "가족",
    "Fees" to "수수료",
    "Fitness" to "피트니스",
    "Fixed" to "고정",
    "Food" to "음식",
    "Forest Green" to "숲 녹색",
    "Freelance" to "프리랜서",
    "French" to "프랑스어",
    "Friends" to "친구",
    "From wallet" to "출금 지갑",
    "Fuel" to "연료",
    "Games" to "게임",
    "German" to "독일어",
    "Gift" to "선물",
    "Google account linked" to "Google 계정 연결됨",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Google 백업",
    "Google backup requested" to "Google 백업 요청됨",
    "Google backup saved" to "Google 백업 저장됨",
    "Google restore finished" to "Google 복원 완료",
    "Google Drive Backup" to "Google Drive 백업",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive가 설치되어 있지 않습니다. Play 스토어로 이동합니다...",
    "Linked Google Account" to "연결된 Google 계정",
    "Auto Backup to Google Drive" to "Google Drive 자동 백업",
    "Back up app data automatically when leaving the app." to "앱을 나갈 때 앱 데이터를 자동으로 백업합니다.",
    "Choose from Device Accounts" to "기기 계정에서 선택",
    "Link Account" to "계정 연결",
    "OR RESTORE YOUR DATA" to "또는 데이터 복원",
    "Restore from Local Backup" to "로컬 백업에서 복원",
    "Restore from Google Drive" to "Google Drive에서 복원",
    "Change" to "변경",
    "Unlink" to "연결 해제",
    "Link" to "연결",
    "Last backup" to "마지막 백업",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "아직 지갑이 없습니다. 첫 지갑을 만들거나 백업에서 데이터를 복원하세요.",
    "Greek" to "그리스어",
    "Groceries" to "식료품",
    "Health" to "건강",
    "Hebrew" to "히브리어",
    "Hindi" to "힌디어",
    "Home" to "집",
    "Household" to "가정",
    "In" to "수입",
    "INCOME & EXPENSE" to "수입 및 지출",
    "INCOME CATEGORIES" to "수입 카테고리",
    "Income" to "수입",
    "Income added" to "수입 추가됨",
    "Interest" to "이자",
    "Internet" to "인터넷",
    "Investment" to "투자",
    "Italian" to "이탈리아어",
    "Japanese" to "일본어",
    "Korean" to "한국어",
    "LANGUAGE" to "언어",
    "Last 6 months" to "최근 6개월",
    "Lend" to "빌려주기",
    "Light" to "라이트",
    "LOCAL" to "로컬",
    "Link a Google account first" to "먼저 Google 계정을 연결하세요",
    "LINK GOOGLE ACCOUNT" to "GOOGLE 계정 연결",
    "Local backup" to "로컬 백업",
    "Maintenance" to "유지보수",
    "Malay" to "말레이어",
    "Midnight" to "자정",
    "Misc" to "기타",
    "Monthly" to "월간",
    "Monthly pay" to "월급",
    "Monthly view" to "월별 보기",
    "Movies" to "영화",
    "NET AMOUNT" to "순액",
    "New categories can have subcategories too." to "새 카테고리에도 하위 카테고리를 추가할 수 있습니다.",
    "New category" to "새 카테고리",
    "New subcategory" to "새 하위 카테고리",
    "Next month" to "다음 달",
    "No activity yet." to "아직 활동이 없습니다.",
    "No categories yet." to "아직 카테고리가 없습니다.",
    "No data yet. Add transactions to see statistics." to "아직 데이터가 없습니다. 거래를 추가하여 통계를 확인하세요.",
    "No debt transactions for this filter." to "이 필터에 해당하는 부채 거래가 없습니다.",
    "No subcategories" to "하위 카테고리 없음",
    "No subcategories yet" to "아직 하위 카테고리 없음",
    "No subcategories yet." to "아직 하위 카테고리가 없습니다.",
    "No subcategory" to "하위 카테고리 없음",
    "no conversion needed" to "환전 필요 없음",
    "No Google account linked" to "연결된 Google 계정 없음",
    "No Google account on this device" to "이 기기에 Google 계정이 없음",
    "No transactions on this day." to "이 날짜에 거래가 없습니다.",
    "No transactions yet" to "아직 거래 없음",
    "No wallets available." to "사용 가능한 지갑이 없습니다.",
    "No wallets yet." to "아직 지갑이 없습니다.",
    "Note" to "메모",
    "Ocean Blue" to "오션 블루",
    "Orange Pop" to "오렌지",
    "Other" to "기타",
    "Other income" to "기타 수입",
    "Out" to "지출",
    "OVERVIEW" to "개요",
    "Overtime" to "초과 근무",
    "OWE & OWED TO YOU" to "빚진 돈 / 받을 돈",
    "Person" to "사람",
    "Pharmacy" to "약국",
    "Phone" to "전화",
    "Pick an emoji or add one from your gallery" to "이모지를 선택하거나 갤러리에서 추가하세요",
    "Native Place (required)" to "출신지(필수)",
    "Native Place is required." to "출신지는 필수입니다.",
    "Polish" to "폴란드어",
    "Portuguese" to "포르투갈어",
    "Preferences" to "환경설정",
    "Previous month" to "지난달",
    "Projects" to "프로젝트",
    "Public transit" to "대중교통",
    "Purple Haze" to "퍼플",
    "Recent activity" to "최근 활동",
    "Record only (no link)" to "기록만(연결 없음)",
    "Refund" to "환불",
    "Request a backup of your data to Google Drive." to "Google Drive로 데이터 백업을 요청합니다.",
    "Save the backup file to Google Drive for your linked account." to "연결된 계정의 Google Drive에 백업 파일을 저장합니다.",
    "Choose a backup file from Google Drive to restore your data." to "Google Drive에서 백업 파일을 선택하여 데이터를 복원합니다.",
    "Select Google Drive as the location to link this backup to your Google Account." to "이 백업을 Google 계정에 연결할 위치로 Google Drive를 선택하세요.",
    "Request a restore of your data from Google Drive." to "Google Drive에서 데이터 복원을 요청합니다.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "모든 지갑, 거래, 부채를 삭제합니다. 이 작업은 취소할 수 없습니다.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "현재 지갑의 거래와 모든 부채를 삭제합니다. 지갑은 유지됩니다.",
    "Rent" to "임대료",
    "Repay" to "상환",
    "Replace current data with a previously saved database." to "현재 데이터를 이전에 저장된 데이터베이스로 교체합니다.",
    "Restaurant" to "식당",
    "RESTORE DB" to "DB 복원",
    "RESTORE FROM GOOGLE" to "GOOGLE에서 복원",
    "RESTORE FROM GOOGLE DRIVE" to "GOOGLE DRIVE에서 복원",
    "Restore from Google" to "Google에서 복원",
    "Restore failed" to "복원 실패",
    "Rose Pink" to "로즈 핑크",
    "Royalties" to "로열티",
    "Russian" to "러시아어",
    "Salary" to "급여",
    "Sales" to "판매",
    "Same currency" to "같은 통화",
    "Same currency · no conversion needed" to "같은 통화 · 환전 필요 없음",
    "Save" to "저장",
    "Save the whole app database and all images to a file." to "전체 앱 데이터베이스와 모든 이미지를 파일로 저장합니다.",
    "Scroll for more" to "스크롤하여 더 보기",
    "See all" to "모두 보기",
    "Select category" to "카테고리 선택",
    "Select language" to "언어 선택",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "거래와 부채를 삭제할 지갑을 선택하세요. 지갑 자체는 유지됩니다.",
    "Select wallet" to "지갑 선택",
    "Services" to "서비스",
    "Settings" to "설정",
    "Shopping" to "쇼핑",
    "Snacks" to "간식",
    "Spanish" to "스페인어",
    "Starting balance" to "시작 잔액",
    "STATISTICS" to "통계",
    "Streaming" to "스트리밍",
    "Subcategories" to "하위 카테고리",
    "Subcategory" to "하위 카테고리",
    "Subcategory icon" to "하위 카테고리 아이콘",
    "Subcategory name" to "하위 카테고리 이름",
    "Supermarket" to "슈퍼마켓",
    "Swedish" to "스웨덴어",
    "System default" to "시스템 기본값",
    "Tamil" to "타밀어",
    "Taxi" to "택시",
    "Thai" to "태국어",
    "That name already exists." to "해당 이름이 이미 존재합니다.",
    "That subcategory already exists." to "해당 하위 카테고리가 이미 존재합니다.",
    "Theme" to "테마",
    "Theme for the app." to "앱 테마.",
    "This month" to "이번 달",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "모든 지갑, 거래 및 부채를 영구적으로 삭제합니다. 이 작업은 취소할 수 없습니다.",
    "This week" to "이번 주",
    "This year" to "올해",
    "To wallet" to "입금 지갑",
    "Today" to "오늘",
    "Top categories" to "상위 카테고리",
    "TOTAL INCOME" to "총 수입",
    "TOTAL SPENT" to "총 지출",
    "Transaction added" to "거래 추가됨",
    "Transaction data cleared" to "거래 데이터 삭제됨",
    "Transaction updated" to "거래 업데이트됨",
    "Transactions" to "거래",
    "Transfer" to "이체",
    "Transfer added" to "이체 추가됨",
    "Transport" to "교통",
    "Tuition" to "수업료",
    "Turkish" to "터키어",
    "Type" to "유형",
    "Ukrainian" to "우크라이나어",
    "Urdu" to "우르두어",
    "Use" to "사용",
    "Use value" to "값 사용",
    "Used for new wallets unless you pick another currency." to "다른 통화를 선택하지 않으면 새 지갑에 사용됩니다.",
    "Utilities" to "공과금",
    "Vegetables" to "채소",
    "Version" to "버전",
    "Vietnamese" to "베트남어",
    "Wallet" to "지갑",
    "Wallet avatar" to "지갑 아바타",
    "Wallet created" to "지갑 생성됨",
    "Wallet deleted" to "지갑 삭제됨",
    "WALLET MANAGEMENT" to "지갑 관리",
    "Wallet Manager" to "지갑 관리자",
    "Wallet name" to "지갑 이름",
    "Wallet updated" to "지갑 업데이트됨",
    "Weekly" to "주간",
    "Welcome to Wallet Manager" to "지갑 관리자에 오신 것을 환영합니다",
    "Where your money goes" to "돈이 어디로 가는지",
    "Yearly" to "연간",
    "Yesterday" to "어제",
    "You give money that should be returned." to "돌려받아야 할 돈을 빌려줍니다.",
    "You pay back money you borrowed." to "빌린 돈을 갚습니다.",
    "You receive back money you lent." to "빌려준 돈을 돌려받습니다.",
    "You receive money and owe it back." to "돈을 받고 갚아야 합니다.",
    "Your data is stored locally on this device." to "데이터는 이 기기에 로컬로 저장됩니다.",
    "Your money at a glance" to "한눈에 보는 내 돈",
    "Zoom" to "확대/축소",
    "Text size" to "텍스트 크기",
    "Display size (DPI)" to "화면 크기 (DPI)",
    "Display size" to "화면 크기",
    "Small" to "작게",
    "Default" to "기본값",
    "Large" to "크게",
    "Extra Large" to "아주 크게",
) }

private val RUSSIAN_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "О ПРИЛОЖЕНИИ",
    "Add" to "Добавить",
    "Add category" to "Добавить категорию",
    "Add icon from gallery" to "Добавить значок из галереи",
    "Add subcategory" to "Добавить подкатегорию",
    "Add transaction" to "Добавить транзакцию",
    "Add your first income or expense to get started." to "Добавьте первый доход или расход, чтобы начать.",
    "All persons" to "Все люди",
    "All time" to "За всё время",
    "All transactions" to "Все транзакции",
    "All wallets cleared" to "Все кошельки очищены",
    "APPEARANCE" to "ВНЕШНИЙ ВИД",
    "Apartment" to "Квартира",
    "Arabic" to "Арабский",
    "Avatar background color" to "Цвет фона аватара",
    "Back" to "Назад",
    "BACK UP NOW" to "СОЗДАТЬ РЕЗЕРВНУЮ КОПИЮ",
    "BACK UP TO GOOGLE DRIVE" to "РЕЗЕРВНОЕ КОПИРОВАНИЕ В GOOGLE DRIVE",
    "AUTO BACKUP" to "АВТОБЭКАП",
    "Back up to Drive automatically when you leave the app." to "Автоматически сохранять в Drive при выходе из приложения.",
    "Back up app data to your Google Account" to "Резервное копирование данных в аккаунт Google",
    "BACKUP" to "РЕЗЕРВНОЕ КОПИРОВАНИЕ",
    "Backup and restore the full database, including icons and avatars" to "Резервное копирование и восстановление всей базы данных, включая значки и аватары",
    "BACKUP DB" to "БЭКАП БД",
    "Backup failed" to "Ошибка резервного копирования",
    "Bengali" to "Бенгальский",
    "Bills" to "Счета",
    "Books" to "Книги",
    "Bonus" to "Бонус",
    "Borrow" to "Занять",
    "Business" to "Бизнес",
    "CATEGORY MANAGEMENT" to "УПРАВЛЕНИЕ КАТЕГОРИЯМИ",
    "Category" to "Категория",
    "Category name" to "Название категории",
    "Calendar" to "Календарь",
    "Cancel" to "Отмена",
    "Cashback" to "Кэшбэк",
    "Choose a category." to "Выберите категорию.",
    "Choose your preferred language." to "Выберите предпочитаемый язык.",
    "Choose the Google account used for backup and restore." to "Выберите аккаунт Google для резервного копирования и восстановления.",
    "CLEAR ALL WALLETS" to "ОЧИСТИТЬ ВСЕ КОШЕЛЬКИ",
    "CLEAR DATA" to "ОЧИСТИТЬ ДАННЫЕ",
    "CLEAR TRANSACTION DATA" to "ОЧИСТИТЬ ДАННЫЕ ТРАНЗАКЦИЙ",
    "Clear all" to "Очистить всё",
    "Clear all wallets?" to "Очистить все кошельки?",
    "Clear data" to "Очистить данные",
    "Clear transaction data" to "Очистить данные транзакций",
    "Clear transactions or remove all wallets" to "Очистить транзакции или удалить все кошельки",
    "Close" to "Закрыть",
    "Clothes" to "Одежда",
    "Coffee" to "Кофе",
    "Collect" to "Получить",
    "Consulting" to "Консалтинг",
    "Contact No. (optional)" to "Контактный номер (необязательно)",
    "Courses" to "Курсы",
    "Create" to "Создать",
    "Create a new income or expense category" to "Создать новую категорию дохода или расхода",
    "Create a wallet first." to "Сначала создайте кошелёк.",
    "Create category" to "Создать категорию",
    "Create subcategory" to "Создать подкатегорию",
    "Create wallet" to "Создать кошелёк",
    "Create your first wallet" to "Создайте свой первый кошелёк",
    "Crop icon" to "Обрезать значок",
    "Crypto" to "Крипто",
    "Chinese" to "Китайский",
    "CSV exported" to "CSV экспортирован",
    "Currency" to "Валюта",
    "Daily" to "Ежедневно",
    "Dark" to "Тёмная",
    "Database backup saved" to "Резервная копия базы данных сохранена",
    "Database restored" to "База данных восстановлена",
    "Date" to "Дата",
    "Date & time" to "Дата и время",
    "Debt" to "Долг",
    "Debts" to "Долги",
    "Debt transaction" to "Долговая транзакция",
    "DEFAULT CURRENCY" to "ВАЛЮТА ПО УМОЛЧАНИЮ",
    "Delete" to "Удалить",
    "Delete debt" to "Удалить долг",
    "Delete wallet" to "Удалить кошелёк",
    "Delete wallet?" to "Удалить кошелёк?",
    "Description (required)" to "Описание (обязательно)",
    "Description is required." to "Описание обязательно.",
    "Destination amount" to "Сумма назначения",
    "Dividends" to "Дивиденды",
    "Doctor" to "Врач",
    "Do you want to close Wallet Manager?" to "Вы хотите закрыть Wallet Manager?",
    "Dutch" to "Нидерландский",
    "Edit" to "Изменить",
    "Edit category" to "Изменить категорию",
    "Edit debt" to "Изменить долг",
    "Edit subcategory" to "Изменить подкатегорию",
    "Edit transaction" to "Изменить транзакцию",
    "Edit wallet" to "Изменить кошелёк",
    "Education" to "Образование",
    "Electricity" to "Электричество",
    "Electronics" to "Электроника",
    "English" to "Английский",
    "Enter a name." to "Введите имя.",
    "Enter a valid amount greater than 0." to "Введите допустимую сумму больше 0.",
    "Enter a valid amount." to "Введите допустимую сумму.",
    "Enter a valid exchange rate." to "Введите допустимый курс обмена.",
    "Enter a valid starting balance." to "Введите допустимый начальный баланс.",
    "Enter a wallet name." to "Введите название кошелька.",
    "Entertainment" to "Развлечения",
    "Excel exported" to "Excel экспортирован",
    "Exchange rate" to "Курс обмена",
    "Exit" to "Выход",
    "Exit app?" to "Выйти из приложения?",
    "Expense" to "Расход",
    "Expense added" to "Расход добавлен",
    "EXPENSE CATEGORIES" to "КАТЕГОРИИ РАСХОДОВ",
    "Expenses" to "Расходы",
    "Export" to "Экспорт",
    "EXPORT CSV" to "ЭКСПОРТ CSV",
    "EXPORT EXCEL" to "ЭКСПОРТ EXCEL",
    "Export failed" to "Ошибка экспорта",
    "Export transactions to Excel or CSV" to "Экспорт транзакций в Excel или CSV",
    "Family" to "Семья",
    "Fees" to "Комиссии",
    "Fitness" to "Фитнес",
    "Fixed" to "Фиксированный",
    "Food" to "Еда",
    "Forest Green" to "Лесной зелёный",
    "Freelance" to "Фриланс",
    "French" to "Французский",
    "Friends" to "Друзья",
    "From wallet" to "Из кошелька",
    "Fuel" to "Топливо",
    "Games" to "Игры",
    "German" to "Немецкий",
    "Gift" to "Подарок",
    "Google account linked" to "Аккаунт Google привязан",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Резервная копия Google",
    "Google backup requested" to "Запрошена резервная копия Google",
    "Google backup saved" to "Резервная копия Google сохранена",
    "Google restore finished" to "Восстановление из Google завершено",
    "Google Drive Backup" to "Резервное копирование Google Drive",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive не установлен. Перенаправление в Play Маркет...",
    "Linked Google Account" to "Привязанный аккаунт Google",
    "Auto Backup to Google Drive" to "Автобэкап в Google Drive",
    "Back up app data automatically when leaving the app." to "Автоматически создавать резервную копию при выходе из приложения.",
    "Choose from Device Accounts" to "Выбрать из аккаунтов устройства",
    "Link Account" to "Привязать аккаунт",
    "OR RESTORE YOUR DATA" to "ИЛИ ВОССТАНОВИТЕ ДАННЫЕ",
    "Restore from Local Backup" to "Восстановить из локальной копии",
    "Restore from Google Drive" to "Восстановить из Google Drive",
    "Change" to "Изменить",
    "Unlink" to "Отвязать",
    "Link" to "Привязать",
    "Last backup" to "Последняя копия",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "У вас пока нет кошельков. Создайте первый кошелёк или восстановите данные из резервной копии.",
    "Greek" to "Греческий",
    "Groceries" to "Продукты",
    "Health" to "Здоровье",
    "Hebrew" to "Иврит",
    "Hindi" to "Хинди",
    "Home" to "Дом",
    "Household" to "Хозяйство",
    "In" to "Вход",
    "INCOME & EXPENSE" to "ДОХОДЫ И РАСХОДЫ",
    "INCOME CATEGORIES" to "КАТЕГОРИИ ДОХОДОВ",
    "Income" to "Доход",
    "Income added" to "Доход добавлен",
    "Interest" to "Проценты",
    "Internet" to "Интернет",
    "Investment" to "Инвестиции",
    "Italian" to "Итальянский",
    "Japanese" to "Японский",
    "Korean" to "Корейский",
    "LANGUAGE" to "ЯЗЫК",
    "Last 6 months" to "Последние 6 месяцев",
    "Lend" to "Одолжить",
    "Light" to "Светлая",
    "LOCAL" to "ЛОКАЛЬНО",
    "Link a Google account first" to "Сначала привяжите аккаунт Google",
    "LINK GOOGLE ACCOUNT" to "ПРИВЯЗАТЬ АККАУНТ GOOGLE",
    "Local backup" to "Локальная копия",
    "Maintenance" to "Обслуживание",
    "Malay" to "Малайский",
    "Midnight" to "Полночь",
    "Misc" to "Разное",
    "Monthly" to "Ежемесячно",
    "Monthly pay" to "Месячная зарплата",
    "Monthly view" to "Месячный вид",
    "Movies" to "Фильмы",
    "NET AMOUNT" to "ЧИСТАЯ СУММА",
    "New categories can have subcategories too." to "Новые категории тоже могут иметь подкатегории.",
    "New category" to "Новая категория",
    "New subcategory" to "Новая подкатегория",
    "Next month" to "Следующий месяц",
    "No activity yet." to "Пока нет активности.",
    "No categories yet." to "Пока нет категорий.",
    "No data yet. Add transactions to see statistics." to "Пока нет данных. Добавьте транзакции, чтобы увидеть статистику.",
    "No debt transactions for this filter." to "Нет долговых транзакций для этого фильтра.",
    "No subcategories" to "Нет подкатегорий",
    "No subcategories yet" to "Подкатегорий пока нет",
    "No subcategories yet." to "Подкатегорий пока нет.",
    "No subcategory" to "Нет подкатегории",
    "no conversion needed" to "конвертация не требуется",
    "No Google account linked" to "Аккаунт Google не привязан",
    "No Google account on this device" to "На этом устройстве нет аккаунта Google",
    "No transactions on this day." to "В этот день транзакций нет.",
    "No transactions yet" to "Транзакций пока нет",
    "No wallets available." to "Нет доступных кошельков.",
    "No wallets yet." to "Кошельков пока нет.",
    "Note" to "Заметка",
    "Ocean Blue" to "Океанский синий",
    "Orange Pop" to "Оранжевый",
    "Other" to "Другое",
    "Other income" to "Другой доход",
    "Out" to "Выход",
    "OVERVIEW" to "ОБЗОР",
    "Overtime" to "Сверхурочные",
    "OWE & OWED TO YOU" to "ВЫ ДОЛЖНЫ И ВАМ ДОЛЖНЫ",
    "Person" to "Человек",
    "Pharmacy" to "Аптека",
    "Phone" to "Телефон",
    "Pick an emoji or add one from your gallery" to "Выберите эмодзи или добавьте из галереи",
    "Native Place (required)" to "Место рождения (обязательно)",
    "Native Place is required." to "Место рождения обязательно.",
    "Polish" to "Польский",
    "Portuguese" to "Португальский",
    "Preferences" to "Настройки",
    "Previous month" to "Предыдущий месяц",
    "Projects" to "Проекты",
    "Public transit" to "Общественный транспорт",
    "Purple Haze" to "Фиолетовый",
    "Recent activity" to "Недавняя активность",
    "Record only (no link)" to "Только запись (без связи)",
    "Refund" to "Возврат",
    "Request a backup of your data to Google Drive." to "Запросить резервное копирование данных в Google Drive.",
    "Save the backup file to Google Drive for your linked account." to "Сохранить файл резервной копии в Google Drive для привязанного аккаунта.",
    "Choose a backup file from Google Drive to restore your data." to "Выберите файл резервной копии из Google Drive для восстановления данных.",
    "Select Google Drive as the location to link this backup to your Google Account." to "Выберите Google Drive как место для привязки этой копии к вашему аккаунту Google.",
    "Request a restore of your data from Google Drive." to "Запросить восстановление данных из Google Drive.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "Удаляет все кошельки, транзакции и долги. Это нельзя отменить.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "Удаляет транзакции текущего кошелька и все долги. Кошельки сохраняются.",
    "Rent" to "Аренда",
    "Repay" to "Вернуть",
    "Replace current data with a previously saved database." to "Заменить текущие данные ранее сохранённой базой данных.",
    "Restaurant" to "Ресторан",
    "RESTORE DB" to "ВОССТАНОВИТЬ БД",
    "RESTORE FROM GOOGLE" to "ВОССТАНОВИТЬ ИЗ GOOGLE",
    "RESTORE FROM GOOGLE DRIVE" to "ВОССТАНОВИТЬ ИЗ GOOGLE DRIVE",
    "Restore from Google" to "Восстановить из Google",
    "Restore failed" to "Ошибка восстановления",
    "Rose Pink" to "Розовый",
    "Royalties" to "Роялти",
    "Russian" to "Русский",
    "Salary" to "Зарплата",
    "Sales" to "Продажи",
    "Same currency" to "Та же валюта",
    "Same currency · no conversion needed" to "Та же валюта · конвертация не требуется",
    "Save" to "Сохранить",
    "Save the whole app database and all images to a file." to "Сохранить всю базу данных приложения и все изображения в файл.",
    "Scroll for more" to "Прокрутите для ещё",
    "See all" to "Смотреть все",
    "Select category" to "Выбрать категорию",
    "Select language" to "Выбрать язык",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "Выберите кошелёк, транзакции и долги которого будут удалены. Сам кошелёк сохранится.",
    "Select wallet" to "Выбрать кошелёк",
    "Services" to "Услуги",
    "Settings" to "Настройки",
    "Shopping" to "Покупки",
    "Snacks" to "Закуски",
    "Spanish" to "Испанский",
    "Starting balance" to "Начальный баланс",
    "STATISTICS" to "СТАТИСТИКА",
    "Streaming" to "Стриминг",
    "Subcategories" to "Подкатегории",
    "Subcategory" to "Подкатегория",
    "Subcategory icon" to "Значок подкатегории",
    "Subcategory name" to "Название подкатегории",
    "Supermarket" to "Супермаркет",
    "Swedish" to "Шведский",
    "System default" to "Системный по умолчанию",
    "Tamil" to "Тамильский",
    "Taxi" to "Такси",
    "Thai" to "Тайский",
    "That name already exists." to "Это имя уже существует.",
    "That subcategory already exists." to "Эта подкатегория уже существует.",
    "Theme" to "Тема",
    "Theme for the app." to "Тема приложения.",
    "This month" to "Этот месяц",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "Это навсегда удалит все кошельки, их транзакции и все долги. Это действие нельзя отменить.",
    "This week" to "Эта неделя",
    "This year" to "Этот год",
    "To wallet" to "В кошелёк",
    "Today" to "Сегодня",
    "Top categories" to "Топ категории",
    "TOTAL INCOME" to "ОБЩИЙ ДОХОД",
    "TOTAL SPENT" to "ВСЕГО ПОТРАЧЕНО",
    "Transaction added" to "Транзакция добавлена",
    "Transaction data cleared" to "Данные транзакций очищены",
    "Transaction updated" to "Транзакция обновлена",
    "Transactions" to "Транзакции",
    "Transfer" to "Перевод",
    "Transfer added" to "Перевод добавлен",
    "Transport" to "Транспорт",
    "Tuition" to "Обучение",
    "Turkish" to "Турецкий",
    "Type" to "Тип",
    "Ukrainian" to "Украинский",
    "Urdu" to "Урду",
    "Use" to "Использовать",
    "Use value" to "Использовать значение",
    "Used for new wallets unless you pick another currency." to "Используется для новых кошельков, если не выбрана другая валюта.",
    "Utilities" to "Коммунальные услуги",
    "Vegetables" to "Овощи",
    "Version" to "Версия",
    "Vietnamese" to "Вьетнамский",
    "Wallet" to "Кошелёк",
    "Wallet avatar" to "Аватар кошелька",
    "Wallet created" to "Кошелёк создан",
    "Wallet deleted" to "Кошелёк удалён",
    "WALLET MANAGEMENT" to "УПРАВЛЕНИЕ КОШЕЛЬКАМИ",
    "Wallet Manager" to "Менеджер кошельков",
    "Wallet name" to "Название кошелька",
    "Wallet updated" to "Кошелёк обновлён",
    "Weekly" to "Еженедельно",
    "Welcome to Wallet Manager" to "Добро пожаловать в Менеджер кошельков",
    "Where your money goes" to "Куда уходят ваши деньги",
    "Yearly" to "Ежегодно",
    "Yesterday" to "Вчера",
    "You give money that should be returned." to "Вы даёте деньги, которые должны быть возвращены.",
    "You pay back money you borrowed." to "Вы возвращаете занятые деньги.",
    "You receive back money you lent." to "Вы получаете обратно одолженные деньги.",
    "You receive money and owe it back." to "Вы получаете деньги и должны их вернуть.",
    "Your data is stored locally on this device." to "Ваши данные хранятся локально на этом устройстве.",
    "Your money at a glance" to "Ваши деньги с одного взгляда",
    "Zoom" to "Масштаб",
    "Text size" to "Размер текста",
    "Display size (DPI)" to "Размер экрана (DPI)",
    "Display size" to "Размер экрана",
    "Small" to "Маленький",
    "Default" to "По умолчанию",
    "Large" to "Большой",
    "Extra Large" to "Очень большой",
) }

private val ARABIC_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "حول",
    "Add" to "إضافة",
    "Add category" to "إضافة فئة",
    "Add icon from gallery" to "إضافة أيقونة من المعرض",
    "Add subcategory" to "إضافة فئة فرعية",
    "Add transaction" to "إضافة معاملة",
    "Add your first income or expense to get started." to "أضف أول دخل أو مصروف للبدء.",
    "All persons" to "كل الأشخاص",
    "All time" to "كل الوقت",
    "All transactions" to "كل المعاملات",
    "All wallets cleared" to "تم مسح جميع المحافظ",
    "APPEARANCE" to "المظهر",
    "Apartment" to "شقة",
    "Arabic" to "العربية",
    "Avatar background color" to "لون خلفية الصورة الرمزية",
    "Back" to "رجوع",
    "BACK UP NOW" to "نسخ احتياطي الآن",
    "BACK UP TO GOOGLE DRIVE" to "نسخ احتياطي إلى GOOGLE DRIVE",
    "AUTO BACKUP" to "نسخ احتياطي تلقائي",
    "Back up to Drive automatically when you leave the app." to "نسخ احتياطي تلقائي إلى Drive عند مغادرة التطبيق.",
    "Back up app data to your Google Account" to "نسخ بيانات التطبيق إلى حساب Google",
    "BACKUP" to "نسخ احتياطي",
    "Backup and restore the full database, including icons and avatars" to "نسخ واستعادة قاعدة البيانات كاملة بما في ذلك الأيقونات والصور الرمزية",
    "BACKUP DB" to "نسخ قاعدة البيانات",
    "Backup failed" to "فشل النسخ الاحتياطي",
    "Bengali" to "البنغالية",
    "Bills" to "فواتير",
    "Books" to "كتب",
    "Bonus" to "مكافأة",
    "Borrow" to "اقتراض",
    "Business" to "أعمال",
    "CATEGORY MANAGEMENT" to "إدارة الفئات",
    "Category" to "الفئة",
    "Category name" to "اسم الفئة",
    "Calendar" to "التقويم",
    "Cancel" to "إلغاء",
    "Cashback" to "استرداد نقدي",
    "Choose a category." to "اختر فئة.",
    "Choose your preferred language." to "اختر لغتك المفضلة.",
    "Choose the Google account used for backup and restore." to "اختر حساب Google المستخدم للنسخ الاحتياطي والاستعادة.",
    "CLEAR ALL WALLETS" to "مسح جميع المحافظ",
    "CLEAR DATA" to "مسح البيانات",
    "CLEAR TRANSACTION DATA" to "مسح بيانات المعاملات",
    "Clear all" to "مسح الكل",
    "Clear all wallets?" to "مسح جميع المحافظ؟",
    "Clear data" to "مسح البيانات",
    "Clear transaction data" to "مسح بيانات المعاملات",
    "Clear transactions or remove all wallets" to "مسح المعاملات أو إزالة جميع المحافظ",
    "Close" to "إغلاق",
    "Clothes" to "ملابس",
    "Coffee" to "قهوة",
    "Collect" to "تحصيل",
    "Consulting" to "استشارات",
    "Contact No. (optional)" to "رقم الاتصال (اختياري)",
    "Courses" to "دورات",
    "Create" to "إنشاء",
    "Create a new income or expense category" to "إنشاء فئة دخل أو مصروف جديدة",
    "Create a wallet first." to "أنشئ محفظة أولاً.",
    "Create category" to "إنشاء فئة",
    "Create subcategory" to "إنشاء فئة فرعية",
    "Create wallet" to "إنشاء محفظة",
    "Create your first wallet" to "أنشئ محفظتك الأولى",
    "Crop icon" to "قص الأيقونة",
    "Crypto" to "عملات رقمية",
    "Chinese" to "الصينية",
    "CSV exported" to "تم تصدير CSV",
    "Currency" to "العملة",
    "Daily" to "يومي",
    "Dark" to "داكن",
    "Database backup saved" to "تم حفظ النسخ الاحتياطي لقاعدة البيانات",
    "Database restored" to "تمت استعادة قاعدة البيانات",
    "Date" to "التاريخ",
    "Date & time" to "التاريخ والوقت",
    "Debt" to "دين",
    "Debts" to "ديون",
    "Debt transaction" to "معاملة دين",
    "DEFAULT CURRENCY" to "العملة الافتراضية",
    "Delete" to "حذف",
    "Delete debt" to "حذف الدين",
    "Delete wallet" to "حذف المحفظة",
    "Delete wallet?" to "حذف المحفظة؟",
    "Description (required)" to "الوصف (مطلوب)",
    "Description is required." to "الوصف مطلوب.",
    "Destination amount" to "المبلغ الوجهة",
    "Dividends" to "أرباح الأسهم",
    "Doctor" to "طبيب",
    "Do you want to close Wallet Manager?" to "هل تريد إغلاق Wallet Manager؟",
    "Dutch" to "الهولندية",
    "Edit" to "تعديل",
    "Edit category" to "تعديل الفئة",
    "Edit debt" to "تعديل الدين",
    "Edit subcategory" to "تعديل الفئة الفرعية",
    "Edit transaction" to "تعديل المعاملة",
    "Edit wallet" to "تعديل المحفظة",
    "Education" to "تعليم",
    "Electricity" to "كهرباء",
    "Electronics" to "إلكترونيات",
    "English" to "الإنجليزية",
    "Enter a name." to "أدخل اسمًا.",
    "Enter a valid amount greater than 0." to "أدخل مبلغًا صالحًا أكبر من 0.",
    "Enter a valid amount." to "أدخل مبلغًا صالحًا.",
    "Enter a valid exchange rate." to "أدخل سعر صرف صالحًا.",
    "Enter a valid starting balance." to "أدخل رصيدًا ابتدائيًا صالحًا.",
    "Enter a wallet name." to "أدخل اسم المحفظة.",
    "Entertainment" to "ترفيه",
    "Excel exported" to "تم تصدير Excel",
    "Exchange rate" to "سعر الصرف",
    "Exit" to "خروج",
    "Exit app?" to "الخروج من التطبيق؟",
    "Expense" to "مصروف",
    "Expense added" to "تمت إضافة المصروف",
    "EXPENSE CATEGORIES" to "فئات المصروفات",
    "Expenses" to "المصروفات",
    "Export" to "تصدير",
    "EXPORT CSV" to "تصدير CSV",
    "EXPORT EXCEL" to "تصدير EXCEL",
    "Export failed" to "فشل التصدير",
    "Export transactions to Excel or CSV" to "تصدير المعاملات إلى Excel أو CSV",
    "Family" to "عائلة",
    "Fees" to "رسوم",
    "Fitness" to "لياقة",
    "Fixed" to "ثابت",
    "Food" to "طعام",
    "Forest Green" to "أخضر غابي",
    "Freelance" to "عمل حر",
    "French" to "الفرنسية",
    "Friends" to "أصدقاء",
    "From wallet" to "من المحفظة",
    "Fuel" to "وقود",
    "Games" to "ألعاب",
    "German" to "الألمانية",
    "Gift" to "هدية",
    "Google account linked" to "تم ربط حساب Google",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "نسخ Google الاحتياطي",
    "Google backup requested" to "تم طلب نسخ Google الاحتياطي",
    "Google backup saved" to "تم حفظ نسخ Google الاحتياطي",
    "Google restore finished" to "اكتملت استعادة Google",
    "Google Drive Backup" to "نسخ Google Drive الاحتياطي",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive غير مثبت. جارٍ إعادة التوجيه إلى متجر Play...",
    "Linked Google Account" to "حساب Google المرتبط",
    "Auto Backup to Google Drive" to "نسخ احتياطي تلقائي إلى Google Drive",
    "Back up app data automatically when leaving the app." to "نسخ بيانات التطبيق تلقائيًا عند مغادرة التطبيق.",
    "Choose from Device Accounts" to "اختر من حسابات الجهاز",
    "Link Account" to "ربط الحساب",
    "OR RESTORE YOUR DATA" to "أو استعد بياناتك",
    "Restore from Local Backup" to "استعادة من نسخة محلية",
    "Restore from Google Drive" to "استعادة من Google Drive",
    "Change" to "تغيير",
    "Unlink" to "إلغاء الربط",
    "Link" to "ربط",
    "Last backup" to "آخر نسخ احتياطي",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "ليس لديك محافظ بعد. أنشئ محفظتك الأولى أو استعد بياناتك من نسخة احتياطية.",
    "Greek" to "اليونانية",
    "Groceries" to "بقالة",
    "Health" to "صحة",
    "Hebrew" to "العبرية",
    "Hindi" to "الهندية",
    "Home" to "منزل",
    "Household" to "منزلي",
    "In" to "داخل",
    "INCOME & EXPENSE" to "الدخل والمصروفات",
    "INCOME CATEGORIES" to "فئات الدخل",
    "Income" to "دخل",
    "Income added" to "تمت إضافة الدخل",
    "Interest" to "فائدة",
    "Internet" to "إنترنت",
    "Investment" to "استثمار",
    "Italian" to "الإيطالية",
    "Japanese" to "اليابانية",
    "Korean" to "الكورية",
    "LANGUAGE" to "اللغة",
    "Last 6 months" to "آخر 6 أشهر",
    "Lend" to "إقراض",
    "Light" to "فاتح",
    "LOCAL" to "محلي",
    "Link a Google account first" to "اربط حساب Google أولاً",
    "LINK GOOGLE ACCOUNT" to "ربط حساب GOOGLE",
    "Local backup" to "نسخ احتياطي محلي",
    "Maintenance" to "صيانة",
    "Malay" to "الملايوية",
    "Midnight" to "منتصف الليل",
    "Misc" to "متنوع",
    "Monthly" to "شهري",
    "Monthly pay" to "راتب شهري",
    "Monthly view" to "عرض شهري",
    "Movies" to "أفلام",
    "NET AMOUNT" to "المبلغ الصافي",
    "New categories can have subcategories too." to "يمكن أن تحتوي الفئات الجديدة على فئات فرعية أيضًا.",
    "New category" to "فئة جديدة",
    "New subcategory" to "فئة فرعية جديدة",
    "Next month" to "الشهر القادم",
    "No activity yet." to "لا يوجد نشاط بعد.",
    "No categories yet." to "لا توجد فئات بعد.",
    "No data yet. Add transactions to see statistics." to "لا توجد بيانات بعد. أضف معاملات لعرض الإحصائيات.",
    "No debt transactions for this filter." to "لا توجد معاملات ديون لهذا الفلتر.",
    "No subcategories" to "لا توجد فئات فرعية",
    "No subcategories yet" to "لا توجد فئات فرعية بعد",
    "No subcategories yet." to "لا توجد فئات فرعية بعد.",
    "No subcategory" to "لا توجد فئة فرعية",
    "no conversion needed" to "لا حاجة للتحويل",
    "No Google account linked" to "لا يوجد حساب Google مرتبط",
    "No Google account on this device" to "لا يوجد حساب Google على هذا الجهاز",
    "No transactions on this day." to "لا توجد معاملات في هذا اليوم.",
    "No transactions yet" to "لا توجد معاملات بعد",
    "No wallets available." to "لا توجد محافظ متاحة.",
    "No wallets yet." to "لا توجد محافظ بعد.",
    "Note" to "ملاحظة",
    "Ocean Blue" to "أزرق محيطي",
    "Orange Pop" to "برتقالي",
    "Other" to "أخرى",
    "Other income" to "دخل آخر",
    "Out" to "خارج",
    "OVERVIEW" to "نظرة عامة",
    "Overtime" to "عمل إضافي",
    "OWE & OWED TO YOU" to "تدين وتُدان لك",
    "Person" to "شخص",
    "Pharmacy" to "صيدلية",
    "Phone" to "هاتف",
    "Pick an emoji or add one from your gallery" to "اختر رمزًا تعبيريًا أو أضف واحدًا من معرضك",
    "Native Place (required)" to "مكان المنشأ (مطلوب)",
    "Native Place is required." to "مكان المنشأ مطلوب.",
    "Polish" to "البولندية",
    "Portuguese" to "البرتغالية",
    "Preferences" to "التفضيلات",
    "Previous month" to "الشهر السابق",
    "Projects" to "مشاريع",
    "Public transit" to "النقل العام",
    "Purple Haze" to "أرجواني",
    "Recent activity" to "النشاط الأخير",
    "Record only (no link)" to "تسجيل فقط (بدون ربط)",
    "Refund" to "استرداد",
    "Request a backup of your data to Google Drive." to "طلب نسخ احتياطي لبياناتك إلى Google Drive.",
    "Save the backup file to Google Drive for your linked account." to "حفظ ملف النسخ الاحتياطي في Google Drive لحسابك المرتبط.",
    "Choose a backup file from Google Drive to restore your data." to "اختر ملف نسخ احتياطي من Google Drive لاستعادة بياناتك.",
    "Select Google Drive as the location to link this backup to your Google Account." to "حدد Google Drive كموقع لربط هذا النسخ الاحتياطي بحساب Google الخاص بك.",
    "Request a restore of your data from Google Drive." to "طلب استعادة بياناتك من Google Drive.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "يزيل كل المحافظ والمعاملات والديون. لا يمكن التراجع عن ذلك.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "يزيل معاملات المحفظة الحالية وجميع الديون. يتم الاحتفاظ بالمحافظ.",
    "Rent" to "إيجار",
    "Repay" to "سداد",
    "Replace current data with a previously saved database." to "استبدال البيانات الحالية بقاعدة بيانات محفوظة سابقًا.",
    "Restaurant" to "مطعم",
    "RESTORE DB" to "استعادة قاعدة البيانات",
    "RESTORE FROM GOOGLE" to "استعادة من GOOGLE",
    "RESTORE FROM GOOGLE DRIVE" to "استعادة من GOOGLE DRIVE",
    "Restore from Google" to "استعادة من Google",
    "Restore failed" to "فشلت الاستعادة",
    "Rose Pink" to "وردي",
    "Royalties" to "إتاوات",
    "Russian" to "الروسية",
    "Salary" to "راتب",
    "Sales" to "مبيعات",
    "Same currency" to "نفس العملة",
    "Same currency · no conversion needed" to "نفس العملة · لا حاجة للتحويل",
    "Save" to "حفظ",
    "Save the whole app database and all images to a file." to "حفظ قاعدة بيانات التطبيق كاملة وجميع الصور في ملف.",
    "Scroll for more" to "مرر للمزيد",
    "See all" to "عرض الكل",
    "Select category" to "اختر فئة",
    "Select language" to "اختر اللغة",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "اختر المحفظة التي سيتم حذف معاملاتها وديونها. ستبقى المحفظة نفسها.",
    "Select wallet" to "اختر محفظة",
    "Services" to "خدمات",
    "Settings" to "الإعدادات",
    "Shopping" to "تسوق",
    "Snacks" to "وجبات خفيفة",
    "Spanish" to "الإسبانية",
    "Starting balance" to "الرصيد الافتتاحي",
    "STATISTICS" to "الإحصائيات",
    "Streaming" to "بث",
    "Subcategories" to "الفئات الفرعية",
    "Subcategory" to "فئة فرعية",
    "Subcategory icon" to "أيقونة الفئة الفرعية",
    "Subcategory name" to "اسم الفئة الفرعية",
    "Supermarket" to "سوبر ماركت",
    "Swedish" to "السويدية",
    "System default" to "افتراضي النظام",
    "Tamil" to "التاميلية",
    "Taxi" to "تاكسي",
    "Thai" to "التايلاندية",
    "That name already exists." to "هذا الاسم موجود بالفعل.",
    "That subcategory already exists." to "هذه الفئة الفرعية موجودة بالفعل.",
    "Theme" to "السمة",
    "Theme for the app." to "سمة التطبيق.",
    "This month" to "هذا الشهر",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "يؤدي هذا إلى حذف جميع المحافظ ومعاملاتها وجميع الديون نهائيًا. لا يمكن التراجع عن ذلك.",
    "This week" to "هذا الأسبوع",
    "This year" to "هذا العام",
    "To wallet" to "إلى المحفظة",
    "Today" to "اليوم",
    "Top categories" to "أهم الفئات",
    "TOTAL INCOME" to "إجمالي الدخل",
    "TOTAL SPENT" to "إجمالي المصروف",
    "Transaction added" to "تمت إضافة المعاملة",
    "Transaction data cleared" to "تم مسح بيانات المعاملات",
    "Transaction updated" to "تم تحديث المعاملة",
    "Transactions" to "المعاملات",
    "Transfer" to "تحويل",
    "Transfer added" to "تمت إضافة التحويل",
    "Transport" to "نقل",
    "Tuition" to "رسوم دراسية",
    "Turkish" to "التركية",
    "Type" to "النوع",
    "Ukrainian" to "الأوكرانية",
    "Urdu" to "الأردية",
    "Use" to "استخدام",
    "Use value" to "استخدام القيمة",
    "Used for new wallets unless you pick another currency." to "تُستخدم للمحافظ الجديدة ما لم تختر عملة أخرى.",
    "Utilities" to "مرافق",
    "Vegetables" to "خضروات",
    "Version" to "الإصدار",
    "Vietnamese" to "الفيتنامية",
    "Wallet" to "محفظة",
    "Wallet avatar" to "صورة المحفظة",
    "Wallet created" to "تم إنشاء المحفظة",
    "Wallet deleted" to "تم حذف المحفظة",
    "WALLET MANAGEMENT" to "إدارة المحافظ",
    "Wallet Manager" to "مدير المحافظ",
    "Wallet name" to "اسم المحفظة",
    "Wallet updated" to "تم تحديث المحفظة",
    "Weekly" to "أسبوعي",
    "Welcome to Wallet Manager" to "مرحبًا بك في مدير المحافظ",
    "Where your money goes" to "أين تذهب أموالك",
    "Yearly" to "سنوي",
    "Yesterday" to "أمس",
    "You give money that should be returned." to "تعطي مالاً يجب إرجاعه.",
    "You pay back money you borrowed." to "تسدد المال الذي اقترضته.",
    "You receive back money you lent." to "تسترد المال الذي أقرضته.",
    "You receive money and owe it back." to "تتلقى مالاً وتدين بإرجاعه.",
    "Your data is stored locally on this device." to "يتم تخزين بياناتك محليًا على هذا الجهاز.",
    "Your money at a glance" to "أموالك في لمحة",
    "Zoom" to "تكبير",
    "Text size" to "حجم النص",
    "Display size (DPI)" to "حجم العرض (DPI)",
    "Display size" to "حجم العرض",
    "Small" to "صغير",
    "Default" to "افتراضي",
    "Large" to "كبير",
    "Extra Large" to "كبير جدًا",
) }

private val INDONESIAN_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "TENTANG",
    "Add" to "Tambah",
    "Add category" to "Tambah kategori",
    "Add icon from gallery" to "Tambah ikon dari galeri",
    "Add subcategory" to "Tambah subkategori",
    "Add transaction" to "Tambah transaksi",
    "Add your first income or expense to get started." to "Tambahkan pemasukan atau pengeluaran pertama Anda untuk memulai.",
    "All persons" to "Semua orang",
    "All time" to "Semua waktu",
    "All transactions" to "Semua transaksi",
    "All wallets cleared" to "Semua dompet dihapus",
    "APPEARANCE" to "TAMPILAN",
    "Apartment" to "Apartemen",
    "Arabic" to "Arab",
    "Avatar background color" to "Warna latar avatar",
    "Back" to "Kembali",
    "BACK UP NOW" to "CADANGKAN SEKARANG",
    "BACK UP TO GOOGLE DRIVE" to "CADANGKAN KE GOOGLE DRIVE",
    "AUTO BACKUP" to "CADANGAN OTOMATIS",
    "Back up to Drive automatically when you leave the app." to "Cadangkan ke Drive secara otomatis saat keluar dari aplikasi.",
    "Back up app data to your Google Account" to "Cadangkan data aplikasi ke Akun Google Anda",
    "BACKUP" to "CADANGAN",
    "Backup and restore the full database, including icons and avatars" to "Cadangkan dan pulihkan database lengkap, termasuk ikon dan avatar",
    "BACKUP DB" to "CADANGKAN DB",
    "Backup failed" to "Pencadangan gagal",
    "Bengali" to "Bengali",
    "Bills" to "Tagihan",
    "Books" to "Buku",
    "Bonus" to "Bonus",
    "Borrow" to "Pinjam",
    "Business" to "Bisnis",
    "CATEGORY MANAGEMENT" to "MANAJEMEN KATEGORI",
    "Category" to "Kategori",
    "Category name" to "Nama kategori",
    "Calendar" to "Kalender",
    "Cancel" to "Batal",
    "Cashback" to "Cashback",
    "Choose a category." to "Pilih kategori.",
    "Choose your preferred language." to "Pilih bahasa pilihan Anda.",
    "Choose the Google account used for backup and restore." to "Pilih akun Google untuk pencadangan dan pemulihan.",
    "CLEAR ALL WALLETS" to "HAPUS SEMUA DOMPET",
    "CLEAR DATA" to "HAPUS DATA",
    "CLEAR TRANSACTION DATA" to "HAPUS DATA TRANSAKSI",
    "Clear all" to "Hapus semua",
    "Clear all wallets?" to "Hapus semua dompet?",
    "Clear data" to "Hapus data",
    "Clear transaction data" to "Hapus data transaksi",
    "Clear transactions or remove all wallets" to "Hapus transaksi atau hapus semua dompet",
    "Close" to "Tutup",
    "Clothes" to "Pakaian",
    "Coffee" to "Kopi",
    "Collect" to "Terima",
    "Consulting" to "Konsultasi",
    "Contact No. (optional)" to "No. kontak (opsional)",
    "Courses" to "Kursus",
    "Create" to "Buat",
    "Create a new income or expense category" to "Buat kategori pemasukan atau pengeluaran baru",
    "Create a wallet first." to "Buat dompet terlebih dahulu.",
    "Create category" to "Buat kategori",
    "Create subcategory" to "Buat subkategori",
    "Create wallet" to "Buat dompet",
    "Create your first wallet" to "Buat dompet pertama Anda",
    "Crop icon" to "Potong ikon",
    "Crypto" to "Kripto",
    "Chinese" to "Tionghoa",
    "CSV exported" to "CSV diekspor",
    "Currency" to "Mata uang",
    "Daily" to "Harian",
    "Dark" to "Gelap",
    "Database backup saved" to "Cadangan database disimpan",
    "Database restored" to "Database dipulihkan",
    "Date" to "Tanggal",
    "Date & time" to "Tanggal & waktu",
    "Debt" to "Utang",
    "Debts" to "Utang",
    "Debt transaction" to "Transaksi utang",
    "DEFAULT CURRENCY" to "MATA UANG DEFAULT",
    "Delete" to "Hapus",
    "Delete debt" to "Hapus utang",
    "Delete wallet" to "Hapus dompet",
    "Delete wallet?" to "Hapus dompet?",
    "Description (required)" to "Deskripsi (wajib)",
    "Description is required." to "Deskripsi wajib diisi.",
    "Destination amount" to "Jumlah tujuan",
    "Dividends" to "Dividen",
    "Doctor" to "Dokter",
    "Do you want to close Wallet Manager?" to "Apakah Anda ingin menutup Wallet Manager?",
    "Dutch" to "Belanda",
    "Edit" to "Edit",
    "Edit category" to "Edit kategori",
    "Edit debt" to "Edit utang",
    "Edit subcategory" to "Edit subkategori",
    "Edit transaction" to "Edit transaksi",
    "Edit wallet" to "Edit dompet",
    "Education" to "Pendidikan",
    "Electricity" to "Listrik",
    "Electronics" to "Elektronik",
    "English" to "Inggris",
    "Enter a name." to "Masukkan nama.",
    "Enter a valid amount greater than 0." to "Masukkan jumlah valid lebih dari 0.",
    "Enter a valid amount." to "Masukkan jumlah valid.",
    "Enter a valid exchange rate." to "Masukkan nilai tukar yang valid.",
    "Enter a valid starting balance." to "Masukkan saldo awal yang valid.",
    "Enter a wallet name." to "Masukkan nama dompet.",
    "Entertainment" to "Hiburan",
    "Excel exported" to "Excel diekspor",
    "Exchange rate" to "Nilai tukar",
    "Exit" to "Keluar",
    "Exit app?" to "Keluar dari aplikasi?",
    "Expense" to "Pengeluaran",
    "Expense added" to "Pengeluaran ditambahkan",
    "EXPENSE CATEGORIES" to "KATEGORI PENGELUARAN",
    "Expenses" to "Pengeluaran",
    "Export" to "Ekspor",
    "EXPORT CSV" to "EKSPOR CSV",
    "EXPORT EXCEL" to "EKSPOR EXCEL",
    "Export failed" to "Ekspor gagal",
    "Export transactions to Excel or CSV" to "Ekspor transaksi ke Excel atau CSV",
    "Family" to "Keluarga",
    "Fees" to "Biaya",
    "Fitness" to "Kebugaran",
    "Fixed" to "Tetap",
    "Food" to "Makanan",
    "Forest Green" to "Hijau hutan",
    "Freelance" to "Lepas",
    "French" to "Prancis",
    "Friends" to "Teman",
    "From wallet" to "Dari dompet",
    "Fuel" to "Bahan bakar",
    "Games" to "Game",
    "German" to "Jerman",
    "Gift" to "Hadiah",
    "Google account linked" to "Akun Google ditautkan",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Cadangan Google",
    "Google backup requested" to "Cadangan Google diminta",
    "Google backup saved" to "Cadangan Google disimpan",
    "Google restore finished" to "Pemulihan Google selesai",
    "Google Drive Backup" to "Cadangan Google Drive",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive tidak terpasang. Mengalihkan ke Play Store...",
    "Linked Google Account" to "Akun Google tertaut",
    "Auto Backup to Google Drive" to "Cadangan otomatis ke Google Drive",
    "Back up app data automatically when leaving the app." to "Cadangkan data aplikasi secara otomatis saat keluar.",
    "Choose from Device Accounts" to "Pilih dari akun perangkat",
    "Link Account" to "Tautkan akun",
    "OR RESTORE YOUR DATA" to "ATAU PULIHKAN DATA ANDA",
    "Restore from Local Backup" to "Pulihkan dari cadangan lokal",
    "Restore from Google Drive" to "Pulihkan dari Google Drive",
    "Change" to "Ubah",
    "Unlink" to "Lepas tautan",
    "Link" to "Tautkan",
    "Last backup" to "Cadangan terakhir",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "Anda belum punya dompet. Buat dompet pertama Anda atau pulihkan data dari cadangan.",
    "Greek" to "Yunani",
    "Groceries" to "Belanjaan",
    "Health" to "Kesehatan",
    "Hebrew" to "Ibrani",
    "Hindi" to "Hindi",
    "Home" to "Rumah",
    "Household" to "Rumah tangga",
    "In" to "Masuk",
    "INCOME & EXPENSE" to "PEMASUKAN & PENGELUARAN",
    "INCOME CATEGORIES" to "KATEGORI PEMASUKAN",
    "Income" to "Pemasukan",
    "Income added" to "Pemasukan ditambahkan",
    "Interest" to "Bunga",
    "Internet" to "Internet",
    "Investment" to "Investasi",
    "Italian" to "Italia",
    "Japanese" to "Jepang",
    "Korean" to "Korea",
    "LANGUAGE" to "BAHASA",
    "Last 6 months" to "6 bulan terakhir",
    "Lend" to "Pinjamkan",
    "Light" to "Terang",
    "LOCAL" to "LOKAL",
    "Link a Google account first" to "Tautkan akun Google terlebih dahulu",
    "LINK GOOGLE ACCOUNT" to "TAUTKAN AKUN GOOGLE",
    "Local backup" to "Cadangan lokal",
    "Maintenance" to "Perawatan",
    "Malay" to "Melayu",
    "Midnight" to "Tengah malam",
    "Misc" to "Lain-lain",
    "Monthly" to "Bulanan",
    "Monthly pay" to "Gaji bulanan",
    "Monthly view" to "Tampilan bulanan",
    "Movies" to "Film",
    "NET AMOUNT" to "JUMLAH BERSIH",
    "New categories can have subcategories too." to "Kategori baru juga bisa memiliki subkategori.",
    "New category" to "Kategori baru",
    "New subcategory" to "Subkategori baru",
    "Next month" to "Bulan depan",
    "No activity yet." to "Belum ada aktivitas.",
    "No categories yet." to "Belum ada kategori.",
    "No data yet. Add transactions to see statistics." to "Belum ada data. Tambahkan transaksi untuk melihat statistik.",
    "No debt transactions for this filter." to "Tidak ada transaksi utang untuk filter ini.",
    "No subcategories" to "Tidak ada subkategori",
    "No subcategories yet" to "Belum ada subkategori",
    "No subcategories yet." to "Belum ada subkategori.",
    "No subcategory" to "Tidak ada subkategori",
    "no conversion needed" to "tidak perlu konversi",
    "No Google account linked" to "Tidak ada akun Google tertaut",
    "No Google account on this device" to "Tidak ada akun Google di perangkat ini",
    "No transactions on this day." to "Tidak ada transaksi pada hari ini.",
    "No transactions yet" to "Belum ada transaksi",
    "No wallets available." to "Tidak ada dompet tersedia.",
    "No wallets yet." to "Belum ada dompet.",
    "Note" to "Catatan",
    "Ocean Blue" to "Biru laut",
    "Orange Pop" to "Oranye",
    "Other" to "Lainnya",
    "Other income" to "Pemasukan lain",
    "Out" to "Keluar",
    "OVERVIEW" to "RINGKASAN",
    "Overtime" to "Lembur",
    "OWE & OWED TO YOU" to "HUTANG & PIUTANG",
    "Person" to "Orang",
    "Pharmacy" to "Apotek",
    "Phone" to "Telepon",
    "Pick an emoji or add one from your gallery" to "Pilih emoji atau tambahkan dari galeri Anda",
    "Native Place (required)" to "Tempat asal (wajib)",
    "Native Place is required." to "Tempat asal wajib diisi.",
    "Polish" to "Polandia",
    "Portuguese" to "Portugis",
    "Preferences" to "Preferensi",
    "Previous month" to "Bulan sebelumnya",
    "Projects" to "Proyek",
    "Public transit" to "Transportasi umum",
    "Purple Haze" to "Ungu",
    "Recent activity" to "Aktivitas terbaru",
    "Record only (no link)" to "Catat saja (tanpa tautan)",
    "Refund" to "Pengembalian dana",
    "Request a backup of your data to Google Drive." to "Minta pencadangan data Anda ke Google Drive.",
    "Save the backup file to Google Drive for your linked account." to "Simpan file cadangan ke Google Drive untuk akun tertaut Anda.",
    "Choose a backup file from Google Drive to restore your data." to "Pilih file cadangan dari Google Drive untuk memulihkan data Anda.",
    "Select Google Drive as the location to link this backup to your Google Account." to "Pilih Google Drive sebagai lokasi untuk menautkan cadangan ini ke Akun Google Anda.",
    "Request a restore of your data from Google Drive." to "Minta pemulihan data Anda dari Google Drive.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "Menghapus semua dompet, transaksi, dan utang. Ini tidak dapat dibatalkan.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "Menghapus transaksi dompet saat ini dan semua utang. Dompet tetap ada.",
    "Rent" to "Sewa",
    "Repay" to "Bayar",
    "Replace current data with a previously saved database." to "Ganti data saat ini dengan database yang disimpan sebelumnya.",
    "Restaurant" to "Restoran",
    "RESTORE DB" to "PULIHKAN DB",
    "RESTORE FROM GOOGLE" to "PULIHKAN DARI GOOGLE",
    "RESTORE FROM GOOGLE DRIVE" to "PULIHKAN DARI GOOGLE DRIVE",
    "Restore from Google" to "Pulihkan dari Google",
    "Restore failed" to "Pemulihan gagal",
    "Rose Pink" to "Merah muda",
    "Royalties" to "Royalti",
    "Russian" to "Rusia",
    "Salary" to "Gaji",
    "Sales" to "Penjualan",
    "Same currency" to "Mata uang sama",
    "Same currency · no conversion needed" to "Mata uang sama · tidak perlu konversi",
    "Save" to "Simpan",
    "Save the whole app database and all images to a file." to "Simpan seluruh database aplikasi dan semua gambar ke file.",
    "Scroll for more" to "Gulir untuk lebih banyak",
    "See all" to "Lihat semua",
    "Select category" to "Pilih kategori",
    "Select language" to "Pilih bahasa",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "Pilih dompet yang transaksi dan utangnya akan dihapus. Dompet itu sendiri tetap ada.",
    "Select wallet" to "Pilih dompet",
    "Services" to "Layanan",
    "Settings" to "Pengaturan",
    "Shopping" to "Belanja",
    "Snacks" to "Camilan",
    "Spanish" to "Spanyol",
    "Starting balance" to "Saldo awal",
    "STATISTICS" to "STATISTIK",
    "Streaming" to "Streaming",
    "Subcategories" to "Subkategori",
    "Subcategory" to "Subkategori",
    "Subcategory icon" to "Ikon subkategori",
    "Subcategory name" to "Nama subkategori",
    "Supermarket" to "Supermarket",
    "Swedish" to "Swedia",
    "System default" to "Default sistem",
    "Tamil" to "Tamil",
    "Taxi" to "Taksi",
    "Thai" to "Thai",
    "That name already exists." to "Nama itu sudah ada.",
    "That subcategory already exists." to "Subkategori itu sudah ada.",
    "Theme" to "Tema",
    "Theme for the app." to "Tema untuk aplikasi.",
    "This month" to "Bulan ini",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "Ini menghapus permanen semua dompet, transaksinya, dan semua utang. Ini tidak dapat dibatalkan.",
    "This week" to "Minggu ini",
    "This year" to "Tahun ini",
    "To wallet" to "Ke dompet",
    "Today" to "Hari ini",
    "Top categories" to "Kategori teratas",
    "TOTAL INCOME" to "TOTAL PEMASUKAN",
    "TOTAL SPENT" to "TOTAL PENGELUARAN",
    "Transaction added" to "Transaksi ditambahkan",
    "Transaction data cleared" to "Data transaksi dihapus",
    "Transaction updated" to "Transaksi diperbarui",
    "Transactions" to "Transaksi",
    "Transfer" to "Transfer",
    "Transfer added" to "Transfer ditambahkan",
    "Transport" to "Transportasi",
    "Tuition" to "Biaya kuliah",
    "Turkish" to "Turki",
    "Type" to "Jenis",
    "Ukrainian" to "Ukraina",
    "Urdu" to "Urdu",
    "Use" to "Gunakan",
    "Use value" to "Gunakan nilai",
    "Used for new wallets unless you pick another currency." to "Digunakan untuk dompet baru kecuali Anda memilih mata uang lain.",
    "Utilities" to "Utilitas",
    "Vegetables" to "Sayuran",
    "Version" to "Versi",
    "Vietnamese" to "Vietnam",
    "Wallet" to "Dompet",
    "Wallet avatar" to "Avatar dompet",
    "Wallet created" to "Dompet dibuat",
    "Wallet deleted" to "Dompet dihapus",
    "WALLET MANAGEMENT" to "MANAJEMEN DOMPET",
    "Wallet Manager" to "Pengelola Dompet",
    "Wallet name" to "Nama dompet",
    "Wallet updated" to "Dompet diperbarui",
    "Weekly" to "Mingguan",
    "Welcome to Wallet Manager" to "Selamat datang di Pengelola Dompet",
    "Where your money goes" to "Ke mana uang Anda pergi",
    "Yearly" to "Tahunan",
    "Yesterday" to "Kemarin",
    "You give money that should be returned." to "Anda memberi uang yang harus dikembalikan.",
    "You pay back money you borrowed." to "Anda membayar kembali uang yang dipinjam.",
    "You receive back money you lent." to "Anda menerima kembali uang yang dipinjamkan.",
    "You receive money and owe it back." to "Anda menerima uang dan harus mengembalikannya.",
    "Your data is stored locally on this device." to "Data Anda disimpan secara lokal di perangkat ini.",
    "Your money at a glance" to "Uang Anda sekilas",
    "Zoom" to "Zoom",
    "Text size" to "Ukuran teks",
    "Display size (DPI)" to "Ukuran tampilan (DPI)",
    "Display size" to "Ukuran tampilan",
    "Small" to "Kecil",
    "Default" to "Default",
    "Large" to "Besar",
    "Extra Large" to "Sangat besar",
) }

private val MALAYALAM_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "കുറിച്ച്",
    "Add" to "ചേർക്കുക",
    "Add category" to "വിഭാഗം ചേർക്കുക",
    "Add icon from gallery" to "ഗാലറിയിൽ നിന്ന് ഐക്കൺ ചേർക്കുക",
    "Add subcategory" to "ഉപവിഭാഗം ചേർക്കുക",
    "Add transaction" to "ഇടപാട് ചേർക്കുക",
    "Add your first income or expense to get started." to "ആരംഭിക്കാൻ നിങ്ങളുടെ ആദ്യ വരുമാനമോ ചെലവോ ചേർക്കുക.",
    "All persons" to "എല്ലാ വ്യക്തികളും",
    "All time" to "എല്ലാ സമയവും",
    "All transactions" to "എല്ലാ ഇടപാടുകളും",
    "All wallets cleared" to "എല്ലാ വാലറ്റുകളും മായ്ച്ചു",
    "APPEARANCE" to "രൂപം",
    "Apartment" to "അപ്പാർട്ട്മെന്റ്",
    "Arabic" to "അറബിക്",
    "Avatar background color" to "അവതാർ പശ്ചാത്തല നിറം",
    "Back" to "തിരികെ",
    "BACK UP NOW" to "ഇപ്പോൾ ബാക്കപ്പ് ചെയ്യുക",
    "BACK UP TO GOOGLE DRIVE" to "GOOGLE DRIVE-ലേക്ക് ബാക്കപ്പ് ചെയ്യുക",
    "AUTO BACKUP" to "ഓട്ടോ ബാക്കപ്പ്",
    "Back up to Drive automatically when you leave the app." to "ആപ്പ് വിടുമ്പോൾ Drive-ലേക്ക് സ്വയമേവ ബാക്കപ്പ് ചെയ്യുക.",
    "Back up app data to your Google Account" to "ആപ്പ് ഡാറ്റ നിങ്ങളുടെ Google അക്കൗണ്ടിലേക്ക് ബാക്കപ്പ് ചെയ്യുക",
    "BACKUP" to "ബാക്കപ്പ്",
    "Backup and restore the full database, including icons and avatars" to "ഐക്കണുകളും അവതാറുകളും ഉൾപ്പെടെ മുഴുവൻ ഡാറ്റാബേസ് ബാക്കപ്പ് ചെയ്ത് പുനഃസ്ഥാപിക്കുക",
    "BACKUP DB" to "DB ബാക്കപ്പ്",
    "Backup failed" to "ബാക്കപ്പ് പരാജയപ്പെട്ടു",
    "Bengali" to "ബംഗാളി",
    "Bills" to "ബില്ലുകൾ",
    "Books" to "പുസ്തകങ്ങൾ",
    "Bonus" to "ബോണസ്",
    "Borrow" to "കടം വാങ്ങുക",
    "Business" to "ബിസിനസ്",
    "CATEGORY MANAGEMENT" to "വിഭാഗ മാനേജ്മെന്റ്",
    "Category" to "വിഭാഗം",
    "Category name" to "വിഭാഗത്തിന്റെ പേര്",
    "Calendar" to "കലണ്ടർ",
    "Cancel" to "റദ്ദാക്കുക",
    "Cashback" to "ക്യാഷ്ബാക്ക്",
    "Choose a category." to "ഒരു വിഭാഗം തിരഞ്ഞെടുക്കുക.",
    "Choose your preferred language." to "നിങ്ങളുടെ ഇഷ്ടഭാഷ തിരഞ്ഞെടുക്കുക.",
    "Choose the Google account used for backup and restore." to "ബാക്കപ്പിനും പുനഃസ്ഥാപനത്തിനും ഉപയോഗിക്കുന്ന Google അക്കൗണ്ട് തിരഞ്ഞെടുക്കുക.",
    "CLEAR ALL WALLETS" to "എല്ലാ വാലറ്റുകളും മായ്ക്കുക",
    "CLEAR DATA" to "ഡാറ്റ മായ്ക്കുക",
    "CLEAR TRANSACTION DATA" to "ഇടപാട് ഡാറ്റ മായ്ക്കുക",
    "Clear all" to "എല്ലാം മായ്ക്കുക",
    "Clear all wallets?" to "എല്ലാ വാലറ്റുകളും മായ്ക്കണോ?",
    "Clear data" to "ഡാറ്റ മായ്ക്കുക",
    "Clear transaction data" to "ഇടപാട് ഡാറ്റ മായ്ക്കുക",
    "Clear transactions or remove all wallets" to "ഇടപാടുകൾ മായ്ക്കുക അല്ലെങ്കിൽ എല്ലാ വാലറ്റുകളും നീക്കം ചെയ്യുക",
    "Close" to "അടയ്ക്കുക",
    "Clothes" to "വസ്ത്രങ്ങൾ",
    "Coffee" to "കോഫി",
    "Collect" to "ശേഖരിക്കുക",
    "Consulting" to "കൺസൾട്ടിംഗ്",
    "Contact No. (optional)" to "ബന്ധപ്പെടൽ നമ്പർ (ഐച്ഛികം)",
    "Courses" to "കോഴ്സുകൾ",
    "Create" to "സൃഷ്ടിക്കുക",
    "Create a new income or expense category" to "പുതിയ വരുമാന അല്ലെങ്കിൽ ചെലവ് വിഭാഗം സൃഷ്ടിക്കുക",
    "Create a wallet first." to "ആദ്യം ഒരു വാലറ്റ് സൃഷ്ടിക്കുക.",
    "Create category" to "വിഭാഗം സൃഷ്ടിക്കുക",
    "Create subcategory" to "ഉപവിഭാഗം സൃഷ്ടിക്കുക",
    "Create wallet" to "വാലറ്റ് സൃഷ്ടിക്കുക",
    "Create your first wallet" to "നിങ്ങളുടെ ആദ്യ വാലറ്റ് സൃഷ്ടിക്കുക",
    "Crop icon" to "ഐക്കൺ ക്രോപ്പ് ചെയ്യുക",
    "Crypto" to "ക്രിപ്റ്റോ",
    "Chinese" to "ചൈനീസ്",
    "CSV exported" to "CSV എക്സ്പോർട്ട് ചെയ്തു",
    "Currency" to "കറൻസി",
    "Daily" to "ദൈനംദിനം",
    "Dark" to "ഡാർക്ക്",
    "Database backup saved" to "ഡാറ്റാബേസ് ബാക്കപ്പ് സംരക്ഷിച്ചു",
    "Database restored" to "ഡാറ്റാബേസ് പുനഃസ്ഥാപിച്ചു",
    "Date" to "തീയതി",
    "Date & time" to "തീയതിയും സമയവും",
    "Debt" to "കടം",
    "Debts" to "കടങ്ങൾ",
    "Debt transaction" to "കടം ഇടപാട്",
    "DEFAULT CURRENCY" to "സ്ഥിരസ്ഥിതി കറൻസി",
    "Delete" to "ഇല്ലാതാക്കുക",
    "Delete debt" to "കടം ഇല്ലാതാക്കുക",
    "Delete wallet" to "വാലറ്റ് ഇല്ലാതാക്കുക",
    "Delete wallet?" to "വാലറ്റ് ഇല്ലാതാക്കണോ?",
    "Description (required)" to "വിവരണം (ആവശ്യമാണ്)",
    "Description is required." to "വിവരണം ആവശ്യമാണ്.",
    "Destination amount" to "ലക്ഷ്യ തുക",
    "Dividends" to "ഡിവിഡന്റുകൾ",
    "Doctor" to "ഡോക്ടർ",
    "Do you want to close Wallet Manager?" to "Wallet Manager അടയ്ക്കണോ?",
    "Dutch" to "ഡച്ച്",
    "Edit" to "എഡിറ്റ് ചെയ്യുക",
    "Edit category" to "വിഭാഗം എഡിറ്റ് ചെയ്യുക",
    "Edit debt" to "കടം എഡിറ്റ് ചെയ്യുക",
    "Edit subcategory" to "ഉപവിഭാഗം എഡിറ്റ് ചെയ്യുക",
    "Edit transaction" to "ഇടപാട് എഡിറ്റ് ചെയ്യുക",
    "Edit wallet" to "വാലറ്റ് എഡിറ്റ് ചെയ്യുക",
    "Education" to "വിദ്യാഭ്യാസം",
    "Electricity" to "വൈദ്യുതി",
    "Electronics" to "ഇലക്ട്രോണിക്സ്",
    "English" to "ഇംഗ്ലീഷ്",
    "Enter a name." to "ഒരു പേര് നൽകുക.",
    "Enter a valid amount greater than 0." to "0-ൽ കൂടുതൽ സാധുവായ തുക നൽകുക.",
    "Enter a valid amount." to "സാധുവായ തുക നൽകുക.",
    "Enter a valid exchange rate." to "സാധുവായ विनिमയ നിരക്ക് നൽകുക.",
    "Enter a valid starting balance." to "സാധുവായ ആരംഭ ബാലൻസ് നൽകുക.",
    "Enter a wallet name." to "വാലറ്റ് പേര് നൽകുക.",
    "Entertainment" to "വിനോദം",
    "Excel exported" to "Excel എക്സ്പോർട്ട് ചെയ്തു",
    "Exchange rate" to "വिनिमയ നിരക്ക്",
    "Exit" to "പുറത്തുകടക്കുക",
    "Exit app?" to "ആപ്പിൽ നിന്ന് പുറത്തുകടക്കണോ?",
    "Expense" to "ചെലവ്",
    "Expense added" to "ചെലവ് ചേർത്തു",
    "EXPENSE CATEGORIES" to "ചെലവ് വിഭാഗങ്ങൾ",
    "Expenses" to "ചെലവുകൾ",
    "Export" to "എക്സ്പോർട്ട്",
    "EXPORT CSV" to "CSV എക്സ്പോർട്ട്",
    "EXPORT EXCEL" to "EXCEL എക്സ്പോർട്ട്",
    "Export failed" to "എക്സ്പോർട്ട് പരാജയപ്പെട്ടു",
    "Export transactions to Excel or CSV" to "ഇടപാടുകൾ Excel അല്ലെങ്കിൽ CSV-ലേക്ക് എക്സ്പോർട്ട് ചെയ്യുക",
    "Family" to "കുടുംബം",
    "Fees" to "ഫീസ്",
    "Fitness" to "ഫിറ്റ്നസ്",
    "Fixed" to "സ്ഥിരം",
    "Food" to "ഭക്ഷണം",
    "Forest Green" to "വന പച്ച",
    "Freelance" to "ഫ്രീലാൻസ്",
    "French" to "ഫ്രഞ്ച്",
    "Friends" to "സുഹൃത്തുക്കൾ",
    "From wallet" to "വാലറ്റിൽ നിന്ന്",
    "Fuel" to "ഇന്ധനം",
    "Games" to "ഗെയിമുകൾ",
    "German" to "ജർമ്മൻ",
    "Gift" to "സമ്മാനം",
    "Google account linked" to "Google അക്കൗണ്ട് ലിങ്ക് ചെയ്തു",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Google ബാക്കപ്പ്",
    "Google backup requested" to "Google ബാക്കപ്പ് ആവശ്യപ്പെട്ടു",
    "Google backup saved" to "Google ബാക്കപ്പ് സംരക്ഷിച്ചു",
    "Google restore finished" to "Google പുനഃസ്ഥാപനം പൂർത്തിയായി",
    "Google Drive Backup" to "Google Drive ബാക്കപ്പ്",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive ഇൻസ്റ്റാൾ ചെയ്തിട്ടില്ല. Play Store-ലേക്ക് റീഡയറക്ട് ചെയ്യുന്നു...",
    "Linked Google Account" to "ലിങ്ക് ചെയ്ത Google അക്കൗണ്ട്",
    "Auto Backup to Google Drive" to "Google Drive-ലേക്ക് ഓട്ടോ ബാക്കപ്പ്",
    "Back up app data automatically when leaving the app." to "ആപ്പ് വിടുമ്പോൾ ഡാറ്റ സ്വയമേവ ബാക്കപ്പ് ചെയ്യുക.",
    "Choose from Device Accounts" to "ഉപകരണ അക്കൗണ്ടുകളിൽ നിന്ന് തിരഞ്ഞെടുക്കുക",
    "Link Account" to "അക്കൗണ്ട് ലിങ്ക് ചെയ്യുക",
    "OR RESTORE YOUR DATA" to "അല്ലെങ്കിൽ നിങ്ങളുടെ ഡാറ്റ പുനഃസ്ഥാപിക്കുക",
    "Restore from Local Backup" to "ലോക്കൽ ബാക്കപ്പിൽ നിന്ന് പുനഃസ്ഥാപിക്കുക",
    "Restore from Google Drive" to "Google Drive-ൽ നിന്ന് പുനഃസ്ഥാപിക്കുക",
    "Change" to "മാറ്റുക",
    "Unlink" to "അൺലിങ്ക് ചെയ്യുക",
    "Link" to "ലിങ്ക്",
    "Last backup" to "അവസാന ബാക്കപ്പ്",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "നിങ്ങൾക്ക് ഇതുവരെ വാലറ്റുകളില്ല. നിങ്ങളുടെ ആദ്യ വാലറ്റ് സൃഷ്ടിക്കുക അല്ലെങ്കിൽ ബാക്കപ്പിൽ നിന്ന് ഡാറ്റ പുനഃസ്ഥാപിക്കുക.",
    "Greek" to "ഗ്രീക്ക്",
    "Groceries" to "പലചരക്ക്",
    "Health" to "ആരോഗ്യം",
    "Hebrew" to "ഹീബ്രു",
    "Hindi" to "ഹിന്ദി",
    "Home" to "വീട്",
    "Household" to "വീട്ടുചെലവുകൾ",
    "In" to "വരവ്",
    "INCOME & EXPENSE" to "വരുമാനവും ചെലവും",
    "INCOME CATEGORIES" to "വരുമാന വിഭാഗങ്ങൾ",
    "Income" to "വരുമാനം",
    "Income added" to "വരുമാനം ചേർത്തു",
    "Interest" to "പലിശ",
    "Internet" to "ഇന്റർനെറ്റ്",
    "Investment" to "നിക്ഷേപം",
    "Italian" to "ഇറ്റാലിയൻ",
    "Japanese" to "ജാപ്പനീസ്",
    "Korean" to "കൊറിയൻ",
    "LANGUAGE" to "ഭാഷ",
    "Last 6 months" to "കഴിഞ്ഞ 6 മാസം",
    "Lend" to "കടം കൊടുക്കുക",
    "Light" to "ലൈറ്റ്",
    "LOCAL" to "ലോക്കൽ",
    "Link a Google account first" to "ആദ്യം ഒരു Google അക്കൗണ്ട് ലിങ്ക് ചെയ്യുക",
    "LINK GOOGLE ACCOUNT" to "GOOGLE അക്കൗണ്ട് ലിങ്ക് ചെയ്യുക",
    "Local backup" to "ലോക്കൽ ബാക്കപ്പ്",
    "Maintenance" to "പരിപാലനം",
    "Malay" to "മലായ്",
    "Midnight" to "അർധരാത്രി",
    "Misc" to "പലവക",
    "Monthly" to "പ്രതിമാസം",
    "Monthly pay" to "പ്രതിമാസ ശമ്പളം",
    "Monthly view" to "മാസ കാഴ്ച",
    "Movies" to "സിനിമകൾ",
    "NET AMOUNT" to "ആകെ തുക",
    "New categories can have subcategories too." to "പുതിയ വിഭാഗങ്ങൾക്ക് ഉപവിഭാഗങ്ങളും ഉണ്ടാകാം.",
    "New category" to "പുതിയ വിഭാഗം",
    "New subcategory" to "പുതിയ ഉപവിഭാഗം",
    "Next month" to "അടുത്ത മാസം",
    "No activity yet." to "ഇതുവരെ പ്രവർത്തനമില്ല.",
    "No categories yet." to "ഇതുവരെ വിഭാഗങ്ങളില്ല.",
    "No data yet. Add transactions to see statistics." to "ഇതുവരെ ഡാറ്റയില്ല. സ്ഥിതിവിവരക്കണക്കുകൾ കാണാൻ ഇടപാടുകൾ ചേർക്കുക.",
    "No debt transactions for this filter." to "ഈ ഫിൽട്ടറിന് കടം ഇടപാടുകളില്ല.",
    "No subcategories" to "ഉപവിഭാഗങ്ങളില്ല",
    "No subcategories yet" to "ഇതുവരെ ഉപവിഭാഗങ്ങളില്ല",
    "No subcategories yet." to "ഇതുവരെ ഉപവിഭാഗങ്ങളില്ല.",
    "No subcategory" to "ഉപവിഭാഗമില്ല",
    "no conversion needed" to "പരിവർത്തനം ആവശ്യമില്ല",
    "No Google account linked" to "Google അക്കൗണ്ട് ലിങ്ക് ചെയ്തിട്ടില്ല",
    "No Google account on this device" to "ഈ ഉപകരണത്തിൽ Google അക്കൗണ്ട് ഇല്ല",
    "No transactions on this day." to "ഈ ദിവസം ഇടപാടുകളില്ല.",
    "No transactions yet" to "ഇതുവരെ ഇടപാടുകളില്ല",
    "No wallets available." to "വാലറ്റുകളൊന്നും ലഭ്യമല്ല.",
    "No wallets yet." to "ഇതുവരെ വാലറ്റുകളില്ല.",
    "Note" to "കുറിപ്പ്",
    "Ocean Blue" to "സമുദ്ര നീല",
    "Orange Pop" to "ഓറഞ്ച്",
    "Other" to "മറ്റുള്ളവ",
    "Other income" to "മറ്റ് വരുമാനം",
    "Out" to "പുറത്ത്",
    "OVERVIEW" to "അവലോകനം",
    "Overtime" to "ഓവർടൈം",
    "OWE & OWED TO YOU" to "നിങ്ങൾ നൽകേണ്ടതും കിട്ടേണ്ടതും",
    "Person" to "വ്യക്തി",
    "Pharmacy" to "ഫാർമസി",
    "Phone" to "ഫോൺ",
    "Pick an emoji or add one from your gallery" to "ഒരു ഇമോജി തിരഞ്ഞെടുക്കുക അല്ലെങ്കിൽ ഗാലറിയിൽ നിന്ന് ചേർക്കുക",
    "Native Place (required)" to "ജന്മസ്ഥലം (ആവശ്യമാണ്)",
    "Native Place is required." to "ജന്മസ്ഥലം ആവശ്യമാണ്.",
    "Polish" to "പോളിഷ്",
    "Portuguese" to "പോർച്ചുഗീസ്",
    "Preferences" to "മുൻഗണനകൾ",
    "Previous month" to "മുൻ മാസം",
    "Projects" to "പ്രോജക്റ്റുകൾ",
    "Public transit" to "പൊതു ഗതാഗതം",
    "Purple Haze" to "പർപ്പിൾ",
    "Recent activity" to "സമീപകാല പ്രവർത്തനം",
    "Record only (no link)" to "രേഖപ്പെടുത്തുക മാത്രം (ലിങ്ക് ഇല്ല)",
    "Refund" to "റീഫണ്ട്",
    "Request a backup of your data to Google Drive." to "Google Drive-ലേക്ക് നിങ്ങളുടെ ഡാറ്റയുടെ ബാക്കപ്പ് ആവശ്യപ്പെടുക.",
    "Save the backup file to Google Drive for your linked account." to "ലിങ്ക് ചെയ്ത അക്കൗണ്ടിനായി ബാക്കപ്പ് ഫയൽ Google Drive-ൽ സംരക്ഷിക്കുക.",
    "Choose a backup file from Google Drive to restore your data." to "ഡാറ്റ പുനഃസ്ഥാപിക്കാൻ Google Drive-ൽ നിന്ന് ബാക്കപ്പ് ഫയൽ തിരഞ്ഞെടുക്കുക.",
    "Select Google Drive as the location to link this backup to your Google Account." to "ഈ ബാക്കപ്പ് നിങ്ങളുടെ Google അക്കൗണ്ടുമായി ലിങ്ക് ചെയ്യാൻ Google Drive തിരഞ്ഞെടുക്കുക.",
    "Request a restore of your data from Google Drive." to "Google Drive-ൽ നിന്ന് ഡാറ്റ പുനഃസ്ഥാപനം ആവശ്യപ്പെടുക.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "എല്ലാ വാലറ്റുകളും ഇടപാടുകളും കടങ്ങളും നീക്കം ചെയ്യുന്നു. ഇത് പഴയപടിയാക്കാൻ കഴിയില്ല.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "നിലവിലെ വാലറ്റിന്റെ ഇടപാടുകളും എല്ലാ കടങ്ങളും നീക്കം ചെയ്യുന്നു. വാലറ്റുകൾ സൂക്ഷിക്കും.",
    "Rent" to "വാടക",
    "Repay" to "തിരിച്ചടയ്ക്കുക",
    "Replace current data with a previously saved database." to "നിലവിലെ ഡാറ്റ മുമ്പ് സംരക്ഷിച്ച ഡാറ്റാബേസ് കൊണ്ട് മാറ്റിസ്ഥാപിക്കുക.",
    "Restaurant" to "റെസ്റ്റോറന്റ്",
    "RESTORE DB" to "DB പുനഃസ്ഥാപിക്കുക",
    "RESTORE FROM GOOGLE" to "GOOGLE-ൽ നിന്ന് പുനഃസ്ഥാപിക്കുക",
    "RESTORE FROM GOOGLE DRIVE" to "GOOGLE DRIVE-ൽ നിന്ന് പുനഃസ്ഥാപിക്കുക",
    "Restore from Google" to "Google-ൽ നിന്ന് പുനഃസ്ഥാപിക്കുക",
    "Restore failed" to "പുനഃസ്ഥാപനം പരാജയപ്പെട്ടു",
    "Rose Pink" to "റോസ് പിങ്ക്",
    "Royalties" to "റോയൽറ്റികൾ",
    "Russian" to "റഷ്യൻ",
    "Salary" to "ശമ്പളം",
    "Sales" to "വിൽപ്പന",
    "Same currency" to "അതേ കറൻസി",
    "Same currency · no conversion needed" to "അതേ കറൻസി · പരിവർത്തനം ആവശ്യമില്ല",
    "Save" to "സംരക്ഷിക്കുക",
    "Save the whole app database and all images to a file." to "മുഴുവൻ ആപ്പ് ഡാറ്റാബേസും എല്ലാ ചിത്രങ്ങളും ഒരു ഫയലിലേക്ക് സംരക്ഷിക്കുക.",
    "Scroll for more" to "കൂടുതലിന് സ്ക്രോൾ ചെയ്യുക",
    "See all" to "എല്ലാം കാണുക",
    "Select category" to "വിഭാഗം തിരഞ്ഞെടുക്കുക",
    "Select language" to "ഭാഷ തിരഞ്ഞെടുക്കുക",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "ഇടപാടുകളും കടങ്ങളും ഇല്ലാതാക്കേണ്ട വാലറ്റ് തിരഞ്ഞെടുക്കുക. വാലറ്റ് തന്നെ സൂക്ഷിക്കും.",
    "Select wallet" to "വാലറ്റ് തിരഞ്ഞെടുക്കുക",
    "Services" to "സേവനങ്ങൾ",
    "Settings" to "ക്രമീകരണങ്ങൾ",
    "Shopping" to "ഷോപ്പിംഗ്",
    "Snacks" to "ലഘുഭക്ഷണം",
    "Spanish" to "സ്പാനിഷ്",
    "Starting balance" to "ആരംഭ ബാലൻസ്",
    "STATISTICS" to "സ്ഥിതിവിവരക്കണക്കുകൾ",
    "Streaming" to "സ്ട്രീമിംഗ്",
    "Subcategories" to "ഉപവിഭാഗങ്ങൾ",
    "Subcategory" to "ഉപവിഭാഗം",
    "Subcategory icon" to "ഉപവിഭാഗ ഐക്കൺ",
    "Subcategory name" to "ഉപവിഭാഗത്തിന്റെ പേര്",
    "Supermarket" to "സൂപ്പർമാർക്കറ്റ്",
    "Swedish" to "സ്വീഡിഷ്",
    "System default" to "സിസ്റ്റം ഡീഫോൾട്ട്",
    "Tamil" to "തമിഴ്",
    "Taxi" to "ടാക്സി",
    "Thai" to "തായ്",
    "That name already exists." to "ആ പേര് ഇതിനകം നിലവിലുണ്ട്.",
    "That subcategory already exists." to "ആ ഉപവിഭാഗം ഇതിനകം നിലവിലുണ്ട്.",
    "Theme" to "തീം",
    "Theme for the app." to "ആപ്പിന്റെ തീം.",
    "This month" to "ഈ മാസം",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "ഇത് എല്ലാ വാലറ്റുകളും അവയുടെ ഇടപാടുകളും എല്ലാ കടങ്ങളും സ്ഥിരമായി ഇല്ലാതാക്കും. ഇത് പഴയപടിയാക്കാൻ കഴിയില്ല.",
    "This week" to "ഈ ആഴ്ച",
    "This year" to "ഈ വർഷം",
    "To wallet" to "വാലറ്റിലേക്ക്",
    "Today" to "ഇന്ന്",
    "Top categories" to "മുൻനിര വിഭാഗങ്ങൾ",
    "TOTAL INCOME" to "മൊത്തം വരുമാനം",
    "TOTAL SPENT" to "മൊത്തം ചെലവ്",
    "Transaction added" to "ഇടപാട് ചേർത്തു",
    "Transaction data cleared" to "ഇടപാട് ഡാറ്റ മായ്ച്ചു",
    "Transaction updated" to "ഇടപാട് അപ്ഡേറ്റ് ചെയ്തു",
    "Transactions" to "ഇടപാടുകൾ",
    "Transfer" to "കൈമാറ്റം",
    "Transfer added" to "കൈമാറ്റം ചേർത്തു",
    "Transport" to "ഗതാഗതം",
    "Tuition" to "ട്യൂഷൻ",
    "Turkish" to "ടർക്കിഷ്",
    "Type" to "തരം",
    "Ukrainian" to "ഉക്രേനിയൻ",
    "Urdu" to "ഉർദു",
    "Use" to "ഉപയോഗിക്കുക",
    "Use value" to "മൂല്യം ഉപയോഗിക്കുക",
    "Used for new wallets unless you pick another currency." to "മറ്റൊരു കറൻസി തിരഞ്ഞെടുക്കുന്നില്ലെങ്കിൽ പുതിയ വാലറ്റുകൾക്ക് ഇത് ഉപയോഗിക്കും.",
    "Utilities" to "യൂട്ടിലിറ്റികൾ",
    "Vegetables" to "പച്ചക്കറികൾ",
    "Version" to "പതിപ്പ്",
    "Vietnamese" to "വിയറ്റ്നാമീസ്",
    "Wallet" to "വാലറ്റ്",
    "Wallet avatar" to "വാലറ്റ് അവതാർ",
    "Wallet created" to "വാലറ്റ് സൃഷ്ടിച്ചു",
    "Wallet deleted" to "വാലറ്റ് ഇല്ലാതാക്കി",
    "WALLET MANAGEMENT" to "വാലറ്റ് മാനേജ്മെന്റ്",
    "Wallet Manager" to "വാലറ്റ് മാനേജർ",
    "Wallet name" to "വാലറ്റ് പേര്",
    "Wallet updated" to "വാലറ്റ് അപ്ഡേറ്റ് ചെയ്തു",
    "Weekly" to "പ്രതിവാരം",
    "Welcome to Wallet Manager" to "വാലറ്റ് മാനേജറിലേക്ക് സ്വാഗതം",
    "Where your money goes" to "നിങ്ങളുടെ പണം എവിടേക്ക് പോകുന്നു",
    "Yearly" to "പ്രതിവർഷം",
    "Yesterday" to "ഇന്നലെ",
    "You give money that should be returned." to "തിരികെ നൽകേണ്ട പണം നിങ്ങൾ നൽകുന്നു.",
    "You pay back money you borrowed." to "നിങ്ങൾ കടം വാങ്ങിയ പണം തിരികെ നൽകുന്നു.",
    "You receive back money you lent." to "നിങ്ങൾ കടം കൊടുത്ത പണം തിരികെ ലഭിക്കുന്നു.",
    "You receive money and owe it back." to "നിങ്ങൾക്ക് പണം ലഭിക്കുകയും അത് തിരികെ നൽകേണ്ടതുമാണ്.",
    "Your data is stored locally on this device." to "നിങ്ങളുടെ ഡാറ്റ ഈ ഉപകരണത്തിൽ പ്രാദേശികമായി സംഭരിച്ചിരിക്കുന്നു.",
    "Your money at a glance" to "നിങ്ങളുടെ പണം ഒര नजरയിൽ",
    "Zoom" to "സൂം",
    "Text size" to "ടെക്സ്റ്റ് വലുപ്പം",
    "Display size (DPI)" to "ഡിസ്പ്ലേ വലുപ്പം (DPI)",
    "Display size" to "ഡിസ്പ്ലേ വലുപ്പം",
    "Small" to "ചെറുത്",
    "Default" to "ഡീഫോൾട്ട്",
    "Large" to "വലുത്",
    "Extra Large" to "വളരെ വലുത്",
) }

private val TELUGU_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "గురించి",
    "Add" to "జోడించు",
    "Add category" to "వర్గాన్ని జోడించు",
    "Add icon from gallery" to "గ్యాలరీ నుండి చిహ్నాన్ని జోడించు",
    "Add subcategory" to "ఉపవర్గాన్ని జోడించు",
    "Add transaction" to "లావాదేవీని జోడించు",
    "Add your first income or expense to get started." to "ప్రారంభించడానికి మీ మొదటి ఆదాయం లేదా ఖర్చును జోడించండి.",
    "All persons" to "అందరు వ్యక్తులు",
    "All time" to "మొత్తం సమయం",
    "All transactions" to "అన్ని లావాదేవీలు",
    "All wallets cleared" to "అన్ని వాలెట్లు క్లియర్ చేయబడ్డాయి",
    "APPEARANCE" to "రూపం",
    "Apartment" to "అపార్ట్‌మెంట్",
    "Arabic" to "అరబిక్",
    "Avatar background color" to "అవతార్ నేపథ్య రంగు",
    "Back" to "వెనుకకు",
    "BACK UP NOW" to "ఇప్పుడు బ్యాకప్ చేయండి",
    "BACK UP TO GOOGLE DRIVE" to "GOOGLE DRIVE కు బ్యాకప్ చేయండి",
    "AUTO BACKUP" to "ఆటో బ్యాకప్",
    "Back up to Drive automatically when you leave the app." to "యాప్ నుండి బయటకు వెళ్లినప్పుడు Drive కు స్వయంచాలకంగా బ్యాకప్ చేయండి.",
    "Back up app data to your Google Account" to "యాప్ డేటాను మీ Google ఖాతాకు బ్యాకప్ చేయండి",
    "BACKUP" to "బ్యాకప్",
    "Backup and restore the full database, including icons and avatars" to "చిహ్నాలు మరియు అవతార్లతో సహా పూర్తి డేటాబేస్‌ను బ్యాకప్ చేసి పునరుద్ధరించండి",
    "BACKUP DB" to "DB బ్యాకప్",
    "Backup failed" to "బ్యాకప్ విఫలమైంది",
    "Bengali" to "బెంగాలీ",
    "Bills" to "బిల్లులు",
    "Books" to "పుస్తకాలు",
    "Bonus" to "బోనస్",
    "Borrow" to "అప్పు తీసుకో",
    "Business" to "వ్యాపారం",
    "CATEGORY MANAGEMENT" to "వర్గ నిర్వహణ",
    "Category" to "వర్గం",
    "Category name" to "వర్గం పేరు",
    "Calendar" to "క్యాలెండర్",
    "Cancel" to "రద్దు",
    "Cashback" to "క్యాష్‌బ్యాక్",
    "Choose a category." to "వర్గాన్ని ఎంచుకోండి.",
    "Choose your preferred language." to "మీ ఇష్టమైన భాషను ఎంచుకోండి.",
    "Choose the Google account used for backup and restore." to "బ్యాకప్ మరియు పునరుద్ధరణ కోసం Google ఖాతాను ఎంచుకోండి.",
    "CLEAR ALL WALLETS" to "అన్ని వాలెట్లను క్లియర్ చేయండి",
    "CLEAR DATA" to "డేటాను క్లియర్ చేయండి",
    "CLEAR TRANSACTION DATA" to "లావాదేవీ డేటాను క్లియర్ చేయండి",
    "Clear all" to "అన్నీ క్లియర్ చేయి",
    "Clear all wallets?" to "అన్ని వాలెట్లను క్లియర్ చేయాలా?",
    "Clear data" to "డేటాను క్లియర్ చేయి",
    "Clear transaction data" to "లావాదేవీ డేటాను క్లియర్ చేయి",
    "Clear transactions or remove all wallets" to "లావాదేవీలను క్లియర్ చేయండి లేదా అన్ని వాలెట్లను తొలగించండి",
    "Close" to "మూసివేయి",
    "Clothes" to "దుస్తులు",
    "Coffee" to "కాఫీ",
    "Collect" to "సేకరించు",
    "Consulting" to "కన్సల్టింగ్",
    "Contact No. (optional)" to "సంప్రదింపు నం. (ఐచ్ఛికం)",
    "Courses" to "కోర్సులు",
    "Create" to "సృష్టించు",
    "Create a new income or expense category" to "కొత్త ఆదాయం లేదా ఖర్చు వర్గాన్ని సృష్టించండి",
    "Create a wallet first." to "ముందుగా వాలెట్ సృష్టించండి.",
    "Create category" to "వర్గాన్ని సృష్టించు",
    "Create subcategory" to "ఉపవర్గాన్ని సృష్టించు",
    "Create wallet" to "వాలెట్ సృష్టించు",
    "Create your first wallet" to "మీ మొదటి వాలెట్ సృష్టించండి",
    "Crop icon" to "చిహ్నాన్ని క్రాప్ చేయండి",
    "Crypto" to "క్రిప్టో",
    "Chinese" to "చైనీస్",
    "CSV exported" to "CSV ఎగుమతి చేయబడింది",
    "Currency" to "కరెన్సీ",
    "Daily" to "రోజువారీ",
    "Dark" to "డార్క్",
    "Database backup saved" to "డేటాబేస్ బ్యాకప్ సేవ్ చేయబడింది",
    "Database restored" to "డేటాబేస్ పునరుద్ధరించబడింది",
    "Date" to "తేదీ",
    "Date & time" to "తేదీ & సమయం",
    "Debt" to "అప్పు",
    "Debts" to "అప్పులు",
    "Debt transaction" to "అప్పు లావాదేవీ",
    "DEFAULT CURRENCY" to "డిఫాల్ట్ కరెన్సీ",
    "Delete" to "తొలగించు",
    "Delete debt" to "అప్పును తొలగించు",
    "Delete wallet" to "వాలెట్ తొలగించు",
    "Delete wallet?" to "వాలెట్ తొలగించాలా?",
    "Description (required)" to "వివరణ (అవసరం)",
    "Description is required." to "వివరణ అవసరం.",
    "Destination amount" to "గమ్యస్థాన మొత్తం",
    "Dividends" to "డివిడెండ్లు",
    "Doctor" to "డాక్టర్",
    "Do you want to close Wallet Manager?" to "Wallet Manager ను మూసివేయాలా?",
    "Dutch" to "డచ్",
    "Edit" to "సవరించు",
    "Edit category" to "వర్గాన్ని సవరించు",
    "Edit debt" to "అప్పును సవరించు",
    "Edit subcategory" to "ఉపవర్గాన్ని సవరించు",
    "Edit transaction" to "లావాదేవీని సవరించు",
    "Edit wallet" to "వాలెట్ సవరించు",
    "Education" to "విద్య",
    "Electricity" to "విద్యుత్",
    "Electronics" to "ఎలక్ట్రానిక్స్",
    "English" to "ఇంగ్లీష్",
    "Enter a name." to "పేరు నమోదు చేయండి.",
    "Enter a valid amount greater than 0." to "0 కంటే ఎక్కువ చెల్లుబాటు అయ్యే మొత్తాన్ని నమోదు చేయండి.",
    "Enter a valid amount." to "చెల్లుబాటు అయ్యే మొత్తాన్ని నమోదు చేయండి.",
    "Enter a valid exchange rate." to "చెల్లుబాటు అయ్యే మారకపు రేటును నమోదు చేయండి.",
    "Enter a valid starting balance." to "చెల్లుబాటు అయ్యే ప్రారంభ బ్యాలెన్స్‌ను నమోదు చేయండి.",
    "Enter a wallet name." to "వాలెట్ పేరు నమోదు చేయండి.",
    "Entertainment" to "వినోదం",
    "Excel exported" to "Excel ఎగుమతి చేయబడింది",
    "Exchange rate" to "మారకపు రేటు",
    "Exit" to "నిష్క్రమించు",
    "Exit app?" to "యాప్ నుండి నిష్క్రమించాలా?",
    "Expense" to "ఖర్చు",
    "Expense added" to "ఖర్చు జోడించబడింది",
    "EXPENSE CATEGORIES" to "ఖర్చు వర్గాలు",
    "Expenses" to "ఖర్చులు",
    "Export" to "ఎగుమతి",
    "EXPORT CSV" to "CSV ఎగుమతి",
    "EXPORT EXCEL" to "EXCEL ఎగుమతి",
    "Export failed" to "ఎగుమతి విఫలమైంది",
    "Export transactions to Excel or CSV" to "లావాదేవీలను Excel లేదా CSV కు ఎగుమతి చేయండి",
    "Family" to "కుటుంబం",
    "Fees" to "ఫీజులు",
    "Fitness" to "ఫిట్‌నెస్",
    "Fixed" to "స్థిర",
    "Food" to "ఆహారం",
    "Forest Green" to "అడవి ఆకుపచ్చ",
    "Freelance" to "ఫ్రీలాన్స్",
    "French" to "ఫ్రెంచ్",
    "Friends" to "స్నేహితులు",
    "From wallet" to "వాలెట్ నుండి",
    "Fuel" to "ఇంధనం",
    "Games" to "ఆటలు",
    "German" to "జర్మన్",
    "Gift" to "బహుమతి",
    "Google account linked" to "Google ఖాతా లింక్ చేయబడింది",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Google బ్యాకప్",
    "Google backup requested" to "Google బ్యాకప్ అభ్యర్థించబడింది",
    "Google backup saved" to "Google బ్యాకప్ సేవ్ చేయబడింది",
    "Google restore finished" to "Google పునరుద్ధరణ పూర్తైంది",
    "Google Drive Backup" to "Google Drive బ్యాకప్",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive ఇన్‌స్టాల్ కాలేదు. Play Store కు మళ్లిస్తోంది...",
    "Linked Google Account" to "లింక్ చేసిన Google ఖాతా",
    "Auto Backup to Google Drive" to "Google Drive కు ఆటో బ్యాకప్",
    "Back up app data automatically when leaving the app." to "యాప్ విడిచినప్పుడు డేటాను స్వయంచాలకంగా బ్యాకప్ చేయండి.",
    "Choose from Device Accounts" to "పరికర ఖాతాల నుండి ఎంచుకోండి",
    "Link Account" to "ఖాతాను లింక్ చేయండి",
    "OR RESTORE YOUR DATA" to "లేదా మీ డేటాను పునరుద్ధరించండి",
    "Restore from Local Backup" to "స్థానిక బ్యాకప్ నుండి పునరుద్ధరించండి",
    "Restore from Google Drive" to "Google Drive నుండి పునరుద్ధరించండి",
    "Change" to "మార్చు",
    "Unlink" to "అన్‌లింక్",
    "Link" to "లింక్",
    "Last backup" to "చివరి బ్యాకప్",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "మీకు ఇంకా వాలెట్లు లేవు. మీ మొదటి వాలెట్ సృష్టించండి లేదా బ్యాకప్ నుండి డేటాను పునరుద్ధరించండి.",
    "Greek" to "గ్రీక్",
    "Groceries" to "కిరాణా",
    "Health" to "ఆరోగ్యం",
    "Hebrew" to "హీబ్రూ",
    "Hindi" to "హిందీ",
    "Home" to "ఇల్లు",
    "Household" to "గృహం",
    "In" to "లోపల",
    "INCOME & EXPENSE" to "ఆదాయం & ఖర్చు",
    "INCOME CATEGORIES" to "ఆదాయ వర్గాలు",
    "Income" to "ఆదాయం",
    "Income added" to "ఆదాయం జోడించబడింది",
    "Interest" to "వడ్డీ",
    "Internet" to "ఇంటర్నెట్",
    "Investment" to "పెట్టుబడి",
    "Italian" to "ఇటాలియన్",
    "Japanese" to "జపనీస్",
    "Korean" to "కొరియన్",
    "LANGUAGE" to "భాష",
    "Last 6 months" to "గత 6 నెలలు",
    "Lend" to "అప్పు ఇవ్వు",
    "Light" to "లైట్",
    "LOCAL" to "స్థానిక",
    "Link a Google account first" to "ముందుగా Google ఖాతాను లింక్ చేయండి",
    "LINK GOOGLE ACCOUNT" to "GOOGLE ఖాతాను లింక్ చేయండి",
    "Local backup" to "స్థానిక బ్యాకప్",
    "Maintenance" to "నిర్వహణ",
    "Malay" to "మలయ్",
    "Midnight" to "అర్ధరాత్రి",
    "Misc" to "ఇతర",
    "Monthly" to "నెలవారీ",
    "Monthly pay" to "నెల జీతం",
    "Monthly view" to "నెల వీక్షణ",
    "Movies" to "సినిమాలు",
    "NET AMOUNT" to "నికర మొత్తం",
    "New categories can have subcategories too." to "కొత్త వర్గాలకు ఉపవర్గాలు కూడా ఉండవచ్చు.",
    "New category" to "కొత్త వర్గం",
    "New subcategory" to "కొత్త ఉపవర్గం",
    "Next month" to "తదుపరి నెల",
    "No activity yet." to "ఇంకా కార్యాచరణ లేదు.",
    "No categories yet." to "ఇంకా వర్గాలు లేవు.",
    "No data yet. Add transactions to see statistics." to "ఇంకా డేటా లేదు. గణాంకాలు చూడటానికి లావాదేవీలను జోడించండి.",
    "No debt transactions for this filter." to "ఈ ఫిల్టర్ కోసం అప్పు లావాదేవీలు లేవు.",
    "No subcategories" to "ఉపవర్గాలు లేవు",
    "No subcategories yet" to "ఇంకా ఉపవర్గాలు లేవు",
    "No subcategories yet." to "ఇంకా ఉపవర్గాలు లేవు.",
    "No subcategory" to "ఉపవర్గం లేదు",
    "no conversion needed" to "మార్పిడి అవసరం లేదు",
    "No Google account linked" to "Google ఖాతా లింక్ కాలేదు",
    "No Google account on this device" to "ఈ పరికరంలో Google ఖాతా లేదు",
    "No transactions on this day." to "ఈ రోజున లావాదేవీలు లేవు.",
    "No transactions yet" to "ఇంకా లావాదేవీలు లేవు",
    "No wallets available." to "వాలెట్లు అందుబాటులో లేవు.",
    "No wallets yet." to "ఇంకా వాలెట్లు లేవు.",
    "Note" to "గమనిక",
    "Ocean Blue" to "సముద్ర నీలం",
    "Orange Pop" to "ఆరంజ్",
    "Other" to "ఇతర",
    "Other income" to "ఇతర ఆదాయం",
    "Out" to "బయట",
    "OVERVIEW" to "అవలోకనం",
    "Overtime" to "ఓవర్‌టైమ్",
    "OWE & OWED TO YOU" to "మీరు ఇవ్వాల్సినది & మీకు రావాల్సినది",
    "Person" to "వ్యక్తి",
    "Pharmacy" to "ఫార్మసీ",
    "Phone" to "ఫోన్",
    "Pick an emoji or add one from your gallery" to "ఎమోజీని ఎంచుకోండి లేదా గ్యాలరీ నుండి జోడించండి",
    "Native Place (required)" to "స్వస్థలం (అవసరం)",
    "Native Place is required." to "స్వస్థలం అవసరం.",
    "Polish" to "పోలిష్",
    "Portuguese" to "పోర్చుగీస్",
    "Preferences" to "ప్రాధాన్యతలు",
    "Previous month" to "మునుపటి నెల",
    "Projects" to "ప్రాజెక్టులు",
    "Public transit" to "ప్రజా రవాణా",
    "Purple Haze" to "ఊదా",
    "Recent activity" to "ఇటీవలి కార్యాచరణ",
    "Record only (no link)" to "రికార్డ్ మాత్రమే (లింక్ లేదు)",
    "Refund" to "వాపసు",
    "Request a backup of your data to Google Drive." to "Google Drive కు మీ డేటా బ్యాకప్‌ను అభ్యర్థించండి.",
    "Save the backup file to Google Drive for your linked account." to "లింక్ చేసిన ఖాతా కోసం బ్యాకప్ ఫైల్‌ను Google Drive లో సేవ్ చేయండి.",
    "Choose a backup file from Google Drive to restore your data." to "మీ డేటాను పునరుద్ధరించడానికి Google Drive నుండి బ్యాకప్ ఫైల్‌ను ఎంచుకోండి.",
    "Select Google Drive as the location to link this backup to your Google Account." to "ఈ బ్యాకప్‌ను మీ Google ఖాతాకు లింక్ చేయడానికి Google Drive ను ఎంచుకోండి.",
    "Request a restore of your data from Google Drive." to "Google Drive నుండి మీ డేటా పునరుద్ధరణను అభ్యర్థించండి.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "ప్రతి వాలెట్, లావాదేవీ మరియు అప్పును తొలగిస్తుంది. దీన్ని రద్దు చేయలేము.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "ప్రస్తుత వాలెట్ లావాదేవీలు మరియు అన్ని అప్పులను తొలగిస్తుంది. వాలెట్లు ఉంచబడతాయి.",
    "Rent" to "అద్దె",
    "Repay" to "తిరిగి చెల్లించు",
    "Replace current data with a previously saved database." to "ప్రస్తుత డేటాను ముందు సేవ్ చేసిన డేటాబేస్‌తో భర్తీ చేయండి.",
    "Restaurant" to "రెస్టారెంట్",
    "RESTORE DB" to "DB పునరుద్ధరించు",
    "RESTORE FROM GOOGLE" to "GOOGLE నుండి పునరుద్ధరించు",
    "RESTORE FROM GOOGLE DRIVE" to "GOOGLE DRIVE నుండి పునరుద్ధరించు",
    "Restore from Google" to "Google నుండి పునరుద్ధరించు",
    "Restore failed" to "పునరుద్ధరణ విఫలమైంది",
    "Rose Pink" to "గులాబీ",
    "Royalties" to "రాయల్టీలు",
    "Russian" to "రష్యన్",
    "Salary" to "జీతం",
    "Sales" to "అమ్మకాలు",
    "Same currency" to "అదే కరెన్సీ",
    "Same currency · no conversion needed" to "అదే కరెన్సీ · మార్పిడి అవసరం లేదు",
    "Save" to "సేవ్ చేయి",
    "Save the whole app database and all images to a file." to "మొత్తం యాప్ డేటాబేస్ మరియు అన్ని చిత్రాలను ఫైల్‌లో సేవ్ చేయండి.",
    "Scroll for more" to "మరిన్ని కోసం స్క్రోల్ చేయండి",
    "See all" to "అన్నీ చూడండి",
    "Select category" to "వర్గాన్ని ఎంచుకోండి",
    "Select language" to "భాషను ఎంచుకోండి",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "లావాదేవీలు మరియు అప్పులు తొలగించబడే వాలెట్‌ను ఎంచుకోండి. వాలెట్ ఉంచబడుతుంది.",
    "Select wallet" to "వాలెట్ ఎంచుకోండి",
    "Services" to "సేవలు",
    "Settings" to "సెట్టింగ్‌లు",
    "Shopping" to "షాపింగ్",
    "Snacks" to "స్నాక్స్",
    "Spanish" to "స్పానిష్",
    "Starting balance" to "ప్రారంభ బ్యాలెన్స్",
    "STATISTICS" to "గణాంకాలు",
    "Streaming" to "స్ట్రీమింగ్",
    "Subcategories" to "ఉపవర్గాలు",
    "Subcategory" to "ఉపవర్గం",
    "Subcategory icon" to "ఉపవర్గ చిహ్నం",
    "Subcategory name" to "ఉపవర్గం పేరు",
    "Supermarket" to "సూపర్ మార్కెట్",
    "Swedish" to "స్వీడిష్",
    "System default" to "సిస్టమ్ డిఫాల్ట్",
    "Tamil" to "తమిళం",
    "Taxi" to "టాక్సీ",
    "Thai" to "థాయ్",
    "That name already exists." to "ఆ పేరు ఇప్పటికే ఉంది.",
    "That subcategory already exists." to "ఆ ఉపవర్గం ఇప్పటికే ఉంది.",
    "Theme" to "థీమ్",
    "Theme for the app." to "యాప్ కోసం థీమ్.",
    "This month" to "ఈ నెల",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "ఇది అన్ని వాలెట్లు, వాటి లావాదేవీలు మరియు అన్ని అప్పులను శాశ్వతంగా తొలగిస్తుంది. దీనిని రద్దు చేయలేము.",
    "This week" to "ఈ వారం",
    "This year" to "ఈ సంవత్సరం",
    "To wallet" to "వాలెట్‌కు",
    "Today" to "ఈ రోజు",
    "Top categories" to "టాప్ వర్గాలు",
    "TOTAL INCOME" to "మొత్తం ఆదాయం",
    "TOTAL SPENT" to "మొత్తం ఖర్చు",
    "Transaction added" to "లావాదేవీ జోడించబడింది",
    "Transaction data cleared" to "లావాదేవీ డేటా క్లియర్ చేయబడింది",
    "Transaction updated" to "లావాదేవీ నవీకరించబడింది",
    "Transactions" to "లావాదేవీలు",
    "Transfer" to "బదిలీ",
    "Transfer added" to "బదిలీ జోడించబడింది",
    "Transport" to "రవాణా",
    "Tuition" to "ట్యూషన్",
    "Turkish" to "టర్కిష్",
    "Type" to "రకం",
    "Ukrainian" to "ఉక్రేనియన్",
    "Urdu" to "ఉర్దూ",
    "Use" to "ఉపయోగించు",
    "Use value" to "విలువను ఉపయోగించు",
    "Used for new wallets unless you pick another currency." to "మీరు మరో కరెన్సీని ఎంచుకోకపోతే కొత్త వాలెట్లకు ఉపయోగించబడుతుంది.",
    "Utilities" to "యుటిలిటీస్",
    "Vegetables" to "కూరగాయలు",
    "Version" to "వెర్షన్",
    "Vietnamese" to "వియత్నామీస్",
    "Wallet" to "వాలెట్",
    "Wallet avatar" to "వాలెట్ అవతార్",
    "Wallet created" to "వాలెట్ సృష్టించబడింది",
    "Wallet deleted" to "వాలెట్ తొలగించబడింది",
    "WALLET MANAGEMENT" to "వాలెట్ నిర్వహణ",
    "Wallet Manager" to "వాలెట్ మేనేజర్",
    "Wallet name" to "వాలెట్ పేరు",
    "Wallet updated" to "వాలెట్ నవీకరించబడింది",
    "Weekly" to "వారానికి",
    "Welcome to Wallet Manager" to "వాలెట్ మేనేజర్‌కు స్వాగతం",
    "Where your money goes" to "మీ డబ్బు ఎక్కడికి వెళ్తుంది",
    "Yearly" to "సంవత్సరానికి",
    "Yesterday" to "నిన్న",
    "You give money that should be returned." to "మీరు తిరిగి ఇవ్వాల్సిన డబ్బును ఇస్తారు.",
    "You pay back money you borrowed." to "మీరు తీసుకున్న అప్పును తిరిగి చెల్లిస్తారు.",
    "You receive back money you lent." to "మీరు ఇచ్చిన అప్పు తిరిగి వస్తుంది.",
    "You receive money and owe it back." to "మీరు డబ్బు అందుకుంటారు మరియు తిరిగి ఇవ్వాలి.",
    "Your data is stored locally on this device." to "మీ డేటా ఈ పరికరంలో స్థానికంగా నిల్వ చేయబడుతుంది.",
    "Your money at a glance" to "మీ డబ్బు ఒక చూపులో",
    "Zoom" to "జూమ్",
    "Text size" to "టెక్స్ట్ పరిమాణం",
    "Display size (DPI)" to "ప్రదర్శన పరిమాణం (DPI)",
    "Display size" to "ప్రదర్శన పరిమాణం",
    "Small" to "చిన్న",
    "Default" to "డిఫాల్ట్",
    "Large" to "పెద్ద",
    "Extra Large" to "చాలా పెద్ద",
) }

private val KANNADA_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "ಕುರಿತು",
    "Add" to "ಸೇರಿಸಿ",
    "Add category" to "ವರ್ಗ ಸೇರಿಸಿ",
    "Add icon from gallery" to "ಗ್ಯಾಲರಿಯಿಂದ ಐಕಾನ್ ಸೇರಿಸಿ",
    "Add subcategory" to "ಉಪವರ್ಗ ಸೇರಿಸಿ",
    "Add transaction" to "ವಹಿವಾಟು ಸೇರಿಸಿ",
    "Add your first income or expense to get started." to "ಪ್ರಾರಂಭಿಸಲು ನಿಮ್ಮ ಮೊದಲ ಆದಾಯ ಅಥವಾ ಖರ್ಚನ್ನು ಸೇರಿಸಿ.",
    "All persons" to "ಎಲ್ಲಾ ವ್ಯಕ್ತಿಗಳು",
    "All time" to "ಎಲ್ಲಾ ಸಮಯ",
    "All transactions" to "ಎಲ್ಲಾ ವಹಿವಾಟುಗಳು",
    "All wallets cleared" to "ಎಲ್ಲಾ ವಾಲೆಟ್‌ಗಳನ್ನು ತೆರವುಗೊಳಿಸಲಾಗಿದೆ",
    "APPEARANCE" to "ನೋಟ",
    "Apartment" to "ಅಪಾರ್ಟ್‌ಮೆಂಟ್",
    "Arabic" to "ಅರೇಬಿಕ್",
    "Avatar background color" to "ಅವತಾರ ಹಿನ್ನೆಲೆ ಬಣ್ಣ",
    "Back" to "ಹಿಂದೆ",
    "BACK UP NOW" to "ಈಗ ಬ್ಯಾಕಪ್ ಮಾಡಿ",
    "BACK UP TO GOOGLE DRIVE" to "GOOGLE DRIVE ಗೆ ಬ್ಯಾಕಪ್ ಮಾಡಿ",
    "AUTO BACKUP" to "ಸ್ವಯಂ ಬ್ಯಾಕಪ್",
    "Back up to Drive automatically when you leave the app." to "ಆ್ಯಪ್ ಬಿಡುವಾಗ Drive ಗೆ ಸ್ವಯಂಚಾಲಿತವಾಗಿ ಬ್ಯಾಕಪ್ ಮಾಡಿ.",
    "Back up app data to your Google Account" to "ಆ್ಯಪ್ ಡೇಟಾವನ್ನು ನಿಮ್ಮ Google ಖಾತೆಗೆ ಬ್ಯಾಕಪ್ ಮಾಡಿ",
    "BACKUP" to "ಬ್ಯಾಕಪ್",
    "Backup and restore the full database, including icons and avatars" to "ಐಕಾನ್‌ಗಳು ಮತ್ತು ಅವತಾರಗಳ ಸೇರಿದಂತೆ ಪೂರ್ಣ ಡೇಟಾಬೇಸ್ ಬ್ಯಾಕಪ್ ಮತ್ತು ಮರುಸ್ಥಾಪಿಸಿ",
    "BACKUP DB" to "DB ಬ್ಯಾಕಪ್",
    "Backup failed" to "ಬ್ಯಾಕಪ್ ವಿಫಲವಾಗಿದೆ",
    "Bengali" to "ಬೆಂಗಾಳಿ",
    "Bills" to "ಬಿಲ್‌ಗಳು",
    "Books" to "ಪುಸ್ತಕಗಳು",
    "Bonus" to "ಬೋನಸ್",
    "Borrow" to "ಸಾಲ ತೆಗೆದುಕೊಳ್ಳಿ",
    "Business" to "ವ್ಯಾಪಾರ",
    "CATEGORY MANAGEMENT" to "ವರ್ಗ ನಿರ್ವಹಣೆ",
    "Category" to "ವರ್ಗ",
    "Category name" to "ವರ್ಗದ ಹೆಸರು",
    "Calendar" to "ಕ್ಯಾಲೆಂಡರ್",
    "Cancel" to "ರದ್ದುಮಾಡಿ",
    "Cashback" to "ಕ್ಯಾಶ್‌ಬ್ಯಾಕ್",
    "Choose a category." to "ವರ್ಗವನ್ನು ಆಯ್ಕೆಮಾಡಿ.",
    "Choose your preferred language." to "ನಿಮ್ಮ ಆದ್ಯತೆಯ ಭಾಷೆಯನ್ನು ಆಯ್ಕೆಮಾಡಿ.",
    "Choose the Google account used for backup and restore." to "ಬ್ಯಾಕಪ್ ಮತ್ತು ಮರುಸ್ಥಾಪನೆಗೆ ಬಳಸುವ Google ಖಾತೆಯನ್ನು ಆಯ್ಕೆಮಾಡಿ.",
    "CLEAR ALL WALLETS" to "ಎಲ್ಲಾ ವಾಲೆಟ್‌ಗಳನ್ನು ತೆರವುಗೊಳಿಸಿ",
    "CLEAR DATA" to "ಡೇಟಾ ತೆರವುಗೊಳಿಸಿ",
    "CLEAR TRANSACTION DATA" to "ವಹಿವಾಟು ಡೇಟಾ ತೆರವುಗೊಳಿಸಿ",
    "Clear all" to "ಎಲ್ಲವನ್ನೂ ತೆರವುಗೊಳಿಸಿ",
    "Clear all wallets?" to "ಎಲ್ಲಾ ವಾಲೆಟ್‌ಗಳನ್ನು ತೆರವುಗೊಳಿಸುವುದೇ?",
    "Clear data" to "ಡೇಟಾ ತೆರವುಗೊಳಿಸಿ",
    "Clear transaction data" to "ವಹಿವಾಟು ಡೇಟಾ ತೆರವುಗೊಳಿಸಿ",
    "Clear transactions or remove all wallets" to "ವಹಿವಾಟುಗಳನ್ನು ತೆರವುಗೊಳಿಸಿ ಅಥವಾ ಎಲ್ಲಾ ವಾಲೆಟ್‌ಗಳನ್ನು ತೆಗೆದುಹಾಕಿ",
    "Close" to "ಮುಚ್ಚಿ",
    "Clothes" to "ಬಟ್ಟೆಗಳು",
    "Coffee" to "ಕಾಫಿ",
    "Collect" to "ಸಂಗ್ರಹಿಸಿ",
    "Consulting" to "ಸಲಹೆ",
    "Contact No. (optional)" to "ಸಂಪರ್ಕ ಸಂಖ್ಯೆ (ಐಚ್ಛಿಕ)",
    "Courses" to "ಕೋर्सುಗಳು",
    "Create" to "ರಚಿಸಿ",
    "Create a new income or expense category" to "ಹೊಸ ಆದಾಯ ಅಥವಾ ಖರ್ಚು ವರ್ಗವನ್ನು ರಚಿಸಿ",
    "Create a wallet first." to "ಮೊದಲು ವಾಲೆಟ್ ರಚಿಸಿ.",
    "Create category" to "ವರ್ಗ ರಚಿಸಿ",
    "Create subcategory" to "ಉಪವರ್ಗ ರಚಿಸಿ",
    "Create wallet" to "ವಾಲೆಟ್ ರಚಿಸಿ",
    "Create your first wallet" to "ನಿಮ್ಮ ಮೊದಲ ವಾಲೆಟ್ ರಚಿಸಿ",
    "Crop icon" to "ಐಕಾನ್ ಕ್ರಾಪ್ ಮಾಡಿ",
    "Crypto" to "ಕ್ರಿಪ್ಟೋ",
    "Chinese" to "ಚೈನೀಸ್",
    "CSV exported" to "CSV ರಫ್ತು ಮಾಡಲಾಗಿದೆ",
    "Currency" to "ಕರೆನ್ಸಿ",
    "Daily" to "ದೈನಂದಿನ",
    "Dark" to "ಡಾರ್ಕ್",
    "Database backup saved" to "ಡೇಟಾಬೇಸ್ ಬ್ಯಾಕಪ್ ಉಳಿಸಲಾಗಿದೆ",
    "Database restored" to "ಡೇಟಾಬೇಸ್ ಮರುಸ್ಥಾಪಿಸಲಾಗಿದೆ",
    "Date" to "ದಿನಾಂಕ",
    "Date & time" to "ದಿನಾಂಕ ಮತ್ತು ಸಮಯ",
    "Debt" to "ಸಾಲ",
    "Debts" to "ಸಾಲಗಳು",
    "Debt transaction" to "ಸಾಲ ವಹಿವಾಟು",
    "DEFAULT CURRENCY" to "ಡೀಫಾಲ್ಟ್ ಕರೆನ್ಸಿ",
    "Delete" to "ಅಳಿಸಿ",
    "Delete debt" to "ಸಾಲ ಅಳಿಸಿ",
    "Delete wallet" to "ವಾಲೆಟ್ ಅಳಿಸಿ",
    "Delete wallet?" to "ವಾಲೆಟ್ ಅಳಿಸುವುದೇ?",
    "Description (required)" to "ವಿವರಣೆ (ಅಗತ್ಯ)",
    "Description is required." to "ವಿವರಣೆ ಅಗತ್ಯ.",
    "Destination amount" to "ಗಮ್ಯಸ್ಥಾನ ಮೊತ್ತ",
    "Dividends" to "ಲಾಭಾಂಶ",
    "Doctor" to "ಡಾಕ್ಟರ್",
    "Do you want to close Wallet Manager?" to "Wallet Manager ಅನ್ನು ಮುಚ್ಚಬೇಕೆ?",
    "Dutch" to "ಡಚ್",
    "Edit" to "ಸಂಪಾದಿಸಿ",
    "Edit category" to "ವರ್ಗ ಸಂಪಾದಿಸಿ",
    "Edit debt" to "ಸಾಲ ಸಂಪಾದಿಸಿ",
    "Edit subcategory" to "ಉಪವರ್ಗ ಸಂಪಾದಿಸಿ",
    "Edit transaction" to "ವಹಿವಾಟು ಸಂಪಾದಿಸಿ",
    "Edit wallet" to "ವಾಲೆಟ್ ಸಂಪಾದಿಸಿ",
    "Education" to "ಶಿಕ್ಷಣ",
    "Electricity" to "ವಿದ್ಯುತ್",
    "Electronics" to "ಎಲೆಕ್ಟ್ರಾನಿಕ್ಸ್",
    "English" to "ಇಂಗ್ಲಿಷ್",
    "Enter a name." to "ಹೆಸರನ್ನು ನಮೂದಿಸಿ.",
    "Enter a valid amount greater than 0." to "0 ಕ್ಕಿಂತ ಹೆಚ್ಚಿನ ಮಾನ್ಯ ಮೊತ್ತವನ್ನು ನಮೂದಿಸಿ.",
    "Enter a valid amount." to "ಮಾನ್ಯ ಮೊತ್ತವನ್ನು ನಮೂದಿಸಿ.",
    "Enter a valid exchange rate." to "ಮಾನ್ಯ ವಿನಿಮಯ ದರವನ್ನು ನಮೂದಿಸಿ.",
    "Enter a valid starting balance." to "ಮಾನ್ಯ ಆರಂಭಿಕ ಬ್ಯಾಲೆನ್ಸ್ ನಮೂದಿಸಿ.",
    "Enter a wallet name." to "ವಾಲೆಟ್ ಹೆಸರನ್ನು ನಮೂದಿಸಿ.",
    "Entertainment" to "ಮನರಂಜನೆ",
    "Excel exported" to "Excel ರಫ್ತು ಮಾಡಲಾಗಿದೆ",
    "Exchange rate" to "ವಿನಿಮಯ ದರ",
    "Exit" to "ನಿರ್ಗಮಿಸಿ",
    "Exit app?" to "ಆ್ಯಪ್‌ನಿಂದ ನಿರ್ಗಮಿಸುವುದೇ?",
    "Expense" to "ಖರ್ಚು",
    "Expense added" to "ಖರ್ಚು ಸೇರಿಸಲಾಗಿದೆ",
    "EXPENSE CATEGORIES" to "ಖರ್ಚು ವರ್ಗಗಳು",
    "Expenses" to "ಖರ್ಚುಗಳು",
    "Export" to "ರಫ್ತು",
    "EXPORT CSV" to "CSV ರಫ್ತು",
    "EXPORT EXCEL" to "EXCEL ರಫ್ತು",
    "Export failed" to "ರಫ್ತು ವಿಫಲವಾಗಿದೆ",
    "Export transactions to Excel or CSV" to "ವಹಿವಾಟುಗಳನ್ನು Excel ಅಥವಾ CSV ಗೆ ರಫ್ತು ಮಾಡಿ",
    "Family" to "ಕುಟುಂಬ",
    "Fees" to "ಶುಲ್ಕಗಳು",
    "Fitness" to "ಫಿಟ್ನೆಸ್",
    "Fixed" to "ಸ್ಥಿರ",
    "Food" to "ಆಹಾರ",
    "Forest Green" to "ಕಾಡು ಹಸಿರು",
    "Freelance" to "ಫ್ರೀಲಾನ್ಸ್",
    "French" to "ಫ್ರೆಂಚ್",
    "Friends" to "ಸ್ನೇಹಿತರು",
    "From wallet" to "ವಾಲೆಟ್‌ನಿಂದ",
    "Fuel" to "ಇಂಧನ",
    "Games" to "ಆಟಗಳು",
    "German" to "ಜರ್ಮನ್",
    "Gift" to "ಉಡುಗೊರೆ",
    "Google account linked" to "Google ಖಾತೆ ಲಿಂಕ್ ಮಾಡಲಾಗಿದೆ",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Google ಬ್ಯಾಕಪ್",
    "Google backup requested" to "Google ಬ್ಯಾಕಪ್ ವಿನಂತಿಸಲಾಗಿದೆ",
    "Google backup saved" to "Google ಬ್ಯಾಕಪ್ ಉಳಿಸಲಾಗಿದೆ",
    "Google restore finished" to "Google ಮರುಸ್ಥಾಪನೆ ಪೂರ್ಣಗೊಂಡಿದೆ",
    "Google Drive Backup" to "Google Drive ಬ್ಯಾಕಪ್",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive ಸ್ಥಾಪಿಸಲಾಗಿಲ್ಲ. Play Store ಗೆ ಮರುನಿರ್ದೇಶಿಸಲಾಗುತ್ತಿದೆ...",
    "Linked Google Account" to "ಲಿಂಕ್ ಮಾಡಿದ Google ಖಾತೆ",
    "Auto Backup to Google Drive" to "Google Drive ಗೆ ಸ್ವಯಂ ಬ್ಯಾಕಪ್",
    "Back up app data automatically when leaving the app." to "ಆ್ಯಪ್ ಬಿಡುವಾಗ ಡೇಟಾವನ್ನು ಸ್ವಯಂಚಾಲಿತವಾಗಿ ಬ್ಯಾಕಪ್ ಮಾಡಿ.",
    "Choose from Device Accounts" to "ಸಾಧನ ಖಾತೆಗಳಿಂದ ಆಯ್ಕೆಮಾಡಿ",
    "Link Account" to "ಖಾತೆ ಲಿಂಕ್ ಮಾಡಿ",
    "OR RESTORE YOUR DATA" to "ಅಥವಾ ನಿಮ್ಮ ಡೇಟಾವನ್ನು ಮರುಸ್ಥಾಪಿಸಿ",
    "Restore from Local Backup" to "ಸ್ಥಳೀಯ ಬ್ಯಾಕಪ್‌ನಿಂದ ಮರುಸ್ಥಾಪಿಸಿ",
    "Restore from Google Drive" to "Google Drive ನಿಂದ ಮರುಸ್ಥಾಪಿಸಿ",
    "Change" to "ಬದಲಾಯಿಸಿ",
    "Unlink" to "ಅನ್‌ಲಿಂಕ್",
    "Link" to "ಲಿಂಕ್",
    "Last backup" to "ಕೊನೆಯ ಬ್ಯಾಕಪ್",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "ನಿಮ್ಮ ಬಳಿ ಇನ್ನೂ ವಾಲೆಟ್‌ಗಳಿಲ್ಲ. ನಿಮ್ಮ ಮೊದಲ ವಾಲೆಟ್ ರಚಿಸಿ ಅಥವಾ ಬ್ಯಾಕಪ್‌ನಿಂದ ಡೇಟಾವನ್ನು ಮರುಸ್ಥಾಪಿಸಿ.",
    "Greek" to "ಗ್ರೀಕ್",
    "Groceries" to "ದಿನಸಿ",
    "Health" to "ಆರೋಗ್ಯ",
    "Hebrew" to "ಹೀಬ್ರೂ",
    "Hindi" to "ಹಿಂದಿ",
    "Home" to "ಮನೆ",
    "Household" to "ಗೃಹ",
    "In" to "ಒಳಗೆ",
    "INCOME & EXPENSE" to "ಆದಾಯ ಮತ್ತು ಖರ್ಚು",
    "INCOME CATEGORIES" to "ಆದಾಯ ವರ್ಗಗಳು",
    "Income" to "ಆದಾಯ",
    "Income added" to "ಆದಾಯ ಸೇರಿಸಲಾಗಿದೆ",
    "Interest" to "ಬಡ್ಡಿ",
    "Internet" to "ಇಂಟರ್ನೆಟ್",
    "Investment" to "ಹೂಡಿಕೆ",
    "Italian" to "ಇಟಾಲಿಯನ್",
    "Japanese" to "ಜಪಾನೀಸ್",
    "Korean" to "ಕೊರಿಯನ್",
    "LANGUAGE" to "ಭಾಷೆ",
    "Last 6 months" to "ಕಳೆದ 6 ತಿಂಗಳು",
    "Lend" to "ಸಾಲ ಕೊಡಿ",
    "Light" to "ಲೈಟ್",
    "LOCAL" to "ಸ್ಥಳೀಯ",
    "Link a Google account first" to "ಮೊದಲು Google ಖಾತೆಯನ್ನು ಲಿಂಕ್ ಮಾಡಿ",
    "LINK GOOGLE ACCOUNT" to "GOOGLE ಖಾತೆ ಲಿಂಕ್ ಮಾಡಿ",
    "Local backup" to "ಸ್ಥಳೀಯ ಬ್ಯಾಕಪ್",
    "Maintenance" to "ನಿರ್ವಹಣೆ",
    "Malay" to "ಮಲಯ್",
    "Midnight" to "ಮಧ್ಯರಾತ್ರಿ",
    "Misc" to "ಇತರೆ",
    "Monthly" to "ಮಾಸಿಕ",
    "Monthly pay" to "ಮಾಸಿಕ ವೇತನ",
    "Monthly view" to "ಮಾಸಿಕ ನೋಟ",
    "Movies" to "ಚಲನಚಿತ್ರಗಳು",
    "NET AMOUNT" to "ನಿವ್ವಳ ಮೊತ್ತ",
    "New categories can have subcategories too." to "ಹೊಸ ವರ್ಗಗಳಿಗೆ ಉಪವರ್ಗಗಳೂ ಇರಬಹುದು.",
    "New category" to "ಹೊಸ ವರ್ಗ",
    "New subcategory" to "ಹೊಸ ಉಪವರ್ಗ",
    "Next month" to "ಮುಂದಿನ ತಿಂಗಳು",
    "No activity yet." to "ಇನ್ನೂ ಚಟುವಟಿಕೆ ಇಲ್ಲ.",
    "No categories yet." to "ಇನ್ನೂ ವರ್ಗಗಳಿಲ್ಲ.",
    "No data yet. Add transactions to see statistics." to "ಇನ್ನೂ ಡೇಟಾ ಇಲ್ಲ. ಅಂಕಿಅಂಶಗಳನ್ನು ನೋಡಲು ವಹಿವಾಟುಗಳನ್ನು ಸೇರಿಸಿ.",
    "No debt transactions for this filter." to "ಈ ಫಿಲ್ಟರ್‌ಗೆ ಸಾಲ ವಹಿವಾಟುಗಳಿಲ್ಲ.",
    "No subcategories" to "ಉಪವರ್ಗಗಳಿಲ್ಲ",
    "No subcategories yet" to "ಇನ್ನೂ ಉಪವರ್ಗಗಳಿಲ್ಲ",
    "No subcategories yet." to "ಇನ್ನೂ ಉಪವರ್ಗಗಳಿಲ್ಲ.",
    "No subcategory" to "ಉಪವರ್ಗ ಇಲ್ಲ",
    "no conversion needed" to "ಪರಿವರ್ತನೆ ಅಗತ್ಯವಿಲ್ಲ",
    "No Google account linked" to "Google ಖಾತೆ ಲಿಂಕ್ ಆಗಿಲ್ಲ",
    "No Google account on this device" to "ಈ ಸಾಧನದಲ್ಲಿ Google ಖಾತೆ ಇಲ್ಲ",
    "No transactions on this day." to "ಈ ದಿನ ವಹಿವಾಟುಗಳಿಲ್ಲ.",
    "No transactions yet" to "ಇನ್ನೂ ವಹಿವಾಟುಗಳಿಲ್ಲ",
    "No wallets available." to "ವಾಲೆಟ್‌ಗಳು ಲಭ್ಯವಿಲ್ಲ.",
    "No wallets yet." to "ಇನ್ನೂ ವಾಲೆಟ್‌ಗಳಿಲ್ಲ.",
    "Note" to "ಟಿಪ್ಪಣಿ",
    "Ocean Blue" to "ಸಮುದ್ರ ನೀಲಿ",
    "Orange Pop" to "ಕಿತ್ತಳೆ",
    "Other" to "ಇತರೆ",
    "Other income" to "ಇತರೆ ಆದಾಯ",
    "Out" to "ಹೊರಗೆ",
    "OVERVIEW" to "ಅವಲೋಕನ",
    "Overtime" to "ಅಧಿಕ ಸಮಯ",
    "OWE & OWED TO YOU" to "ನೀವು ಕೊಡಬೇಕಾದದ್ದು ಮತ್ತು ನಿಮಗೆ ಬರಬೇಕಾದದ್ದು",
    "Person" to "ವ್ಯಕ್ತಿ",
    "Pharmacy" to "ಔಷಧಾಲಯ",
    "Phone" to "ಫೋನ್",
    "Pick an emoji or add one from your gallery" to "ಎಮೋಜಿ ಆಯ್ಕೆಮಾಡಿ ಅಥವಾ ಗ್ಯಾಲರಿಯಿಂದ ಸೇರಿಸಿ",
    "Native Place (required)" to "ಹುಟ್ಟೂರು (ಅಗತ್ಯ)",
    "Native Place is required." to "ಹುಟ್ಟೂರು ಅಗತ್ಯ.",
    "Polish" to "ಪೋಲಿಷ್",
    "Portuguese" to "ಪೋರ್ಚುಗೀಸ್",
    "Preferences" to "ಆದ್ಯತೆಗಳು",
    "Previous month" to "ಹಿಂದಿನ ತಿಂಗಳು",
    "Projects" to "ಯೋಜನೆಗಳು",
    "Public transit" to "ಸಾರ್ವಜನಿಕ ಸಾರಿಗೆ",
    "Purple Haze" to "ನೇರಳೆ",
    "Recent activity" to "ಇತ್ತೀಚಿನ ಚಟುವಟಿಕೆ",
    "Record only (no link)" to "ದಾಖಲೆ ಮಾತ್ರ (ಲಿಂಕ್ ಇಲ್ಲ)",
    "Refund" to "ಮರುಪಾವತಿ",
    "Request a backup of your data to Google Drive." to "Google Drive ಗೆ ನಿಮ್ಮ ಡೇಟಾ ಬ್ಯಾಕಪ್ ವಿನಂತಿಸಿ.",
    "Save the backup file to Google Drive for your linked account." to "ಲಿಂಕ್ ಮಾಡಿದ ಖಾತೆಗಾಗಿ ಬ್ಯಾಕಪ್ ಫೈಲ್ ಅನ್ನು Google Drive ನಲ್ಲಿ ಉಳಿಸಿ.",
    "Choose a backup file from Google Drive to restore your data." to "ನಿಮ್ಮ ಡೇಟಾವನ್ನು ಮರುಸ್ಥಾಪಿಸಲು Google Drive ನಿಂದ ಬ್ಯಾಕಪ್ ಫೈಲ್ ಆಯ್ಕೆಮಾಡಿ.",
    "Select Google Drive as the location to link this backup to your Google Account." to "ಈ ಬ್ಯಾಕಪ್ ಅನ್ನು ನಿಮ್ಮ Google ಖಾತೆಗೆ ಲಿಂಕ್ ಮಾಡಲು Google Drive ಆಯ್ಕೆಮಾಡಿ.",
    "Request a restore of your data from Google Drive." to "Google Drive ನಿಂದ ನಿಮ್ಮ ಡೇಟಾ ಮರುಸ್ಥಾಪನೆ ವಿನಂತಿಸಿ.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "ಎಲ್ಲಾ ವಾಲೆಟ್‌ಗಳು, ವಹಿವಾಟುಗಳು ಮತ್ತು ಸಾಲಗಳನ್ನು ತೆಗೆದುಹಾಕುತ್ತದೆ. ಇದನ್ನು ರದ್ದುಗೊಳಿಸಲಾಗುವುದಿಲ್ಲ.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "ಪ್ರಸ್ತುತ ವಾಲೆಟ್‌ನ ವಹಿವಾಟುಗಳು ಮತ್ತು ಎಲ್ಲಾ ಸಾಲಗಳನ್ನು ತೆಗೆದುಹಾಕುತ್ತದೆ. ವಾಲೆಟ್‌ಗಳನ್ನು ಇರಿಸಲಾಗುತ್ತದೆ.",
    "Rent" to "ಬಾಡಿಗೆ",
    "Repay" to "ಮರುಪಾವತಿಸಿ",
    "Replace current data with a previously saved database." to "ಪ್ರಸ್ತುತ ಡೇಟಾವನ್ನು ಹಿಂದೆ ಉಳಿಸಿದ ಡೇಟಾಬೇಸ್‌ನೊಂದಿಗೆ ಬದಲಾಯಿಸಿ.",
    "Restaurant" to "ರೆಸ್ಟೋರೆಂಟ್",
    "RESTORE DB" to "DB ಮರುಸ್ಥಾಪಿಸಿ",
    "RESTORE FROM GOOGLE" to "GOOGLE ನಿಂದ ಮರುಸ್ಥಾಪಿಸಿ",
    "RESTORE FROM GOOGLE DRIVE" to "GOOGLE DRIVE ನಿಂದ ಮರುಸ್ಥಾಪಿಸಿ",
    "Restore from Google" to "Google ನಿಂದ ಮರುಸ್ಥಾಪಿಸಿ",
    "Restore failed" to "ಮರುಸ್ಥಾಪನೆ ವಿಫಲವಾಗಿದೆ",
    "Rose Pink" to "ಗುಲಾಬಿ",
    "Royalties" to "ರಾಯಲ್ಟಿ",
    "Russian" to "ರಷ್ಯನ್",
    "Salary" to "ವೇತನ",
    "Sales" to "ಮಾರಾಟ",
    "Same currency" to "ಅದೇ ಕರೆನ್ಸಿ",
    "Same currency · no conversion needed" to "ಅದೇ ಕರೆನ್ಸಿ · ಪರಿವರ್ತನೆ ಅಗತ್ಯವಿಲ್ಲ",
    "Save" to "ಉಳಿಸಿ",
    "Save the whole app database and all images to a file." to "ಸಂಪೂರ್ಣ ಆ್ಯಪ್ ಡೇಟಾಬೇಸ್ ಮತ್ತು ಎಲ್ಲಾ ಚಿತ್ರಗಳನ್ನು ಫೈಲ್‌ಗೆ ಉಳಿಸಿ.",
    "Scroll for more" to "ಹೆಚ್ಚಿನದಕ್ಕಾಗಿ ಸ್ಕ್ರಾಲ್ ಮಾಡಿ",
    "See all" to "ಎಲ್ಲವನ್ನೂ ನೋಡಿ",
    "Select category" to "ವರ್ಗ ಆಯ್ಕೆಮಾಡಿ",
    "Select language" to "ಭಾಷೆ ಆಯ್ಕೆಮಾಡಿ",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "ವಹಿವಾಟುಗಳು ಮತ್ತು ಸಾಲಗಳನ್ನು ಅಳಿಸಬೇಕಾದ ವಾಲೆಟ್ ಆಯ್ಕೆಮಾಡಿ. ವಾಲೆಟ್ ಉಳಿಸಲಾಗುತ್ತದೆ.",
    "Select wallet" to "ವಾಲೆಟ್ ಆಯ್ಕೆಮಾಡಿ",
    "Services" to "ಸೇವೆಗಳು",
    "Settings" to "ಸೆಟ್ಟಿಂಗ್‌ಗಳು",
    "Shopping" to "ಶಾಪಿಂಗ್",
    "Snacks" to "ತಿಂಡಿಗಳು",
    "Spanish" to "ಸ್ಪ್ಯಾನಿಷ್",
    "Starting balance" to "ಆರಂಭಿಕ ಬ್ಯಾಲೆನ್ಸ್",
    "STATISTICS" to "ಅಂಕಿಅಂಶಗಳು",
    "Streaming" to "ಸ್ಟ್ರೀಮಿಂಗ್",
    "Subcategories" to "ಉಪವರ್ಗಗಳು",
    "Subcategory" to "ಉಪವರ್ಗ",
    "Subcategory icon" to "ಉಪವರ್ಗ ಐಕಾನ್",
    "Subcategory name" to "ಉಪವರ್ಗದ ಹೆಸರು",
    "Supermarket" to "ಸೂಪರ್ ಮಾರ್ಕೆಟ್",
    "Swedish" to "ಸ್ವೀಡಿಷ್",
    "System default" to "ಸಿಸ್ಟಮ್ ಡೀಫಾಲ್ಟ್",
    "Tamil" to "ತಮಿಳು",
    "Taxi" to "ಟ್ಯಾಕ್ಸಿ",
    "Thai" to "ಥಾಯ್",
    "That name already exists." to "ಆ ಹೆಸರು ಈಗಾಗಲೇ ಇದೆ.",
    "That subcategory already exists." to "ಆ ಉಪವರ್ಗ ಈಗಾಗಲೇ ಇದೆ.",
    "Theme" to "ಥೀಮ್",
    "Theme for the app." to "ಆ್ಯಪ್‌ನ ಥೀಮ್.",
    "This month" to "ಈ ತಿಂಗಳು",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "ಇದು ಎಲ್ಲಾ ವಾಲೆಟ್‌ಗಳು, ಅವುಗಳ ವಹಿವಾಟುಗಳು ಮತ್ತು ಎಲ್ಲಾ ಸಾಲಗಳನ್ನು ಶಾಶ್ವತವಾಗಿ ಅಳಿಸುತ್ತದೆ. ಇದನ್ನು ರದ್ದುಗೊಳಿಸಲಾಗುವುದಿಲ್ಲ.",
    "This week" to "ಈ ವಾರ",
    "This year" to "ಈ ವರ್ಷ",
    "To wallet" to "ವಾಲೆಟ್‌ಗೆ",
    "Today" to "ಇಂದು",
    "Top categories" to "ಪ್ರಮುಖ ವರ್ಗಗಳು",
    "TOTAL INCOME" to "ಒಟ್ಟು ಆದಾಯ",
    "TOTAL SPENT" to "ಒಟ್ಟು ಖರ್ಚು",
    "Transaction added" to "ವಹಿವಾಟು ಸೇರಿಸಲಾಗಿದೆ",
    "Transaction data cleared" to "ವಹಿವಾಟು ಡೇಟಾ ತೆರವುಗೊಳಿಸಲಾಗಿದೆ",
    "Transaction updated" to "ವಹಿವಾಟು ನವೀಕರಿಸಲಾಗಿದೆ",
    "Transactions" to "ವಹಿವಾಟುಗಳು",
    "Transfer" to "ವರ್ಗಾವಣೆ",
    "Transfer added" to "ವರ್ಗಾವಣೆ ಸೇರಿಸಲಾಗಿದೆ",
    "Transport" to "ಸಾರಿಗೆ",
    "Tuition" to "ಟ್ಯೂಷನ್",
    "Turkish" to "ಟರ್ಕಿಶ್",
    "Type" to "ವಿಧ",
    "Ukrainian" to "ಉಕ್ರೇನಿಯನ್",
    "Urdu" to "ಉರ್ದು",
    "Use" to "ಬಳಸಿ",
    "Use value" to "ಮೌಲ್ಯ ಬಳಸಿ",
    "Used for new wallets unless you pick another currency." to "ನೀವು ಬೇರೆ ಕರೆನ್ಸಿ ಆಯ್ಕೆಮಾಡದಿದ್ದರೆ ಹೊಸ ವಾಲೆಟ್‌ಗಳಿಗೆ ಬಳಸಲಾಗುತ್ತದೆ.",
    "Utilities" to "ಉಪಯುಕ್ತತೆಗಳು",
    "Vegetables" to "ತರಕಾರಿಗಳು",
    "Version" to "ಆವೃತ್ತಿ",
    "Vietnamese" to "ವಿಯೆಟ್ನಾಮೀಸ್",
    "Wallet" to "ವಾಲೆಟ್",
    "Wallet avatar" to "ವಾಲೆಟ್ ಅವತಾರ",
    "Wallet created" to "ವಾಲೆಟ್ ರಚಿಸಲಾಗಿದೆ",
    "Wallet deleted" to "ವಾಲೆಟ್ ಅಳಿಸಲಾಗಿದೆ",
    "WALLET MANAGEMENT" to "ವಾಲೆಟ್ ನಿರ್ವಹಣೆ",
    "Wallet Manager" to "ವಾಲೆಟ್ ಮ್ಯಾನೇಜರ್",
    "Wallet name" to "ವಾಲೆಟ್ ಹೆಸರು",
    "Wallet updated" to "ವಾಲೆಟ್ ನವೀಕರಿಸಲಾಗಿದೆ",
    "Weekly" to "ವಾರದ",
    "Welcome to Wallet Manager" to "ವಾಲೆಟ್ ಮ್ಯಾನೇಜರ್‌ಗೆ ಸ್ವಾಗತ",
    "Where your money goes" to "ನಿಮ್ಮ ಹಣ ಎಲ್ಲಿಗೆ ಹೋಗುತ್ತದೆ",
    "Yearly" to "ವಾರ್ಷಿಕ",
    "Yesterday" to "ನಿನ್ನೆ",
    "You give money that should be returned." to "ನೀವು ಹಿಂತಿರುಗಿಸಬೇಕಾದ ಹಣವನ್ನು ನೀಡುತ್ತೀರಿ.",
    "You pay back money you borrowed." to "ನೀವು ಸಾಲ ತೆಗೆದುಕೊಂಡ ಹಣವನ್ನು ಹಿಂತಿರುಗಿಸುತ್ತೀರಿ.",
    "You receive back money you lent." to "ನೀವು ಸಾಲ ಕೊಟ್ಟ ಹಣವನ್ನು ಹಿಂತಿರುಗಿ ಪಡೆಯುತ್ತೀರಿ.",
    "You receive money and owe it back." to "ನೀವು ಹಣವನ್ನು ಪಡೆಯುತ್ತೀರಿ ಮತ್ತು ಅದನ್ನು ಹಿಂತಿರುಗಿಸಬೇಕು.",
    "Your data is stored locally on this device." to "ನಿಮ್ಮ ಡೇಟಾವನ್ನು ಈ ಸಾಧನದಲ್ಲಿ ಸ್ಥಳೀಯವಾಗಿ ಸಂಗ್ರಹಿಸಲಾಗಿದೆ.",
    "Your money at a glance" to "ಒಂದು ನೋಟದಲ್ಲಿ ನಿಮ್ಮ ಹಣ",
    "Zoom" to "ಜೂಮ್",
    "Text size" to "ಪಠ್ಯ ಗಾತ್ರ",
    "Display size (DPI)" to "ಪ್ರದರ್ಶನ ಗಾತ್ರ (DPI)",
    "Display size" to "ಪ್ರದರ್ಶನ ಗಾತ್ರ",
    "Small" to "ಸಣ್ಣ",
    "Default" to "ಡೀಫಾಲ್ಟ್",
    "Large" to "ದೊಡ್ಡ",
    "Extra Large" to "ಅತಿ ದೊಡ್ಡ",
) }

private val MARATHI_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "बद्दल",
    "Add" to "जोडा",
    "Add category" to "श्रेणी जोडा",
    "Add icon from gallery" to "गॅलरीतून चिन्ह जोडा",
    "Add subcategory" to "उपश्रेणी जोडा",
    "Add transaction" to "व्यवहार जोडा",
    "Add your first income or expense to get started." to "सुरू करण्यासाठी तुमचे पहिले उत्पन्न किंवा खर्च जोडा.",
    "All persons" to "सर्व व्यक्ती",
    "All time" to "सर्व काळ",
    "All transactions" to "सर्व व्यवहार",
    "All wallets cleared" to "सर्व वॉलेट साफ केले",
    "APPEARANCE" to "देखावा",
    "Apartment" to "अपार्टमेंट",
    "Arabic" to "अरबी",
    "Avatar background color" to "अवतार पार्श्वभूमी रंग",
    "Back" to "मागे",
    "BACK UP NOW" to "आता बॅकअप करा",
    "BACK UP TO GOOGLE DRIVE" to "GOOGLE DRIVE वर बॅकअप करा",
    "AUTO BACKUP" to "ऑटो बॅकअप",
    "Back up to Drive automatically when you leave the app." to "अ‍ॅप सोडताना Drive वर आपोआप बॅकअप करा.",
    "Back up app data to your Google Account" to "अ‍ॅप डेटा तुमच्या Google खात्यात बॅकअप करा",
    "BACKUP" to "बॅकअप",
    "Backup and restore the full database, including icons and avatars" to "चिन्हे आणि अवतारांसह संपूर्ण डेटाबेस बॅकअप आणि पुनर्संचयित करा",
    "BACKUP DB" to "DB बॅकअप",
    "Backup failed" to "बॅकअप अयशस्वी",
    "Bengali" to "बंगाली",
    "Bills" to "बिले",
    "Books" to "पुस्तके",
    "Bonus" to "बोनस",
    "Borrow" to "उधार घ्या",
    "Business" to "व्यवसाय",
    "CATEGORY MANAGEMENT" to "श्रेणी व्यवस्थापन",
    "Category" to "श्रेणी",
    "Category name" to "श्रेणीचे नाव",
    "Calendar" to "कॅलेंडर",
    "Cancel" to "रद्द करा",
    "Cashback" to "कॅशबॅक",
    "Choose a category." to "श्रेणी निवडा.",
    "Choose your preferred language." to "तुमची पसंतीची भाषा निवडा.",
    "Choose the Google account used for backup and restore." to "बॅकअप आणि पुनर्संचयनासाठी वापरलेले Google खाते निवडा.",
    "CLEAR ALL WALLETS" to "सर्व वॉलेट साफ करा",
    "CLEAR DATA" to "डेटा साफ करा",
    "CLEAR TRANSACTION DATA" to "व्यवहार डेटा साफ करा",
    "Clear all" to "सर्व साफ करा",
    "Clear all wallets?" to "सर्व वॉलेट साफ करायचे?",
    "Clear data" to "डेटा साफ करा",
    "Clear transaction data" to "व्यवहार डेटा साफ करा",
    "Clear transactions or remove all wallets" to "व्यवहार साफ करा किंवा सर्व वॉलेट काढा",
    "Close" to "बंद करा",
    "Clothes" to "कपडे",
    "Coffee" to "कॉफी",
    "Collect" to "गोळा करा",
    "Consulting" to "सल्लामसलत",
    "Contact No. (optional)" to "संपर्क क्र. (पर्यायी)",
    "Courses" to "अभ्यासक्रम",
    "Create" to "तयार करा",
    "Create a new income or expense category" to "नवीन उत्पन्न किंवा खर्च श्रेणी तयार करा",
    "Create a wallet first." to "आधी वॉलेट तयार करा.",
    "Create category" to "श्रेणी तयार करा",
    "Create subcategory" to "उपश्रेणी तयार करा",
    "Create wallet" to "वॉलेट तयार करा",
    "Create your first wallet" to "तुमचे पहिले वॉलेट तयार करा",
    "Crop icon" to "चिन्ह क्रॉप करा",
    "Crypto" to "क्रिप्टो",
    "Chinese" to "चीनी",
    "CSV exported" to "CSV निर्यात केले",
    "Currency" to "चलन",
    "Daily" to "दैनिक",
    "Dark" to "गडद",
    "Database backup saved" to "डेटाबेस बॅकअप जतन केला",
    "Database restored" to "डेटाबेस पुनर्संचयित केला",
    "Date" to "तारीख",
    "Date & time" to "तारीख आणि वेळ",
    "Debt" to "कर्ज",
    "Debts" to "कर्जे",
    "Debt transaction" to "कर्ज व्यवहार",
    "DEFAULT CURRENCY" to "डीफॉल्ट चलन",
    "Delete" to "हटवा",
    "Delete debt" to "कर्ज हटवा",
    "Delete wallet" to "वॉलेट हटवा",
    "Delete wallet?" to "वॉलेट हटवायचे?",
    "Description (required)" to "वर्णन (आवश्यक)",
    "Description is required." to "वर्णन आवश्यक आहे.",
    "Destination amount" to "गंतव्य रक्कम",
    "Dividends" to "लाभांश",
    "Doctor" to "डॉक्टर",
    "Do you want to close Wallet Manager?" to "तुम्हाला Wallet Manager बंद करायचे आहे का?",
    "Dutch" to "डच",
    "Edit" to "संपादित करा",
    "Edit category" to "श्रेणी संपादित करा",
    "Edit debt" to "कर्ज संपादित करा",
    "Edit subcategory" to "उपश्रेणी संपादित करा",
    "Edit transaction" to "व्यवहार संपादित करा",
    "Edit wallet" to "वॉलेट संपादित करा",
    "Education" to "शिक्षण",
    "Electricity" to "वीज",
    "Electronics" to "इलेक्ट्रॉनिक्स",
    "English" to "इंग्रजी",
    "Enter a name." to "नाव प्रविष्ट करा.",
    "Enter a valid amount greater than 0." to "0 पेक्षा जास्त वैध रक्कम प्रविष्ट करा.",
    "Enter a valid amount." to "वैध रक्कम प्रविष्ट करा.",
    "Enter a valid exchange rate." to "वैध विनिमय दर प्रविष्ट करा.",
    "Enter a valid starting balance." to "वैध सुरुवातीची शिल्लक प्रविष्ट करा.",
    "Enter a wallet name." to "वॉलेटचे नाव प्रविष्ट करा.",
    "Entertainment" to "मनोरंजन",
    "Excel exported" to "Excel निर्यात केले",
    "Exchange rate" to "विनिमय दर",
    "Exit" to "बाहेर पडा",
    "Exit app?" to "अ‍ॅपमधून बाहेर पडायचे?",
    "Expense" to "खर्च",
    "Expense added" to "खर्च जोडला",
    "EXPENSE CATEGORIES" to "खर्च श्रेणी",
    "Expenses" to "खर्च",
    "Export" to "निर्यात",
    "EXPORT CSV" to "CSV निर्यात",
    "EXPORT EXCEL" to "EXCEL निर्यात",
    "Export failed" to "निर्यात अयशस्वी",
    "Export transactions to Excel or CSV" to "व्यवहार Excel किंवा CSV मध्ये निर्यात करा",
    "Family" to "कुटुंब",
    "Fees" to "शुल्क",
    "Fitness" to "फिटनेस",
    "Fixed" to "स्थिर",
    "Food" to "अन्न",
    "Forest Green" to "वन हिरवा",
    "Freelance" to "फ्रीलान्स",
    "French" to "फ्रेंच",
    "Friends" to "मित्र",
    "From wallet" to "वॉलेटमधून",
    "Fuel" to "इंधन",
    "Games" to "खेळ",
    "German" to "जर्मन",
    "Gift" to "भेटवस्तू",
    "Google account linked" to "Google खाते लिंक केले",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Google बॅकअप",
    "Google backup requested" to "Google बॅकअपची विनंती केली",
    "Google backup saved" to "Google बॅकअप जतन केला",
    "Google restore finished" to "Google पुनर्संचयन पूर्ण झाले",
    "Google Drive Backup" to "Google Drive बॅकअप",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive स्थापित नाही. Play Store वर पुनर्निर्देशित करत आहे...",
    "Linked Google Account" to "लिंक केलेले Google खाते",
    "Auto Backup to Google Drive" to "Google Drive वर ऑटो बॅकअप",
    "Back up app data automatically when leaving the app." to "अ‍ॅप सोडताना अ‍ॅप डेटा आपोआप बॅकअप करा.",
    "Choose from Device Accounts" to "डिव्हाइस खात्यांमधून निवडा",
    "Link Account" to "खाते लिंक करा",
    "OR RESTORE YOUR DATA" to "किंवा तुमचा डेटा पुनर्संचयित करा",
    "Restore from Local Backup" to "स्थानिक बॅकअपमधून पुनर्संचयित करा",
    "Restore from Google Drive" to "Google Drive मधून पुनर्संचयित करा",
    "Change" to "बदला",
    "Unlink" to "अनलिंक करा",
    "Link" to "लिंक",
    "Last backup" to "शेवटचा बॅकअप",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "तुमच्याकडे अजून वॉलेट नाहीत. तुमचे पहिले वॉलेट तयार करा किंवा बॅकअपमधून डेटा पुनर्संचयित करा.",
    "Greek" to "ग्रीक",
    "Groceries" to "किराणा",
    "Health" to "आरोग्य",
    "Hebrew" to "हिब्रू",
    "Hindi" to "हिंदी",
    "Home" to "घर",
    "Household" to "घरगुती",
    "In" to "आत",
    "INCOME & EXPENSE" to "उत्पन्न आणि खर्च",
    "INCOME CATEGORIES" to "उत्पन्न श्रेणी",
    "Income" to "उत्पन्न",
    "Income added" to "उत्पन्न जोडले",
    "Interest" to "व्याज",
    "Internet" to "इंटरनेट",
    "Investment" to "गुंतवणूक",
    "Italian" to "इटालियन",
    "Japanese" to "जपानी",
    "Korean" to "कोरियन",
    "LANGUAGE" to "भाषा",
    "Last 6 months" to "मागील 6 महिने",
    "Lend" to "उधार द्या",
    "Light" to "हलका",
    "LOCAL" to "स्थानिक",
    "Link a Google account first" to "आधी Google खाते लिंक करा",
    "LINK GOOGLE ACCOUNT" to "GOOGLE खाते लिंक करा",
    "Local backup" to "स्थानिक बॅकअप",
    "Maintenance" to "देखभाल",
    "Malay" to "मलय",
    "Midnight" to "मध्यरात्र",
    "Misc" to "इतर",
    "Monthly" to "मासिक",
    "Monthly pay" to "मासिक पगार",
    "Monthly view" to "मासिक दृश्य",
    "Movies" to "चित्रपट",
    "NET AMOUNT" to "निव्वळ रक्कम",
    "New categories can have subcategories too." to "नवीन श्रेणींमध्ये उपश्रेणी देखील असू शकतात.",
    "New category" to "नवीन श्रेणी",
    "New subcategory" to "नवीन उपश्रेणी",
    "Next month" to "पुढील महिना",
    "No activity yet." to "अजून क्रियाकलाप नाही.",
    "No categories yet." to "अजून श्रेणी नाहीत.",
    "No data yet. Add transactions to see statistics." to "अजून डेटा नाही. आकडेवारी पाहण्यासाठी व्यवहार जोडा.",
    "No debt transactions for this filter." to "या फिल्टरसाठी कर्ज व्यवहार नाहीत.",
    "No subcategories" to "उपश्रेणी नाहीत",
    "No subcategories yet" to "अजून उपश्रेणी नाहीत",
    "No subcategories yet." to "अजून उपश्रेणी नाहीत.",
    "No subcategory" to "उपश्रेणी नाही",
    "no conversion needed" to "रूपांतरण आवश्यक नाही",
    "No Google account linked" to "Google खाते लिंक केलेले नाही",
    "No Google account on this device" to "या डिव्हाइसवर Google खाते नाही",
    "No transactions on this day." to "या दिवशी व्यवहार नाहीत.",
    "No transactions yet" to "अजून व्यवहार नाहीत",
    "No wallets available." to "वॉलेट उपलब्ध नाहीत.",
    "No wallets yet." to "अजून वॉलेट नाहीत.",
    "Note" to "टीप",
    "Ocean Blue" to "समुद्री निळा",
    "Orange Pop" to "नारंगी",
    "Other" to "इतर",
    "Other income" to "इतर उत्पन्न",
    "Out" to "बाहेर",
    "OVERVIEW" to "आढावा",
    "Overtime" to "ओव्हरटाइम",
    "OWE & OWED TO YOU" to "तुमचे देणे आणि येणे",
    "Person" to "व्यक्ती",
    "Pharmacy" to "फार्मसी",
    "Phone" to "फोन",
    "Pick an emoji or add one from your gallery" to "इमोजी निवडा किंवा गॅलरीतून जोडा",
    "Native Place (required)" to "मूळ गाव (आवश्यक)",
    "Native Place is required." to "मूळ गाव आवश्यक आहे.",
    "Polish" to "पोलिश",
    "Portuguese" to "पोर्तुगीज",
    "Preferences" to "प्राधान्ये",
    "Previous month" to "मागील महिना",
    "Projects" to "प्रकल्प",
    "Public transit" to "सार्वजनिक वाहतूक",
    "Purple Haze" to "जांभळा",
    "Recent activity" to "अलीकडील क्रियाकलाप",
    "Record only (no link)" to "फक्त नोंद (लिंक नाही)",
    "Refund" to "परतावा",
    "Request a backup of your data to Google Drive." to "तुमच्या डेटाचा Google Drive वर बॅकअपची विनंती करा.",
    "Save the backup file to Google Drive for your linked account." to "लिंक केलेल्या खात्यासाठी बॅकअप फाइल Google Drive वर जतन करा.",
    "Choose a backup file from Google Drive to restore your data." to "तुमचा डेटा पुनर्संचयित करण्यासाठी Google Drive मधून बॅकअप फाइल निवडा.",
    "Select Google Drive as the location to link this backup to your Google Account." to "हा बॅकअप तुमच्या Google खात्याशी लिंक करण्यासाठी Google Drive स्थान निवडा.",
    "Request a restore of your data from Google Drive." to "Google Drive मधून तुमच्या डेटाच्या पुनर्संचयनाची विनंती करा.",
    "Removes every wallet, transaction and debt. This cannot be undone." to "प्रत्येक वॉलेट, व्यवहार आणि कर्ज काढते. हे पूर्ववत करता येत नाही.",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "सध्याच्या वॉलेटचे व्यवहार आणि सर्व कर्जे काढते. वॉलेट ठेवले जातात.",
    "Rent" to "भाडे",
    "Repay" to "परत करा",
    "Replace current data with a previously saved database." to "सध्याचा डेटा पूर्वी जतन केलेल्या डेटाबेसने बदला.",
    "Restaurant" to "रेस्टॉरंट",
    "RESTORE DB" to "DB पुनर्संचयित करा",
    "RESTORE FROM GOOGLE" to "GOOGLE मधून पुनर्संचयित करा",
    "RESTORE FROM GOOGLE DRIVE" to "GOOGLE DRIVE मधून पुनर्संचयित करा",
    "Restore from Google" to "Google मधून पुनर्संचयित करा",
    "Restore failed" to "पुनर्संचयन अयशस्वी",
    "Rose Pink" to "गुलाबी",
    "Royalties" to "रॉयल्टी",
    "Russian" to "रशियन",
    "Salary" to "पगार",
    "Sales" to "विक्री",
    "Same currency" to "समान चलन",
    "Same currency · no conversion needed" to "समान चलन · रूपांतरण आवश्यक नाही",
    "Save" to "जतन करा",
    "Save the whole app database and all images to a file." to "संपूर्ण अ‍ॅप डेटाबेस आणि सर्व प्रतिमा फाइलमध्ये जतन करा.",
    "Scroll for more" to "अधिकासाठी स्क्रोल करा",
    "See all" to "सर्व पहा",
    "Select category" to "श्रेणी निवडा",
    "Select language" to "भाषा निवडा",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "ज्या वॉलेटचे व्यवहार आणि कर्जे हटवले जातील ते निवडा. वॉलेट ठेवले जाईल.",
    "Select wallet" to "वॉलेट निवडा",
    "Services" to "सेवा",
    "Settings" to "सेटिंग्ज",
    "Shopping" to "खरेदी",
    "Snacks" to "स्नॅक्स",
    "Spanish" to "स्पॅनिश",
    "Starting balance" to "सुरुवातीची शिल्लक",
    "STATISTICS" to "आकडेवारी",
    "Streaming" to "स्ट्रीमिंग",
    "Subcategories" to "उपश्रेणी",
    "Subcategory" to "उपश्रेणी",
    "Subcategory icon" to "उपश्रेणी चिन्ह",
    "Subcategory name" to "उपश्रेणीचे नाव",
    "Supermarket" to "सुपरमार्केट",
    "Swedish" to "स्वीडिश",
    "System default" to "सिस्टम डीफॉल्ट",
    "Tamil" to "तमिळ",
    "Taxi" to "टॅक्सी",
    "Thai" to "थाई",
    "That name already exists." to "ते नाव आधीच अस्तित्वात आहे.",
    "That subcategory already exists." to "ती उपश्रेणी आधीच अस्तित्वात आहे.",
    "Theme" to "थीम",
    "Theme for the app." to "अ‍ॅपसाठी थीम.",
    "This month" to "हा महिना",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "हे सर्व वॉलेट, त्यांचे व्यवहार आणि सर्व कर्जे कायमचे हटवते. हे पूर्ववत करता येत नाही.",
    "This week" to "हा आठवडा",
    "This year" to "हे वर्ष",
    "To wallet" to "वॉलेटमध्ये",
    "Today" to "आज",
    "Top categories" to "शीर्ष श्रेणी",
    "TOTAL INCOME" to "एकूण उत्पन्न",
    "TOTAL SPENT" to "एकूण खर्च",
    "Transaction added" to "व्यवहार जोडला",
    "Transaction data cleared" to "व्यवहार डेटा साफ केला",
    "Transaction updated" to "व्यवहार अद्यतनित केला",
    "Transactions" to "व्यवहार",
    "Transfer" to "हस्तांतरण",
    "Transfer added" to "हस्तांतरण जोडले",
    "Transport" to "वाहतूक",
    "Tuition" to "शिकवणी",
    "Turkish" to "तुर्की",
    "Type" to "प्रकार",
    "Ukrainian" to "युक्रेनियन",
    "Urdu" to "उर्दू",
    "Use" to "वापरा",
    "Use value" to "मूल्य वापरा",
    "Used for new wallets unless you pick another currency." to "दुसरे चलन निवडल्याशिवाय नवीन वॉलेटसाठी वापरले जाते.",
    "Utilities" to "उपयुक्तता",
    "Vegetables" to "भाज्या",
    "Version" to "आवृत्ती",
    "Vietnamese" to "व्हिएतनामी",
    "Wallet" to "वॉलेट",
    "Wallet avatar" to "वॉलेट अवतार",
    "Wallet created" to "वॉलेट तयार केले",
    "Wallet deleted" to "वॉलेट हटवले",
    "WALLET MANAGEMENT" to "वॉलेट व्यवस्थापन",
    "Wallet Manager" to "वॉलेट मॅनेजर",
    "Wallet name" to "वॉलेटचे नाव",
    "Wallet updated" to "वॉलेट अद्यतनित केले",
    "Weekly" to "साप्ताहिक",
    "Welcome to Wallet Manager" to "वॉलेट मॅनेजरमध्ये स्वागत आहे",
    "Where your money goes" to "तुमचे पैसे कुठे जातात",
    "Yearly" to "वार्षिक",
    "Yesterday" to "काल",
    "You give money that should be returned." to "तुम्ही परत मिळावे असे पैसे देता.",
    "You pay back money you borrowed." to "तुम्ही घेतलेले उधार पैसे परत करता.",
    "You receive back money you lent." to "तुम्ही दिलेले उधार पैसे परत मिळतात.",
    "You receive money and owe it back." to "तुम्हाला पैसे मिळतात आणि ते परत द्यावे लागतात.",
    "Your data is stored locally on this device." to "तुमचा डेटा या डिव्हाइसवर स्थानिकरित्या संग्रहित आहे.",
    "Your money at a glance" to "एका दृष्टीक्षेपात तुमचे पैसे",
    "Zoom" to "झूम",
    "Text size" to "मजकूर आकार",
    "Display size (DPI)" to "डिस्प्ले आकार (DPI)",
    "Display size" to "डिस्प्ले आकार",
    "Small" to "लहान",
    "Default" to "डीफॉल्ट",
    "Large" to "मोठा",
    "Extra Large" to "अतिमोठा",
) }

private val BENGALI_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "সম্পর্কে",
    "Add" to "যোগ করুন",
    "Add category" to "বিভাগ যোগ করুন",
    "Add icon from gallery" to "গ্যালারি থেকে আইকন যোগ করুন",
    "Add subcategory" to "উপবিভাগ যোগ করুন",
    "Add transaction" to "লেনদেন যোগ করুন",
    "Add your first income or expense to get started." to "শুরু করতে আপনার প্রথম আয় বা ব্যয় যোগ করুন।",
    "All persons" to "সব ব্যক্তি",
    "All time" to "সব সময়",
    "All transactions" to "সব লেনদেন",
    "All wallets cleared" to "সব ওয়ালেট মুছে ফেলা হয়েছে",
    "APPEARANCE" to "চেহারা",
    "Apartment" to "অ্যাপার্টমেন্ট",
    "Arabic" to "আরবি",
    "Avatar background color" to "অবতার পটভূমির রং",
    "Back" to "পিছনে",
    "BACK UP NOW" to "এখনই ব্যাকআপ করুন",
    "BACK UP TO GOOGLE DRIVE" to "GOOGLE DRIVE-এ ব্যাকআপ করুন",
    "AUTO BACKUP" to "স্বয়ংক্রিয় ব্যাকআপ",
    "Back up to Drive automatically when you leave the app." to "অ্যাপ ছেড়ে গেলে স্বয়ংক্রিয়ভাবে Drive-এ ব্যাকআপ করুন।",
    "Back up app data to your Google Account" to "আপনার Google অ্যাকাউন্টে অ্যাপ ডেটা ব্যাকআপ করুন",
    "BACKUP" to "ব্যাকআপ",
    "Backup and restore the full database, including icons and avatars" to "আইকন এবং অবতার সহ সম্পূর্ণ ডাটাবেস ব্যাকআপ ও পুনরুদ্ধার করুন",
    "BACKUP DB" to "DB ব্যাকআপ",
    "Backup failed" to "ব্যাকআপ ব্যর্থ",
    "Bengali" to "বাংলা",
    "Bills" to "বিল",
    "Books" to "বই",
    "Bonus" to "বোনাস",
    "Borrow" to "ধার নিন",
    "Business" to "ব্যবসা",
    "CATEGORY MANAGEMENT" to "বিভাগ ব্যবস্থাপনা",
    "Category" to "বিভাগ",
    "Category name" to "বিভাগের নাম",
    "Calendar" to "ক্যালেন্ডার",
    "Cancel" to "বাতিল",
    "Cashback" to "ক্যাশব্যাক",
    "Choose a category." to "একটি বিভাগ নির্বাচন করুন।",
    "Choose your preferred language." to "আপনার পছন্দের ভাষা নির্বাচন করুন।",
    "Choose the Google account used for backup and restore." to "ব্যাকআপ ও পুনরুদ্ধারের জন্য Google অ্যাকাউন্ট নির্বাচন করুন।",
    "CLEAR ALL WALLETS" to "সব ওয়ালেট মুছুন",
    "CLEAR DATA" to "ডেটা মুছুন",
    "CLEAR TRANSACTION DATA" to "লেনদেনের ডেটা মুছুন",
    "Clear all" to "সব মুছুন",
    "Clear all wallets?" to "সব ওয়ালেট মুছবেন?",
    "Clear data" to "ডেটা মুছুন",
    "Clear transaction data" to "লেনদেনের ডেটা মুছুন",
    "Clear transactions or remove all wallets" to "লেনদেন মুছুন বা সব ওয়ালেট সরান",
    "Close" to "বন্ধ করুন",
    "Clothes" to "কাপড়",
    "Coffee" to "কফি",
    "Collect" to "সংগ্রহ করুন",
    "Consulting" to "পরামর্শ",
    "Contact No. (optional)" to "যোগাযোগ নম্বর (ঐচ্ছিক)",
    "Courses" to "কোর্স",
    "Create" to "তৈরি করুন",
    "Create a new income or expense category" to "নতুন আয় বা ব্যয়ের বিভাগ তৈরি করুন",
    "Create a wallet first." to "আগে একটি ওয়ালেট তৈরি করুন।",
    "Create category" to "বিভাগ তৈরি করুন",
    "Create subcategory" to "উপবিভাগ তৈরি করুন",
    "Create wallet" to "ওয়ালেট তৈরি করুন",
    "Create your first wallet" to "আপনার প্রথম ওয়ালেট তৈরি করুন",
    "Crop icon" to "আইকন ক্রপ করুন",
    "Crypto" to "ক্রিপ্টো",
    "Chinese" to "চীনা",
    "CSV exported" to "CSV রপ্তানি হয়েছে",
    "Currency" to "মুদ্রা",
    "Daily" to "দৈনিক",
    "Dark" to "ডার্ক",
    "Database backup saved" to "ডাটাবেস ব্যাকআপ সংরক্ষিত",
    "Database restored" to "ডাটাবেস পুনরুদ্ধার হয়েছে",
    "Date" to "তারিখ",
    "Date & time" to "তারিখ ও সময়",
    "Debt" to "ঋণ",
    "Debts" to "ঋণসমূহ",
    "Debt transaction" to "ঋণ লেনদেন",
    "DEFAULT CURRENCY" to "ডিফল্ট মুদ্রা",
    "Delete" to "মুছুন",
    "Delete debt" to "ঋণ মুছুন",
    "Delete wallet" to "ওয়ালেট মুছুন",
    "Delete wallet?" to "ওয়ালেট মুছবেন?",
    "Description (required)" to "বিবরণ (আবশ্যক)",
    "Description is required." to "বিবরণ আবশ্যক।",
    "Destination amount" to "গন্তব্য পরিমাণ",
    "Dividends" to "লভ্যাংশ",
    "Doctor" to "ডাক্তার",
    "Do you want to close Wallet Manager?" to "আপনি কি Wallet Manager বন্ধ করতে চান?",
    "Dutch" to "ডাচ",
    "Edit" to "সম্পাদনা",
    "Edit category" to "বিভাগ সম্পাদনা",
    "Edit debt" to "ঋণ সম্পাদনা",
    "Edit subcategory" to "উপবিভাগ সম্পাদনা",
    "Edit transaction" to "লেনদেন সম্পাদনা",
    "Edit wallet" to "ওয়ালেট সম্পাদনা",
    "Education" to "শিক্ষা",
    "Electricity" to "বিদ্যুৎ",
    "Electronics" to "ইলেকট্রনিক্স",
    "English" to "ইংরেজি",
    "Enter a name." to "একটি নাম লিখুন।",
    "Enter a valid amount greater than 0." to "0-এর বেশি একটি বৈধ পরিমাণ লিখুন।",
    "Enter a valid amount." to "একটি বৈধ পরিমাণ লিখুন।",
    "Enter a valid exchange rate." to "একটি বৈধ বিনিময় হার লিখুন।",
    "Enter a valid starting balance." to "একটি বৈধ প্রারম্ভিক ব্যালেন্স লিখুন।",
    "Enter a wallet name." to "ওয়ালেটের নাম লিখুন।",
    "Entertainment" to "বিনোদন",
    "Excel exported" to "Excel রপ্তানি হয়েছে",
    "Exchange rate" to "বিনিময় হার",
    "Exit" to "প্রস্থান",
    "Exit app?" to "অ্যাপ থেকে বের হবেন?",
    "Expense" to "ব্যয়",
    "Expense added" to "ব্যয় যোগ হয়েছে",
    "EXPENSE CATEGORIES" to "ব্যয়ের বিভাগ",
    "Expenses" to "ব্যয়সমূহ",
    "Export" to "রপ্তানি",
    "EXPORT CSV" to "CSV রপ্তানি",
    "EXPORT EXCEL" to "EXCEL রপ্তানি",
    "Export failed" to "রপ্তানি ব্যর্থ",
    "Export transactions to Excel or CSV" to "লেনদেন Excel বা CSV তে রপ্তানি করুন",
    "Family" to "পরিবার",
    "Fees" to "ফি",
    "Fitness" to "ফিটনেস",
    "Fixed" to "স্থির",
    "Food" to "খাবার",
    "Forest Green" to "বন সবুজ",
    "Freelance" to "ফ্রিল্যান্স",
    "French" to "ফরাসি",
    "Friends" to "বন্ধু",
    "From wallet" to "ওয়ালেট থেকে",
    "Fuel" to "জ্বালানি",
    "Games" to "গেমস",
    "German" to "জার্মান",
    "Gift" to "উপহার",
    "Google account linked" to "Google অ্যাকাউন্ট লিঙ্ক করা হয়েছে",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Google ব্যাকআপ",
    "Google backup requested" to "Google ব্যাকআপের অনুরোধ করা হয়েছে",
    "Google backup saved" to "Google ব্যাকআপ সংরক্ষিত",
    "Google restore finished" to "Google পুনরুদ্ধার সম্পন্ন",
    "Google Drive Backup" to "Google Drive ব্যাকআপ",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive ইনস্টল নেই। Play Store-এ নিয়ে যাওয়া হচ্ছে...",
    "Linked Google Account" to "লিঙ্ক করা Google অ্যাকাউন্ট",
    "Auto Backup to Google Drive" to "Google Drive-এ স্বয়ংক্রিয় ব্যাকআপ",
    "Back up app data automatically when leaving the app." to "অ্যাপ ছাড়ার সময় স্বয়ংক্রিয়ভাবে ডেটা ব্যাকআপ করুন।",
    "Choose from Device Accounts" to "ডিভাইস অ্যাকাউন্ট থেকে বেছে নিন",
    "Link Account" to "অ্যাকাউন্ট লিঙ্ক করুন",
    "OR RESTORE YOUR DATA" to "অথবা আপনার ডেটা পুনরুদ্ধার করুন",
    "Restore from Local Backup" to "স্থানীয় ব্যাকআপ থেকে পুনরুদ্ধার",
    "Restore from Google Drive" to "Google Drive থেকে পুনরুদ্ধার",
    "Change" to "পরিবর্তন",
    "Unlink" to "আনলিঙ্ক",
    "Link" to "লিঙ্ক",
    "Last backup" to "শেষ ব্যাকআপ",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "আপনার এখনো কোনো ওয়ালেট নেই। আপনার প্রথম ওয়ালেট তৈরি করুন বা ব্যাকআপ থেকে ডেটা পুনরুদ্ধার করুন।",
    "Greek" to "গ্রিক",
    "Groceries" to "মুদি",
    "Health" to "স্বাস্থ্য",
    "Hebrew" to "হিব্রু",
    "Hindi" to "হিন্দি",
    "Home" to "বাড়ি",
    "Household" to "গৃহস্থালি",
    "In" to "ভিতরে",
    "INCOME & EXPENSE" to "আয় ও ব্যয়",
    "INCOME CATEGORIES" to "আয়ের বিভাগ",
    "Income" to "আয়",
    "Income added" to "আয় যোগ হয়েছে",
    "Interest" to "সুদ",
    "Internet" to "ইন্টারনেট",
    "Investment" to "বিনিয়োগ",
    "Italian" to "ইতালীয়",
    "Japanese" to "জাপানি",
    "Korean" to "কোরিয়ান",
    "LANGUAGE" to "ভাষা",
    "Last 6 months" to "গত ৬ মাস",
    "Lend" to "ধার দিন",
    "Light" to "লাইট",
    "LOCAL" to "স্থানীয়",
    "Link a Google account first" to "আগে একটি Google অ্যাকাউন্ট লিঙ্ক করুন",
    "LINK GOOGLE ACCOUNT" to "GOOGLE অ্যাকাউন্ট লিঙ্ক করুন",
    "Local backup" to "স্থানীয় ব্যাকআপ",
    "Maintenance" to "রক্ষণাবেক্ষণ",
    "Malay" to "মালয়",
    "Midnight" to "মধ্যরাত",
    "Misc" to "বিবিধ",
    "Monthly" to "মাসিক",
    "Monthly pay" to "মাসিক বেতন",
    "Monthly view" to "মাসিক দৃশ্য",
    "Movies" to "সিনেমা",
    "NET AMOUNT" to "নিট পরিমাণ",
    "New categories can have subcategories too." to "নতুন বিভাগেও উপবিভাগ থাকতে পারে।",
    "New category" to "নতুন বিভাগ",
    "New subcategory" to "নতুন উপবিভাগ",
    "Next month" to "পরের মাস",
    "No activity yet." to "এখনো কোনো কার্যকলাপ নেই।",
    "No categories yet." to "এখনো কোনো বিভাগ নেই।",
    "No data yet. Add transactions to see statistics." to "এখনো ডেটা নেই। পরিসংখ্যান দেখতে লেনদেন যোগ করুন।",
    "No debt transactions for this filter." to "এই ফিল্টারের জন্য কোনো ঋণ লেনদেন নেই।",
    "No subcategories" to "কোনো উপবিভাগ নেই",
    "No subcategories yet" to "এখনো কোনো উপবিভাগ নেই",
    "No subcategories yet." to "এখনো কোনো উপবিভাগ নেই।",
    "No subcategory" to "কোনো উপবিভাগ নেই",
    "no conversion needed" to "রূপান্তর প্রয়োজন নেই",
    "No Google account linked" to "কোনো Google অ্যাকাউন্ট লিঙ্ক নেই",
    "No Google account on this device" to "এই ডিভাইসে কোনো Google অ্যাকাউন্ট নেই",
    "No transactions on this day." to "এই দিনে কোনো লেনদেন নেই।",
    "No transactions yet" to "এখনো কোনো লেনদেন নেই",
    "No wallets available." to "কোনো ওয়ালেট উপলব্ধ নেই।",
    "No wallets yet." to "এখনো কোনো ওয়ালেট নেই।",
    "Note" to "নোট",
    "Ocean Blue" to "সমুদ্র নীল",
    "Orange Pop" to "কমলা",
    "Other" to "অন্যান্য",
    "Other income" to "অন্যান্য আয়",
    "Out" to "বাইরে",
    "OVERVIEW" to "সংক্ষিপ্ত বিবরণ",
    "Overtime" to "ওভারটাইম",
    "OWE & OWED TO YOU" to "আপনার দেনা ও পাওনা",
    "Person" to "ব্যক্তি",
    "Pharmacy" to "ফার্মেসি",
    "Phone" to "ফোন",
    "Pick an emoji or add one from your gallery" to "একটি ইমোজি বেছে নিন বা গ্যালারি থেকে যোগ করুন",
    "Native Place (required)" to "জন্মস্থান (আবশ্যক)",
    "Native Place is required." to "জন্মস্থান আবশ্যক।",
    "Polish" to "পোলিশ",
    "Portuguese" to "পর্তুগিজ",
    "Preferences" to "পছন্দসমূহ",
    "Previous month" to "আগের মাস",
    "Projects" to "প্রকল্প",
    "Public transit" to "গণপরিবহন",
    "Purple Haze" to "বেগুনি",
    "Recent activity" to "সাম্প্রতিক কার্যকলাপ",
    "Record only (no link)" to "শুধু রেকর্ড (লিঙ্ক নেই)",
    "Refund" to "ফেরত",
    "Request a backup of your data to Google Drive." to "Google Drive-এ আপনার ডেটার ব্যাকআপ অনুরোধ করুন।",
    "Save the backup file to Google Drive for your linked account." to "লিঙ্ক করা অ্যাকাউন্টের জন্য ব্যাকআপ ফাইল Google Drive-এ সংরক্ষণ করুন।",
    "Choose a backup file from Google Drive to restore your data." to "আপনার ডেটা পুনরুদ্ধার করতে Google Drive থেকে ব্যাকআপ ফাইল নির্বাচন করুন।",
    "Select Google Drive as the location to link this backup to your Google Account." to "এই ব্যাকআপ আপনার Google অ্যাকাউন্টের সাথে লিঙ্ক করতে Google Drive নির্বাচন করুন।",
    "Request a restore of your data from Google Drive." to "Google Drive থেকে আপনার ডেটা পুনরুদ্ধারের অনুরোধ করুন।",
    "Removes every wallet, transaction and debt. This cannot be undone." to "প্রতিটি ওয়ালেট, লেনদেন এবং ঋণ সরিয়ে দেয়। এটি পূর্বাবস্থায় ফেরানো যাবে না।",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "বর্তমান ওয়ালেটের লেনদেন এবং সব ঋণ সরিয়ে দেয়। ওয়ালেট রাখা হয়।",
    "Rent" to "ভাড়া",
    "Repay" to "পরিশোধ করুন",
    "Replace current data with a previously saved database." to "বর্তমান ডেটা পূর্বে সংরক্ষিত ডাটাবেস দিয়ে প্রতিস্থাপন করুন।",
    "Restaurant" to "রেস্তোরাঁ",
    "RESTORE DB" to "DB পুনরুদ্ধার",
    "RESTORE FROM GOOGLE" to "GOOGLE থেকে পুনরুদ্ধার",
    "RESTORE FROM GOOGLE DRIVE" to "GOOGLE DRIVE থেকে পুনরুদ্ধার",
    "Restore from Google" to "Google থেকে পুনরুদ্ধার",
    "Restore failed" to "পুনরুদ্ধার ব্যর্থ",
    "Rose Pink" to "গোলাপি",
    "Royalties" to "রয়্যালটি",
    "Russian" to "রুশ",
    "Salary" to "বেতন",
    "Sales" to "বিক্রয়",
    "Same currency" to "একই মুদ্রা",
    "Same currency · no conversion needed" to "একই মুদ্রা · রূপান্তর প্রয়োজন নেই",
    "Save" to "সংরক্ষণ",
    "Save the whole app database and all images to a file." to "সম্পূর্ণ অ্যাপ ডাটাবেস এবং সব ছবি একটি ফাইলে সংরক্ষণ করুন।",
    "Scroll for more" to "আরও দেখতে স্ক্রোল করুন",
    "See all" to "সব দেখুন",
    "Select category" to "বিভাগ নির্বাচন করুন",
    "Select language" to "ভাষা নির্বাচন করুন",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "যে ওয়ালেটের লেনদেন ও ঋণ মুছে ফেলা হবে তা নির্বাচন করুন। ওয়ালেটটি রাখা হবে।",
    "Select wallet" to "ওয়ালেট নির্বাচন করুন",
    "Services" to "সেবা",
    "Settings" to "সেটিংস",
    "Shopping" to "কেনাকাটা",
    "Snacks" to "স্ন্যাকস",
    "Spanish" to "স্প্যানিশ",
    "Starting balance" to "প্রারম্ভিক ব্যালেন্স",
    "STATISTICS" to "পরিসংখ্যান",
    "Streaming" to "স্ট্রিমিং",
    "Subcategories" to "উপবিভাগসমূহ",
    "Subcategory" to "উপবিভাগ",
    "Subcategory icon" to "উপবিভাগ আইকন",
    "Subcategory name" to "উপবিভাগের নাম",
    "Supermarket" to "সুপারমার্কেট",
    "Swedish" to "সুইডিশ",
    "System default" to "সিস্টেম ডিফল্ট",
    "Tamil" to "তামিল",
    "Taxi" to "ট্যাক্সি",
    "Thai" to "থাই",
    "That name already exists." to "এই নামটি ইতিমধ্যে আছে।",
    "That subcategory already exists." to "এই উপবিভাগটি ইতিমধ্যে আছে।",
    "Theme" to "থিম",
    "Theme for the app." to "অ্যাপের থিম।",
    "This month" to "এই মাস",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "এটি সব ওয়ালেট, তাদের লেনদেন এবং সব ঋণ স্থায়ীভাবে মুছে দেয়। এটি পূর্বাবস্থায় ফেরানো যাবে না।",
    "This week" to "এই সপ্তাহ",
    "This year" to "এই বছর",
    "To wallet" to "ওয়ালেটে",
    "Today" to "আজ",
    "Top categories" to "শীর্ষ বিভাগ",
    "TOTAL INCOME" to "মোট আয়",
    "TOTAL SPENT" to "মোট ব্যয়",
    "Transaction added" to "লেনদেন যোগ হয়েছে",
    "Transaction data cleared" to "লেনদেনের ডেটা মুছে ফেলা হয়েছে",
    "Transaction updated" to "লেনদেন আপডেট হয়েছে",
    "Transactions" to "লেনদেন",
    "Transfer" to "স্থানান্তর",
    "Transfer added" to "স্থানান্তর যোগ হয়েছে",
    "Transport" to "পরিবহন",
    "Tuition" to "টিউশন",
    "Turkish" to "তুর্কি",
    "Type" to "ধরন",
    "Ukrainian" to "ইউক্রেনীয়",
    "Urdu" to "উর্দু",
    "Use" to "ব্যবহার করুন",
    "Use value" to "মান ব্যবহার করুন",
    "Used for new wallets unless you pick another currency." to "অন্য মুদ্রা না বেছে নিলে নতুন ওয়ালেটের জন্য ব্যবহৃত হবে।",
    "Utilities" to "ইউটিলিটি",
    "Vegetables" to "সবজি",
    "Version" to "সংস্করণ",
    "Vietnamese" to "ভিয়েতনামী",
    "Wallet" to "ওয়ালেট",
    "Wallet avatar" to "ওয়ালেট অবতার",
    "Wallet created" to "ওয়ালেট তৈরি হয়েছে",
    "Wallet deleted" to "ওয়ালেট মুছে ফেলা হয়েছে",
    "WALLET MANAGEMENT" to "ওয়ালেট ব্যবস্থাপনা",
    "Wallet Manager" to "ওয়ালেট ম্যানেজার",
    "Wallet name" to "ওয়ালেটের নাম",
    "Wallet updated" to "ওয়ালেট আপডেট হয়েছে",
    "Weekly" to "সাপ্তাহিক",
    "Welcome to Wallet Manager" to "ওয়ালেট ম্যানেজারে স্বাগতম",
    "Where your money goes" to "আপনার টাকা কোথায় যায়",
    "Yearly" to "বার্ষিক",
    "Yesterday" to "গতকাল",
    "You give money that should be returned." to "আপনি এমন টাকা দেন যা ফেরত দেওয়া উচিত।",
    "You pay back money you borrowed." to "আপনি ধার করা টাকা ফেরত দেন।",
    "You receive back money you lent." to "আপনি ধার দেওয়া টাকা ফেরত পান।",
    "You receive money and owe it back." to "আপনি টাকা পান এবং তা ফেরত দিতে হবে।",
    "Your data is stored locally on this device." to "আপনার ডেটা এই ডিভাইসে স্থানীয়ভাবে সংরক্ষিত।",
    "Your money at a glance" to "এক নজরে আপনার টাকা",
    "Zoom" to "জুম",
    "Text size" to "টেক্সটের আকার",
    "Display size (DPI)" to "ডিসপ্লে আকার (DPI)",
    "Display size" to "ডিসপ্লে আকার",
    "Small" to "ছোট",
    "Default" to "ডিফল্ট",
    "Large" to "বড়",
    "Extra Large" to "অতিরিক্ত বড়",
) }

private val URDU_STRINGS: Map<String, String> by lazy { mapOf(
    "ABOUT" to "کے بارے میں",
    "Add" to "شامل کریں",
    "Add category" to "زمرہ شامل کریں",
    "Add icon from gallery" to "گیلری سے آئیکن شامل کریں",
    "Add subcategory" to "ذیلی زمرہ شامل کریں",
    "Add transaction" to "لین دین شامل کریں",
    "Add your first income or expense to get started." to "شروع کرنے کے لیے اپنی پہلی آمدنی یا خرچ شامل کریں۔",
    "All persons" to "تمام افراد",
    "All time" to "تمام وقت",
    "All transactions" to "تمام لین دین",
    "All wallets cleared" to "تمام والیٹس صاف کر دیے گئے",
    "APPEARANCE" to "ظاہری شکل",
    "Apartment" to "اپارٹمنٹ",
    "Arabic" to "عربی",
    "Avatar background color" to "اوتار پس منظر کا رنگ",
    "Back" to "واپس",
    "BACK UP NOW" to "ابھی بیک اپ کریں",
    "BACK UP TO GOOGLE DRIVE" to "GOOGLE DRIVE پر بیک اپ کریں",
    "AUTO BACKUP" to "خودکار بیک اپ",
    "Back up to Drive automatically when you leave the app." to "ایپ چھوڑتے وقت خودکار طور پر Drive پر بیک اپ کریں۔",
    "Back up app data to your Google Account" to "ایپ ڈیٹا اپنے Google اکاؤنٹ میں بیک اپ کریں",
    "BACKUP" to "بیک اپ",
    "Backup and restore the full database, including icons and avatars" to "آئیکنز اور اوتار سمیت مکمل ڈیٹابیس کا بیک اپ اور بحالی کریں",
    "BACKUP DB" to "DB بیک اپ",
    "Backup failed" to "بیک اپ ناکام",
    "Bengali" to "بنگالی",
    "Bills" to "بل",
    "Books" to "کتابیں",
    "Bonus" to "بونس",
    "Borrow" to "قرض لیں",
    "Business" to "کاروبار",
    "CATEGORY MANAGEMENT" to "زمرہ انتظام",
    "Category" to "زمرہ",
    "Category name" to "زمرے کا نام",
    "Calendar" to "کیلنڈر",
    "Cancel" to "منسوخ کریں",
    "Cashback" to "کیش بیک",
    "Choose a category." to "ایک زمرہ منتخب کریں۔",
    "Choose your preferred language." to "اپنی پسندیدہ زبان منتخب کریں۔",
    "Choose the Google account used for backup and restore." to "بیک اپ اور بحالی کے لیے Google اکاؤنٹ منتخب کریں۔",
    "CLEAR ALL WALLETS" to "تمام والیٹس صاف کریں",
    "CLEAR DATA" to "ڈیٹا صاف کریں",
    "CLEAR TRANSACTION DATA" to "لین دین کا ڈیٹا صاف کریں",
    "Clear all" to "سب صاف کریں",
    "Clear all wallets?" to "تمام والیٹس صاف کریں؟",
    "Clear data" to "ڈیٹا صاف کریں",
    "Clear transaction data" to "لین دین کا ڈیٹا صاف کریں",
    "Clear transactions or remove all wallets" to "لین دین صاف کریں یا تمام والیٹس ہٹائیں",
    "Close" to "بند کریں",
    "Clothes" to "کپڑے",
    "Coffee" to "کافی",
    "Collect" to "وصول کریں",
    "Consulting" to "مشاورت",
    "Contact No. (optional)" to "رابطہ نمبر (اختیاری)",
    "Courses" to "کورسز",
    "Create" to "بنائیں",
    "Create a new income or expense category" to "نیا آمدنی یا خرچ زمرہ بنائیں",
    "Create a wallet first." to "پہلے ایک والیٹ بنائیں۔",
    "Create category" to "زمرہ بنائیں",
    "Create subcategory" to "ذیلی زمرہ بنائیں",
    "Create wallet" to "والیٹ بنائیں",
    "Create your first wallet" to "اپنا پہلا والیٹ بنائیں",
    "Crop icon" to "آئیکن کراپ کریں",
    "Crypto" to "کرپٹو",
    "Chinese" to "چینی",
    "CSV exported" to "CSV برآمد ہو گیا",
    "Currency" to "کرنسی",
    "Daily" to "روزانہ",
    "Dark" to "ڈارک",
    "Database backup saved" to "ڈیٹابیس بیک اپ محفوظ ہو گیا",
    "Database restored" to "ڈیٹابیس بحال ہو گیا",
    "Date" to "تاریخ",
    "Date & time" to "تاریخ اور وقت",
    "Debt" to "قرض",
    "Debts" to "قرضے",
    "Debt transaction" to "قرض لین دین",
    "DEFAULT CURRENCY" to "ڈیفالٹ کرنسی",
    "Delete" to "حذف کریں",
    "Delete debt" to "قرض حذف کریں",
    "Delete wallet" to "والیٹ حذف کریں",
    "Delete wallet?" to "والیٹ حذف کریں؟",
    "Description (required)" to "تفصیل (ضروری)",
    "Description is required." to "تفصیل ضروری ہے۔",
    "Destination amount" to "منزل رقم",
    "Dividends" to "منافع",
    "Doctor" to "ڈاکٹر",
    "Do you want to close Wallet Manager?" to "کیا آپ Wallet Manager بند کرنا چاہتے ہیں؟",
    "Dutch" to "ڈچ",
    "Edit" to "ترمیم کریں",
    "Edit category" to "زمرہ ترمیم کریں",
    "Edit debt" to "قرض ترمیم کریں",
    "Edit subcategory" to "ذیلی زمرہ ترمیم کریں",
    "Edit transaction" to "لین دین ترمیم کریں",
    "Edit wallet" to "والیٹ ترمیم کریں",
    "Education" to "تعلیم",
    "Electricity" to "بجلی",
    "Electronics" to "الیکٹرانکس",
    "English" to "انگریزی",
    "Enter a name." to "نام درج کریں۔",
    "Enter a valid amount greater than 0." to "0 سے زیادہ درست رقم درج کریں۔",
    "Enter a valid amount." to "درست رقم درج کریں۔",
    "Enter a valid exchange rate." to "درست شرح تبادلہ درج کریں۔",
    "Enter a valid starting balance." to "درست ابتدائی بیلنس درج کریں۔",
    "Enter a wallet name." to "والیٹ کا نام درج کریں۔",
    "Entertainment" to "تفریح",
    "Excel exported" to "Excel برآمد ہو گیا",
    "Exchange rate" to "شرح تبادلہ",
    "Exit" to "باہر نکلیں",
    "Exit app?" to "ایپ سے باہر نکلیں؟",
    "Expense" to "خرچ",
    "Expense added" to "خرچ شامل ہو گیا",
    "EXPENSE CATEGORIES" to "خرچ کے زمرے",
    "Expenses" to "اخراجات",
    "Export" to "برآمد کریں",
    "EXPORT CSV" to "CSV برآمد کریں",
    "EXPORT EXCEL" to "EXCEL برآمد کریں",
    "Export failed" to "برآمد ناکام",
    "Export transactions to Excel or CSV" to "لین دین کو Excel یا CSV میں برآمد کریں",
    "Family" to "خاندان",
    "Fees" to "فیس",
    "Fitness" to "فٹنس",
    "Fixed" to "مستقل",
    "Food" to "کھانا",
    "Forest Green" to "جنگلی سبز",
    "Freelance" to "فری لانس",
    "French" to "فرانسیسی",
    "Friends" to "دوست",
    "From wallet" to "والیٹ سے",
    "Fuel" to "ایندھن",
    "Games" to "کھیل",
    "German" to "جرمن",
    "Gift" to "تحفہ",
    "Google account linked" to "Google اکاؤنٹ لنک ہو گیا",
    "GOOGLE" to "GOOGLE",
    "Google backup" to "Google بیک اپ",
    "Google backup requested" to "Google بیک اپ کی درخواست کی گئی",
    "Google backup saved" to "Google بیک اپ محفوظ ہو گیا",
    "Google restore finished" to "Google بحالی مکمل ہو گئی",
    "Google Drive Backup" to "Google Drive بیک اپ",
    "Google Drive is not installed. Redirecting to Play Store..." to "Google Drive انسٹال نہیں ہے۔ Play Store پر بھیجا جا رہا ہے...",
    "Linked Google Account" to "لنک شدہ Google اکاؤنٹ",
    "Auto Backup to Google Drive" to "Google Drive پر خودکار بیک اپ",
    "Back up app data automatically when leaving the app." to "ایپ چھوڑتے وقت خودکار طور پر ڈیٹا بیک اپ کریں۔",
    "Choose from Device Accounts" to "ڈیوائس اکاؤنٹس میں سے منتخب کریں",
    "Link Account" to "اکاؤنٹ لنک کریں",
    "OR RESTORE YOUR DATA" to "یا اپنا ڈیٹا بحال کریں",
    "Restore from Local Backup" to "مقامی بیک اپ سے بحال کریں",
    "Restore from Google Drive" to "Google Drive سے بحال کریں",
    "Change" to "تبدیل کریں",
    "Unlink" to "ان لنک کریں",
    "Link" to "لنک",
    "Last backup" to "آخری بیک اپ",
    "You don't have any wallets yet. Create your first wallet or restore your data from a backup." to "آپ کے پاس ابھی کوئی والیٹ نہیں ہے۔ اپنا پہلا والیٹ بنائیں یا بیک اپ سے ڈیٹا بحال کریں۔",
    "Greek" to "یونانی",
    "Groceries" to "گروسری",
    "Health" to "صحت",
    "Hebrew" to "عبرانی",
    "Hindi" to "ہندی",
    "Home" to "گھر",
    "Household" to "گھریلو",
    "In" to "اندر",
    "INCOME & EXPENSE" to "آمدنی اور خرچ",
    "INCOME CATEGORIES" to "آمدنی کے زمرے",
    "Income" to "آمدنی",
    "Income added" to "آمدنی شامل ہو گئی",
    "Interest" to "سود",
    "Internet" to "انٹرنیٹ",
    "Investment" to "سرمایہ کاری",
    "Italian" to "اطالوی",
    "Japanese" to "جاپانی",
    "Korean" to "کوریائی",
    "LANGUAGE" to "زبان",
    "Last 6 months" to "پچھلے 6 مہینے",
    "Lend" to "قرض دیں",
    "Light" to "لائٹ",
    "LOCAL" to "مقامی",
    "Link a Google account first" to "پہلے Google اکاؤنٹ لنک کریں",
    "LINK GOOGLE ACCOUNT" to "GOOGLE اکاؤنٹ لنک کریں",
    "Local backup" to "مقامی بیک اپ",
    "Maintenance" to "دیکھ بھال",
    "Malay" to "مالائی",
    "Midnight" to "آدھی رات",
    "Misc" to "متفرق",
    "Monthly" to "ماہانہ",
    "Monthly pay" to "ماہانہ تنخواہ",
    "Monthly view" to "ماہانہ منظر",
    "Movies" to "فلمیں",
    "NET AMOUNT" to "خالص رقم",
    "New categories can have subcategories too." to "نئے زمروں میں ذیلی زمرے بھی ہو سکتے ہیں۔",
    "New category" to "نیا زمرہ",
    "New subcategory" to "نیا ذیلی زمرہ",
    "Next month" to "اگلا مہینہ",
    "No activity yet." to "ابھی تک کوئی سرگرمی نہیں۔",
    "No categories yet." to "ابھی تک کوئی زمرے نہیں۔",
    "No data yet. Add transactions to see statistics." to "ابھی تک ڈیٹا نہیں۔ اعداد و شمار دیکھنے کے لیے لین دین شامل کریں۔",
    "No debt transactions for this filter." to "اس فلٹر کے لیے کوئی قرض لین دین نہیں۔",
    "No subcategories" to "کوئی ذیلی زمرے نہیں",
    "No subcategories yet" to "ابھی تک کوئی ذیلی زمرے نہیں",
    "No subcategories yet." to "ابھی تک کوئی ذیلی زمرے نہیں۔",
    "No subcategory" to "کوئی ذیلی زمرہ نہیں",
    "no conversion needed" to "تبدیلی کی ضرورت نہیں",
    "No Google account linked" to "کوئی Google اکاؤنٹ لنک نہیں",
    "No Google account on this device" to "اس ڈیوائس پر کوئی Google اکاؤنٹ نہیں",
    "No transactions on this day." to "اس دن کوئی لین دین نہیں۔",
    "No transactions yet" to "ابھی تک کوئی لین دین نہیں",
    "No wallets available." to "کوئی والیٹ دستیاب نہیں۔",
    "No wallets yet." to "ابھی تک کوئی والیٹ نہیں۔",
    "Note" to "نوٹ",
    "Ocean Blue" to "سمندری نیلا",
    "Orange Pop" to "نارنجی",
    "Other" to "دیگر",
    "Other income" to "دیگر آمدنی",
    "Out" to "باہر",
    "OVERVIEW" to "جائزہ",
    "Overtime" to "اوور ٹائم",
    "OWE & OWED TO YOU" to "آپ کا قرض اور آپ کا وصول کرنا",
    "Person" to "شخص",
    "Pharmacy" to "فارمیسی",
    "Phone" to "فون",
    "Pick an emoji or add one from your gallery" to "ایموجی منتخب کریں یا گیلری سے شامل کریں",
    "Native Place (required)" to "آبائی مقام (ضروری)",
    "Native Place is required." to "آبائی مقام ضروری ہے۔",
    "Polish" to "پولش",
    "Portuguese" to "پرتگالی",
    "Preferences" to "ترجیحات",
    "Previous month" to "پچھلا مہینہ",
    "Projects" to "منصوبے",
    "Public transit" to "عوامی نقل و حمل",
    "Purple Haze" to "جامنی",
    "Recent activity" to "حالیہ سرگرمی",
    "Record only (no link)" to "صرف ریکارڈ (کوئی لنک نہیں)",
    "Refund" to "واپسی",
    "Request a backup of your data to Google Drive." to "Google Drive پر اپنے ڈیٹا کے بیک اپ کی درخواست کریں۔",
    "Save the backup file to Google Drive for your linked account." to "لنک شدہ اکاؤنٹ کے لیے بیک اپ فائل Google Drive میں محفوظ کریں۔",
    "Choose a backup file from Google Drive to restore your data." to "اپنا ڈیٹا بحال کرنے کے لیے Google Drive سے بیک اپ فائل منتخب کریں۔",
    "Select Google Drive as the location to link this backup to your Google Account." to "اس بیک اپ کو اپنے Google اکاؤنٹ سے لنک کرنے کے لیے Google Drive منتخب کریں۔",
    "Request a restore of your data from Google Drive." to "Google Drive سے اپنے ڈیٹا کی بحالی کی درخواست کریں۔",
    "Removes every wallet, transaction and debt. This cannot be undone." to "ہر والیٹ، لین دین اور قرض ہٹا دیتا ہے۔ اسے واپس نہیں کیا جا سکتا۔",
    "Removes the current wallet's transactions and all debts. Wallets are kept." to "موجودہ والیٹ کے لین دین اور تمام قرضے ہٹا دیتا ہے۔ والیٹس محفوظ رہتے ہیں۔",
    "Rent" to "کرایہ",
    "Repay" to "واپس کریں",
    "Replace current data with a previously saved database." to "موجودہ ڈیٹا کو پہلے محفوظ شدہ ڈیٹابیس سے بدلیں۔",
    "Restaurant" to "ریستوراں",
    "RESTORE DB" to "DB بحال کریں",
    "RESTORE FROM GOOGLE" to "GOOGLE سے بحال کریں",
    "RESTORE FROM GOOGLE DRIVE" to "GOOGLE DRIVE سے بحال کریں",
    "Restore from Google" to "Google سے بحال کریں",
    "Restore failed" to "بحالی ناکام",
    "Rose Pink" to "گلابی",
    "Royalties" to "رائلٹی",
    "Russian" to "روسی",
    "Salary" to "تنخواہ",
    "Sales" to "فروخت",
    "Same currency" to "ایک ہی کرنسی",
    "Same currency · no conversion needed" to "ایک ہی کرنسی · تبدیلی کی ضرورت نہیں",
    "Save" to "محفوظ کریں",
    "Save the whole app database and all images to a file." to "پوری ایپ ڈیٹابیس اور تمام تصاویر ایک فائل میں محفوظ کریں۔",
    "Scroll for more" to "مزید کے لیے اسکرول کریں",
    "See all" to "سب دیکھیں",
    "Select category" to "زمرہ منتخب کریں",
    "Select language" to "زبان منتخب کریں",
    "Select the wallet whose transactions and debts will be deleted. The wallet itself is kept." to "وہ والیٹ منتخب کریں جس کے لین دین اور قرضے حذف کیے جائیں گے۔ والیٹ خود محفوظ رہے گا۔",
    "Select wallet" to "والیٹ منتخب کریں",
    "Services" to "خدمات",
    "Settings" to "ترتیبات",
    "Shopping" to "خریداری",
    "Snacks" to "سنیکس",
    "Spanish" to "ہسپانوی",
    "Starting balance" to "ابتدائی بیلنس",
    "STATISTICS" to "اعداد و شمار",
    "Streaming" to "اسٹریمنگ",
    "Subcategories" to "ذیلی زمرے",
    "Subcategory" to "ذیلی زمرہ",
    "Subcategory icon" to "ذیلی زمرہ آئیکن",
    "Subcategory name" to "ذیلی زمرے کا نام",
    "Supermarket" to "سپر مارکیٹ",
    "Swedish" to "سویڈش",
    "System default" to "سسٹم ڈیفالٹ",
    "Tamil" to "تامل",
    "Taxi" to "ٹیکسی",
    "Thai" to "تھائی",
    "That name already exists." to "یہ نام پہلے سے موجود ہے۔",
    "That subcategory already exists." to "یہ ذیلی زمرہ پہلے سے موجود ہے۔",
    "Theme" to "تھیم",
    "Theme for the app." to "ایپ کے لیے تھیم۔",
    "This month" to "اس مہینے",
    "This permanently deletes all wallets, their transactions and all debts. This cannot be undone." to "یہ تمام والیٹس، ان کے لین دین اور تمام قرضے مستقل طور پر حذف کر دیتا ہے۔ اسے واپس نہیں کیا جا سکتا۔",
    "This week" to "اس ہفتے",
    "This year" to "اس سال",
    "To wallet" to "والیٹ میں",
    "Today" to "آج",
    "Top categories" to "اہم زمرے",
    "TOTAL INCOME" to "کل آمدنی",
    "TOTAL SPENT" to "کل خرچ",
    "Transaction added" to "لین دین شامل ہو گیا",
    "Transaction data cleared" to "لین دین کا ڈیٹا صاف ہو گیا",
    "Transaction updated" to "لین دین اپ ڈیٹ ہو گیا",
    "Transactions" to "لین دین",
    "Transfer" to "منتقلی",
    "Transfer added" to "منتقلی شامل ہو گئی",
    "Transport" to "ٹرانسپورٹ",
    "Tuition" to "ٹیوشن",
    "Turkish" to "ترکی",
    "Type" to "قسم",
    "Ukrainian" to "یوکرینی",
    "Urdu" to "اردو",
    "Use" to "استعمال کریں",
    "Use value" to "قدر استعمال کریں",
    "Used for new wallets unless you pick another currency." to "نئے والیٹس کے لیے استعمال ہوتی ہے جب تک آپ کوئی اور کرنسی منتخب نہ کریں۔",
    "Utilities" to "یوٹیلیٹیز",
    "Vegetables" to "سبزیاں",
    "Version" to "ورژن",
    "Vietnamese" to "ویتنامی",
    "Wallet" to "والیٹ",
    "Wallet avatar" to "والیٹ اوتار",
    "Wallet created" to "والیٹ بن گیا",
    "Wallet deleted" to "والیٹ حذف ہو گیا",
    "WALLET MANAGEMENT" to "والیٹ انتظام",
    "Wallet Manager" to "والیٹ مینیجر",
    "Wallet name" to "والیٹ کا نام",
    "Wallet updated" to "والیٹ اپ ڈیٹ ہو گیا",
    "Weekly" to "ہفتہ وار",
    "Welcome to Wallet Manager" to "والیٹ مینیجر میں خوش آمدید",
    "Where your money goes" to "آپ کا پیسہ کہاں جاتا ہے",
    "Yearly" to "سالانہ",
    "Yesterday" to "کل",
    "You give money that should be returned." to "آپ وہ پیسہ دیتے ہیں جو واپس ہونا چاہیے۔",
    "You pay back money you borrowed." to "آپ ادھار لیا ہوا پیسہ واپس کرتے ہیں۔",
    "You receive back money you lent." to "آپ دیا ہوا قرض واپس پاتے ہیں۔",
    "You receive money and owe it back." to "آپ پیسہ وصول کرتے ہیں اور اسے واپس کرنا ہوتا ہے۔",
    "Your data is stored locally on this device." to "آپ کا ڈیٹا اس ڈیوائس پر مقامی طور پر محفوظ ہے۔",
    "Your money at a glance" to "ایک نظر میں آپ کا پیسہ",
    "Zoom" to "زوم",
    "Text size" to "متن کا سائز",
    "Display size (DPI)" to "ڈسپلے سائز (DPI)",
    "Display size" to "ڈسپلے سائز",
    "Small" to "چھوٹا",
    "Default" to "ڈیفالٹ",
    "Large" to "بڑا",
    "Extra Large" to "بہت بڑا",
) }

private fun translateText(text: String, language: String): String {
if (language == "en") return text
if (text.isBlank()) return text

val stringMap = when (language) {
"ta" -> TAMIL_STRINGS
"hi" -> HINDI_STRINGS
"es" -> SPANISH_STRINGS
"fr" -> FRENCH_STRINGS
"de" -> GERMAN_STRINGS
"pt" -> PORTUGUESE_STRINGS
"zh" -> CHINESE_STRINGS
"ja" -> JAPANESE_STRINGS
"ko" -> KOREAN_STRINGS
"ru" -> RUSSIAN_STRINGS
"ar" -> ARABIC_STRINGS
"id" -> INDONESIAN_STRINGS
"ml" -> MALAYALAM_STRINGS
"te" -> TELUGU_STRINGS
"kn" -> KANNADA_STRINGS
"mr" -> MARATHI_STRINGS
"bn" -> BENGALI_STRINGS
"ur" -> URDU_STRINGS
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
else -> when {
text.startsWith("+ ") -> "+ " + translateText(text.removePrefix("+ "), language)
else -> text
}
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
return (if (income) "+" else "-") + symbol + String.format(Locale.US, "%,.2f", abs(amount))}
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
if (cleaned.isBlank()) { return "" }
if (cleaned.none { it in "+-*/()" }) { return cleaned }
if (cleaned.lastOrNull()?.isDigit() != true) { return cleaned }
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
if (mode == FilterMode.ALL) { return 0L }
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
if (sameDay) { return "Today \u00B7 " + dayFormat().format(Date(millis)) }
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
var themeMode by mutableStateOf(ThemeMode.DARK)
private set
var languageCode by mutableStateOf("en")
private set
var linkedGoogleAccount by mutableStateOf<String?>(null)
private set
var localBackupEnabled by mutableStateOf(false)
private set
var lastLocalBackupTime by mutableLongStateOf(0L)
private set
var localBackupPath by mutableStateOf("")
private set
var localBackupTreeUri by mutableStateOf("")
private set
var driveBackupFolderUri by mutableStateOf("")
private set
var driveAutoBackupEnabled by mutableStateOf(false)
private set
var lastDriveBackupTime by mutableLongStateOf(0L)
private set
var textScale by mutableFloatStateOf(1.0f)
private set
var displayScale by mutableFloatStateOf(1.0f)
private set
init {        
runCatching {
load()
if (selectedWalletId == null || wallets.none { it.id == selectedWalletId }) {            
selectedWalletId = wallets.firstOrNull()?.id        }        
ensureSystemCategories()
removeOrphanedData()
}
}
fun reload() {
runCatching {
wallets.clear()
transactions.clear()
categories.clear()
debts.clear()
load()
if (selectedWalletId == null || wallets.none { it.id == selectedWalletId }) {
selectedWalletId = wallets.firstOrNull()?.id
}
ensureSystemCategories()
removeOrphanedData()
}
}
fun setGoogleAccount(email: String?) {
linkedGoogleAccount = email
prefs.edit {
if (email != null) putString("google_account", email) else remove("google_account")
}
}
fun setLocalBackup(enabled: Boolean) {
localBackupEnabled = enabled
prefs.edit { putBoolean("local_backup_enabled", enabled) }
}
fun changeLocalBackupPath(path: String, treeUri: String = "") {
localBackupPath = path
localBackupTreeUri = treeUri
prefs.edit {
putString("local_backup_path", path)
putString("local_backup_tree_uri", treeUri)
}
}
/** Writes to the chosen folder, preferring the persisted tree URI (no file permission needed). */
fun backupLocalNow(context: Context): Boolean {
if (localBackupTreeUri.isNotBlank()) {
val tree = runCatching { localBackupTreeUri.toUri() }.getOrNull()
if (tree != null && GoogleDriveBackup.backupToLocalTree(context, tree)) return true
}
return runCatching {
GoogleDriveBackup.backupToLocalFolder(context, localBackupPath)
true
}.getOrDefault(false)
}
fun triggerLocalBackupIfEnabled(context: Context, closing: Boolean) {
if (!localBackupEnabled) return
val last = Calendar.getInstance().apply { timeInMillis = lastLocalBackupTime }
val now = Calendar.getInstance()
val newDay = lastLocalBackupTime == 0L ||
last.get(Calendar.YEAR) != now.get(Calendar.YEAR) ||
last.get(Calendar.DAY_OF_YEAR) != now.get(Calendar.DAY_OF_YEAR)
if (!closing && !newDay) return
viewModelScope.launch {
if (backupLocalNow(context)) {
lastLocalBackupTime = System.currentTimeMillis()
prefs.edit { putLong("last_local_backup_time", lastLocalBackupTime) }
}
}
}
fun setDriveAutoBackup(enabled: Boolean) {
driveAutoBackupEnabled = enabled
prefs.edit { putBoolean("drive_auto_backup_enabled", enabled) }
}
fun changeDriveBackupFolderUri(uri: String) {
driveBackupFolderUri = uri
prefs.edit { putString("drive_backup_folder_uri", uri) }
}
fun backupDriveNow(context: Context): Boolean {
if (driveBackupFolderUri.isBlank()) return false
val uri = runCatching { driveBackupFolderUri.toUri() }.getOrNull() ?: return false
if (!GoogleDriveBackup.hasPersistedUriPermission(context, uri)) return false
val ok = if (android.provider.DocumentsContract.isTreeUri(uri)) {
GoogleDriveBackup.backupToDriveTree(context, uri)
} else {
GoogleDriveBackup.writeBackupToUri(context, uri)
}
if (ok) {
lastDriveBackupTime = System.currentTimeMillis()
prefs.edit { putLong("last_drive_backup_time", lastDriveBackupTime) }
}
return ok
}
fun triggerDriveBackupIfEnabled(context: Context, closing: Boolean) {
if (!driveAutoBackupEnabled || driveBackupFolderUri.isBlank()) return
val last = Calendar.getInstance().apply { timeInMillis = lastDriveBackupTime }
val now = Calendar.getInstance()
val newDay = lastDriveBackupTime == 0L ||
last.get(Calendar.YEAR) != now.get(Calendar.YEAR) ||
last.get(Calendar.DAY_OF_YEAR) != now.get(Calendar.DAY_OF_YEAR)
if (!closing && !newDay) return
viewModelScope.launch { backupDriveNow(context) }
}
private fun ensureSystemCategories() {
val removed = categories.removeAll { it.name == "Debt" || it.name == "Transfer" }
if (removed) save()
}
/** Drops transactions and debts that are not linked to any existing wallet. */
private fun removeOrphanedData() {
val walletIds = wallets.map { it.id }.toSet()
val orphanTxIds = transactions.filter { it.walletId.isBlank() || it.walletId !in walletIds }
.map { it.id }.toSet()
val orphanDebts = debts.filter { it.walletId.isBlank() || it.walletId !in walletIds }
val orphanDebtIds = orphanDebts.map { it.id }.toSet()
val linkedTxIds = orphanDebts
.flatMap { listOf(it.txId, it.settleTxId, it.interestTxId) }
.filter { it.isNotBlank() }.toSet()
val removedTx = transactions.removeAll { it.id in orphanTxIds || it.id in linkedTxIds }
val removedDebts = debts.removeAll { it.id in orphanDebtIds }
if (removedTx || removedDebts) save()
}
private fun load() {        
currency = runCatching { prefs.getString("currency", "AED") }.getOrNull() ?: "AED"        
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
color = obj.optInt("color", 0),
openingTxId = obj.optString("openingTxId", "")                    )                )            }        }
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
interest = obj.optDouble("interest", 0.0),
settled = obj.optBoolean("settled", false),                        
kind = runCatching { DebtKind.valueOf(obj.optString("kind", "BORROW")) }                            .getOrDefault(DebtKind.BORROW),                        
dateMillis = obj.optLong("dateMillis", System.currentTimeMillis()),                        
walletId = obj.optString("walletId", ""),                        
txId = obj.optString("txId", ""),                        
settleTxId = obj.optString("settleTxId", ""),
interestTxId = obj.optString("interestTxId", ""),
description = obj.optString("description", ""),
place = obj.optString("place", ""),
contact = obj.optString("contact", "")                    )                )            }        }
// Older wallets stored a starting balance without a transaction; represent it as one.
wallets.toList().forEach { w ->
if (w.initialBalance != 0.0 && (w.openingTxId.isBlank() || transactions.none { it.id == w.openingTxId })) {
val id = UUID.randomUUID().toString()
val date = transactions.filter { it.walletId == w.id }.minOfOrNull { it.dateMillis } ?: System.currentTimeMillis()
transactions.add(Tx(id, w.id, w.initialBalance >= 0, abs(w.initialBalance), "Opening Balance", "", "Opening balance", date))
val idx = wallets.indexOfFirst { it.id == w.id }
if (idx >= 0) wallets[idx] = w.copy(openingTxId = id)
}
}
if (categories.isEmpty()) categories.addAll(DEFAULT_CATEGORIES)
val storedTheme = runCatching { prefs.getString("theme", ThemeMode.DARK.name) }.getOrNull() ?: ThemeMode.DARK.name
themeMode = runCatching { ThemeMode.valueOf(storedTheme) }.getOrDefault(ThemeMode.DARK)
languageCode = runCatching { prefs.getString("language", "en") }.getOrNull() ?: "en"
linkedGoogleAccount = runCatching { prefs.getString("google_account", null) }.getOrNull()
localBackupEnabled = runCatching { prefs.getBoolean("local_backup_enabled", false) }.getOrDefault(false)
lastLocalBackupTime = runCatching { prefs.getLong("last_local_backup_time", 0L) }.getOrDefault(0L)
localBackupPath = runCatching { prefs.getString("local_backup_path", "") }.getOrNull() ?: ""
localBackupTreeUri = runCatching { prefs.getString("local_backup_tree_uri", "") }.getOrNull() ?: ""
driveBackupFolderUri = runCatching { prefs.getString("drive_backup_folder_uri", "") }.getOrNull() ?: ""
driveAutoBackupEnabled = runCatching { prefs.getBoolean("drive_auto_backup_enabled", false) }.getOrDefault(false)
lastDriveBackupTime = runCatching { prefs.getLong("last_drive_backup_time", 0L) }.getOrDefault(0L)
selectedWalletId = runCatching { prefs.getString("selected_wallet", null) }.getOrNull()
textScale = runCatching { prefs.getFloat("text_scale", 1.0f) }.getOrDefault(1.0f)
displayScale = runCatching { prefs.getFloat("display_scale", 1.0f) }.getOrDefault(1.0f)    }
private fun save() {
val walletArray = JSONArray()        
wallets.forEach { wallet ->            
walletArray.put(
JSONObject()                    .put("id", wallet.id)                    .put("name", wallet.name)                    .put("initial", wallet.initialBalance)                    .put("currency", wallet.currency)                    .put("icon", wallet.icon)                    .put("color", wallet.color)                    .put("openingTxId", wallet.openingTxId)            )        }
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
putFloat("text_scale", textScale)
putFloat("display_scale", displayScale)
}    }
private fun debtsToJson(): String {
val array = JSONArray()        
debts.forEach { debt ->            
array.put(
JSONObject()                    .put("id", debt.id)                    .put("name", debt.name)                    .put("amount", debt.amount)                    .put("interest", debt.interest)                    .put("settled", debt.settled)                    .put("kind", debt.kind.name)                    .put("dateMillis", debt.dateMillis)                    .put("walletId", debt.walletId)                    .put("txId", debt.txId)                    .put("settleTxId", debt.settleTxId)                    .put("interestTxId", debt.interestTxId)                    .put("description", debt.description)                    .put("place", debt.place)                    .put("contact", debt.contact)            )        }
return array.toString()    }
fun selectWallet(id: String) {        
selectedWalletId = id        
prefs.edit { putString("selected_wallet", id) }    }
fun walletBalance(id: String): Double {
if (wallets.none { it.id == id }) return 0.0
var balance = 0.0
transactions.forEach { tx ->
// Interest entries are statistical only; they do not change the wallet net.
if (tx.walletId == id && tx.category != "Interest") balance += if (tx.income) tx.amount else -tx.amount        }
return balance    }
fun addWallet(
name: String,
initial: Double,
walletCurrency: String,
icon: String = "",
color: Int = 0): String {
val id = UUID.randomUUID().toString()
val openingTxId = if (initial != 0.0) {
UUID.randomUUID().toString().also { txId ->
transactions.add(Tx(txId, id, initial >= 0, abs(initial), "Opening Balance", "", "Opening balance", System.currentTimeMillis()))
}
} else ""
val wallet = Wallet(id, name, initial, walletCurrency, icon, color, openingTxId)
wallets.add(wallet)
selectedWalletId = wallet.id
save()
return id    }
/** Edits or removes the wallet's opening balance transaction. */
fun setOpeningBalance(walletId: String, amount: Double, dateMillis: Long) {
val index = wallets.indexOfFirst { it.id == walletId }
if (index < 0) return
val wallet = wallets[index]
transactions.removeAll { it.id == wallet.openingTxId }
val newTxId = if (amount != 0.0) {
UUID.randomUUID().toString().also { txId ->
transactions.add(Tx(txId, walletId, amount >= 0, abs(amount), "Opening Balance", "", "Opening balance", dateMillis))
}
} else ""
wallets[index] = wallet.copy(initialBalance = amount, openingTxId = newTxId)
save()
}
fun reorderWallets(from: Int, to: Int) {
if (from == to || from !in wallets.indices || to !in wallets.indices) return
val moved = wallets.removeAt(from)
wallets.add(to.coerceIn(0, wallets.size), moved)
save()
}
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
if (index < 0) { return false }
if (name.equals("Debt", ignoreCase = true) || name.equals("Transfer", ignoreCase = true)) { return false }
val group = categories[index]
val renamed = newName?.trim()
if (!renamed.isNullOrBlank() && renamed != name &&
categories.any { it.income == income && it.name.equals(renamed, ignoreCase = true) }
) { return false }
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
if (index < 0) { return false }
val group = categories[index]
if (group.subcategories.any { it.equals(name, ignoreCase = true) }) { return false }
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
/** Note shown on a debt transaction, including any interest that was paid/received. */
private fun debtNote(name: String, interest: Double, walletId: String, description: String = ""): String {
val base = capitalizeWords(name)
val withInterest = if (interest > 0.0) "$base (incl. interest ${money(interest, walletCurrency(walletId))})" else base
return if (description.isBlank()) withInterest else "$withInterest — ${description.trim()}"
}
/** Interest is booked under "Interest" so it is included in Statistics. */
private fun addInterestTransaction(
walletId: String,
income: Boolean,
amount: Double,
sub: String,
note: String,
dateMillis: Long): String {
val id = UUID.randomUUID().toString()
transactions.add(Tx(id, walletId, income, amount, "Interest", sub, note, dateMillis))
return id
}
fun addDebt(
name: String,
amount: Double,
kind: DebtKind,
linkedId: String? = null,
dateMillis: Long = System.currentTimeMillis(),
walletId: String? = null,
place: String = "",
contact: String = "",
interest: Double = 0.0,
description: String = "") {
val targetWallet = walletId ?: selectedWalletId ?: wallets.firstOrNull()?.id ?: return
if (linkedId != null) {
settleDebt(linkedId, interest)
return        }
val settled = kind == DebtKind.REPAY || kind == DebtKind.LEND_COLLECTION
val sub = when (kind) {
DebtKind.BORROW -> "Borrow"
DebtKind.REPAY -> "Repay"
DebtKind.LEND -> "Lend"
DebtKind.LEND_COLLECTION -> "Collect"        }
val income = kind == DebtKind.BORROW || kind == DebtKind.LEND_COLLECTION
val txId = addDebtTransaction(
targetWallet,
income,
amount + interest, sub, debtNote(name, interest, targetWallet, description), dateMillis        )
val interestTxId = if (interest > 0.0 && (kind == DebtKind.REPAY || kind == DebtKind.LEND_COLLECTION))
addInterestTransaction(targetWallet, income, interest, sub, capitalizeWords(name), dateMillis)
else ""
debts.add(
Debt(
id = UUID.randomUUID().toString(),
name = capitalizeWords(name),
amount = amount,
interest = interest,
settled = settled,
kind = kind,
dateMillis = dateMillis,
walletId = targetWallet,
txId = txId,
interestTxId = interestTxId,
description = description.trim(),
place = capitalizeWords(place),
contact = contact.trim()            )        )
save()    }
fun settleDebt(id: String, interest: Double = 0.0) {
val index = debts.indexOfFirst { it.id == id }
if (index < 0) { return }
val debt = debts[index]
if (debt.settled || (debt.kind != DebtKind.BORROW && debt.kind != DebtKind.LEND)) { return }
val collect = debt.kind == DebtKind.LEND
val sub = if (collect) "Collect" else "Repay"
val now = System.currentTimeMillis()
val settleTxId = addDebtTransaction(
debt.walletId, collect, debt.amount + interest,
sub, debtNote(debt.name, interest, debt.walletId, debt.description), now        )
val interestTxId = if (interest > 0.0)
addInterestTransaction(debt.walletId, collect, interest, sub, capitalizeWords(debt.name), now)
else ""
debts[index] = debt.copy(settled = true, settleTxId = settleTxId, interest = interest, interestTxId = interestTxId)
save()    }
fun updateDebt(
id: String,
name: String,
amount: Double,
kind: DebtKind,
dateMillis: Long,
place: String = "",
contact: String = "",
interest: Double = 0.0,
description: String = "") {
val index = debts.indexOfFirst { it.id == id }
if (index < 0) { return }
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
income = income, amount = amount + interest, category = "Debt",
subCategory = sub, note = debtNote(name, interest, debt.walletId, description), dateMillis = dateMillis                )            }        }
val interestTxId = if (interest > 0.0 && (kind == DebtKind.REPAY || kind == DebtKind.LEND_COLLECTION)) {
val existingIndex = transactions.indexOfFirst { it.id == debt.interestTxId }
if (existingIndex >= 0) {
transactions[existingIndex] = transactions[existingIndex].copy(
income = income, amount = interest, category = "Interest",
subCategory = sub, note = capitalizeWords(name), dateMillis = dateMillis                )
debt.interestTxId
} else addInterestTransaction(debt.walletId, income, interest, sub, capitalizeWords(name), dateMillis)
} else {
val existingIndex = transactions.indexOfFirst { it.id == debt.interestTxId }
if (existingIndex >= 0) transactions.removeAt(existingIndex)
""
}
debts[index] = debt.copy(
name = capitalizeWords(name), amount = amount, interest = interest, kind = kind, dateMillis = dateMillis,
interestTxId = interestTxId, description = description.trim(),
place = capitalizeWords(place), contact = contact.trim(),
settled = kind == DebtKind.REPAY || kind == DebtKind.LEND_COLLECTION || debt.settled        )
save()    }
fun addTransfer(fromId: String, toId: String, amount: Double, rate: Double, note: String, dateMillis: Long) {
val from = wallets.firstOrNull { it.id == fromId } ?: return        
val to = wallets.firstOrNull { it.id == toId } ?: return
if (from.id == to.id) { return }
transactions.add(
Tx(UUID.randomUUID().toString(), from.id, false, amount, "Transfer", "To " + to.name, note.trim(), dateMillis)        )        
transactions.add(
Tx(UUID.randomUUID().toString(), to.id, true, amount * rate, "Transfer", "From " + from.name, note.trim(), dateMillis)        )        
save()    }
fun deleteDebt(id: String) {
val debt = debts.firstOrNull { it.id == id }
if (debt != null) {            
transactions.removeAll { it.id == debt.txId || it.id == debt.settleTxId || it.id == debt.interestTxId }        }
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
fun updateTextScale(scale: Float) {
textScale = scale.coerceIn(0.85f, 1.5f)
prefs.edit { putFloat("text_scale", textScale) }
}
fun updateDisplayScale(scale: Float) {
displayScale = scale.coerceIn(0.85f, 1.25f)
prefs.edit { putFloat("display_scale", displayScale) }
}
fun filtered(walletId: String?, mode: FilterMode): List<Tx> {
val start = periodStart(mode)
return transactions
.filter { it.category != "Interest" && (walletId == null || it.walletId == walletId) && it.dateMillis >= start }
.sortedByDescending { it.dateMillis }    }
fun clearWalletData(walletId: String?) {
if (walletId == null) { return }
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
vm.triggerLocalBackupIfEnabled(context, closing = event == androidx.lifecycle.Lifecycle.Event.ON_STOP)
vm.triggerDriveBackupIfEnabled(context, closing = event == androidx.lifecycle.Lifecycle.Event.ON_STOP)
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
val baseDensity = LocalDensity.current
val appDensity = Density(
density = baseDensity.density * vm.displayScale,
fontScale = baseDensity.fontScale * vm.textScale
)
CompositionLocalProvider(
LocalAppPalette provides palette,
LocalLanguageCode provides vm.languageCode,
LocalDensity provides appDensity
) {
MaterialTheme(colorScheme = scheme) {
Surface(modifier = Modifier.fillMaxSize(), color = palette.background) {
WalletContent(vm)            }        }    }}
@Composable
private fun WalletContent(vm: WalletViewModel) {
val appContext = LocalContext.current
val appPermissionsLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { results ->
val denied = results.filter { !it.value }.keys
if (denied.isNotEmpty()) {
Toast.makeText(appContext, "Some permissions were denied: ${denied.joinToString(", ")}", Toast.LENGTH_LONG).show()
}
}
LaunchedEffect(Unit) {
val needed = listOf(
android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
android.Manifest.permission.READ_EXTERNAL_STORAGE,
android.Manifest.permission.RECORD_AUDIO,
android.Manifest.permission.READ_CONTACTS,
android.Manifest.permission.GET_ACCOUNTS
).filter {
ContextCompat.checkSelfPermission(appContext, it) != android.content.pm.PackageManager.PERMISSION_GRANTED
}
if (needed.isNotEmpty()) appPermissionsLauncher.launch(needed.toTypedArray())
}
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
val restored = runCatching {
BackupManager.restoreFromUri(context, uri)
}
restored.onSuccess {
runCatching { vm.reload() }
Toast.makeText(context, translateText("Database restored", vm.languageCode), Toast.LENGTH_SHORT).show()
}.onFailure {
Toast.makeText(context, translateText("Restore failed", vm.languageCode), Toast.LENGTH_SHORT).show()
}
}
}

// Opens the Google Drive app's own file picker instead of the system file picker.
val driveRestoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
val uri = result.data?.data
if (result.resultCode == android.app.Activity.RESULT_OK && uri != null) {
val restored = runCatching {
BackupManager.restoreFromUri(context, uri)
}
restored.onSuccess {
runCatching { vm.reload() }
Toast.makeText(context, translateText("Database restored", vm.languageCode), Toast.LENGTH_SHORT).show()
}.onFailure {
Toast.makeText(context, translateText("Restore failed", vm.languageCode), Toast.LENGTH_SHORT).show()
}
}
}
fun launchDriveRestore() {
val storedUri = vm.driveBackupFolderUri.takeIf { it.isNotBlank() }?.let { runCatching { it.toUri() }.getOrNull() }
if (storedUri != null && GoogleDriveBackup.hasPersistedUriPermission(context, storedUri)) {
val backupUri = if (android.provider.DocumentsContract.isTreeUri(storedUri)) {
GoogleDriveBackup.findDriveBackupFile(context, storedUri)
} else {
storedUri
}
if (backupUri != null) {
runCatching { BackupManager.restoreFromUri(context, backupUri) }
.onSuccess {
runCatching { vm.reload() }
Toast.makeText(context, translateText("Database restored", vm.languageCode), Toast.LENGTH_SHORT).show()
}
.onFailure {
Toast.makeText(context, translateText("Restore failed", vm.languageCode), Toast.LENGTH_SHORT).show()
}
return
}
}
runCatching {
driveRestoreLauncher.launch(googleDrivePickIntent())
}.onFailure {
dbRestoreLauncher.launch(arrayOf("*/*"))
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
launchDriveRestore()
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
launchDriveRestore()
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
launchDriveRestore()
}
)
}
return
    }

val backStack = remember { mutableStateListOf<Int>() }
var showSettings by remember { mutableStateOf(false) }
var selectedDebtPerson by remember { mutableStateOf<String?>(null) }
var debtDialogKind by remember { mutableStateOf(DebtKind.BORROW) }
var debtDialogName by remember { mutableStateOf("") }
var detailEditDebt by remember { mutableStateOf<Debt?>(null) }
var editingOpening by remember { mutableStateOf<Tx?>(null) }
val activity = LocalContext.current as? android.app.Activity
fun navigateTo(next: Int) {
if (next == tab) return
backStack.add(tab)
tab = next
selectedDebtPerson = null
showSettings = false
}
fun goBack() {
if (backStack.isNotEmpty()) {
tab = backStack.removeAt(backStack.lastIndex)
} else if (tab != 0) {
tab = 0
}
}
BackHandler(enabled = !showAddTransaction && editingTx == null && !showAddDebt && !showCreateWallet && !confirmExit) {
if (selectedDebtPerson != null) {
selectedDebtPerson = null
} else if (showSettings) {
showSettings = false
} else if (backStack.isNotEmpty() || tab != 0) {
goBack()
} else {
confirmExit = true
}
}
Scaffold(
containerColor = Cream,
bottomBar = { WalletBottomBar(
selected = tab,
onSelect = { navigateTo(it); showSettings = false },
onAdd = { showAddTransaction = true }
) }
    ) { padding ->
Box(modifier = Modifier.fillMaxSize().padding(padding)) {
when (tab) {
0 -> TransactionsTab(
vm = vm,
onCreateWallet = { showCreateWallet = true },
onAddTransaction = { showAddTransaction = true },
onEditTransaction = { editingTx = it },
onSettings = { showSettings = true },
onOpeningBalance = { editingOpening = it }
)
1 -> CalendarTab(vm, onCreateWallet = { showCreateWallet = true }, onSettings = { showSettings = true })
2 -> StatisticsTab(vm, onCreateWallet = { showCreateWallet = true }, onSettings = { showSettings = true })
3 -> OverviewTab(vm, onSeeAll = { navigateTo(0) }, onCreateWallet = { showCreateWallet = true }, onSettings = { showSettings = true }, onOpenPerson = { selectedDebtPerson = it })
}
if (showSettings) {
Box(modifier = Modifier.fillMaxSize().background(Cream).zIndex(1f)) {
SettingsTab(vm = vm, onBack = { showSettings = false })
}
}
selectedDebtPerson?.let { person ->
Box(modifier = Modifier.fillMaxSize().background(Cream).zIndex(2f)) {
PersonDebtScreen(
vm = vm,
person = person,
onBack = { selectedDebtPerson = null },
onAdd = { kind, name ->
debtDialogKind = kind
debtDialogName = name
detailEditDebt = null
showAddDebt = true
},
onEdit = { debt ->
debtDialogKind = DebtKind.BORROW
debtDialogName = ""
detailEditDebt = debt
showAddDebt = true
},
onEditTx = { tx ->
editingTx = tx
showAddTransaction = true
}
)
}
}
}
}
if (showAddTransaction || editingTx != null) {
AddTransactionDialog(
vm = vm,
onDismiss = { showAddTransaction = false; editingTx = null },
onDebt = { showAddTransaction = false; editingTx = null; showAddDebt = true },
existing = editingTx
)    }
if (showAddDebt) {
AddDebtDialog(
vm = vm,
onDismiss = { showAddDebt = false; detailEditDebt = null },
existing = detailEditDebt,
initialKind = debtDialogKind,
initialName = debtDialogName
)    }
if (showCreateWallet) {
CreateWalletDialog(vm = vm, onDismiss = { showCreateWallet = false })    }
editingOpening?.let { tx ->
EditOpeningBalanceDialog(
vm = vm,
tx = tx,
onDismiss = { editingOpening = null }
)
}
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
private fun googleDrivePickIntent(): android.content.Intent =
android.content.Intent(android.content.Intent.ACTION_GET_CONTENT).apply {
addCategory(android.content.Intent.CATEGORY_OPENABLE)
type = "*/*"
setPackage("com.google.android.apps.docs")
}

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
"market://details?id=com.google.android.apps.docs".toUri()
).apply {
addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
}
runCatching {
context.startActivity(playStoreIntent)
}.onFailure {
val webIntent = android.content.Intent(
android.content.Intent.ACTION_VIEW,
"https://play.google.com/store/apps/details?id=com.google.android.apps.docs".toUri()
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
private fun SettingsGearButton(onClick: () -> Unit) {
IconButton(onClick = onClick, modifier = Modifier.size(40.dp)) {
Icon(Icons.Filled.Settings, contentDescription = "Settings", tint = Ink, modifier = Modifier.size(24.dp))
}
}
@Composable
private fun RowScope.WalletNavItem(index: Int, selected: Int, onSelect: (Int) -> Unit, modifier: Modifier = Modifier) {
    val active = selected == index
    NavigationBarItem(
        modifier = modifier,
        selected = active,
        onClick = { onSelect(index) },
        icon = {
            Icon(
                tabIcon(index),
                contentDescription = null,
                modifier = Modifier.size(if (active) 24.dp else 22.dp)
            )
        },
        label = {
            Text(
                tabLabel(index),
                fontSize = 10.sp,
                maxLines = 1,
                fontWeight = if (active) FontWeight.Bold else FontWeight.Medium
            )
        },
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = Accent,
            selectedTextColor = Accent,
            indicatorColor = Accent.copy(alpha = 0.14f),
            unselectedIconColor = Muted,
            unselectedTextColor = Muted
        )
    )
}
@Composable
private fun WalletBottomBar(selected: Int, onSelect: (Int) -> Unit, onAdd: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = SurfaceWhite.copy(alpha = 0.96f),
            tonalElevation = 2.dp,
            shadowElevation = 12.dp,
            border = androidx.compose.foundation.BorderStroke(1.dp, Line.copy(alpha = 0.7f))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().height(72.dp).padding(horizontal = 6.dp),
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
                        targetValue = 1.06f,
                        animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Reverse),
                        label = "fabScale"
                    )
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .graphicsLayer(scaleX = fabPulse, scaleY = fabPulse)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(Accent, Blue.copy(alpha = 0.85f), Accent)
                                )
                            )
                            .clickable(onClick = onAdd),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.Add,
                            contentDescription = "Add transaction",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
                WalletNavItem(2, selected, onSelect, Modifier.weight(1f))
                WalletNavItem(3, selected, onSelect, Modifier.weight(1f))
            }
        }
    }
}
private fun tabLabel(index: Int): String = when (index) {    0 -> "Transactions"    1 -> "Calendar"    2 -> "Statistics"    3 -> "Overview"    
else -> "Settings"}
private fun tabIcon(index: Int): ImageVector = when (index) {    0 -> Icons.AutoMirrored.Filled.List    1 -> Icons.Filled.DateRange    2 -> Icons.Filled.Star    3 -> Icons.Filled.Home    
else -> Icons.Filled.Settings}
// ---------------------------------------------------------------------------// Transactions tab// ---------------------------------------------------------------------------
private sealed interface TxRow {
data class DayHeader(val label: String, val income: Double, val expense: Double) : TxRow
data class Entry(val tx: Tx) : TxRow
}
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
onEditTransaction: (Tx) -> Unit,
onSettings: () -> Unit,
onOpeningBalance: (Tx) -> Unit) {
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
modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp)
) {
Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
SettingsGearButton(onClick = onSettings)
}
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
onClick = {
if (row.tx.category == "Opening Balance") onOpeningBalance(row.tx)
else selectedTx = row.tx
}
)
}            }        }    }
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
private fun ConfirmDeleteDialog(
title: String,
message: String,
confirmLabel: String = "Delete",
onConfirm: () -> Unit,
onDismiss: () -> Unit
) {
AlertDialog(
onDismissRequest = onDismiss,
containerColor = SurfaceWhite,
title = { Text(title, fontWeight = FontWeight.Bold) },
text = { Text(message) },
confirmButton = {
TextButton(onClick = { onDismiss(); onConfirm() }) {
Text(confirmLabel, color = Red, fontWeight = FontWeight.Bold)
}
},
dismissButton = {
TextButton(onClick = onDismiss) {
Text("Cancel", color = Muted)
}
}
)
}
@Composable
private fun EditOpeningBalanceDialog(vm: WalletViewModel, tx: Tx, onDismiss: () -> Unit) {
val context = LocalContext.current
var amount by remember { mutableStateOf(abs(tx.amount).toString()) }
var dateMillis by remember { mutableLongStateOf(tx.dateMillis) }
var calcTarget by remember { mutableStateOf(false) }
var error by remember { mutableStateOf<String?>(null) }
AlertDialog(
onDismissRequest = onDismiss,
containerColor = SurfaceWhite,
title = { Text("Opening balance", fontWeight = FontWeight.Bold) },
text = {
Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
Text("Change the starting balance of this wallet, or remove it.", color = Muted, fontSize = 11.sp)
Box {
OutlinedTextField(
value = amount,
onValueChange = { amount = normalizeAmountInput(it); error = null },
readOnly = true,
label = { Text("Amount") },
singleLine = true,
modifier = Modifier.fillMaxWidth()
)
Box(Modifier.matchParentSize().clickable { calcTarget = true })
}
Box {
OutlinedTextField(
value = dayFormat().format(Date(dateMillis)) + "  " + SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(dateMillis)),
onValueChange = {},
readOnly = true,
label = { Text("Date & time") },
modifier = Modifier.fillMaxWidth()
)
Box(Modifier.matchParentSize().clickable {
val cal = Calendar.getInstance().apply { timeInMillis = dateMillis }
DatePickerDialog(
context,
{ _, year, month, day ->
val picked = Calendar.getInstance().apply {
set(year, month, day, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE))
}
dateMillis = picked.timeInMillis
TimePickerDialog(
context,
{ _, hour, minute ->
dateMillis = Calendar.getInstance().apply {
timeInMillis = picked.timeInMillis
set(Calendar.HOUR_OF_DAY, hour)
set(Calendar.MINUTE, minute)
}.timeInMillis
},
cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true
).show()
},
cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)
).show()
})
}
error?.let { Text(it, color = Red, fontSize = 12.sp) }
}
},
confirmButton = {
TextButton(onClick = {
val value = amount.replace(",", ".").toDoubleOrNull()
if (value == null) { error = "Enter a valid amount."; return@TextButton }
vm.setOpeningBalance(tx.walletId, value, dateMillis)
onDismiss()
Toast.makeText(context, "Opening balance updated", Toast.LENGTH_SHORT).show()
}) { Text("Save", color = Green, fontWeight = FontWeight.Bold) }
},
dismissButton = {
Row {
TextButton(onClick = {
vm.setOpeningBalance(tx.walletId, 0.0, dateMillis)
onDismiss()
Toast.makeText(context, "Opening balance removed", Toast.LENGTH_SHORT).show()
}) { Text("Delete", color = Red) }
TextButton(onClick = onDismiss) { Text("Cancel", color = Muted) }
}
}
)
if (calcTarget) CalculatorDialog("Opening balance", amount, { amount = it }, { calcTarget = false })
}
@Composable
private fun TransactionDetailDialog(
tx: Tx,
vm: WalletViewModel,
onDismiss: () -> Unit,
onEdit: () -> Unit,
onDelete: () -> Unit) {
var confirmDelete by remember { mutableStateOf(false) }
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
TextButton(onClick = { confirmDelete = true }) {
Icon(Icons.Filled.Delete, contentDescription = null, tint = Red, modifier = Modifier.size(18.dp))
Spacer(Modifier.width(4.dp))
Text("Delete", color = Red, fontWeight = FontWeight.SemiBold)
}
TextButton(onClick = onDismiss) {
Text("Close", color = Muted)
}
}
}    )
if (confirmDelete) {
ConfirmDeleteDialog(
title = "Delete transaction?",
message = "This permanently deletes this transaction. This cannot be undone.",
onConfirm = onDelete,
onDismiss = { confirmDelete = false }
)
}
}
@Composable
private fun DetailLine(label: String, value: String) {
Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
Text(label, color = Muted, fontSize = 12.sp)
Text(value, color = Ink, fontSize = 12.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.End)    }}
// ---------------------------------------------------------------------------// Calendar tab// ---------------------------------------------------------------------------
@Composable
private fun CalendarTab(vm: WalletViewModel, onCreateWallet: () -> Unit, onSettings: () -> Unit) {
val today = remember { Calendar.getInstance() }
var year by rememberSaveable { mutableIntStateOf(today.get(Calendar.YEAR)) }
var month by rememberSaveable { mutableIntStateOf(today.get(Calendar.MONTH)) }
var selectedDay by rememberSaveable { mutableIntStateOf(today.get(Calendar.DAY_OF_MONTH)) }
val wallet = vm.wallets.firstOrNull { it.id == vm.selectedWalletId } ?: vm.wallets.firstOrNull()
val walletCurrency = wallet?.currency ?: vm.currency    
val monthStartCal = remember(year, month) {        
Calendar.getInstance().apply {            
set(year, month, 1, 0, 0, 0)            
set(Calendar.MILLISECOND, 0)        }    }
val monthEndCal = remember(year, month) {        (monthStartCal.clone() as Calendar).apply { add(Calendar.MONTH, 1) }    }
val monthTxs = vm.transactions.filter {
it.category != "Interest" &&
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
val selectedTxs = vm.transactions        .filter { it.category != "Interest" && it.walletId == wallet?.id && it.dateMillis >= selectedStart && it.dateMillis < selectedEnd }        .sortedByDescending { it.dateMillis }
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
SettingsGearButton(onClick = onSettings)
Spacer(Modifier.width(4.dp))
WalletSelector(vm = vm, onCreateWallet = onCreateWallet)        }
Row(
modifier = Modifier.fillMaxWidth(),
horizontalArrangement = Arrangement.spacedBy(8.dp)
) {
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
private fun StatisticsTab(vm: WalletViewModel, onCreateWallet: () -> Unit, onSettings: () -> Unit) {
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
SettingsGearButton(onClick = onSettings)
Spacer(Modifier.width(4.dp))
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
// ---------------------------------------------------------------------------// Person debt detail screen// ---------------------------------------------------------------------------
private data class PersonDebtEntry(
val id: String,
val label: String,
val caption: String,
val amount: Double,
val dateMillis: Long,
val kind: DebtKind,
val debt: Debt?,
val tx: Tx?)
@Composable
private fun PersonDebtScreen(
vm: WalletViewModel,
person: String,
onBack: () -> Unit,
onAdd: (DebtKind, String) -> Unit,
onEdit: (Debt) -> Unit,
onEditTx: (Tx) -> Unit) {
val context = LocalContext.current
val wallet = vm.wallets.firstOrNull { it.id == vm.selectedWalletId } ?: vm.wallets.firstOrNull()
val currency = wallet?.currency ?: vm.currency
val debts = vm.debts.filter { it.name == person }.sortedByDescending { it.dateMillis }
val entries = mutableListOf<PersonDebtEntry>()
debts.forEach { d ->
val cap = d.kind.label + "  \u00B7  " + SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(d.dateMillis)) +
(listOf(d.place, d.contact).filter { it.isNotBlank() }.joinToString("  \u00B7  ").let { if (it.isBlank()) "" else "  \u00B7  $it" }) +
(if (d.interest > 0.0) "  \u00B7  Interest ${money(d.interest, currency)}" else "") +
(if (d.description.isBlank()) "" else "  \u00B7  ${d.description}") +
(if (d.settled) "  \u00B7  Settled" else "")
entries.add(PersonDebtEntry(d.id, d.kind.label, cap, d.amount + d.interest, d.dateMillis, d.kind, d, null))
}
val primaryTxIds = debts.map { it.txId }.toSet()
vm.transactions
.filter { it.category == "Debt" && it.id !in primaryTxIds && it.note.startsWith(person, ignoreCase = true) }
.forEach { tx ->
val kind = when (tx.subCategory) {
"Repay" -> DebtKind.REPAY
"Collect" -> DebtKind.LEND_COLLECTION
"Borrow" -> DebtKind.BORROW
else -> DebtKind.LEND
}
entries.add(
PersonDebtEntry(
tx.id, kind.label,
"Debt  \u00B7  " + SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(tx.dateMillis)) +
(if (tx.note.isBlank()) "" else "  \u00B7  ${tx.note}"),
tx.amount, tx.dateMillis, kind, null, tx
)
)
}
val sortedEntries = entries.sortedByDescending { it.dateMillis }
val net = debts.filter { !it.settled }.sumOf { d ->
when (d.kind) {
DebtKind.BORROW -> -d.amount
DebtKind.LEND -> d.amount
else -> 0.0
}
}
var pendingDelete by remember { mutableStateOf<Debt?>(null) }
Column(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
Row(modifier = Modifier.fillMaxWidth().padding(top = 14.dp), verticalAlignment = Alignment.CenterVertically) {
IconButton(onClick = onBack) {
Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back", tint = Ink, modifier = Modifier.size(36.dp))
}
Column(modifier = Modifier.weight(1f)) {
Text("DEBT TRANSACTIONS", color = Muted, fontSize = 10.sp, letterSpacing = 1.6.sp, fontWeight = FontWeight.SemiBold)
Text(person, color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
}
Text(
signedMoney(net, currency, net >= 0.0),
color = if (net >= 0.0) Green else Red,
fontSize = 12.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.End
)
}
Spacer(Modifier.height(10.dp))
Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
OutlinedButton(onClick = { onAdd(DebtKind.BORROW, person) }, modifier = Modifier.weight(1f)) {
Text("+ Borrow", fontSize = 11.sp, fontWeight = FontWeight.Bold)
}
OutlinedButton(onClick = { onAdd(DebtKind.REPAY, person) }, modifier = Modifier.weight(1f)) {
Text("Repay", fontSize = 11.sp, fontWeight = FontWeight.Bold)
}
}
Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
OutlinedButton(onClick = { onAdd(DebtKind.LEND, person) }, modifier = Modifier.weight(1f)) {
Text("+ Lend", fontSize = 11.sp, fontWeight = FontWeight.Bold)
}
OutlinedButton(onClick = { onAdd(DebtKind.LEND_COLLECTION, person) }, modifier = Modifier.weight(1f)) {
Text("Collect", fontSize = 11.sp, fontWeight = FontWeight.Bold)
}
}
Spacer(Modifier.height(10.dp))
Column(modifier = Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState())) {
if (sortedEntries.isEmpty()) {
Text("No debt transactions for $person.", color = Muted, fontSize = 12.sp)
} else {
sortedEntries.groupBy { friendlyDay(it.dateMillis) }.forEach { (dayLabel, dayEntries) ->
Text(dayLabel, color = Muted, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 8.dp, bottom = 2.dp))
dayEntries.forEach { entry ->
Row(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(10.dp))
.background(Field)
.clickable {
if (entry.debt != null) onEdit(entry.debt)
else entry.tx?.let { onEditTx(it) }
}
.padding(horizontal = 10.dp, vertical = 8.dp),
verticalAlignment = Alignment.CenterVertically
) {
Column(modifier = Modifier.weight(1f)) {
Text(entry.label, color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
Text(entry.caption, color = Muted, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
}
Text(
money(entry.amount, currency),
color = when (entry.kind) {
DebtKind.BORROW, DebtKind.LEND_COLLECTION -> Amber
DebtKind.REPAY, DebtKind.LEND -> Blue
},
fontSize = 12.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.End
)
if (entry.debt != null) {
IconButton(onClick = { pendingDelete = entry.debt }, modifier = Modifier.size(32.dp)) {
Icon(Icons.Filled.Delete, contentDescription = "Delete debt", tint = Red, modifier = Modifier.size(18.dp))
}
}
}
Spacer(Modifier.height(4.dp))
}
}
}
}
Spacer(Modifier.height(88.dp))
}
pendingDelete?.let { debt ->
ConfirmDeleteDialog(
title = "Delete debt?",
message = "This permanently deletes \"" + debt.kind.label + " " + money(debt.amount, currency) + "\" and its linked transactions. This cannot be undone.",
onConfirm = {
vm.deleteDebt(debt.id)
pendingDelete = null
Toast.makeText(context, translateText("Debt deleted", vm.languageCode), Toast.LENGTH_SHORT).show()
},
onDismiss = { pendingDelete = null }
)
}
}
// ---------------------------------------------------------------------------// Overview tab// ---------------------------------------------------------------------------
@Composable
private fun OverviewTab(
vm: WalletViewModel,
onSeeAll: () -> Unit,
onCreateWallet: () -> Unit,
onSettings: () -> Unit,
onOpenPerson: (String) -> Unit) {
val selectedWallet = vm.wallets.firstOrNull { it.id == vm.selectedWalletId } ?: vm.wallets.firstOrNull()
val selectedCurrency = selectedWallet?.currency ?: vm.currency    
val totalsByCurrency = vm.wallets        .groupBy { it.currency }        .map { (code, list) -> code to list.sumOf { vm.walletBalance(it.id) } }        .sortedBy { it.first }
val recent = vm.transactions.filter {
it.category != "Interest" && (selectedWallet == null || it.walletId == selectedWallet.id)
}.sortedByDescending { it.dateMillis }
var showAddDebt by remember { mutableStateOf(false) }
var walletCurrencyMenu by remember { mutableStateOf<String?>(null) }
var pendingDeleteWallet by remember { mutableStateOf<Wallet?>(null) }
var pendingDeleteDebt by remember { mutableStateOf<Debt?>(null) }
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
SettingsGearButton(onClick = onSettings)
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
Text("Drag the handle to rearrange wallets.", color = Muted, fontSize = 9.sp)
val fallbackRowHeight = with(LocalDensity.current) { 96.dp.toPx() }
LazyColumn(modifier = Modifier.fillMaxWidth().heightIn(max = 240.dp)) {
itemsIndexed(vm.wallets, key = { _, item -> item.id }) { _, wallet ->
var rowHeightPx by remember { mutableFloatStateOf(0f) }
var dragTotal by remember { mutableFloatStateOf(0f) }
var isDragging by remember { mutableStateOf(false) }
val balance = vm.walletBalance(wallet.id)
val groupTotal = totalsByCurrency.firstOrNull { it.first == wallet.currency }?.second ?: 0.0                
val share = if (groupTotal > 0) (balance / groupTotal).toFloat().coerceIn(0f, 1f)
else 0f                
val isSelected = wallet.id == vm.selectedWalletId
Column(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(10.dp))
.background(if (isDragging) Field else Color.Transparent)
.padding(vertical = 7.dp)
.onSizeChanged { rowHeightPx = it.height.toFloat() }
) {
Row(verticalAlignment = Alignment.CenterVertically) {
Icon(
Icons.Filled.Menu,
contentDescription = "Drag to rearrange",
tint = if (isDragging) Accent else Muted,
modifier = Modifier
.size(28.dp)
.clip(RoundedCornerShape(6.dp))
.pointerInput(wallet.id) {
detectDragGestures(
onDragStart = { dragTotal = 0f; isDragging = true },
onDrag = { change, amount ->
change.consume()
dragTotal += amount.y
val height = if (rowHeightPx > 0f) rowHeightPx else fallbackRowHeight
while (abs(dragTotal) >= height) {
val direction = if (dragTotal > 0) 1 else -1
val from = vm.wallets.indexOfFirst { it.id == wallet.id }
val to = (from + direction).coerceIn(0, vm.wallets.lastIndex)
if (to == from) { dragTotal = 0f; break }
vm.reorderWallets(from, to)
dragTotal -= direction * height
}
},
onDragEnd = { dragTotal = 0f; isDragging = false },
onDragCancel = { dragTotal = 0f; isDragging = false }
)
}
)
Spacer(Modifier.width(4.dp))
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
modifier = Modifier.fillMaxWidth(share).fillMaxHeight()
.clip(RoundedCornerShape(3.dp)).background(Green)
)                    }                }            }            }        }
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
filteredDebts.groupBy { it.name }.forEach { (person, entries) ->
val net = entries.filter { !it.settled }.sumOf { d ->
when (d.kind) {
DebtKind.BORROW -> -d.amount
DebtKind.LEND -> d.amount
else -> 0.0
}
}
Row(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(10.dp))
.background(Field)
.clickable { onOpenPerson(person) }
.padding(horizontal = 10.dp, vertical = 10.dp),
verticalAlignment = Alignment.CenterVertically
) {
Column(modifier = Modifier.weight(1f)) {
Text(person, color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
Text(
"${entries.size} transaction" + (if (entries.size == 1) "" else "s") + "  \u00B7  View, edit, interest, repay & collect",
color = Muted, fontSize = 10.sp
)
}
Text(
signedMoney(net, selectedCurrency, net >= 0.0),
color = if (net >= 0.0) Green else Red,
fontSize = 12.sp,
fontWeight = FontWeight.Bold,
textAlign = TextAlign.End
)
Spacer(Modifier.width(4.dp))
Icon(
Icons.AutoMirrored.Filled.KeyboardArrowRight,
contentDescription = "Open",
tint = Muted, modifier = Modifier.size(18.dp)
)
}
Spacer(Modifier.height(4.dp))
}                }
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
pendingDeleteDebt?.let { debt ->
ConfirmDeleteDialog(
title = "Delete debt?",
message = "This permanently deletes \"" + debt.kind.label + " " + money(debt.amount, selectedCurrency) + "\" and its linked transactions. This cannot be undone.",
onConfirm = {
vm.deleteDebt(debt.id)
pendingDeleteDebt = null
Toast.makeText(context, translateText("Debt deleted", vm.languageCode), Toast.LENGTH_SHORT).show()
},
onDismiss = { pendingDeleteDebt = null }
)
}
Spacer(Modifier.height(88.dp))    }}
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
private fun ContactPickerDialog(onDismiss: () -> Unit, onPick: (String, String) -> Unit) {
    val context = LocalContext.current
    var query by remember { mutableStateOf("") }
    var permissionGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, android.Manifest.permission.READ_CONTACTS) ==
                android.content.pm.PackageManager.PERMISSION_GRANTED
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        permissionGranted = granted
        if (!granted) Toast.makeText(context, "Contacts permission denied", Toast.LENGTH_SHORT).show()
    }
    val contacts = remember(query, permissionGranted) {
        val found = mutableListOf<Pair<String, String>>()
        if (permissionGranted) {
            val selection = if (query.isBlank()) null
            else "${ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME} LIKE ? OR ${ContactsContract.CommonDataKinds.Phone.NUMBER} LIKE ?"
            val args = if (query.isBlank()) null else arrayOf("%$query%", "%$query%")
            context.contentResolver.query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                arrayOf(
                    ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                    ContactsContract.CommonDataKinds.Phone.NUMBER
                ),
                selection, args, "${ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME} ASC"
            )?.use { c ->
                val nameIndex = c.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
                val numberIndex = c.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)
                while (c.moveToNext()) {
                    val displayName = if (nameIndex >= 0) c.getString(nameIndex) ?: "" else ""
                    val number = if (numberIndex >= 0) c.getString(numberIndex) ?: "" else ""
                    if (number.isNotBlank() && found.none { it.second == number }) found.add(displayName to number)
                }
            }
        }
        found.take(200)
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = SurfaceWhite,
        title = { Text("Pick a contact", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (!permissionGranted) {
                    Text("Contacts permission is required to pick a contact.", color = Muted, fontSize = 12.sp)
                    TextButton(onClick = { permissionLauncher.launch(android.Manifest.permission.READ_CONTACTS) }) {
                        Text("Grant permission", color = Green, fontWeight = FontWeight.SemiBold)
                    }
                } else {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        label = { Text("Search name or number") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (contacts.isEmpty()) {
                        Text("No contacts found.", color = Muted, fontSize = 12.sp)
                    } else {
                        LazyColumn(modifier = Modifier.heightIn(max = 320.dp)) {
                            items(contacts) { (name, number) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { onPick(name, number) }
                                        .padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(name.ifBlank { number }, color = Ink, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                                        if (name.isNotBlank()) Text(number, color = Muted, fontSize = 10.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close", color = Muted) } }
    )
}
@Composable
private fun AddDebtDialog(
vm: WalletViewModel,
onDismiss: () -> Unit,
existing: Debt? = null,
initialKind: DebtKind = DebtKind.BORROW,
initialName: String = "") {
var kind by remember { mutableStateOf(existing?.kind ?: initialKind) }
var name by remember { mutableStateOf(existing?.name ?: initialName) }
var place by remember { mutableStateOf(existing?.place ?: "") }
var contact by remember { mutableStateOf(existing?.contact ?: "") }
var amount by remember { mutableStateOf(existing?.amount?.toString() ?: "") }
var interest by remember { mutableStateOf(existing?.interest?.toString() ?: "") }
var description by remember { mutableStateOf(existing?.description ?: "") }
var linkedId by remember { mutableStateOf<String?>(null) }
var linkMenu by remember { mutableStateOf(false) }
var personMenu by remember { mutableStateOf(false) }
var dateMillis by remember { mutableLongStateOf(existing?.dateMillis ?: System.currentTimeMillis()) }
var calcTarget by remember { mutableStateOf(false) }
var error by remember { mutableStateOf<String?>(null) }
val context = LocalContext.current
var showContactPicker by remember { mutableStateOf(false) }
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
trailingIcon = {
IconButton(onClick = { showContactPicker = true }) {
Icon(Icons.Filled.Person, contentDescription = "Pick contact", tint = Green)
}
},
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
if (kind == DebtKind.REPAY || kind == DebtKind.LEND_COLLECTION) {
OutlinedTextField(
value = interest,
onValueChange = { interest = normalizeAmountInput(it); error = null },
label = { Text("Interest amount (optional)") },
singleLine = true,
modifier = Modifier.fillMaxWidth()
)
}
OutlinedTextField(
value = description,
onValueChange = { description = capitalizeFirst(it) },
label = { Text("Description note (optional)") },
singleLine = true,
modifier = Modifier.fillMaxWidth()
)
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
val intValue = if (interest.isBlank()) 0.0 else interest.replace(",", ".").toDoubleOrNull()
if (intValue == null || intValue < 0.0) {
error = "Enter a valid interest amount."
return@TextButton
}
if (linked != null) {
vm.addDebt("", 0.0, kind, linked.id, dateMillis, place = place, contact = contact, interest = intValue, description = description)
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
vm.updateDebt(existing.id, name, amt, kind, dateMillis, place, contact, intValue, description)                    }
else {
vm.addDebt(name, amt, kind, dateMillis = dateMillis, place = place, contact = contact, interest = intValue, description = description)                    }
onDismiss()                }            }) {
Text(if (existing == null) "Add" else "Save", color = Green, fontWeight = FontWeight.Bold) }        },        
dismissButton = {
TextButton(onClick = onDismiss) {
Text("Cancel", color = Muted) }        }    )
if (calcTarget) {
CalculatorDialog("Amount", amount, { amount = it }, { calcTarget = false })    }
if (showContactPicker) {
ContactPickerDialog(
onDismiss = { showContactPicker = false },
onPick = { pickedName, number ->
contact = number
if (name.isBlank() && pickedName.isNotBlank()) name = capitalizeFirst(pickedName)
showContactPicker = false
}
)
}
}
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
var textSizeMenu by remember { mutableStateOf(false) }
var displaySizeMenu by remember { mutableStateOf(false) }
var confirmClear by remember { mutableStateOf(false) }
var confirmClearAll by remember { mutableStateOf(false) }
var pendingClearWallet by remember { mutableStateOf<Wallet?>(null) }
var editingCategory by remember { mutableStateOf<CategoryGroup?>(null) }
var addingCategoryFor by remember { mutableStateOf<Boolean?>(null) }
var categoryWindowFor by remember { mutableStateOf<Boolean?>(null) }
var backupMenu by remember { mutableStateOf<String?>(null) }
var confirmUnlink by remember { mutableStateOf(false) }
var confirmRestore by remember { mutableStateOf(false) }
var restoreKind by remember { mutableStateOf("local") }
val dbRestoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
if (uri != null) {
val restored = runCatching {
BackupManager.restoreFromUri(context, uri)
}
restored.onSuccess {
runCatching { vm.reload() }
Toast.makeText(context, translateText("Database restored", vm.languageCode), Toast.LENGTH_SHORT).show()
}.onFailure {
Toast.makeText(context, translateText("Restore failed", vm.languageCode), Toast.LENGTH_SHORT).show()
}
}
}
// Opens the Google Drive app's own file picker instead of the system file picker.
val driveRestoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
val uri = result.data?.data
if (result.resultCode == android.app.Activity.RESULT_OK && uri != null) {
val restored = runCatching {
BackupManager.restoreFromUri(context, uri)
}
restored.onSuccess {
runCatching { vm.reload() }
Toast.makeText(context, translateText("Database restored", vm.languageCode), Toast.LENGTH_SHORT).show()
}.onFailure {
Toast.makeText(context, translateText("Restore failed", vm.languageCode), Toast.LENGTH_SHORT).show()
}
}
}
fun launchDriveRestore() {
val storedUri = vm.driveBackupFolderUri.takeIf { it.isNotBlank() }?.let { runCatching { it.toUri() }.getOrNull() }
if (storedUri != null && GoogleDriveBackup.hasPersistedUriPermission(context, storedUri)) {
val backupUri = if (android.provider.DocumentsContract.isTreeUri(storedUri)) {
GoogleDriveBackup.findDriveBackupFile(context, storedUri)
} else {
storedUri
}
if (backupUri != null) {
runCatching { BackupManager.restoreFromUri(context, backupUri) }
.onSuccess {
runCatching { vm.reload() }
Toast.makeText(context, translateText("Database restored", vm.languageCode), Toast.LENGTH_SHORT).show()
}
.onFailure {
Toast.makeText(context, translateText("Restore failed", vm.languageCode), Toast.LENGTH_SHORT).show()
}
return
}
}
runCatching {
driveRestoreLauncher.launch(googleDrivePickIntent())
}.onFailure {
dbRestoreLauncher.launch(arrayOf("*/*"))
}
}
// Saves through the system document picker, where Google Drive is a selectable destination.
val driveFolderLauncher = rememberLauncherForActivityResult(
object : ActivityResultContracts.CreateDocument(GoogleDriveBackup.BACKUP_MIME) {
override fun createIntent(context: Context, input: String): android.content.Intent =
super.createIntent(context, input).apply {
addFlags(android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION or android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION or android.content.Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
val existing = vm.driveBackupFolderUri.takeIf { it.isNotBlank() }?.let { runCatching { it.toUri() }.getOrNull() }
if (existing != null && GoogleDriveBackup.hasPersistedUriPermission(context, existing)) {
putExtra(android.provider.DocumentsContract.EXTRA_INITIAL_URI, existing)
}
}
}
) { uri ->
if (uri != null) {
val flags = android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION or android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION
runCatching { context.contentResolver.takePersistableUriPermission(uri, flags) }
.onFailure {
runCatching { context.contentResolver.takePersistableUriPermission(uri, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION) }
runCatching { context.contentResolver.takePersistableUriPermission(uri, android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION) }
}
val oldUri = vm.driveBackupFolderUri.takeIf { it.isNotBlank() }?.let { runCatching { it.toUri() }.getOrNull() }
if (oldUri != null && oldUri != uri) {
runCatching { context.contentResolver.releasePersistableUriPermission(oldUri, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION or android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION) }
if (!android.provider.DocumentsContract.isTreeUri(oldUri)) {
runCatching { android.provider.DocumentsContract.deleteDocument(context.contentResolver, oldUri) }
}
}
vm.changeDriveBackupFolderUri(uri.toString())
if (!vm.driveAutoBackupEnabled) vm.setDriveAutoBackup(true)
val hasPermission = GoogleDriveBackup.hasPersistedUriPermission(context, uri)
val ok = hasPermission && vm.backupDriveNow(context)
Toast.makeText(
context,
when {
ok -> "Google Drive backup saved: " + GoogleDriveBackup.DRIVE_BACKUP_FILE_NAME
!hasPermission -> "Drive backup file selected, but permission was not granted. Please choose again."
else -> "Drive backup file saved, but backup failed"
},
Toast.LENGTH_LONG
).show()
}
}
fun launchDriveBackup() {
val treeUri = vm.driveBackupFolderUri.takeIf { it.isNotBlank() }?.let { runCatching { it.toUri() }.getOrNull() }
if (treeUri != null) {
if (!GoogleDriveBackup.hasPersistedUriPermission(context, treeUri)) {
Toast.makeText(context, "Drive folder access expired. Please choose the folder again.", Toast.LENGTH_LONG).show()
driveFolderLauncher.launch(GoogleDriveBackup.DRIVE_BACKUP_FILE_NAME)
return
}
val ok = vm.backupDriveNow(context)
Toast.makeText(
context,
if (ok) translateText("Google backup saved", vm.languageCode) + ": " + GoogleDriveBackup.FOLDER_NAME + "/" + GoogleDriveBackup.DRIVE_BACKUP_FILE_NAME
else translateText("Backup failed", vm.languageCode),
Toast.LENGTH_LONG
).show()
return
}
driveFolderLauncher.launch(GoogleDriveBackup.DRIVE_BACKUP_FILE_NAME)
}
// Saves straight into the folder selected in Settings — no location prompt.
val writePermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
if (granted) {
val ok = vm.backupLocalNow(context)
Toast.makeText(
context,
if (ok) translateText("Database backup saved", vm.languageCode)
else translateText("Backup failed", vm.languageCode),
Toast.LENGTH_LONG
).show()
} else {
Toast.makeText(context, "Storage permission is required to save backups", Toast.LENGTH_LONG).show()
}
}
fun saveLocalBackup() {
if (!GoogleDriveBackup.hasStoragePermission(context)) {
writePermissionLauncher.launch(android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
return
}
val localOk = vm.backupLocalNow(context)
if (localOk) {
val where = GoogleDriveBackup.localBackupDir(vm.localBackupPath).name
Toast.makeText(context, translateText("Database backup saved", vm.languageCode) + ": $where", Toast.LENGTH_LONG).show()
} else {
Toast.makeText(context, translateText("Backup failed", vm.languageCode), Toast.LENGTH_SHORT).show()
}
}
// Choose the default folder used for local database backups.
val localFolderLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
if (uri != null) {
val flags = android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION or android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION
runCatching { context.contentResolver.takePersistableUriPermission(uri, flags) }
.onFailure {
runCatching { context.contentResolver.takePersistableUriPermission(uri, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION) }
runCatching { context.contentResolver.takePersistableUriPermission(uri, android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION) }
}
val path = GoogleDriveBackup.treeUriToPath(uri)
if (path != null) {
vm.changeLocalBackupPath(path, uri.toString())
Toast.makeText(context, "Local backup folder: $path", Toast.LENGTH_LONG).show()
} else {
Toast.makeText(context, "Choose a folder on device storage.", Toast.LENGTH_LONG).show()
}
}
}
val excelLauncher = rememberLauncherForActivityResult(
object : ActivityResultContracts.CreateDocument("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet") {
override fun createIntent(context: Context, input: String): android.content.Intent =
super.createIntent(context, input).apply {
val tree = vm.localBackupTreeUri.takeIf { it.isNotBlank() }?.let { runCatching { it.toUri() }.getOrNull() }
if (tree != null) {
val doc = runCatching {
android.provider.DocumentsContract.buildDocumentUriUsingTree(tree, android.provider.DocumentsContract.getTreeDocumentId(tree))
}.getOrNull()
if (doc != null) putExtra(android.provider.DocumentsContract.EXTRA_INITIAL_URI, doc)
}
}
}
) { uri ->
if (uri != null) {
runCatching { BackupManager.exportTransactionsXlsx(context, uri, vm.selectedWalletId) }
.onSuccess { Toast.makeText(context, translateText("Excel exported", vm.languageCode), Toast.LENGTH_SHORT).show() }
.onFailure { Toast.makeText(context, translateText("Export failed", vm.languageCode), Toast.LENGTH_SHORT).show() }
}
}
val csvLauncher = rememberLauncherForActivityResult(
object : ActivityResultContracts.CreateDocument("text/csv") {
override fun createIntent(context: Context, input: String): android.content.Intent =
super.createIntent(context, input).apply {
val tree = vm.localBackupTreeUri.takeIf { it.isNotBlank() }?.let { runCatching { it.toUri() }.getOrNull() }
if (tree != null) {
val doc = runCatching {
android.provider.DocumentsContract.buildDocumentUriUsingTree(tree, android.provider.DocumentsContract.getTreeDocumentId(tree))
}.getOrNull()
if (doc != null) putExtra(android.provider.DocumentsContract.EXTRA_INITIAL_URI, doc)
}
}
}
) { uri ->
if (uri != null) {
runCatching { BackupManager.exportTransactions(context, uri, false, vm.selectedWalletId) }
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
// The language picker card + dialog always stay in English, even when the app language changes.
CompositionLocalProvider(LocalLanguageCode provides "en") {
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
Text(selectedLang.name, color = Ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
Text(selectedLang.englishName, color = Muted, fontSize = 11.sp)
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
Text(lang.name, color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
Text(lang.englishName, color = Muted, fontSize = 11.sp)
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
themeMenu = false                            }                        )                    }                }            }
Spacer(Modifier.height(12.dp))
Text("Text size", color = Muted, fontSize = 11.sp)
Spacer(Modifier.height(6.dp))
Box {
val textSizeLabel = when (vm.textScale) {
0.85f -> "Small"
1.15f -> "Large"
1.3f -> "Extra Large"
else -> "Default"
}
OutlinedTextField(
value = textSizeLabel,
onValueChange = {},
readOnly = true,
label = { Text("Text size") },
trailingIcon = { Icon(if (textSizeMenu) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown, contentDescription = null) },
modifier = Modifier.fillMaxWidth()
)
Box(modifier = Modifier.matchParentSize().clickable { textSizeMenu = true })
DropdownMenu(expanded = textSizeMenu, onDismissRequest = { textSizeMenu = false }, modifier = Modifier.background(SurfaceWhite)) {
listOf("Small" to 0.85f, "Default" to 1.0f, "Large" to 1.15f, "Extra Large" to 1.3f).forEach { (label, scale) ->
DropdownMenuItem(
text = { Text(label, color = Ink, fontWeight = if (vm.textScale == scale) FontWeight.Bold else FontWeight.Normal) },
trailingIcon = { if (vm.textScale == scale) Icon(Icons.Filled.Check, contentDescription = null, tint = Green, modifier = Modifier.size(18.dp)) },
onClick = { vm.updateTextScale(scale); textSizeMenu = false }
)
}
}
}
Spacer(Modifier.height(12.dp))
Text("Display size (DPI)", color = Muted, fontSize = 11.sp)
Spacer(Modifier.height(6.dp))
Box {
val displaySizeLabel = when (vm.displayScale) {
0.85f -> "Small"
1.1f -> "Large"
1.2f -> "Extra Large"
else -> "Default"
}
OutlinedTextField(
value = displaySizeLabel,
onValueChange = {},
readOnly = true,
label = { Text("Display size") },
trailingIcon = { Icon(if (displaySizeMenu) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown, contentDescription = null) },
modifier = Modifier.fillMaxWidth()
)
Box(modifier = Modifier.matchParentSize().clickable { displaySizeMenu = true })
DropdownMenu(expanded = displaySizeMenu, onDismissRequest = { displaySizeMenu = false }, modifier = Modifier.background(SurfaceWhite)) {
listOf("Small" to 0.85f, "Default" to 1.0f, "Large" to 1.1f, "Extra Large" to 1.2f).forEach { (label, scale) ->
DropdownMenuItem(
text = { Text(label, color = Ink, fontWeight = if (vm.displayScale == scale) FontWeight.Bold else FontWeight.Normal) },
trailingIcon = { if (vm.displayScale == scale) Icon(Icons.Filled.Check, contentDescription = null, tint = Green, modifier = Modifier.size(18.dp)) },
onClick = { vm.updateDisplayScale(scale); displaySizeMenu = false }
)
}
}
}        }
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
onClick = { confirmUnlink = true },
modifier = Modifier.align(Alignment.End)
) {
Text(translateText("Unlink", vm.languageCode), color = Red, fontSize = 11.sp)
}
}
}
Spacer(Modifier.height(4.dp))

Column(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(12.dp))
.background(Field)
.padding(12.dp)
) {
Text("GOOGLE DRIVE BACKUP FILE", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
Spacer(Modifier.height(4.dp))
Text(
if (vm.driveBackupFolderUri.isBlank()) "Not selected"
else GoogleDriveBackup.DRIVE_BACKUP_FILE_NAME,
color = Ink, fontSize = 12.sp, fontWeight = FontWeight.Medium
)
Text("Auto backup saves to this Google Drive file: " + GoogleDriveBackup.DRIVE_BACKUP_FILE_NAME, color = Muted, fontSize = 10.sp)
}

Column(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(12.dp))
.background(Field)
.padding(12.dp)
) {
Row(
modifier = Modifier.fillMaxWidth(),
horizontalArrangement = Arrangement.SpaceBetween,
verticalAlignment = Alignment.CenterVertically
) {
Column(modifier = Modifier.weight(1f)) {
Text("Auto backup to Google Drive", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
Text("Daily and when you leave the app, to " + GoogleDriveBackup.FOLDER_NAME + "/" + GoogleDriveBackup.DRIVE_BACKUP_FILE_NAME, color = Muted, fontSize = 10.sp)
}
Switch(
checked = vm.driveAutoBackupEnabled,
onCheckedChange = { enabled ->
if (enabled && vm.driveBackupFolderUri.isBlank()) {
driveFolderLauncher.launch(GoogleDriveBackup.DRIVE_BACKUP_FILE_NAME)
}
vm.setDriveAutoBackup(enabled)
},
colors = SwitchDefaults.colors(checkedThumbColor = SurfaceWhite, checkedTrackColor = Green)
)
}
if (vm.lastDriveBackupTime > 0) {
Spacer(Modifier.height(6.dp))
val fmt = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
Text("Last Drive backup: " + fmt.format(Date(vm.lastDriveBackupTime)), color = Muted, fontSize = 10.sp)
}
}

Spacer(Modifier.height(4.dp))

Button(
onClick = {
if (!isGoogleDriveInstalled(context)) {
openGoogleDrivePlayStore(context, vm.languageCode)
} else if (vm.linkedGoogleAccount.isNullOrBlank()) {
showAccountDialogInSettings = true
} else if (vm.driveBackupFolderUri.isBlank()) {
driveFolderLauncher.launch(GoogleDriveBackup.DRIVE_BACKUP_FILE_NAME)
} else {
backupMenu = null
launchDriveBackup()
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
restoreKind = "drive"
confirmRestore = true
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
Column(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(12.dp))
.background(Field)
.padding(12.dp)
) {
Row(
modifier = Modifier.fillMaxWidth(),
horizontalArrangement = Arrangement.SpaceBetween,
verticalAlignment = Alignment.CenterVertically
) {
Column(modifier = Modifier.weight(1f)) {
Text("Daily & on-close backup", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
Text("Save the database once a day and when you leave the app.", color = Muted, fontSize = 10.sp)
}
Switch(
checked = vm.localBackupEnabled,
onCheckedChange = { vm.setLocalBackup(it) },
colors = SwitchDefaults.colors(checkedThumbColor = SurfaceWhite, checkedTrackColor = Green)
)
}
if (vm.lastLocalBackupTime > 0) {
Spacer(Modifier.height(6.dp))
val fmt = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
Text("Last local backup: " + fmt.format(Date(vm.lastLocalBackupTime)), color = Muted, fontSize = 10.sp)
}
}
Spacer(Modifier.height(10.dp))
Column(
modifier = Modifier
.fillMaxWidth()
.clip(RoundedCornerShape(12.dp))
.background(Field)
.padding(12.dp)
) {
Text("DEFAULT LOCAL BACKUP FOLDER", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
Spacer(Modifier.height(4.dp))
Text(
GoogleDriveBackup.localBackupDir(vm.localBackupPath).absolutePath,
color = Ink, fontSize = 12.sp, fontWeight = FontWeight.Medium,
modifier = Modifier.fillMaxWidth()
)
TextButton(onClick = { localFolderLauncher.launch(null) }) {
Text("Change folder", color = Blue, fontWeight = FontWeight.Bold)
}
}
Spacer(Modifier.height(10.dp))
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
saveLocalBackup()
}
.padding(vertical = 12.dp)
)
Text("Saved directly to the backup folder chosen in Settings, without asking again.", color = Muted, fontSize = 10.sp)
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
restoreKind = "local"
confirmRestore = true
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
val exportName = vm.wallets.firstOrNull { it.id == vm.selectedWalletId }?.name?.replace(Regex("[\\\\/:*?\"<>|]"), "_")?.trim()?.ifBlank { "Wallet" } ?: "Wallet"
excelLauncher.launch("$exportName.xlsx")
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
val exportName = vm.wallets.firstOrNull { it.id == vm.selectedWalletId }?.name?.replace(Regex("[\\\\/:*?\"<>|]"), "_")?.trim()?.ifBlank { "Wallet" } ?: "Wallet"
csvLauncher.launch("$exportName.csv")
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
onDismiss = { categoryWindowFor = null }        )    }
if (confirmUnlink) {
ConfirmDeleteDialog(
title = "Unlink Google account?",
message = "This removes the linked Google account from this app. Backups already saved in Drive are not affected.",
onConfirm = {
vm.setGoogleAccount(null)
confirmUnlink = false
Toast.makeText(context, translateText("Google account unlinked", vm.languageCode), Toast.LENGTH_SHORT).show()
},
onDismiss = { confirmUnlink = false }
)
}
if (confirmRestore) {
ConfirmDeleteDialog(
title = "Restore backup?",
message = "This replaces ALL current wallets, transactions and debts with the data in the backup file. This cannot be undone.",
confirmLabel = "Restore",
onConfirm = {
confirmRestore = false
if (restoreKind == "drive") launchDriveRestore()
else dbRestoreLauncher.launch(arrayOf("*/*"))
},
onDismiss = { confirmRestore = false }
)
}
}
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
var confirmDelete by remember { mutableStateOf(false) }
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
TextButton(onClick = { confirmDelete = true }) {
Text("Delete", color = Red) }                }
TextButton(onClick = onDismiss) {
Text("Cancel", color = Muted) }            }        }    )
pendingCrop?.let { uri ->
CropImageDialog(uri, onDismiss = { pendingCrop = null }, onCropped = { icon = it; error = null; pendingCrop = null })
}
if (confirmDelete) {
ConfirmDeleteDialog(
title = "Delete subcategory?",
message = "This removes \"$title\" from this category. Tap Save in the category dialog to apply.",
onConfirm = { onDelete?.invoke() },
onDismiss = { confirmDelete = false }
)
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
var txMode by remember { mutableIntStateOf(if (existing == null) 0 else if (existing.income) 1 else 0) } // 0 = expense, 1 = income, 2 = transfer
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
context,
{ _, pickedYear, pickedMonth, pickedDay ->
val picked = Calendar.getInstance().apply {
set(pickedYear, pickedMonth, pickedDay, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE))
set(Calendar.MILLISECOND, 0)
}
dateMillis = picked.timeInMillis
TimePickerDialog(
context,
{ _, hour, minute ->
dateMillis = Calendar.getInstance().apply {
timeInMillis = picked.timeInMillis
set(Calendar.HOUR_OF_DAY, hour)
set(Calendar.MINUTE, minute)
}.timeInMillis
},
cal.get(Calendar.HOUR_OF_DAY),
cal.get(Calendar.MINUTE),
true
).show()
},
cal.get(Calendar.YEAR),
cal.get(Calendar.MONTH),
cal.get(Calendar.DAY_OF_MONTH)
).show()
}
)                }            }        },        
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
