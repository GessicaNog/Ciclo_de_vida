// com.exemplo.ciclodevidasimples/MainActivity.kt

package com.example.ciclodevidasimples

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    // Tag para o Logcat
    private val TAG = "CicloVidaMain"

    // Componentes de UI
    private lateinit var tvStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvStatus = findViewById(R.id.textView)
        val btnOpenSecond = findViewById<Button>(R.id.button)

        // Lógica do botão
        btnOpenSecond.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

        // Chamada do método de log e atualização da UI
        logAndAppend("onCreate")
    }

    override fun onStart() {
        super.onStart()
        logAndAppend("onStart")
    }

    override fun onResume() {
        super.onResume()
        logAndAppend("onResume")
    }

    override fun onPause() {
        super.onPause()
        logAndAppend("onPause")
    }

    override fun onStop() {
        super.onStop()
        logAndAppend("onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        logAndAppend("onDestroy")
    }

    /**
     * Adiciona o método chamado ao Logcat e ao TextView na tela.
     */
    private fun logAndAppend(methodName: String) {
        // 1. Log.d() para o Logcat
        Log.d(TAG, "Método chamado: $methodName")

        // 2. Atualiza o TextView na tela
        if (::tvStatus.isInitialized) {
            tvStatus.append("-> $methodName\n")
        }
    }
}