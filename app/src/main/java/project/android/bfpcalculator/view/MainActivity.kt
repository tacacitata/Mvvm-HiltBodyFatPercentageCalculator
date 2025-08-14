package project.android.bfpcalculator.view

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import dagger.hilt.android.AndroidEntryPoint
import project.android.bfpcalculator.R
import project.android.bfpcalculator.data.model.Gender
import project.android.bfpcalculator.databinding.ActivityMainBinding
import project.android.bfpcalculator.viewmodel.BfpViewModel

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: BfpViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        setupObservers()
    }

    private fun setupListeners() {
        binding.buttonHitung.setOnClickListener {
            val weight = binding.etBeratBadan.text.toString()
            val height = binding.etTinggiBadan.text.toString()
            val age = binding.etUsia.text.toString()

            val selectedGender = when (binding.rgJenisKelamin.checkedRadioButtonId) {
                binding.rbPria.id -> Gender.PRIA
                binding.rbWanita.id -> Gender.WANITA
                else -> null
            }

            viewModel.calculate(weight, height, age, selectedGender)
        }

        binding.buttonInfoPengembang.setOnClickListener {
            showInfoBottomSheet()
        }
    }

    private fun setupObservers() {
        viewModel.result.observe(this) { result ->
            binding.layoutInput.visibility = View.GONE
            binding.layoutResult.visibility = View.VISIBLE

            binding.tvResultBMI.text = String.format("Nilai BMI Anda: %.2f", result.bmi)
            binding.tvResultBFP.text = String.format("Nilai BFP Anda: %.2f", result.bfp)
            binding.tvResultKategori.text = "Kategori: ${result.category}"
        }

        viewModel.error.observe(this) { errorMessage ->
            Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
        }
    }

    fun resetCalculator(view: View) {
        binding.layoutResult.visibility = View.GONE
        binding.layoutInput.visibility = View.VISIBLE
        binding.etBeratBadan.text.clear()
        binding.etTinggiBadan.text.clear()
        binding.etUsia.text.clear()
        binding.rgJenisKelamin.clearCheck()
    }

    private fun showInfoBottomSheet() {
        val infoSheet = InfoBottomSheetFragment()
        infoSheet.show(supportFragmentManager, "InfoBottomSheetFragment")
    }
}

//Nama: Rucita
//NIM: 10122199
//Kelas: PA3