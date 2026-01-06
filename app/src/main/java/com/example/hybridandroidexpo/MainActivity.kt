package com.example.hybridandroidexpo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hybridandroidexpo.channel.ChannelFragment
import com.example.hybridandroidexpo.product.ProductFragment

class MainActivity : AppCompatActivity() {
    private val channels = listOf("频道1", "频道2", "频道3", "频道4", "频道5", "频道6", "频道7", "频道8", "频道9", "频道10")
    private val products = (1..50).map { "商品 $it" }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 初始化Fragment
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.channelFragmentContainer, ChannelFragment())
                .replace(R.id.productFragmentContainer, ProductFragment())
                .commit()
        }

        // 处理系统栏边距
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainContainer)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}