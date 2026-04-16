package com.example.edwn_sokogarden

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here

        //create variables for our views
        val product_nameTxt : TextView=findViewById(R.id.product_name)
        val product_descriptionTxt : TextView = findViewById(R.id.product_description)
        val product_costTxt : TextView = findViewById(R.id.product_cost)
        val product_imageTxt : ImageView =findViewById(R.id.product_image)

        //retrieve product information passed inside intent
        val product_name = intent.getStringExtra("product_name")
        val product_description = intent.getStringExtra("product_description")
        val product_cost = intent.getIntExtra("product_cost",0)
        val product_image = intent.getStringExtra("product_image")
        val productId = intent.getIntExtra("product_id", 0)

        //put the data in corresponding views
        product_nameTxt.text =product_name
        product_descriptionTxt.text = product_description
        product_costTxt.text = "ksh $product_cost"

        val imgUrl = "https://kmuturi.alwaysdata.net/static/image/$product_image"
        Glide.with(applicationContext)
            .load(imgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(product_imageTxt)

        //handles Mpesa Payment
        //find views first
        val phoneEditText : EditText = findViewById(R.id.mpesa_txt)
        val payNowbtn : Button = findViewById(R.id.pay_btn)

        //payNowBtn on click listener

        payNowbtn.setOnClickListener {
            //define data
            val data = RequestParams()

            //retrieve data from view
            val phone = phoneEditText.text.toString()

            if (phone == "" || phone.length <10) {
                Toast.makeText(applicationContext, "Enter a valid Number", Toast.LENGTH_SHORT).show()
            }else {
                //add data i.e phone and amount to data variable
                data.put("phone",phone)
                data.put("amount",product_cost)

                //define api mpesa payments
                val api = "https://kmuturi.alwaysdata.net/api/mpesa_payment"

                //get helper to make api endpoint
                val helper = ApiHelper(applicationContext)
                helper.post(api, data)
            }
        }

    }

}