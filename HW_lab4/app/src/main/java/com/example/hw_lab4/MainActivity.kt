package com.example.hw_lab4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.hw_lab4.databinding.ActivityMainBinding // 假設您已啟用 View Binding

class MainActivity : AppCompatActivity() {

    // 使用 View Binding 來存取佈局中的元件
    private lateinit var binding: ActivityMainBinding



    // Step1：宣告 ActivityResultLauncher。
    private val startForResult = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result: ActivityResult ->
        // Step12：判斷回傳結果是否為 RESULT_OK
        if (result.resultCode == Activity.RESULT_OK) {
            // Step13：取得回傳的 Intent，並從 Intent 中取得飲料名稱、甜度、冰塊的值
            val data = result.data // Kotlin 的慣用語，直接使用 'data'
            val drink = data?.getStringExtra("drink")
            val sugar = data?.getStringExtra("sugar")
            val ice = data?.getStringExtra("ice")

            // Step14：設定 tvMeal 的文字 (使用 View Binding)
            binding.tvMeal.text = "飲料：$drink\n\n甜度：$sugar\n\n冰塊：$ice"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 啟用 View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 移除原有的 enableEdgeToEdge 和 ViewCompat 相關程式碼，
        // 現代 Android 專案通常在 Theme 或 Manifest 中處理全螢幕模式。
        // 如果需要保留，可以維持原狀，但此處為簡潔性予以移除。
        /*
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        */

        // Step2 & 3：設定 btnChoice 的點擊事件 (使用 View Binding)
        binding.btnChoice.setOnClickListener {
            // Step4：宣告 Intent，從 MainActivity 切換到 SecActivity
            val intent = Intent(this, SecActivity::class.java)
            // Step5：使用 startForResult 啟動 Intent
            startForResult.launch(intent)
        }
    }
}