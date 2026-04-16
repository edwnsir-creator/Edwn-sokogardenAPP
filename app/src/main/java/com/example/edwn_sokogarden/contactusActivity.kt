package com.example.edwn_sokogarden

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class contactusActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contactus)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

            //code comes here

         //   val call_btn : Button = findViewById(R.id.call_btn)
          //  call_btn.setOnClickListener {
          //      val intent= Intent(Intent.ACTION_DIAL)
          //      startActivity(intent)
            }

        val callBtn : Button = findViewById<Button>(R.id.call_btn)
        callBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:"))
            startActivity(intent)

        }
        //sms button

        //whats app button
        val whatsappBtn : Button = findViewById<Button>(R.id.whatsAPP_btn)
        whatsappBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/254118210531"))
            startActivity(intent)
        }
    }
}

