package com.example.gestordegastos.utils

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import java.util.Locale

class MonedaUtilsTest {

    private lateinit var localeOriginal: Locale

    @Before
    fun guardarLocale() {
        localeOriginal = Locale.getDefault()
    }

    @After
    fun restaurarLocale() {
        Locale.setDefault(localeOriginal)
    }

    @Test
    fun formatUsaFormatoArgentino() {
        assertEquals("11.030,00", formatCentavos(1_103_000))
        assertEquals("1.500,50", formatCentavos(150_050))
    }

    // Reproduce el bug: con el celular en inglés, editar un gasto convertía 11030 en 11,03
    @Test
    fun idaYVueltaNoDependeDelLocaleDelDispositivo() {
        Locale.setDefault(Locale.US)
        val centavos = 1_103_000L
        assertEquals(centavos, parseMonedaToCentavos(formatCentavos(centavos)))
    }

    @Test
    fun idaYVueltaConVariosMontos() {
        listOf(0L, 1L, 99L, 100L, 150_050L, 1_103_000L, 125_000_000L).forEach { centavos ->
            assertEquals(centavos, parseMonedaToCentavos(formatCentavos(centavos)))
        }
    }

    @Test
    fun parseaEnterosYDecimalesConComa() {
        assertEquals(1_103_000L, parseMonedaToCentavos("11030"))
        assertEquals(150_050L, parseMonedaToCentavos("1500,50"))
        assertEquals(150_050L, parseMonedaToCentavos("1.500,50"))
        assertEquals(150_000L, parseMonedaToCentavos("$ 1500"))
    }

    @Test
    fun puntoConTresDigitosEsSeparadorDeMiles() {
        assertEquals(1_103_000L, parseMonedaToCentavos("11.030"))
        assertEquals(150_000L, parseMonedaToCentavos("1.500"))
        assertEquals(125_000_000L, parseMonedaToCentavos("1.250.000"))
    }

    @Test
    fun puntoSinPatronDeMilesEsDecimal() {
        assertEquals(1_150L, parseMonedaToCentavos("11.5"))
        assertEquals(1_103L, parseMonedaToCentavos("11.03"))
    }

    @Test
    fun entradaInvalidaDevuelveNull() {
        assertNull(parseMonedaToCentavos(""))
        assertNull(parseMonedaToCentavos("   "))
        assertNull(parseMonedaToCentavos("abc"))
    }
}
