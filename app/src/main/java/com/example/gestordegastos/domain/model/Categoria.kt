package com.example.gestordegastos.domain.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.gestordegastos.ui.theme.*

enum class Categoria(
    val icono: ImageVector,
    val color: Color
) {
    SUPERMERCADO(
        icono = Icons.Outlined.ShoppingCart,
        color = CategoriaSupermercadoColor
    ),
    COMIDA(
        icono = Icons.Outlined.Restaurant,
        color = CategoriaComidaColor
    ),
    KIOSCO(
        icono = Icons.Outlined.Store,
        color = CategoriaKioscoColor
    ),
    AGUA(
        icono = Icons.Outlined.WaterDrop,
        color = CategoriaAguaColor
    ),
    CARNICERIA(
        icono = Icons.Outlined.SetMeal,
        color = CategoriaCarniceriaColor
    ),
    VERDULERIA(
        icono = Icons.Outlined.Spa,
        color = CategoriaVerduleriaColor
    ),
    PANADERIA(
        icono = Icons.Outlined.BakeryDining,
        color = CategoriaPanaderiaColor
    ),
    PRESTAMO(
        icono = Icons.Outlined.Payments,
        color = CategoriaPrestamoColor
    ),
    TRANSPORTE(
        icono = Icons.Outlined.DirectionsCar,
        color = CategoriaTransporteColor
    ),
    VESTIMENTA(
        icono = Icons.Outlined.Checkroom,
        color = CategoriaVestimentaColor
    ),
    GAS(
        icono = Icons.Outlined.PropaneTank,
        color = CategoriaGasColor
    ),
    LUZ(
        icono = Icons.Outlined.ElectricBolt,
        color = CategoriaLuzColor
    ),
    OTROS(
        icono = Icons.Outlined.ReceiptLong,
        color = CategoriaOtrosColor
    ),

}

