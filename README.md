# Liquid Todo

App to-do in stile liquid glass con widget interattivo (Kotlin, Jetpack Compose, Glance).

## Come ottenere l'APK (GitHub)
1. Carica il progetto su GitHub.
2. La build parte automaticamente su push o pull request verso `main`. Per avviarla a mano, vai su **Actions** → **Build APK** → **Run workflow**.
3. A build finita, apri la run in **Actions** e scarica l'artifact `app-release-apk` contenente `app-release.apk`.
4. Installa l'APK (consenti "installa app sconosciute" per il browser).

Se la build fallisce, copia l'errore dal log (step "Build release APK") e mandamelo.

## Aggiornamento (v1.1)
Questa versione è firmata con una chiave fissa (inclusa nel progetto): da ora gli aggiornamenti si installano
sopra la versione precedente senza disinstallare. **Solo la prima volta** devi disinstallare la v1.0 (era firmata
con una chiave diversa). La build ora è "release" (ottimizzata): è molto più fluida della debug.

## Uso
- Widget: tieni premuto sulla home → Widget → Liquid Todo (Mini, Piccolo, Largo, Lista, Grande).
  Alla creazione si apre la personalizzazione (tema, opacità, angoli, testo, sezioni).
  Tocca una riga del widget per spuntare. Tocca l'intestazione per aprire l'app.
- Promemoria: concedi notifiche e, se richiesto, "sveglie e promemoria" per l'orario preciso.
