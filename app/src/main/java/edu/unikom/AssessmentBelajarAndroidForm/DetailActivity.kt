package edu.unikom.AssessmentBelajarAndroidForm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import edu.unikom.AssessmentBelajarAndroidForm.databinding.ActivityDetailBinding
import edu.unikom.AssessmentBelajarAndroidForm.model.Assessment


class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val assessment = intent.getParcelableExtra<Assessment>("assessment")

        assessment?.let{
            binding.txtNimResult.text = it.nim
            binding.txtNamaResult.text = it.nama
            binding.txtSemesterResult.text = it.semester
            binding.txtDeviceResult.text = it.device
            binding.txtOsResult.text = it.os
            binding.txtOsVerResult.text = it.osVersion
            binding.txtRamResult.text = it.ram
            binding.txtCpuResult.text = it.cpu
            binding.txtDeploymentResult.text = it.deployment
            binding.txtMerkHpResult.text = it.merkHp
            binding.txtOsHpResult.text = it.osHp
            binding.txtUkuranHpResult.text = it.ukuranHp
            binding.txtPenggunaanInternetResult.text = it.penggunaanInternet
            binding.txtInstalasiAndroidStudioResult.text = it.instalasiAndroidStudio
            binding.txtVersiAndroidStudioResult.text = it.versiAndroidStudio
        }

        binding.btnInfoDeveloper.setOnClickListener {
            val bottomSheet = InfoDeveloper()
            bottomSheet.show(supportFragmentManager, "InfoDeveloper")
        }

    }
}