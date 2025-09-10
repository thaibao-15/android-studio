package com.example.bai11

import android.os.Bundle
import android.view.View
import android.widget.Button // Assuming this is android.widget.Button, not compose
import android.widget.EditText
import android.widget.Toast
// import androidx.activity.enableEdgeToEdge // Commented out for now, ensure activity-ktx dependency if needed
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bai11.databinding.ActivityMainBinding

private val databinding: Any

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // enableEdgeToEdge() // Commented out for now

        ViewCompat.setOnApplyWindowInsetsListener(binding.btnKQ) { v, insets -> // Assuming btnKQ is the main view for insets
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Access views via binding
        // val edtNhapA = binding.edtNhapA (already part of binding)
        // val edtNhapB = binding.edtNhapB
        // val edtKQ = binding.edtKQ
        // val btnCong = binding.btnCong
        // val btnTru = binding.btnTru
        // val btnNhan = binding.btnNhan
        // val btnChia = binding.btnChia
        // val btnReset = binding.btnReset
        // val btnNhanLau = binding.btnNhanLau


        binding.btnCong.setOnClickListener {
            val a = binding.edtNhapA.text.toString().toIntOrNull() ?: 0
            val b = binding.edtNhapB.text.toString().toIntOrNull() ?: 0
            val c = a + b
            binding.edtKQ.setText(c.toString())
            Toast.makeText(this@MainActivity, "đã cộng thành công", Toast.LENGTH_SHORT).show()
        }

        binding.btnTru.setOnClickListener {
            val a = binding.edtNhapA.text.toString().toIntOrNull() ?: 0
            val b = binding.edtNhapB.text.toString().toIntOrNull() ?: 0
            val c = a - b
            binding.edtKQ.setText(c.toString())
            Toast.makeText(this@MainActivity, "đã trừ thành công", Toast.LENGTH_SHORT).show()
        }

        binding.btnNhanLau.setOnLongClickListener{
            Toast.makeText(this@MainActivity, "đã nhan lau", Toast.LENGTH_SHORT).show()
            true
        }
        binding.btnNhanLau.setOnClickListener {
            Toast.makeText(this@MainActivity, "da nhan", Toast.LENGTH_SHORT).show()
        }

        val sukienchiase = View.OnClickListener {
            val inputA = binding.edtNhapA.text.toString().toIntOrNull()
            val inputB = binding.edtNhapB.text.toString().toIntOrNull()

            if (inputA == null || inputB == null) {
                Toast.makeText(this@MainActivity, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show()
                return@OnClickListener
            }
            val a = inputA
            val b = inputB

            if(it.id == R.id.btnNhan){ // Use it.id to differentiate
                val c = a * b
                binding.edtKQ.setText(c.toString())
                Toast.makeText(this@MainActivity, "đã nhân thành công", Toast.LENGTH_SHORT).show()
            } else if(it.id == R.id.btnChia){
                if (b == 0) {
                    Toast.makeText(this@MainActivity, "Không thể chia cho 0", Toast.LENGTH_SHORT).show()
                    return@OnClickListener
                }
                val c = a / b
                binding.edtKQ.setText(c.toString())
                Toast.makeText(this@MainActivity, "đã chia thành công", Toast.LENGTH_SHORT).show()
            }
        }
        binding.btnNhan.setOnClickListener(sukienchiase)
        binding.btnChia.setOnClickListener(sukienchiase)

        binding.btnBinding.setOnClickListener {
            Toast.makeText(this@MainActivity, "đã binding", Toast.LENGTH_SHORT).show()
        }
        binding.btnPIck.setOnClickListener {
            pickToTextBook()
        }
    }

    private fun pickToTextBook() {
        var s = ""
        if(binding.checkBox1.isChecked){
            s += binding.checkBox1.text.toString() + "\n"
        }
        if(binding.checkBox2.isChecked){
            s += binding.checkBox2.text.toString() + "\n"
        }
        binding.edtShow.setText(s)
    }
}
