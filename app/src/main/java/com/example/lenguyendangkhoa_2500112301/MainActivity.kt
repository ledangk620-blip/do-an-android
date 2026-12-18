package com.example.lenguyendangkhoa_2500112301

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lenguyendangkhoa_2500112301.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnScanDocument.setOnClickListener {
            Toast.makeText(
                this,
                "📸 Chức năng Quét Tài Liệu (CameraX + ML Kit) sẽ triển khai ở Buổi 11",
                Toast.LENGTH_LONG
            ).show()
        }

        binding.btnProjectInfo.setOnClickListener {
            showProjectInfoDialog()
        }

        binding.cardFeatureOcr.setOnClickListener {
            Toast.makeText(this, "📸 Nhận diện chữ viết tay & chữ in qua ML Kit OCR", Toast.LENGTH_SHORT).show()
        }

        binding.cardFeatureAi.setOnClickListener {
            Toast.makeText(this, "🤖 Tóm tắt & Hỏi đáp Multimodal qua Gemini API", Toast.LENGTH_SHORT).show()
        }

        binding.cardFeatureRoom.setOnClickListener {
            Toast.makeText(this, "📝 Quản lý lịch sử quét & Ghi chú Offline (Room DB)", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showProjectInfoDialog() {
        AlertDialog.Builder(this)
            .setTitle("SmartScan AI - Mốc 1")
            .setMessage(
                "📌 Đồ Án Môn Học: Mobile AI\n\n" +
                        "👤 SV Thực Hiện: Lê Nguyễn Đăng Khoa\n" +
                        "🆔 MSSV: 2500112301 - Nhóm 01\n\n" +
                        "🚀 Công Nghệ Tích Hợp:\n" +
                        "• Gemini API (Text & Multimodal)\n" +
                        "• CameraX + ML Kit (OCR)\n" +
                        "• Room Database & Clean Architecture\n" +
                        "• ViewBinding & BuildConfig (Active)\n\n" +
                        "Mã nguồn đã sẵn sàng triển khai Buổi 11!"
            )
            .setPositiveButton("Đóng") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}
