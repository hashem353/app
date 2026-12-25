package com.abdo.app

import android.content.Context
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

/* دوال واجهة على مستوى الملف — عشان أي كود بينادي screen(this) أو title(this, "x") يشتغل */

fun screen(c: Context): LinearLayout = H.screen(c)
fun title(c: Context, text: String): TextView = H.title(c, text)
fun caption(c: Context, text: String): TextView = H.caption(c, text)
fun text(c: Context, s: String): TextView = H.text(c, s)
fun label(c: Context, s: String): TextView = H.label(c, s)
fun card(c: Context): LinearLayout = H.card(c)
fun row(c: Context, label: String): LinearLayout = H.row(c, label)
fun row(c: Context, label: String, value: String): LinearLayout = H.row(c, label, value)
fun separator(c: Context): View = H.separator(c)
fun gap(c: Context, v: Int): View = H.gap(c, v)
fun accentButton(c: Context, s: String): Button = H.accentButton(c, s)
fun input(c: Context, hint: String): EditText = H.input(c, hint)
fun list(c: Context): LinearLayout = H.list(c)
fun itemRow(c: Context, s: String): TextView = H.itemRow(c, s)
fun switchRow(c: Context, s: String, on: Boolean): LinearLayout = H.switchRow(c, s, on)
fun segmented(c: Context, options: List<String>): LinearLayout = H.segmented(c, options)
fun bottomBar(c: Context, items: List<String>): LinearLayout = H.bottomBar(c, items)
fun dp(c: Context, v: Int): Int = H.dp(c, v)

fun accentButton(c: Context, s: String, onClick: (() -> Unit)?): Button = H.accentButton(c, s, onClick)
fun itemRow(c: Context, s: String, onClick: (() -> Unit)?): TextView = H.itemRow(c, s, onClick)
fun bottomBar(c: Context, items: List<String>, onPick: ((Int) -> Unit)?): LinearLayout = H.bottomBar(c, items, onPick)
fun segmented(c: Context, options: List<String>, onPick: ((Int) -> Unit)?): LinearLayout = H.segmented(c, options, onPick)
