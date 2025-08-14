package project.android.bfpcalculator.data.repository

import project.android.bfpcalculator.data.model.CalculationResult
import project.android.bfpcalculator.data.model.Gender
import kotlin.math.pow

class BfpRepository {

    fun calculateBfp(weightKg: Double, heightCm: Double, age: Int, gender: Gender): CalculationResult {
        // 1. Hitung BMI
        val heightM = heightCm / 100.0
        val bmi = weightKg / heightM.pow(2)

        // 2. Hitung Body Fat Percentage (BFP)
        val bfp = if (gender == Gender.PRIA) {
            (1.20 * bmi) + (0.23 * age) - 16.2
        } else { // WANITA
            (1.20 * bmi) + (0.23 * age) - 5.4
        }

        // 3. Tentukan Kategori
        val category = when {
            bfp < 10 -> "Sangat Rendah (< 10%)"
            bfp in 10.0..20.0 -> "Rendah (10-20%)"
            bfp in 20.1..25.0 -> "Normal (21-25%)"
            bfp in 25.1..30.0 -> "Tinggi (26-30%)"
            else -> "Sangat Tinggi (> 30%)"
        }

        return CalculationResult(
            bmi = bmi,
            bfp = bfp,
            category = category
        )
    }
}