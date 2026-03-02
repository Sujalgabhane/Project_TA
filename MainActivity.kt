package com.example.project_ta

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val name = findViewById<EditText>(R.id.etName)
        val email = findViewById<EditText>(R.id.etEmail)
        val mobile = findViewById<EditText>(R.id.etMobile)
        val submit = findViewById<Button>(R.id.btnSubmit)

        submit.setOnClickListener {
            if(name.text.isEmpty() || email.text.isEmpty() || mobile.text.isEmpty()){
                Toast.makeText(this,"All fields are required!",Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this,"Registration Successful!",Toast.LENGTH_SHORT).show()
            }
        }
    }
}