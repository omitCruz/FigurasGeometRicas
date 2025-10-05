package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoCirculo
import com.example.triangulo4a.Modelo.CirculoModelo

class CirculoPresenter(private val vista: ContratoCirculo.Vista) : ContratoCirculo.Presentador {
    private val modelo = CirculoModelo()

    override fun calcularAreaCirculo(radio: Float) {
        if (modelo.valida(radio)) {
            vista.showAreaCirculo(modelo.area(radio))
        } else {
            vista.showErrorCirculo("Radio inválido. Debe ser mayor a 0.")
        }
    }

    override fun calcularPerimetroCirculo(radio: Float) {
        if (modelo.valida(radio)) {
            vista.showPerimetroCirculo(modelo.perimetro(radio))
        } else {
            vista.showErrorCirculo("Radio inválido. Debe ser mayor a 0.")
        }
    }
}