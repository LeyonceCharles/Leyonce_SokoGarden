package com.example.leyonce_sokogardenapp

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
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // code comes here
        //create variables for the views

        val productNameTxt: TextView = findViewById(R.id.product_name)
        val productDescTxt : TextView = findViewById(R.id.product_description)
        val productCostTxt : TextView = findViewById(R.id.product_cost)
        val productImgView : ImageView = findViewById(R.id.product_photo)

        //retrieve product information from the intent

        val productName = intent.getStringExtra("product_name")
        val productDesc = intent.getStringExtra("product_description")
        val productImage = intent.getStringExtra("product_image")
        val productCost = intent.getIntExtra("product_cost",0)

        //Put product information in the corresponding view
        productNameTxt.text = productName
        productCostTxt.text = "Ksh $productCost"
        productDescTxt.text = productDesc

        // for the image u define image url
        val ImgUrl ="https://leyonce.alwaysdata.net/static/images/$productImage"

        //use glide to load images
        Glide.with(applicationContext)
            .load(ImgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImgView)

        //end of product image

        //handel mpesa payment
        // find the views
        val phoneEditText: EditText =findViewById(R.id.phoneTxt)
        val payBtn : Button = findViewById(R.id.payBtn)
        payBtn.setOnClickListener {
            // create data container to send to api
            val data = RequestParams()

            //RETRIEVE DATA FROM VIEW

            val phone =phoneEditText.text.toString()
            if (phone .length<10){
            Toast.makeText(applicationContext,"Enter a valid number ", Toast.LENGTH_SHORT).show()

        }else{
            //ad data ie phone and amount to the data container
            data.put("phone",phone)
                data.put("amount",productCost)

                //define end point url for mpesa payment
                val api ="https://leyonce.alwaysdata.net/api/mpesa_payment"

                //het helper to send data to the api

                val helper = ApiHelper(applicationContext)
                helper.post(api,data)
            }

        }

    }

}
