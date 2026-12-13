@file:OptIn(ExperimentalLayoutApi::class)

package com.liquidtodo.app

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

fun widgetIds(ctx: Context): List<Int> {
    val m = AppWidgetManager.getInstance(ctx)
    return listOf(WidgetList::class.java, WidgetMini::class.java, WidgetSmall::class.java, WidgetWide::class.java, WidgetBig::class.java)
        .flatMap { m.getAppWidgetIds(ComponentName(ctx, it)).toList() }
}

@Composable
fun SettingsDialog(d: Data, onDismiss: () -> Unit) {
    val ctx = LocalContext.current
    val ids = remember { widgetIds(ctx) }
    val sp = Arrangement.spacedBy(8.dp)
    DialogCard(onDismiss) {
        Text("Impostazioni", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Lbl("TEMA DELL'APP")
        FlowRow(horizontalArrangement = sp, verticalArrangement = sp) {
            APP_THEMES.forEachIndexed { i, t -> GChip(t.name, d.themeIdx == i, t.blobs[0]) { Store.setTheme(ctx, i) } }
        }
        Lbl("WIDGET SULLA HOME")
        if (ids.isEmpty()) {
            Text("Nessun widget aggiunto. Tieni premuto sulla home, scegli Widget, poi Liquid Todo.", color = Color.White.copy(alpha = .7f), fontSize = 13.sp)
        }
        ids.forEach { id ->
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = sp) {
                Text("Widget #$id", color = Color.White, modifier = Modifier.weight(1f))
                GChip("Personalizza", false) {
                    ctx.startActivity(Intent(ctx, WidgetConfigActivity::class.java).putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, id))
                }
            }
        }
        GButton("Forza aggiornamento widget", Modifier.fillMaxWidth(), primary = false) {
            Store.reload(ctx)
            Store.refreshWidgets(ctx.applicationContext, 0)
            Toast.makeText(ctx, "Aggiornamento widget richiesto", Toast.LENGTH_SHORT).show()
        }
        Lbl("SE IL WIDGET NON RISPONDE (Xiaomi / HyperOS)")
        Text(
            "HyperOS blocca le app in background. Attiva \"Avvio automatico\" per Liquid Todo e imposta il risparmio energetico su \"Nessuna restrizione\".",
            color = Color.White.copy(alpha = .7f), fontSize = 12.sp
        )
        GButton("Disattiva ottimizzazione batteria", Modifier.fillMaxWidth(), primary = false) {
            try {
                ctx.startActivity(Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, Uri.parse("package:" + ctx.packageName)))
            } catch (_: Exception) {
                ctx.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:" + ctx.packageName)))
            }
        }
        GButton("Apri impostazioni dell'app", Modifier.fillMaxWidth(), primary = false) {
            ctx.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:" + ctx.packageName)))
        }
        GButton("Chiudi", Modifier.fillMaxWidth()) { onDismiss() }
    }
}
