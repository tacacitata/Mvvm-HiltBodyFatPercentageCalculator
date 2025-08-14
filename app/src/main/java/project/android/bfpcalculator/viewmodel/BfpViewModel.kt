package project.android.bfpcalculator.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import project.android.bfpcalculator.data.model.CalculationResult
import project.android.bfpcalculator.data.model.Gender
import project.android.bfpcalculator.data.repository.BfpRepository
import javax.inject.Inject

@HiltViewModel
class BfpViewModel @Inject constructor(
    private val repository: BfpRepository
) : ViewModel() {

    private val _result = MutableLiveData<CalculationResult>()
    val result: LiveData<CalculationResult> = _result

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun calculate(
        weightStr: String,
        heightStr: String,
        ageStr: String,
        gender: Gender?
    ) {
        val weight = weightStr.toDoubleOrNull()
        val height = heightStr.toDoubleOrNull()
        val age = ageStr.toIntOrNull()

        if (weight == null || height == null || age == null || gender == null || weight <= 0 || height <= 0 || age <= 0) {
            _error.value = "Semua input harus diisi dengan benar."
            return
        }

        val calculationResult = repository.calculateBfp(weight, height, age, gender)
        _result.value = calculationResult
    }
}