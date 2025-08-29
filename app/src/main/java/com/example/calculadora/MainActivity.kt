package com.example.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var display: TextView
    private var numero1 = 0
    private var numero2 = 0
    private var operacao = ""
    private var novoNumero = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)

        val botoesNumeros = listOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9
        )
        for (id in botoesNumeros) {
            findViewById<Button>(id).setOnClickListener {
                adicionarNumero((it as Button).text.toString())
            }
        }

        findViewById<Button>(R.id.btnMais).setOnClickListener { escolherOperacao("+") }
        findViewById<Button>(R.id.btnMenos).setOnClickListener { escolherOperacao("-") }
        findViewById<Button>(R.id.btnVezes).setOnClickListener { escolherOperacao("*") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { escolherOperacao("/") }

        findViewById<Button>(R.id.btnIgual).setOnClickListener { calcular() }

        findViewById<Button>(R.id.btnClear).setOnClickListener { limpar() }
    }

    private fun adicionarNumero(num: String) {
        if (novoNumero) {
            display.text = num
            novoNumero = false
        } else {
            display.text = display.text.toString() + num
        }
    }

    private fun escolherOperacao(op: String) {
        numero1 = display.text.toString().toInt()
        operacao = op
        novoNumero = true
    }

    private fun calcular() {
        numero2 = display.text.toString().toInt()
        var resultado: Int

        when (operacao) {
            "+" -> resultado = numero1 + numero2
            "-" -> resultado = numero1 - numero2
            "*" -> resultado = numero1 * numero2
            "/" -> {
                if (numero2 == 0) {
                    display.text = "Erro"
                    novoNumero = true
                    return
                } else {
                    resultado = numero1 / numero2
                }
            }
            else -> return
        }

        display.text = resultado.toString()
        novoNumero = true
    }

    private fun limpar() {
        numero1 = 0
        numero2 = 0
        operacao = ""
        novoNumero = true
        display.text = "0"
    }
}
