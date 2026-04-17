package com.example.leyonce_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here

        //variables for all the views

        val emailEditText : EditText = findViewById(R.id.email)
        val passwordEditText : EditText = findViewById(R.id.password)
        val loginBtn : Button = findViewById(R.id.login_btn)
        val signuptxt: TextView = findViewById(R.id.signup_txt)

        //intent to open sign up activity

        signuptxt.setOnClickListener {
            startActivity(Intent(applicationContext, SignUpActivity::class.java))
        }

        //end of sign up activity intent
        //handle log in

        loginBtn.setOnClickListener {
            //create userdata variable

            val userData = RequestParams()

            //RETRIEVE THE VALUES IE EMAIL AND PASSWORD FROM THE VIEWS

            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

          if (email !="" && password !=""){
              //add email and password to userdata variable

              userData.put("email",email)
              userData.put("password",password)

              //api sign in endpoint
              val api = "https://kmuturi.alwaysdata.net/api/signin"


              //send user data to api using api helper
              val helper = ApiHelper(applicationContext)
              helper.post_login(api,userData)
          }else{
              Toast.makeText(applicationContext,"Please fill out the form completely", Toast.LENGTH_SHORT).show()

          }
            emailEditText.text.clear()
            passwordEditText.text.clear()

        }


    }
}