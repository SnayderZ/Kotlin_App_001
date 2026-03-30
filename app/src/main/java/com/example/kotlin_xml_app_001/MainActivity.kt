package com.example.kotlin_xml_app_001

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.kotlin_xml_app_001.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //setContentView(R.layout.activity_main)

        val binding= ActivityMainBinding.inflate(layoutInflater);

        setContentView(binding.root);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        val editTextFirtsNumeber = findViewById<EditText>(R.id.editTextFirstNumber)
//        val editTextSecondNumber = findViewById<EditText>(R.id.editTextSecondNumber)
//        val textViewResult = findViewById<TextView>(R.id.textViewResult)
//        val buttonAdd=findViewById<Button>(R.id.buttonAdd)

//          val editTextFirtsNumeber = binding.editTextFirstNumber;
//          val editTextSecondNumber = binding.editTextSecondNumber;
//          val textViewResult = binding.textViewResult;
//          val buttonAdd=binding.buttonAdd;


        binding.buttonAdd.setOnClickListener {
            val firstNumber=binding.editTextFirstNumber.text.toString().toInt();
            val secondNumber=binding.editTextSecondNumber.text.toString().toInt();

            val total =firstNumber+secondNumber;

            binding.textViewResult.setText(total.toString());

        }
    }
}