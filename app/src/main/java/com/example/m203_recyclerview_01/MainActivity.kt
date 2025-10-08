package com.example.m203_recyclerview_01

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class Smartphone(
    val id: Int,
    val name: String,
    val price: Double,
    val imageURL: String
)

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

        val recyclerView = findViewById<RecyclerView>(R.id.rv)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val smartphones = listOf(
            Smartphone(1, "Galaxy S24", 8990.99, "https://shop.jtglobal.com/wp-content/uploads/2024/01/galaxy-s24-amber-yellow.jpg"),
            Smartphone(2, "iPhone 15", 10990.0, "https://m.media-amazon.com/images/I/71vKy5OHuPL._UF1000,1000_QL80_.jpg"),
            Smartphone(3, "Pixel 8", 7990.0, "https://www.theodist.com/Images/ProductImages/Medium/PIX8.jpg"),
            Smartphone(4, "Xiaomi 14", 7495.0, "https://i02.appmifile.com/435_operatorx_operatorx_opx/03/03/2025/0c97b47c46fd8daf8eb3995840a2a0af.png")
        )

        recyclerView.adapter = SmartphoneAdapter(smartphones)


    }
}