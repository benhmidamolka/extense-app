package com.example.extense_app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class Goal : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_goal)

        val goalNameInput = findViewById<TextInputEditText>(R.id.goalNameInput)
        val goalAmountInput = findViewById<TextInputEditText>(R.id.goalAmountInput)
        val btnCancel = findViewById<MaterialButton>(R.id.btnCancelGoal)
        val btnConfirm = findViewById<MaterialButton>(R.id.btnConfirmGoal)

        var currentGoalName = intent.getStringExtra("goalName")
        var currentGoalAmount = intent.getIntExtra("goalAmount", 0)

        if (currentGoalName != null) {
            goalNameInput.setText(currentGoalName)
        }

        if (currentGoalAmount > 0) {
            goalAmountInput.setText(currentGoalAmount.toString())
        }

        btnCancel.setOnClickListener {
            finish()
        }

        btnConfirm.setOnClickListener {
            var goalName = goalNameInput.text.toString().trim()
            var goalAmountStr = goalAmountInput.text.toString().trim()

            if (goalName.isEmpty()) {
                Toast.makeText(this, "❌ Entrez le nom de l'objectif", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (goalAmountStr.isEmpty()) {
                Toast.makeText(this, "❌ Entrez le montant", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            var goalAmount = goalAmountStr.toIntOrNull()

            if (goalAmount == null) {
                Toast.makeText(this, "❌ Montant invalide", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (goalAmount <= 0) {
                Toast.makeText(this, "❌ Montant doit être positif", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            var result = Intent()
            result.putExtra("goalName", goalName)
            result.putExtra("goalAmount", goalAmount)
            setResult(RESULT_OK, result)

            Toast.makeText(this, "🎯 Objectif enregistré!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}