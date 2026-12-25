package com.abdo.app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Toast

class HomeActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = ScrollView(this)
        val layout = H.screen(this)
        root.addView(layout)

        layout.addView(H.title(this, "الرئيسية - جمعياتي"))
        layout.addView(H.caption(this, "متابعة الجمعيات النشطة والملخص المالي"))
        layout.addView(H.gap(this, 16))

        val card = H.card(this)
        card.addView(H.title(this, "الملخص المالي"))
        card.addView(H.row(this, "إجمالي المساهمات", "15000 ج.م"))
        card.addView(H.separator(this))
        card.addView(H.row(this, "الجمعيات النشطة", "2"))
        layout.addView(card)

        layout.addView(H.gap(this, 16))
        layout.addView(H.label(this, "قائمة الجمعيات"))
        layout.addView(H.gap(this, 8))

        val listLayout = H.list(this)
        val item1 = H.itemRow(this, "جمعية العائلة - قسط 1000 ج.م") {
            val intent = Intent(this, DetailsActivity::class.java)
            intent.putExtra("gname", "جمعية العائلة")
            startActivity(intent)
        }
        listLayout.addView(item1)
        listLayout.addView(H.gap(this, 8))

        val item2 = H.itemRow(this, "جمعية الأصدقاء - قسط 500 ج.م") {
            val intent = Intent(this, DetailsActivity::class.java)
            intent.putExtra("gname", "جمعية الأصدقاء")
            startActivity(intent)
        }
        listLayout.addView(item2)
        layout.addView(listLayout)

        layout.addView(H.gap(this, 20))
        val createBtn = H.accentButton(this, "إنشاء جمعية جديدة") {
            Toast.makeText(this, "تم إنشاء جمعية جديدة بنجاح", Toast.LENGTH_SHORT).show()
        }
        layout.addView(createBtn)

        layout.addView(H.gap(this, 10))
        val joinBtn = H.accentButton(this, "الانضمام لجمعية عبر رمز") {
            Toast.makeText(this, "تم الانضمام للجمعية بنجاح", Toast.LENGTH_SHORT).show()
        }
        layout.addView(joinBtn)

        setContentView(root)
    }
}