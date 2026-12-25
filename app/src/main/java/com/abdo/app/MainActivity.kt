package com.abdo.app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = H.screen(this)
        layout.addView(H.title(this, "تسجيل الدخول"))
        layout.addView(H.caption(this, "التحقق من هوية المستخدم ورقم الهاتف"))
        layout.addView(H.gap(this, 20))

        val phoneInput = H.input(this, "رقم الهاتف")
        layout.addView(phoneInput)
        layout.addView(H.gap(this, 12))

        val passInput = H.input(this, "كلمة المرور")
        layout.addView(passInput)
        layout.addView(H.gap(this, 20))

        val loginBtn = H.accentButton(this, "تسجيل الدخول") {
            val phone = phoneInput.text.toString()
            val pass = passInput.text.toString()
            if (phone.isNotEmpty() && pass.isNotEmpty()) {
                val prefs = getSharedPreferences("GamiyaPrefs", MODE_PRIVATE)
                prefs.edit().putString("user_phone", phone).apply()
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "الرجاء إدخال البيانات", Toast.LENGTH_SHORT).show()
            }
        }
        layout.addView(loginBtn)
        layout.addView(H.gap(this, 12))

        val regBtn = H.accentButton(this, "إنشاء حساب جديد") {
            val phone = phoneInput.text.toString()
            if (phone.isNotEmpty()) {
                val prefs = getSharedPreferences("GamiyaPrefs", MODE_PRIVATE)
                prefs.edit().putString("user_phone", phone).apply()
                Toast.makeText(this, "تم إنشاء الحساب بنجاح", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "أدخل رقم الهاتف لإنشاء الحساب", Toast.LENGTH_SHORT).show()
            }
        }
        layout.addView(regBtn)

        setContentView(layout)
    }
}