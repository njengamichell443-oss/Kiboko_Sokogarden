package com.example.kiboko_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class Payments : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payments)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //step1:find the vies by id
        val txtName = findViewById<TextView>(R.id.txtProductName)
        val txtCost = findViewById<TextView>(R.id.txtProductCost)
        val image = findViewById<ImageView>(R.id.imgProductPayment)
        val edtPhone = findViewById<EditText>(R.id.phone)
        val btnPay = findViewById<Button>(R.id.pay)
        //step2: receive/retrieve the data passed from the mainactivity via intent
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost",0)
        val photo = intent.getStringExtra("product_photo")
        //step3: Update the UI with data
        txtName.text= name
        txtCost.text ="KSH $cost"
        //step4:load the image using Glide library
        val imageUrl = "https://malombeswala.alwaysdata.net/static/images/$photo"
        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .into(image)
        //step5: payment button logic
        btnPay.setOnClickListener {
            //set api end point
            val api ="http://malombeswala.alwaysdata.net/api/mpesa_payment"
            //create a data object using Request params
            val data = RequestParams()
            data.put("phone",edtPhone.text.toString().trim()) //the phone number is from the edit text
            data.put("amount",cost)//the cost is from the data passed from the intent
            //access the api helper
            val helper = ApiHelper(applicationContext)
            //send the api and data - params to the post function in API helper
            helper.post(api,data)

        }
    }
}