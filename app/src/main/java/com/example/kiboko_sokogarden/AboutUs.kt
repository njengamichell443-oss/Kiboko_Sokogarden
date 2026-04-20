package com.example.kiboko_sokogarden

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.text.style.TtsSpan
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams
import java.util.Locale

class AboutUs : AppCompatActivity() {
    //create a variable to use it later
    lateinit var tts: TextToSpeech
    lateinit var speechText: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find the views by id
        val info =findViewById<EditText>(R.id.info)
        val listen = findViewById<Button>(R.id.listenBtn)
        val speech =findViewById<TextView>(R.id.speech)
        val speak = findViewById<Button>(R.id.speakBtn)

        speechText = speech

        speak.setOnClickListener {
            speakNow()
        }
        //create the tts object
        tts = TextToSpeech(this){
            //check if tts has been initialized
            if (it == TextToSpeech.SUCCESS){
                //set the language to speak
                tts.language = Locale.US
            }
        }//end
        //set onclick listener to the button
        listen.setOnClickListener {
            //get the text from the text view
            val text = info.text.toString()
            tts.speak(text, TextToSpeech.QUEUE_FLUSH,null,null)

        }
    }

    override fun onDestroy() {
        tts.stop()//stop the tts
        tts.shutdown()
        super.onDestroy()
    }
    private fun speakNow() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now...")

        try {
            startActivityForResult(intent, 100)
        } catch (e: Exception) {
            Toast.makeText(this, "Speech recognition not supported", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == Activity.RESULT_OK && data != null) {
            val result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            speechText.text = result?.get(0) ?: "Couldn't recognize speech"
        }
    }
}