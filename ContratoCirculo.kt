package com.example.triangulo4a.Contratos

interface ContratoCirculo {
    interface Modelo {
        fun area(radio: Float): Float
        fun perimetro(radio: Float): Float
        fun valida(radio: Float): Boolean
    }

    interface Vista {
        fun showAreaCirculo(area: Float)
        fun showPerimetroCirculo(perimetro: Float)
        fun showErrorCirculo(msg: String)
    }

    interface Presentador {
        fun calcularAreaCirculo(radio: Float)
        fun calcularPerimetroCirculo(radio: Float)
    }
}