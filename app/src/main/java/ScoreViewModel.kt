package com.example.kabaddicounter // اتأكد إن مفيش حروف ناقصة هنا

import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData

class ScoreViewModel : ViewModel() {

    private val _scoreA = MutableLiveData(0)
    val scoreA: LiveData<Int> get() = _scoreA

    private val _scoreB = MutableLiveData(0)
    val scoreB: LiveData<Int> get() = _scoreB

    fun addOneToA() { _scoreA.value = (_scoreA.value ?: 0) + 1 }
    fun addTwoToA() { _scoreA.value = (_scoreA.value ?: 0) + 2 }

    fun addOneToB() { _scoreB.value = (_scoreB.value ?: 0) + 1 }
    fun addTwoToB() { _scoreB.value = (_scoreB.value ?: 0) + 2 }

    fun resetScores() {
        _scoreA.value = 0
        _scoreB.value = 0
    }
}