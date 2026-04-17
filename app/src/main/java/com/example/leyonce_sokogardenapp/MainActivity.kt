package com.example.leyonce_sokogardenapp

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
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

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

        //code comes here

        //initialize mobile ads
        MobileAds.initialize(applicationContext)

        //variable
        val adRequest = AdRequest.Builder().build()

            //val for view
        val adView : AdView = findViewById(R.id.adview)

        // show ad
        adView.loadAd(adRequest)

        //val for sign up

        val signUpBtn : Button = findViewById(R.id.signup)
        signUpBtn.setOnClickListener {
            val intent= Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
        //END OF SIGN UP

        val signInBtn : Button = findViewById(R.id.signin)
        signInBtn.setOnClickListener {
            val intent= Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
        //END OF SIGN IN BTN

        //val for about us

        val aboutBtn : Button = findViewById(R.id.about)
        aboutBtn.setOnClickListener {
            startActivity(Intent(applicationContext, AboutUsActivity::class.java))
        }
        //end of about us

        //contact us
        val contactBtn: Button = findViewById(R.id.contact)
        contactBtn.setOnClickListener {
            startActivity(Intent(applicationContext, ContactUsActivity::class.java))
        }
        //end of contact us

        //logoutBtn
        val logoutBtn: Button = findViewById(R.id.logout)
        logoutBtn.setOnClickListener {
            getSharedPreferences("user_session",MODE_PRIVATE).edit().clear().apply()
            recreate()
        }
        //end of log out

        val prefs = getSharedPreferences("user_session",MODE_PRIVATE)
        val username = prefs.getString("username","")

        val usernametxt : TextView = findViewById(R.id.username_txt)

        if (username ==""){
            logoutBtn.visibility = View.GONE //IMEFICHWA KA NIGGA HAIJA LOG IN GWAN
            usernametxt.visibility = View.GONE //same as up

        }else{
            signInBtn.visibility = View.GONE
            signUpBtn.visibility= View.GONE
            logoutBtn.visibility = View.VISIBLE
            usernametxt.visibility = View.VISIBLE
            usernametxt.text= "Welcome $username"
        }
        //FIND VIEWS
        val progressBar : ProgressBar = findViewById(R.id.progress_bar)
        val recyclerView : RecyclerView = findViewById(R.id.recycler_view)

        //api endpoint for get products
        val api ="https://kmuturi.alwaysdata.net/api/get_products"

        //use helper to fetch the products from api
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api,recyclerView,progressBar)

    }
}

