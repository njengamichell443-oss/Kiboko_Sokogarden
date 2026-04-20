package com.example.kiboko_sokogarden

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find views
        val sign_up =findViewById<Button>(R.id.signup)
        val sign_in = findViewById<Button>(R.id.signin)
        val about_us = findViewById<Button>(R.id.aboutus)

        about_us.setOnClickListener {
            val intent = Intent(applicationContext, AboutUs::class.java)
            startActivity(intent)
        }

        sign_up.setOnClickListener {
            val intent = Intent(applicationContext,SignUp::class.java)
            startActivity(intent)
        }
        sign_in.setOnClickListener {
            val intent = Intent(applicationContext,SignIn::class.java)
            startActivity(intent)
        }
        //find the button and the text view by id
        val logout = findViewById<Button>(R.id.logout)
        val txtUser = findViewById<TextView>(R.id.txtUser)
        val prefs =getSharedPreferences("user_session",MODE_PRIVATE)
        val username = prefs.getString("username",null)
        if(username == null){
            //user not logged in
            //if not logged in dont show the log out button and the text view
            txtUser.visibility = View.GONE
            logout.visibility = View.GONE
            //show the sign in and sign up buttons
            sign_up.visibility = View.VISIBLE
            sign_in.visibility = View.VISIBLE
        }else{
            //logged in show the logout button and the text view
            //set the text view to the username
            txtUser.text="welcome $username"
            txtUser.visibility = View.VISIBLE
            logout.visibility = View.VISIBLE
            //dont show the sign in and sign up btn
            sign_in.visibility = View.GONE
            sign_up.visibility = View.GONE
        }
       logout.setOnClickListener {
           //clear the user
           val prefs = getSharedPreferences("user_session",MODE_PRIVATE)
           prefs.edit().clear().apply()
           //update the ui
           txtUser.visibility = View.GONE
           logout.visibility = View.GONE
           //SHOW THE SIGN IN AND SIGN UP BTN
           sign_up.visibility = View.VISIBLE
           sign_in.visibility = View.VISIBLE
       }
//  find the recyclerView by use of its id and also the progressbar
        val progressbar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

//  specify the url to fetch the products
val url = "https://malombeswala.alwaysdata.net/api/get_product_details"
//   import the api helper class
        val helper = ApiHelper(applicationContext)
//  inside the helper class access the function loadProducts
        helper.loadProducts(url,recyclerView,progressbar)
    }
}