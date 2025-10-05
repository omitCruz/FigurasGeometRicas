package com.example.triangulo4a.Vistas

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4a.Contratos.ContratoCirculo
import com.example.triangulo4a.Contratos.ContratoCuadrado
import com.example.triangulo4a.Contratos.ContratoTriangulo
import com.example.triangulo4a.Presentador.CirculoPresenter
import com.example.triangulo4a.Presentador.CuadradoPresenter
import com.example.triangulo4a.Presentador.TrianguloPresenter
import com.example.triangulo4a.R

class MainActivity : AppCompatActivity(),
    ContratoTriangulo.Vista,
    ContratoCuadrado.Vista,
    ContratoCirculo.Vista {

    private lateinit var txvResultado: TextView

    private lateinit var layoutMenu: LinearLayout
    private lateinit var btnTriangulo: Button
    private lateinit var btnCuadrado: Button
    private lateinit var btnCirculo: Button

    private lateinit var layoutTriangulo: LinearLayout
    private lateinit var edtL1: EditText
    private lateinit var edtL2: EditText
    private lateinit var edtL3: EditText
    private lateinit var btnAreaTriangulo: Button
    private lateinit var btnPerimetroTriangulo: Button
    private lateinit var btnTipoTriangulo: Button
    private lateinit var btnVolverTriangulo: Button

    private lateinit var layoutCuadrado: LinearLayout
    private lateinit var edtLadoCuadrado: EditText
    private lateinit var btnAreaCuadrado: Button
    private lateinit var btnPerimetroCuadrado: Button
    private lateinit var btnVolverCuadrado: Button
    private lateinit var layoutCirculo: LinearLayout
    private lateinit var edtRadioCirculo: EditText
    private lateinit var btnAreaCirculo: Button
    private lateinit var btnPerimetroCirculo: Button
    private lateinit var btnVolverCirculo: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        inicializarVistas()
        configurarPresentadores()
        configurarListeners()
        ocultarResultado()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun inicializarVistas() {

        layoutMenu = findViewById(R.id.layoutMenu)
        btnTriangulo = findViewById(R.id.btnTriangulo)
        btnCuadrado = findViewById(R.id.btnCuadrado)
        btnCirculo = findViewById(R.id.btnCirculo)

        txvResultado = findViewById(R.id.txvRes)

        layoutTriangulo = findViewById(R.id.layoutTriangulo)
        edtL1 = findViewById(R.id.edtL1)
        edtL2 = findViewById(R.id.edtL2)
        edtL3 = findViewById(R.id.edtL3)
        btnAreaTriangulo = findViewById(R.id.btnArea)
        btnPerimetroTriangulo = findViewById(R.id.btnPerimetro)
        btnTipoTriangulo = findViewById(R.id.btnTipo)
        btnVolverTriangulo = findViewById(R.id.btnVolverTriangulo)

        // Cuadrado
        layoutCuadrado = findViewById(R.id.layoutCuadrado)
        edtLadoCuadrado = findViewById(R.id.edtLadoCuadrado)
        btnAreaCuadrado = findViewById(R.id.btnAreaCuadrado)
        btnPerimetroCuadrado = findViewById(R.id.btnPerimetroCuadrado)
        btnVolverCuadrado = findViewById(R.id.btnVolverCuadrado)

        // Círculo
        layoutCirculo = findViewById(R.id.layoutCirculo)
        edtRadioCirculo = findViewById(R.id.edtRadioCirculo)
        btnAreaCirculo = findViewById(R.id.btnAreaCirculo)
        btnPerimetroCirculo = findViewById(R.id.btnPerimetroCirculo)
        btnVolverCirculo = findViewById(R.id.btnVolverCirculo)
    }

    private fun configurarPresentadores() {
        val trianguloPresenter = TrianguloPresenter(this)
        val cuadradoPresenter = CuadradoPresenter(this)
        val circuloPresenter = CirculoPresenter(this)

        // Triángulo
        btnAreaTriangulo.setOnClickListener {
            val l1 = edtL1.text.toString().toFloatOrNull()
            val l2 = edtL2.text.toString().toFloatOrNull()
            val l3 = edtL3.text.toString().toFloatOrNull()
            if (l1 != null && l2 != null && l3 != null) {
                trianguloPresenter.area(l1, l2, l3)
            } else {
                showError("Ingresa tres números válidos.")
            }
        }

        btnPerimetroTriangulo.setOnClickListener {
            val l1 = edtL1.text.toString().toFloatOrNull()
            val l2 = edtL2.text.toString().toFloatOrNull()
            val l3 = edtL3.text.toString().toFloatOrNull()
            if (l1 != null && l2 != null && l3 != null) {
                trianguloPresenter.perimetro(l1, l2, l3)
            } else {
                showError("Ingresa tres números válidos.")
            }
        }

        btnTipoTriangulo.setOnClickListener {
            val l1 = edtL1.text.toString().toFloatOrNull()
            val l2 = edtL2.text.toString().toFloatOrNull()
            val l3 = edtL3.text.toString().toFloatOrNull()
            if (l1 != null && l2 != null && l3 != null) {
                trianguloPresenter.tipo(l1, l2, l3)
            } else {
                showError("Ingresa tres números válidos.")
            }
        }

        // Cuadrado
        btnAreaCuadrado.setOnClickListener {
            val lado = edtLadoCuadrado.text.toString().toFloatOrNull()
            if (lado != null) {
                cuadradoPresenter.calcularAreaCuadrado(lado)
            } else {
                showErrorCuadrado("Ingresa un valor numérico válido.")
            }
        }

        btnPerimetroCuadrado.setOnClickListener {
            val lado = edtLadoCuadrado.text.toString().toFloatOrNull()
            if (lado != null) {
                cuadradoPresenter.calcularPerimetroCuadrado(lado)
            } else {
                showErrorCuadrado("Ingresa un valor numérico válido.")
            }
        }

        // Círculo
        btnAreaCirculo.setOnClickListener {
            val radio = edtRadioCirculo.text.toString().toFloatOrNull()
            if (radio != null) {
                circuloPresenter.calcularAreaCirculo(radio)
            } else {
                showErrorCirculo("Ingresa un valor numérico válido.")
            }
        }

        btnPerimetroCirculo.setOnClickListener {
            val radio = edtRadioCirculo.text.toString().toFloatOrNull()
            if (radio != null) {
                circuloPresenter.calcularPerimetroCirculo(radio)
            } else {
                showErrorCirculo("Ingresa un valor numérico válido.")
            }
        }
    }

    private fun configurarListeners() {
        // Menú → Formularios
        btnTriangulo.setOnClickListener { mostrarFormulario(layoutTriangulo) }
        btnCuadrado.setOnClickListener { mostrarFormulario(layoutCuadrado) }
        btnCirculo.setOnClickListener { mostrarFormulario(layoutCirculo) }

        // Volver al menú
        btnVolverTriangulo.setOnClickListener { mostrarMenu() }
        btnVolverCuadrado.setOnClickListener { mostrarMenu() }
        btnVolverCirculo.setOnClickListener { mostrarMenu() }
    }

    private fun mostrarFormulario(layout: LinearLayout) {
        layoutMenu.visibility = View.GONE
        layoutTriangulo.visibility = View.GONE
        layoutCuadrado.visibility = View.GONE
        layoutCirculo.visibility = View.GONE
        layout.visibility = View.VISIBLE
        txvResultado.visibility = View.VISIBLE
        limpiarCampos()
    }

    private fun mostrarMenu() {
        layoutMenu.visibility = View.VISIBLE
        layoutTriangulo.visibility = View.GONE
        layoutCuadrado.visibility = View.GONE
        layoutCirculo.visibility = View.GONE
        txvResultado.visibility = View.GONE
        limpiarCampos()
        txvResultado.text = "Resultado:"
    }

    private fun limpiarCampos() {
        edtL1.setText("")
        edtL2.setText("")
        edtL3.setText("")
        edtLadoCuadrado.setText("")
        edtRadioCirculo.setText("")
    }

    private fun ocultarResultado() {
        txvResultado.visibility = View.GONE
    }

    // === Implementación de contratos ===

    override fun showArea(area: Float) {
        txvResultado.text = "Área del triángulo: ${"%.2f".format(area)}"
        txvResultado.visibility = View.VISIBLE
    }

    override fun showPerimetro(perimetro: Float) {
        txvResultado.text = "Perímetro del triángulo: ${"%.2f".format(perimetro)}"
        txvResultado.visibility = View.VISIBLE
    }

    override fun showTipo(tipo: String) {
        val tipoCorregido = tipo.replace("\n", "").replace("trianfulo", "triángulo").trim()
        txvResultado.text = tipoCorregido
        txvResultado.visibility = View.VISIBLE
    }

    override fun showError(msg: String) {
        txvResultado.text = "Error: $msg"
        txvResultado.visibility = View.VISIBLE
    }

    override fun showAreaCuadrado(area: Float) {
        txvResultado.text = "Área del cuadrado: ${"%.2f".format(area)}"
        txvResultado.visibility = View.VISIBLE
    }

    override fun showPerimetroCuadrado(perimetro: Float) {
        txvResultado.text = "Perímetro del cuadrado: ${"%.2f".format(perimetro)}"
        txvResultado.visibility = View.VISIBLE
    }

    override fun showErrorCuadrado(msg: String) {
        txvResultado.text = "Error (Cuadrado): $msg"
        txvResultado.visibility = View.VISIBLE
    }

    override fun showAreaCirculo(area: Float) {
        txvResultado.text = "Área del círculo: ${"%.2f".format(area)}"
        txvResultado.visibility = View.VISIBLE
    }

    override fun showPerimetroCirculo(perimetro: Float) {
        txvResultado.text = "Perímetro del círculo: ${"%.2f".format(perimetro)}"
        txvResultado.visibility = View.VISIBLE
    }

    override fun showErrorCirculo(msg: String) {
        txvResultado.text = "Error (Círculo): $msg"
        txvResultado.visibility = View.VISIBLE
    }
}