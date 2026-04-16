package com.example.edwn_sokogarden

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

class signinActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code comes here
        // view variable
        val emailEditText : EditText = findViewById(R.id.email)
        val passwordEditText : EditText= findViewById(R.id.password)
        val loginbtn : Button = findViewById(R.id.login_btn)
        val signupTxt : TextView = findViewById(R.id.signup_txt)

        // go to signup intent
        signupTxt.setOnClickListener {
            startActivity(Intent(applicationContext, signupActivity::class.java))
        }
        // end of signuptxt

        //handle login
        loginbtn.setOnClickListener {
            //api signin endpoint
            val api = "https://kmuturi.alwaysdata.net/api/signin"

            //create user
            val user_data = RequestParams()

            //retrieve text i.e email and password from the views
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            user_data.put("email", email)
            user_data.put("password",password)


            val helper = ApiHelper(applicationContext)

            helper.post_login(api,  user_data)

            //add email and password
        }
    }
}