package com.example.extense_app

import android.content.Intent
import android.os.Bundle
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class AddTransaction : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_transaction)

        val amountInput = findViewById<TextInputEditText>(R.id.amountInput)
        val checkIncome = findViewById<CheckBox>(R.id.checkIncome)
        val checkExpense = findViewById<CheckBox>(R.id.checkExpense)
        val btnCancel = findViewById<MaterialButton>(R.id.btnCancel)
        val btnConfirm = findViewById<MaterialButton>(R.id.btnConfirm)


        checkIncome.setOnCheckedChangeListener { _, checked ->
            if (checked) {
                checkExpense.isChecked = false
            }
        }

        checkExpense.setOnCheckedChangeListener { _, checked ->
            if (checked) {
                checkIncome.isChecked = false
            }
        }

        // Bouton Annuler
        btnCancel.setOnClickListener {
            finish()
        }

        // Bouton Confirmer
        btnConfirm.setOnClickListener {
            val amountStr = amountInput.text.toString().trim()


            if (amountStr.isEmpty()) {
                Toast.makeText(this, " Veuillez entrer un montant", Toast.LENGTH_SHORT).show()
                amountInput.error = "Montant requis"
                return@setOnClickListener
            }


            val amount = amountStr.toDoubleOrNull()
            if (amount == null || amount <= 0) {
                Toast.makeText(this, " Montant invalide", Toast.LENGTH_SHORT).show()
                amountInput.error = "Entrez un montant valide"
                return@setOnClickListener
            }

            if (!checkIncome.isChecked && !checkExpense.isChecked) {
                Toast.makeText(this, " Sélectionnez le type de transaction", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val type = if (checkIncome.isChecked) "income" else "expense"


            val result = Intent()
            result.putExtra("amount", amount.toInt())
            result.putExtra("type", type)
            setResult(RESULT_OK, result)

            Toast.makeText(this, "✅ Transaction enregistrée!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}