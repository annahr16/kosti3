package com.example.myapplication
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val viewModel: DiceViewModel by viewModels()
    private lateinit var diceImageViews: List<ImageView>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rollButton: Button = findViewById(R.id.roll_button)
        val stopButton: Button = findViewById(R.id.stop_button)

        diceImageViews = listOf(
            findViewById(R.id.dice_1),
            findViewById(R.id.dice_2),
            findViewById(R.id.dice_3),
            findViewById(R.id.dice_4),
            findViewById(R.id.dice_5),
            findViewById(R.id.dice_6)
        )

        rollButton.setOnClickListener { viewModel.startRolling() }
        stopButton.setOnClickListener { viewModel.stopRolling() }

        viewModel.diceValues.observe(this) { values ->
            for (i in 0 until 6) {
                diceImageViews[i].setImageResource(viewModel.getDrawableForDice(values[i]))
            }
        }

        viewModel.isRunning.observe(this) { running ->
            rollButton.isEnabled = !running
            stopButton.isEnabled = running
        }
    }
}