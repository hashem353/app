package com.abdo.app

import android.content.Context
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

/* مساعدات واجهة ثابتة يكتبها المصنع نفسه — الكود المولّد يستخدمها بدل أي دوال مخترعة */
object H {
    const val BG: Int = -16777216
    const val CARD: Int = -15592936
    const val ACCENT: Int = -1953484
    const val TEXT: Int = -657931
    const val MUTED: Int = -7697782

    fun dp(c: Context, v: Int): Int = (v * c.resources.displayMetrics.density).toInt()

    fun round(c: Context, color: Int, radius: Int): GradientDrawable {
        val d = GradientDrawable()
        d.setColor(color)
        d.cornerRadius = dp(c, radius).toFloat()
        return d
    }

    fun screen(c: Context): LinearLayout {
        val l = LinearLayout(c)
        l.orientation = LinearLayout.VERTICAL
        l.setBackgroundColor(BG)
        l.setPadding(dp(c, 18), dp(c, 18), dp(c, 18), dp(c, 18))
        return l
    }

    fun textStyle(c: Context, text: String, size: Float, bold: Boolean, color: Int): TextView {
        val t = TextView(c)
        t.text = text
        t.setTextColor(color)
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, size)
        if (bold) t.setTypeface(t.typeface, Typeface.BOLD)
        t.setPadding(0, dp(c, 6), 0, dp(c, 6))
        return t
    }

    fun textStyle(c: Context, text: String, size: Float, bold: Boolean): TextView = textStyle(c, text, size, bold, TEXT)
    fun textStyle(c: Context, text: String, size: Float): TextView = textStyle(c, text, size, false, TEXT)
    fun textStyle(t: TextView, size: Float): TextView { t.setTextSize(TypedValue.COMPLEX_UNIT_SP, size); return t }
    fun textStyle(t: TextView, size: Float, bold: Boolean): TextView { t.setTextSize(TypedValue.COMPLEX_UNIT_SP, size); if (bold) t.setTypeface(t.typeface, Typeface.BOLD); return t }

    fun title(c: Context, text: String): TextView = textStyle(c, text, 24f, true, TEXT)
    fun caption(c: Context, text: String): TextView = textStyle(c, text, 13f, false, MUTED)
    fun text(c: Context, s: String): TextView = textStyle(c, s, 15f, false, TEXT)
    fun label(c: Context, s: String): TextView = textStyle(c, s, 14f, false, MUTED)

    fun card(c: Context): LinearLayout {
        val l = LinearLayout(c)
        l.orientation = LinearLayout.VERTICAL
        l.background = round(c, CARD, 18)
        l.setPadding(dp(c, 14), dp(c, 14), dp(c, 14), dp(c, 14))
        return l
    }

    fun row(c: Context, label: String, value: String): LinearLayout {
        val l = LinearLayout(c)
        l.orientation = LinearLayout.HORIZONTAL
        l.setPadding(0, dp(c, 8), 0, dp(c, 8))
        val a = textStyle(c, label, 15f, false, TEXT)
        val b = textStyle(c, value, 15f, true, TEXT)
        b.setPadding(dp(c, 8), dp(c, 6), 0, dp(c, 6))
        l.addView(a, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        l.addView(b, LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT))
        return l
    }

    fun row(c: Context, label: String): LinearLayout = row(c, label, "")

    fun separator(c: Context): View {
        val v = View(c)
        v.setBackgroundColor(-14540254)
        v.layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(c, 1))
        return v
    }

    fun gap(c: Context, v: Int): View {
        val x = View(c)
        x.layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(c, v))
        return x
    }

    fun accentButton(c: Context, s: String, onClick: (() -> Unit)? = null): Button {
        val b = Button(c)
        b.text = s
        b.setBackgroundColor(ACCENT)
        b.setTextColor(-1)
        return b
    }

    fun input(c: Context, hint: String): EditText {
        val e = EditText(c)
        e.hint = hint
        e.setTextColor(TEXT)
        e.setHintTextColor(MUTED)
        e.setBackground(round(c, CARD, 12))
        e.setPadding(dp(c, 12), dp(c, 10), dp(c, 12), dp(c, 10))
        return e
    }

    fun list(c: Context): LinearLayout {
        val l = LinearLayout(c)
        l.orientation = LinearLayout.VERTICAL
        return l
    }

    fun itemRow(c: Context, s: String, onClick: (() -> Unit)? = null): TextView {
        val t = textStyle(c, s, 15f, false, TEXT)
        t.setBackground(round(c, CARD, 12))
        t.setPadding(dp(c, 12), dp(c, 12), dp(c, 12), dp(c, 12))
        t.layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
        return t
    }

    fun switchRow(c: Context, s: String, on: Boolean): LinearLayout = row(c, s, if (on) "شغال" else "مقفول")

    fun segmented(c: Context, options: List<String>, onPick: ((Int) -> Unit)? = null): LinearLayout {
        val l = LinearLayout(c)
        l.orientation = LinearLayout.HORIZONTAL
        options.forEach { o ->
            val b = accentButton(c, o)
            l.addView(b, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        }
        return l
    }

    fun bottomBar(c: Context, items: List<String>, onPick: ((Int) -> Unit)? = null): LinearLayout {
        val l = LinearLayout(c)
        l.orientation = LinearLayout.HORIZONTAL
        items.forEach { i ->
            val t = textStyle(c, i, 13f, false, MUTED)
            l.addView(t, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        }
        return l
    }
}
