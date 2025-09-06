package com.example.bengalurucommutecompanion

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    // A list of funny/relatable quotes about Bengaluru
    private val quotes = listOf(
        "I have a love-hate relationship with Silk Board. I love to hate it.",
        "The fastest way between two points in Bengaluru is under construction.",
        "My car's horn has two sounds: 'move' and 'I give up, let's just live here now'.",
        "Estimated Time of Arrival is just a suggestion, right?",
        "Reached office. Now starting my second commute from the parking lot to my desk.",
        "Remember, 'All okay?' is a greeting, not a question.",
        "The person who named it 'Electronic City' clearly never saw the traffic jams there.",
        "Patience is a virtue, especially if you're waiting for an autorickshaw driver to agree to go by the meter.",
        "Just saw a startup idea in the traffic jam. By the time I moved, it was already funded and acquired."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // This line connects your layout file (activity_main.xml) to this logic file.
        setContentView(R.layout.activity_main)

        // Find the views from your layout by their ID
        val quoteTextView: TextView = findViewById(R.id.quoteTextView)
        val newQuoteButton: Button = findViewById(R.id.newQuoteButton)

        // Set an initial quote when the app starts
        quoteTextView.text = "Press the button for some Bengaluru wisdom!"

        // Set a listener on the button to show a new random quote when clicked
        newQuoteButton.setOnClickListener {
            val randomIndex = Random.nextInt(quotes.size)
            quoteTextView.text = quotes[randomIndex]
        }
    }
}
