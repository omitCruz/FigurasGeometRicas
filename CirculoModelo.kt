package com.example.triangulo4a.Modelo

import com.example.triangulo4a.Contratos.ContratoCirculo
import kotlin.math.PI

class CirculoModelo : ContratoCirculo.Modelo {
    override fun area(radio: Float): Float = (PI * radio * radio).toFloat()

    override fun perimetro(radio: Float): Float = (2 * PI * radio).toFloat()

    override fun valida(radio: Float): Boolean = radio > 0
}