package ca.gbc.comp3074.assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val aboutButton: ImageView = findViewById(R.id.about_button)

        aboutButton.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }

        val calculateButton = findViewById<Button>(R.id.calculate_Button)

        calculateButton.setOnClickListener {
            try {
                val hoursWorked =
                    findViewById<EditText>(R.id.hours_Worked_Input).text.toString().toDouble()
                val hourlyRate =
                    findViewById<EditText>(R.id.hourly_Rate_Input).text.toString().toDouble()
                val taxRate = findViewById<EditText>(R.id.tax_Rate_Input).text.toString().toDouble()

                var pay: Double
                var overtime_Pay: Double
                var total_Pay: Double

                if (hoursWorked <= 40) {
                    pay = hoursWorked * hourlyRate
                    overtime_Pay = 0.0
                    total_Pay = pay
                } else {
                    pay = 40 * hourlyRate
                    overtime_Pay = (hoursWorked - 40) * hourlyRate * 1.5
                    total_Pay = pay + overtime_Pay
                }

                val tax_Amount = pay * (taxRate/100)

                val payOutput = findViewById<TextView>(R.id.pay_Output)
                val overtimeOutput = findViewById<TextView>(R.id.overtime_Pay_Output)
                val totalOutput = findViewById<TextView>(R.id.total_Pay_Output)
                val taxOutput = findViewById<TextView>(R.id.tax_Output)

                payOutput.text = "Pay: $%.2f".format(pay)
                overtimeOutput.text = "Overtime Pay: $%.2f".format(overtime_Pay)
                totalOutput.text = "Total Pay: $%.2f".format(total_Pay)
                taxOutput.text = "Tax: $%.2f".format(tax_Amount)
            } catch (e: Exception) {
                Toast.makeText(this, "Please enter valid numbers!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}