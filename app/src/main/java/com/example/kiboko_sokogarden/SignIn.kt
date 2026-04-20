package com.example.kiboko_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignIn : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
 //find the views by id
        val username = findViewById<EditText>(R.id.username)
        val password = findViewById<EditText>(R.id.password)
        val signin= findViewById<Button>(R.id.signinbtn)
        val signup = findViewById<TextView>(R.id.signup_acc)
        //set an intent to open the signup activity
        signup.setOnClickListener {
            val intent = Intent(applicationContext, SignUp::class.java)
            startActivity(intent)
        }
    //set onclick listener of the button
        signin.setOnClickListener {
        //set the apa endpoint
        val api ="https://malombeswala.alwaysdata.net/api/signin"
        //fetch the text from edit texts (username and password)
        //we are using loopj class called RequestParams
        val data = RequestParams()
        data.put("username",username.text.toString())
        data.put("password",password.text.toString())
            //access the api helper
            val helper = ApiHelper (this)
            //we need to call te post login method from the post api helper class
            helper.post_login(api,data)
        }
    }
}