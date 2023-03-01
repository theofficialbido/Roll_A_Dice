package com.example.diceroll

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button: Button = findViewById(R.id.button)
        button.setOnClickListener {rollDice()}

    }

    private fun rollDice() {
        val dice = Dice(6)
        val diceroll = dice.roll()
        val DiceImage : ImageView = findViewById(R.id.imageView)
        DiceImage.setImageResource(R.drawable.dice_2)

    }
}
class Dice(val numSides: Int) {
    fun roll(): Int {
        return (1..numSides).random()
    }


}
