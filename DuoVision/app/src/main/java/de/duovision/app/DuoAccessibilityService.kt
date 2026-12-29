package de.duovision.app
import android.accessibilityservice.AccessibilityService
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.TextView
class DuoAccessibilityService : AccessibilityService() {
 private var panel: TextView? = null
 private var wm: WindowManager? = null
 private var lastText = ""
 override fun onServiceConnected() { super.onServiceConnected(); wm = getSystemService(WINDOW_SERVICE) as WindowManager
  val view = TextView(this).apply { text = "DuoVision • Warte auf Aufgabe"; textSize = 14f; setTextColor(0xFFFFFFFF.toInt()); setBackgroundColor(0xDD202A44.toInt()); setPadding(24,18,24,18) }
  val params = WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN, PixelFormat.TRANSLUCENT).apply { gravity = Gravity.TOP or Gravity.END; x = 16; y = 120 }
  try { wm?.addView(view, params); panel = view } catch (_: Exception) { }
 }
 override fun onAccessibilityEvent(event: AccessibilityEvent?) { val root = rootInActiveWindow ?: return; val parts = mutableListOf<String>(); collect(root, parts, 0); val found = parts.distinct().filter { it.isNotBlank() }.take(18).joinToString(" · "); if (found.isNotBlank() && found != lastText) { lastText = found; panel?.post { panel?.text = "DuoVision • Erkannter Text\n${found.take(420)}" } }; root.recycle() }
 private fun collect(node: AccessibilityNodeInfo, out: MutableList<String>, depth: Int) { if (depth > 12 || out.size > 40) return; node.text?.toString()?.takeIf { it.isNotBlank() }?.let(out::add); node.contentDescription?.toString()?.takeIf { it.isNotBlank() }?.let(out::add); for (i in 0 until node.childCount) { val child = node.getChild(i) ?: continue; collect(child, out, depth + 1); child.recycle() } }
 override fun onInterrupt() { panel?.text = "DuoVision • pausiert" }
 override fun onDestroy() { try { panel?.let { wm?.removeView(it) } } catch (_: Exception) { }; panel = null; super.onDestroy() }
}
