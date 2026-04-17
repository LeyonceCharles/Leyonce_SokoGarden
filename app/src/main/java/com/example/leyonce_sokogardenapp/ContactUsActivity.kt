package com.example.leyonce_sokogardenapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ContactUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here

        val callBtn : Button = findViewById(R.id.call_btn)
        callBtn.setOnClickListener {
            val intent = Intent( Intent.ACTION_CALL, Uri.parse("tel:0725059336"))
            startActivity(intent)
        }
        //end callBtn
        val smsBtn : Button = findViewById(R.id.sms_btn)
        smsBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("smsto:0799591839")
                putExtra("sms_body","Hello, this is a text message")
            }
            startActivity(intent)
        }
        //end of sms
        val whatsapp_Btn : Button = findViewById(R.id.whatsapp_btn)
        whatsapp_Btn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,Uri.parse("https://wa.me/254799591839"))
            startActivity(intent)
        }
    }
}