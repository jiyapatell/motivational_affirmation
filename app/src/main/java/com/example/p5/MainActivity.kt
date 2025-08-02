package com.example.p5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    private val affirmations = listOf(
        Affirmation(R.drawable.image1, "Each day is a new opportunity to grow and be a better version of myself."),
        Affirmation(R.drawable.image2, "Every challenge in my life is an opportunity to learn from."),
        Affirmation(R.drawable.image3, "I have so much to be grateful for."),
        Affirmation(R.drawable.image4, "I am worthy of love, success, and happiness."),
        Affirmation(R.drawable.image5, "Today I choose peace over perfection."),
        Affirmation(R.drawable.image6, "My potential is limitless."),
        Affirmation(R.drawable.image7, "Difficulties are stepping stones to growth."),
        Affirmation(R.drawable.image8, "My mind is clear, focused, and ready for the day."),
        Affirmation(R.drawable.image9, "Every moment is a fresh beginning."),
        Affirmation(R.drawable.image10, "I have the strength to overcome anything that comes my way.")

    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.affirmationRecyclerView)//This finds the RecyclerView widget defined in your XML
        recyclerView.layoutManager = LinearLayoutManager(this)//This sets a LayoutManager, which defines how the items in the RecyclerView are laid out.
        recyclerView.adapter = AffirmationAdapter(affirmations)//This sets the Adapter, which is the bridge between your data (affirmations) and the views (cards).
        //AffirmationAdapter is your custom adapter that:
        //Knows how to create a ViewHolder
        //Binds each image and text to the layout
        // affirmations is your list of Affirmation objects.
    }
}
