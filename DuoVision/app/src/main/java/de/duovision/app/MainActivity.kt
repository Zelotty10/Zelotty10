package de.duovision.app
import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.net.Uri
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState)
  val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(32,48,32,32) }
  root.addView(TextView(this).apply { text = "DuoVision"; textSize = 30f })
  root.addView(TextView(this).apply { text = "Assistenz-Overlay für sichtbare Lernaufgaben. Aktiviere den Bedienungshilfe-Dienst, damit DuoVision angezeigten Aufgabentext erkennen kann."; textSize = 16f; setPadding(0,20,0,24) })
  root.addView(Button(this).apply { text = "Bedienungshilfe aktivieren"; setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) } })
  root.addView(Button(this).apply { text = "Overlay-Berechtigung"; setOnClickListener { startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName"))) } })
  root.addView(TextView(this).apply { text = "Version 0.1: zeigt erkannte Bildschirmtexte an. Automatische Antworten und Eingaben sind noch nicht enthalten."; textSize = 13f; setPadding(0,28,0,0) })
  setContentView(root)
 }
}
