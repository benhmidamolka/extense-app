package com.example.extense_app

import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class Rapport : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rapport)

        val balance = intent.getIntExtra("balance", 0)
        val expense = intent.getIntExtra("expense", 0)
        val budget = intent.getIntExtra("budget", 0)

        val reportGroup = findViewById<RadioGroup>(R.id.reportGroup)
        val btnGenerate = findViewById<MaterialButton>(R.id.btnGenerate)
        val btnBack = findViewById<MaterialButton>(R.id.btnBack)
        val reportOutput = findViewById<TextView>(R.id.reportOutput)

        btnBack.setOnClickListener {
            finish()
        }

        btnGenerate.setOnClickListener {
            val selected = reportGroup.checkedRadioButtonId

            if (selected == -1) {
                reportOutput.text = "⚠️ Sélectionnez une période"
                return@setOnClickListener
            }

            val reportType = findViewById<RadioButton>(selected).text.toString()
            val remaining = budget - expense
            val income = balance + expense

            if (remaining >= 0) {
                reportOutput.text = "$reportType\n\n💰 Solde: $balance dt\n💸 Dépenses: $expense dt\n🎯 Budget: $budget dt\n📈 Revenu: $income dt\n\n✅ Dans le budget\n💰 Restant: $remaining dt"
            } else {
                val over = -remaining
                reportOutput.text = "$reportType\n\n💰 Solde: $balance dt\n💸 Dépenses: $expense dt\n🎯 Budget: $budget dt\n📈 Revenu: $income dt\n\n⚠️ Budget dépassé\n🚨 Dépassement: $over dt"
            }
        }
    }
}