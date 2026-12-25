package com.abdo.app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Toast

class DetailsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = ScrollView(this)
        val layout = H.screen(this)
        root.addView(layout)

        val gname = intent.getStringExtra("gname") ?: "تفاصيل الجمعية"
        layout.addView(H.title(this, gname))
        layout.addView(H.caption(this, "متابعة حالة السداد والأدوار الشهرية"))
        layout.addView(H.gap(this, 16))

        val card = H.card(this)
        card.addView(H.title(this, "جدول الأدوار والأسماء"))
        card.addView(H.row(this, "الشهر الأول (يناير)", "أحمد - مدفوع"))
        card.addView(H.separator(this))
        card.addView(H.row(this, "الشهر الثاني (فبراير)", "محمد - قيد الانتظار"))
        card.addView(H.separator(this))
        card.addView(H.row(this, "الشهر الثالث (مارس)", "محمود - غير مدفوع"))
        layout.addView(card)

        layout.addView(H.gap(this, 20))
        val payBtn = H.accentButton(this, "دفع القسط الشهري") {
            Toast.makeText(this, "تم تسديد القسط بنجاح وتسجيل العملية", Toast.LENGTH_SHORT).show()
        }
        layout.addView(payBtn)

        layout.addView(H.gap(this, 10))
        val shareBtn = H.accentButton(this, "مشاركة تفاصيل الجمعية") {
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, "انضم إلينا في $gname وتابع الأقساط الشهرية.")
                type = "text/plain"
            }
            startActivity(Intent.createChooser(shareIntent, "مشاركة عبر"))
        }
        layout.addView(shareBtn)

        layout.addView(H.gap(this, 10))
        val editBtn = H.accentButton(this, "تعديل بيانات الجمعية") {
            Toast.makeText(this, "تم تحديث بيانات الجمعية", Toast.LENGTH_SHORT).show()
        }
        layout.addView(editBtn)

        setContentView(root)
    }
}