/*
NIM                         : 10122916
NAMA                        : M. Rizky Reviyana
TANGGAL PENGERJAAN TERAKHIR : Minggu, 17/08/2025
*/

package edu.unikom.AssessmentBelajarAndroidForm

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import edu.unikom.AssessmentBelajarAndroidForm.databinding.ActivityMainBinding
import edu.unikom.AssessmentBelajarAndroidForm.model.Assessment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val semester = listOf(
        "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI", "XII"
    )
    private val deployment = listOf(
        "Emulator", "Device Kabel", "Device WiFi", "Tidak Bisa Deploy"
    )
    private val merkHp = listOf(
        "Samsung", "Xiaomi", "Oppo", "Vivo", "Realme", "Apple", "Asus", "Sony",
        "Huawei", "Nokia", "Poco", "Honor", "Infinix", "iqoo", "Redmi", "Pixel", "Lainnya"
    )
    private val penggunaanInternet = listOf(
        "Tethering HP Sendiri", "WiFi Sendiri", "WiFi Nebeng", "Tidak Punya"
    )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Adapter spinner
        //Adapter untuk spinner semester
        val semesterAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, semester)
        semesterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spSemester.setAdapter(semesterAdapter)

        // Adapter untuk spinner deployment
        val deploymentAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, deployment)
        deploymentAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spDeployment.setAdapter(deploymentAdapter)

        // Adapter untuk spinner merk HP
        val merkHpAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, merkHp)
        merkHpAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spMerkHp.setAdapter(merkHpAdapter)

        binding.spMerkHp.setOnItemClickListener { _, _, position, _ ->
            val selected = merkHp[position]
            if (selected == "Lainnya") {
                binding.merkHpLainnya.visibility = View.VISIBLE
            } else {
                binding.merkHpLainnya.visibility = View.GONE
                binding.edtMerkHpLainnya.text?.clear()
            }
        }

        // Adapter untuk spinner penggunaan internet
        val internetAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, penggunaanInternet)
        internetAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spPenggunaanInternet.setAdapter(internetAdapter)

        binding.btnSubmit.setOnClickListener {
            val nim = binding.edtNim.text.toString()
            val nama = binding.edtNama.text.toString()
            val semester = binding.spSemester.text.toString()
            val osVersion = binding.edtOsVersion.text.toString()
            val ram = binding.edtRam.text.toString()
            val cpu = binding.edtCpu.text.toString()
            val deployment = binding.spDeployment.text.toString()
            val osHp = binding.edtOsHp.text.toString()
            val ukuranHp = binding.edtUkuranHp.text.toString()
            val penggunaanInternet = binding.spPenggunaanInternet.text.toString()
            val versiAndroidStudio = binding.edtVersiApp.text.toString()
            val os = when {
                binding.radWindows.isChecked -> "Windows"
                binding.radMacos.isChecked -> "Macos"
                binding.radLinux.isChecked -> "Linux"
                else -> ""
            }
            val device = when {
                binding.radPc.isChecked -> "PC"
                binding.radLaptop.isChecked -> "Laptop"
                binding.radTidakPunya.isChecked -> "Tidak Punya"
                else -> ""
            }
            val instalasiAndroidStudio = when {
                binding.radSudah.isChecked -> "Sudah"
                binding.radBelum.isChecked -> "Belum"
                else -> ""
            }

            val merkHp = if (binding.spMerkHp.text.toString() == "Lainnya") {
                binding.edtMerkHpLainnya.text.toString().trim()
            } else {
                binding.spMerkHp.text.toString().trim()
            }

            if(nim.isEmpty() || nama.isEmpty() || semester.isEmpty() || osVersion.isEmpty() || ram.isEmpty() || cpu.isEmpty() || deployment.isEmpty() || merkHp.isEmpty() || osHp.isEmpty() || ukuranHp.isEmpty() || penggunaanInternet.isEmpty() || os.isEmpty() || device.isEmpty() || instalasiAndroidStudio.isEmpty() || versiAndroidStudio.isEmpty()){
                Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val assessment = Assessment(
                nim, nama, semester, device, os, osVersion, ram, cpu, deployment, merkHp, osHp, ukuranHp, penggunaanInternet, instalasiAndroidStudio, versiAndroidStudio
            )
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("assessment", assessment)
            startActivity(intent)

        }

    }
}