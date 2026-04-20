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

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    // find the views by id
    val username =findViewById<EditText>(R.id.user_name)
    val email =findViewById<EditText>(R.id.email)
    val password = findViewById<EditText>(R.id.pass_word)
    val phone = findViewById<EditText>(R.id.phone_number)
    val signUp =findViewById<Button>(R.id.signupbtn)
    val signin =findViewById<TextView>(R.id.signin_acc)
    //set an intent to open sign in activity
    signin.setOnClickListener {
        val intent = Intent(applicationContext, SignIn::class.java)
        startActivity(intent)
    }
 //set on click listener of the button
    signUp.setOnClickListener {
        //set the api end point
        val api ="http://malombeswala.alwaysdata.net/api/signup"
        //fetch text from edit texts
        //use loopj class called Request Params
        val data = RequestParams()
        data.put("username",username.text.toString())
        data.put("email",email.text.toString())
        data.put("password",password.text.toString())
        data.put("phone",phone.text.toString())
     //access the api helper
        val helper = ApiHelper(this)
        //call the post method from the api helper class
        helper.post(api,data)
    }
    }
}