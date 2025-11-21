package com.example.myapplication
import android.os.Handler
import android.os.Looper
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class DiceViewModel : ViewModel() {

    private val dice = Dice()

    private val _diceValues = MutableLiveData<List<Int>>()
    val diceValues: LiveData<List<Int>> = _diceValues

    private val _isRunning = MutableLiveData<Boolean>(false)
    val isRunning: LiveData<Boolean> = _isRunning

    private val handler = Handler(Looper.getMainLooper())

    private val rollRunnable = object : Runnable {
        override fun run() {
            val newValues = List(6) { dice.roll() }
            _diceValues.value = newValues
            handler.postDelayed(this, 100)
        }
    }

    init {
        _diceValues.value = listOf(1, 1, 1, 1, 1, 1)
    }

    fun startRolling() {
        if (_isRunning.value == true) return
        _isRunning.value = true
        handler.post(rollRunnable)
    }

    fun stopRolling() {
        if (_isRunning.value == false) return
        handler.removeCallbacks(rollRunnable)
        _isRunning.value = false
    }

    fun getDrawableForDice(value: Int): Int {
        return when (value) {
            1 -> R.drawable.die_1
            2 -> R.drawable.die_2
            3 -> R.drawable.die_3
            4 -> R.drawable.die_4
            5 -> R.drawable.die_5
            6 -> R.drawable.die_6
            else -> R.drawable.die_1
        }
    }
}