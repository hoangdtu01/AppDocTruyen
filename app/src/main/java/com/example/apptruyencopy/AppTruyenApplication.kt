package com.example.apptruyencopy

import android.app.Application
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AppTruyenApplication : Application() {
    
    companion object {
        lateinit var instance: AppTruyenApplication
            private set
            
        // Singleton instances cho Firebase services
        val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
        val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        
        // Khởi tạo Firebase một lần duy nhất
        FirebaseApp.initializeApp(this)
    }
} 