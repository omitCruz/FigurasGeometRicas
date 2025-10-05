package com.example.triangulo4a.Contratos

interface ContratoCuadrado {
    interface Modelo {
        fun area(lado: Float): Float
        fun perimetro(lado: Float): Float
        fun valida(lado: Float): Boolean
    }

    interface Vista {
        fun showAreaCuadrado(area: Float)
        fun showPerimetroCuadrado(perimetro: Float)
        fun showErrorCuadrado(msg: String)
    }

    interface Presentador {
        fun calcularAreaCuadrado(lado: Float)
        fun calcularPerimetroCuadrado(lado: Float)
    }
}