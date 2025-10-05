package com.example.triangulo4a.Modelo

import com.example.triangulo4a.Contratos.ContratoCuadrado

class CuadradoModelo : ContratoCuadrado.Modelo {
    override fun area(lado: Float): Float = lado * lado

    override fun perimetro(lado: Float): Float = 4 * lado

    override fun valida(lado: Float): Boolean = lado > 0
}