package com.restaurante.ev01_juliangonzalez

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.restaurante.ev01_juliangonzalez.modelo.CuentaMesa // <-- Ajusta el paquete si marca error
import com.restaurante.ev01_juliangonzalez.modelo.ItemMenu // <-- Ajusta el paquete si marca error
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var cuenta: CuentaMesa
    private val pastelMenu = ItemMenu("Pastel de Choclo", 12000)
    private val cazuelaMenu = ItemMenu("Cazuela", 10000)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        cuenta = CuentaMesa(1)
        // Inicializamos con cantidad 0
        cuenta.agregarItem(pastelMenu, 0)
        cuenta.agregarItem(cazuelaMenu, 0)

        val etCantPastel = findViewById<EditText>(R.id.etCantPastel)
        val etCantCazuela = findViewById<EditText>(R.id.etCantCazuela)
        val switchPropina = findViewById<Switch>(R.id.switchPropina)

        // TextChanged para actualizar montos al escribir
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                actualizarCalculos()
            }
        }

        etCantPastel.addTextChangedListener(textWatcher)
        etCantCazuela.addTextChangedListener(textWatcher)

        // CheckedChange para la propina
        switchPropina.setOnCheckedChangeListener { _, isChecked ->
            cuenta.aceptaPropina = isChecked
            actualizarCalculos()
        }
    }

    private fun actualizarCalculos() {
        val etCantPastel = findViewById<EditText>(R.id.etCantPastel)
        val etCantCazuela = findViewById<EditText>(R.id.etCantCazuela)

        val cantPastel = etCantPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = etCantCazuela.text.toString().toIntOrNull() ?: 0

        // Actualizamos las cantidades instanciando una nueva cuenta para recalcular limpio
        cuenta = CuentaMesa(1)
        cuenta.agregarItem(pastelMenu, cantPastel)
        cuenta.agregarItem(cazuelaMenu, cantCazuela)
        val propinaActivada = findViewById<Switch>(R.id.switchPropina).isChecked
        cuenta.aceptaPropina = propinaActivada

        // Formato de moneda
        val format = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

        // UI
        findViewById<TextView>(R.id.tvSubtotalPastel).text = format.format(pastelMenu.precio * cantPastel)
        findViewById<TextView>(R.id.tvSubtotalCazuela).text = format.format(cazuelaMenu.precio * cantCazuela)

        findViewById<TextView>(R.id.tvTotalComida).text = format.format(cuenta.calcularTotalSinPropina())
        findViewById<TextView>(R.id.tvMontoPropina).text = format.format(cuenta.calcularPropina())
        findViewById<TextView>(R.id.tvTotalFinal).text = format.format(cuenta.calcularTotalConPropina())
    }
}