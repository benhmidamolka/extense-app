package com.example.extense_app

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    var balance = 300
    var budget = 400
    var expense = 0
    var goalName = ""
    var goalAmount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var balance1 = findViewById<TextView>(R.id.balance)
        var budget1 = findViewById<TextView>(R.id.budget)
        var expense1 = findViewById<TextView>(R.id.expense)
        var note1 = findViewById<TextView>(R.id.noteDesc)
        var btnAdd = findViewById<MaterialButton>(R.id.btnAddTransaction)
        var btnReport = findViewById<MaterialButton>(R.id.btnViewReport)
        var btnGoal = findViewById<MaterialButton>(R.id.btnGoal)

        balance1.text = "$balance dt"
        budget1.text = "$budget dt/mois"
        expense1.text = "$expense dt/mois"

        var addTransactionLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                var amount = result.data!!.getIntExtra("amount", 0)
                var type = result.data!!.getStringExtra("type") ?: ""

                if (type == "income") {
                    balance = balance + amount

                    var message = " Excellent Solde 💚: $balance dt"

                    if (goalAmount > 0 && balance < goalAmount) {
                        var remaining = goalAmount - balance
                        message = message + "\n🎯 Objectif: $remaining dt restants"
                    }

                    note1.text = message
                    note1.setTextColor(Color.parseColor("#4CAF50"))

                } else if (type == "expense") {
                    balance = balance - amount
                    expense = expense + amount

                    var remaining = budget - expense
                    var message = ""

                    if (expense > budget) {
                        var over = expense - budget
                        message = "🚨 Budget dépassé!\nSolde: $balance dt\nDépassement: $over dt"
                        note1.setTextColor(Color.parseColor("#F44336"))//rouge
                    } else if (remaining < budget * 0.2) {
                        message = "⚠️ Attention!\nSolde: $balance dt\nBudget restant: $remaining dt"
                        note1.setTextColor(Color.parseColor("#FF9800"))//orangé
                    } else {
                        message = "👍 Bien!\nSolde: $balance dt\nBudget restant: $remaining dt"
                        note1.setTextColor(Color.parseColor("#2196F3"))//bleue
                    }

                    note1.text = message
                }

                balance1.text = "$balance dt"
                expense1.text = "$expense dt/mois"

                if (goalAmount > 0) {
                    var percentage = ((balance.toDouble() / goalAmount) * 100).toInt()
                    if (percentage > 100) {
                        percentage = 100
                    }
                    balance1.text = "$balance dt\n🎯 $goalName: $percentage%"
                }
            }
        }

        var goalLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                goalName = result.data!!.getStringExtra("goalName") ?: ""
                goalAmount = result.data!!.getIntExtra("goalAmount", 0)

                if (goalAmount > 0) {
                    var percentage = ((balance.toDouble() / goalAmount) * 100).toInt()
                    if (percentage > 100) {
                        percentage = 100
                    }
                    balance1.text = "$balance dt\n🎯 $goalName: $percentage%"
                }
            }
        }

        budget1.setOnClickListener {
            var input = EditText(this)
            input.hint = "Entrer nouveau budget"
            input.inputType = android.text.InputType.TYPE_CLASS_NUMBER
            input.setText(budget.toString())

            AlertDialog.Builder(this)
                .setTitle("💰 Changer Budget")
                .setView(input)
                .setPositiveButton("Enregistrer") { d, w ->
                    var newBudget = input.text.toString().toIntOrNull()
                    if (newBudget != null && newBudget > 0) {
                        budget = newBudget
                        budget1.text = "$budget dt/mois"
                    }
                }
                .setNegativeButton("Annuler", null)
                .show()
        }

        btnAdd.setOnClickListener {
            var intent = Intent(this, AddTransaction::class.java)
            addTransactionLauncher.launch(intent)
        }

        btnReport.setOnClickListener {
            var intent = Intent(this, Rapport::class.java)
            intent.putExtra("balance", balance)
            intent.putExtra("expense", expense)
            intent.putExtra("budget", budget)
            startActivity(intent)
        }

        btnGoal.setOnClickListener {
            var intent = Intent(this, Goal::class.java)
            goalLauncher.launch(intent)
        }
    }
}