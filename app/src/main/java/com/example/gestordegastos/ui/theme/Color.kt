package com.example.gestordegastos.ui.theme

import androidx.compose.ui.graphics.Color

// Acentos principales
val Primary = Color(0xFFC89B6D)      // arena suave
val OnPrimary = Color(0xFF3B2A18)
val PrimaryContainer = Color(0xFFF3E3D2)
val OnPrimaryContainer = Color(0xFF3B2A18)

val Secondary = Color(0xFFA8B79A)    // verde oliva claro
val OnSecondary = Color(0xFF2C3523)
val SecondaryContainer = Color(0xFFE4EADD)
val OnSecondaryContainer = Color(0xFF2C3523)

val Tertiary = Color(0xFFD08C73)     // terracota suave
val OnTertiary = Color(0xFF3E1F15)
val TertiaryContainer = Color(0xFFF5DDD3)
val OnTertiaryContainer = Color(0xFF3E1F15)

// Error
val Error = Color(0xFFC65A5A)
val OnError = Color.White
val ErrorContainer = Color(0xFFF6DADA)
val OnErrorContainer = Color(0xFF5C1F1F)

// ---------- Tema claro (único tema de la app) ----------

val BackgroundLight = Color(0xFFF7F3EE)      // crema claro
val OnBackgroundLight = Color(0xFF3A2F27)

val SurfaceLight = Color(0xFFFFFBF7)         // tarjetas
val OnSurfaceLight = Color(0xFF3A2F27)

val SurfaceVariantLight = Color(0xFFF0E8DE)  // variaciones suaves
val OnSurfaceVariantLight = Color(0xFF6B5F55)

val OutlineLight = Color(0xFFE0D6CA)
val OutlineVariantLight = Color(0xFFEDE4D9)

// Contenedores de superficie: Material 3 los usa por defecto en dialogs, menús y bottom sheets.
// Van de más claro (Lowest) a más oscuro (Highest), siempre dentro de la gama crema.
val SurfaceContainerLowestLight = Color(0xFFFFFFFF)
val SurfaceContainerLowLight = Color(0xFFFFFBF7)
val SurfaceContainerLight = Color(0xFFFAF5EF)
val SurfaceContainerHighLight = Color(0xFFF5EEE6)
val SurfaceContainerHighestLight = Color(0xFFF0E8DE)

// Estados
val Success = Color(0xFF6FAF7B)
val Warning = Color(0xFFE0A35A)

// ---------- Colores de personas ----------

// Se asignan por hash del id, así cada persona mantiene su color entre sesiones
val PersonaColors = listOf(
    Color(0xFF60A5FA),
    Color(0xFF9800C2),
    Color(0xFFFBBF24),
    Color(0xFFF87171),
    Color(0xFFA78BFA),
    Color(0xFFFB7185),
    Color(0xFF34D399),
    Color(0xFFFF9F43),
    Color(0xFF00CEC9),
    Color(0xFFE17055),
    Color(0xFF6C5CE7),
    Color(0xFF00B894),
    Color(0xFFED4C67),
    Color(0xFF05A8AA),
    Color(0xFFF368E0),
    Color(0xFF1ABC9C)
)

// Contenido (íconos, texto) sobre un color de persona
val OnPersonaColor = Color.White

// ---------- Colores de categorías ----------

val CategoriaSupermercadoColor = Color(0xFF3CD02B)
val CategoriaComidaColor = Color(0xFFFFC312)
val CategoriaKioscoColor = Color(0xFFFF9F1A)
val CategoriaAguaColor = Color(0xFF1E90FF)
val CategoriaCarniceriaColor = Color(0xFFFF4757)
val CategoriaVerduleriaColor = Color(0xFF20BF6B)
val CategoriaPanaderiaColor = Color(0xFFFFA502)
val CategoriaPrestamoColor = Color(0xFFBAE323)
val CategoriaTransporteColor = Color(0xFF3742FA)
val CategoriaVestimentaColor = Color(0xFF9B59B6)
val CategoriaGasColor = Color(0xFFFF5722)
val CategoriaLuzColor = Color(0xFFFFC107)
val CategoriaOtrosColor = Color(0xFFE0E2E3)
