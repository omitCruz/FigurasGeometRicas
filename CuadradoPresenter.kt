package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoCuadrado
import com.example.triangulo4a.Modelo.CuadradoModelo

class CuadradoPresenter(private val vista: ContratoCuadrado.Vista) : ContratoCuadrado.Presentador {
    private val modelo = CuadradoModelo()

    override fun calcularAreaCuadrado(lado: Float) {
        if (modelo.valida(lado)) {
            vista.showAreaCuadrado(modelo.area(lado))
        } else {
            vista.showErrorCuadrado("Lado inválido. Debe ser mayor a 0.")
        }
    }

    override fun calcularPerimetroCuadrado(lado: Float) {
        if (modelo.valida(lado)) {
            vista.showPerimetroCuadrado(modelo.perimetro(lado))
        } else {
            vista.showErrorCuadrado("Lado inválido. Debe ser mayor a 0.")
        }
    }
}