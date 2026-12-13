package com.liquidtodo.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import java.time.LocalDate

/** Activity trasparente: il tocco sul widget la apre, spunta l'attività, aggiorna il widget e si chiude.
 *  Funziona anche quando HyperOS blocca i broadcast in background. */
class ToggleActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val id = intent?.getStringExtra("taskId")
        if (id != null) {
            Store.reload(this)
            Store.toggle(this, id, LocalDate.now(), refresh = false)
        }
        val app = applicationContext
        MainScope().launch {
            withTimeoutOrNull(3000) { try { TodoWidget().updateAll(app) } catch (_: Exception) {} }
            finish()
            @Suppress("DEPRECATION")
            overridePendingTransition(0, 0)
        }
    }
}
