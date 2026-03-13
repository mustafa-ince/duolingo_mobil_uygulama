package com.example.yazlmyapmproje

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        println("Deneme")
        println("deneme metin")
        println("deneme ince")
        println("deneme gurhan")
        println("yarrak yalıyorum ben metin")
        //drawable'a yarramı koydum bakmayın
        println("beyler commit atın amuğagoyem")
        //ince commit atmayı pull push falan öğren götünü yararım
    }
}