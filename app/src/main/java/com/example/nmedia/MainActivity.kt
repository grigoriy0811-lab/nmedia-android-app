package ru.netology.nmedia

import android.app.ComponentCaller
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val iconLike = findViewById<ImageView>(R.id.icon_like)
        val countLike = findViewById<TextView>(R.id.count_like)

        val iconShare = findViewById<ImageView>(R.id.icon_share)
        val countShare = findViewById<TextView>(R.id.count_share)

        val countViews = findViewById<TextView>(R.id.count_views)

        var likes = 10
        var isLiked = false

        iconLike.setOnClickListener {
            if (!isLiked) {
                likes++
                isLiked = true
                iconLike.setImageResource(R.drawable.baseline_favorite_24)
            } else {
                likes--
                isLiked = false
                iconLike.setImageResource(R.drawable.baseline_favorite_border_24)
            }
            countLike.text = formatNumber(likes)
        }

        var shares = 5

        iconShare.setOnClickListener {
            shares++
            countShare.text = formatNumber(shares)
        }
    }

    private fun formatNumber(count: Int): String {
        return when {
            count < 1_000 -> count.toString()
            count < 10_000 -> {
                val tenths = count / 100
                "${tenths / 10}.${tenths % 10}K"
            }

            count < 1_000_000 -> {
                "${count / 1_000}K"
            }

            else -> {
                val tenths = count / 100_000
                "${tenths / 10}.${tenths % 10}M"
            }
        }
    }
}
