package com.example.travelapp.Activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.travelapp.Domains.PopularDomain
import com.example.travelapp.R

class DetailActivity : AppCompatActivity() {
    private lateinit var titleTxt: TextView
    private lateinit var locationTxt: TextView
    private lateinit var bedTxt: TextView
    private lateinit var guideTxt: TextView
    private lateinit var wifiTxt: TextView
    private lateinit var descriptionTxt: TextView
    private lateinit var scoreTxt: TextView
    private lateinit var picImg: ImageView
    private lateinit var backBtn: ImageView
    private lateinit var priceTxt: TextView
    private lateinit var bookBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        initView()
        getBundle()
    }

    private fun getBundle() {
        val item = intent.getSerializableExtra("object") as? PopularDomain

        item?.let {
            titleTxt.text = it.title
            scoreTxt.text = "${it.score}"
            locationTxt.text = it.location
            bedTxt.text = "${it.bed} Bed"
            descriptionTxt.text = it.description
            priceTxt.text = "$${it.price}"
            guideTxt.text = if (it.isGuide) "Guide" else "No-Guide"
            wifiTxt.text = if (it.isWifi) "WiFi" else "No-WiFi"

            // ВРЪЩАМЕ detailPic, за да се оправи грешката "Unresolved reference"
            val drawableResId = resources.getIdentifier(it.pic, "drawable", packageName)

            Glide.with(this)
                .load(drawableResId)
                .into(picImg)
        }

        backBtn.setOnClickListener { finish() }

        bookBtn.setOnClickListener {
            try {
                val intent = Intent(this, FinalRegistrationActivity::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "Екранът за резервация се разработва.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun initView() {
        titleTxt = findViewById(R.id.titleTxt)
        locationTxt = findViewById(R.id.locationTxt)
        bedTxt = findViewById(R.id.bedTxt)
        guideTxt = findViewById(R.id.guideTxt)
        wifiTxt = findViewById(R.id.wifiTxt)
        descriptionTxt = findViewById(R.id.descriptionTxt)
        scoreTxt = findViewById(R.id.scoreTxt)
        priceTxt = findViewById(R.id.priceTxt)
        picImg = findViewById(R.id.picImg)
        backBtn = findViewById(R.id.backBtn)
        bookBtn = findViewById(R.id.button)
    }
}