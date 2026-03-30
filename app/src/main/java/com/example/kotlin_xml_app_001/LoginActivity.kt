package com.example.kotlin_xml_app_001

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.kotlin_xml_app_001.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //setContentView(R.layout.activity_login)
        val binding = ActivityLoginBinding.inflate(layoutInflater);
        setContentView(binding.root);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.buttonOk.setOnClickListener {
            val user = binding.editTextUser.text.toString();
            val password = binding.editTextPassword.text.toString();

            if((user=="admin") && (password=="admin")){
                val intent= Intent(this, MainActivity::class.java);
                startActivity(intent);
            }else{
                Toast.makeText(this,"Datos Requeridos", Toast.LENGTH_SHORT).show();
            }
        }
    }
}