package com.example.p5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AffirmationAdapter(private val affirmations: List<Affirmation>) :
    RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder>() {

    class AffirmationViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imageView)
        val text: TextView = view.findViewById(R.id.textView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AffirmationViewHolder {

        //This line is used in a RecyclerView.Adapter to convert an XML layout file into an actual View object that can be displayed on the screen.
        //layoutinflater converts layout xml file into view object
        val view = LayoutInflater.from(parent.context)
            //method prints one real card from the blueprint, ready to show on screen.,
            //parent: This is the RecyclerView (technically, the ViewGroup into which the new item will be added).
            //false - not to attach the inflated view to the parent immediately. if yes then it will mess up the view
            .inflate(R.layout.item_affirmation, parent, false)
        return AffirmationViewHolder(view)
    }

    override fun onBindViewHolder(holder: AffirmationViewHolder, position: Int) {
        val affirmation = affirmations[position]// index of the current item in the list, You're getting the specific Affirmation object (data class) at that position.
        holder.image.setImageResource(affirmation.imageResId)//refers to image view in you itemxml, set actual img into imgview, using resource id
        holder.text.text = affirmation.text// does the same with text
    }

    override fun getItemCount(): Int = affirmations.size//Returns the total number of items to display in RecyclerView.
}
