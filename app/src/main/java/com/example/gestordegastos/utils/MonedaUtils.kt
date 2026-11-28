package com.example.gestordegastos.utils

import java.math.BigDecimal
import java.math.RoundingMode
import java.text.NumberFormat
import java.util.Locale

private const val CENTAVOS_POR_UNIDAD = 100

// Formato argentino fijo: punto para miles, coma para decimales.
// No usamos Locale.getDefault() porque el parser asume este formato y ambos deben coincidir.
val LOCALE_AR: Locale = Locale.forLanguageTag("es-AR")

// "1.500", "11.030", "1.250.000": puntos seguidos de exactamente 3 dígitos son separadores de miles
private val SOLO_MILES_CON_PUNTO = Regex("""^\d{1,3}(\.\d{3})+$""")

fun parseMonedaToCentavos(input: String): Long? {
    val limpio = input.replace("$", "").trim()
    if (limpio.isBlank()) return null

    val normalizado = when {
        limpio.contains(',') -> limpio.replace(".", "").replace(',', '.')
        SOLO_MILES_CON_PUNTO.matches(limpio) -> limpio.replace(".", "")
        // Sin coma y sin patrón de miles ("11.5", "11.50"): el punto se toma como decimal
        else -> limpio
    }

    val valor = normalizado.toBigDecimalOrNull() ?: return null
    return valor
        .multiply(BigDecimal(CENTAVOS_POR_UNIDAD))
        .setScale(0, RoundingMode.HALF_UP)
        .longValueExact()
}

fun formatCentavos(
    centavos: Long,
    locale: Locale = LOCALE_AR,
    withDecimals: Boolean = true
): String {
    val formato = NumberFormat.getNumberInstance(locale)
    formato.minimumFractionDigits = if (withDecimals) 2 else 0
    formato.maximumFractionDigits = if (withDecimals) 2 else 0
    return formato.format(centavos.toDouble() / CENTAVOS_POR_UNIDAD)
}
