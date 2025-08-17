package edu.unikom.AssessmentBelajarAndroidForm.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Assessment(
    val nim: String,
    val nama: String,
    val semester: String,
    val device: String,
    val os: String,
    val osVersion: String,
    val ram: String,
    val cpu: String,
    val deployment: String,
    val merkHp: String,
    val osHp: String,
    val ukuranHp: String,
    val penggunaanInternet: String,
    val instalasiAndroidStudio: String,
    val versiAndroidStudio: String
) : Parcelable
