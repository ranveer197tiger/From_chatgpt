package com.example.gmailassistant

import android.app.Activity
import android.os.Bundle
import android.os.SystemClock
import android.content.Intent
import android.net.Uri
import android.graphics.Typeface
import android.view.WindowManager
import android.widget.*
import java.util.Locale

class MainActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("progress", MODE_PRIVATE) }
    private var startedAt = 0L
    private var running = false
    private lateinit var status: TextView
    private lateinit var timer: TextView
    private lateinit var count: TextView
    private lateinit var startButton: Button
    private val handler = android.os.Handler(mainLooper)
    private val tick = object : Runnable {
        override fun run() {
            if (running) {
                val seconds = (SystemClock.elapsedRealtime() - startedAt) / 1000
                timer.text = "Session time: ${seconds / 60}:${String.format(Locale.US, "%02d", seconds % 60)}"
                handler.postDelayed(this, 1000)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (20 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            setBackgroundColor(0xFFF7F8FA.toInt())
        }
        fun heading(text: String, size: Float) = TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(0xFF172033.toInt())
            setTypeface(null, Typeface.BOLD)
            setPadding(0, 0, 0, pad / 2)
        }

        layout.addView(heading("Gmail Assistant", 26f))
        layout.addView(TextView(this).apply {
            text = "Signup helper and progress tracker. It does not create accounts automatically or bypass verification."
            textSize = 14f
            setTextColor(0xFF465166.toInt())
            setPadding(0, 0, 0, pad)
        })
        count = heading("", 19f)
        layout.addView(count)
        timer = TextView(this).apply {
            textSize = 17f
            setTextColor(0xFF26334A.toInt())
            setPadding(0, 0, 0, pad)
        }
        layout.addView(timer)
        status = TextView(this).apply {
            text = "Session not started."
            textSize = 14f
            setTextColor(0xFF465166.toInt())
            setPadding(0, 0, 0, pad)
        }
        layout.addView(status)
        startButton = Button(this).apply {
            text = "Start session (keep screen awake)"
            setOnClickListener { toggleSession() }
        }
        layout.addView(startButton)
        layout.addView(Button(this).apply {
            text = "Open official Google signup"
            setOnClickListener {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://accounts.google.com/signup")))
            }
        })
        layout.addView(Button(this).apply {
            text = "Mark one signup completed"
            setOnClickListener {
                val n = prefs.getInt("completed", 0) + 1
                prefs.edit().putInt("completed", n).apply()
                refreshCount()
                status.text = "Saved locally. Only mark a signup if it was genuinely completed."
            }
        })
        layout.addView(Button(this).apply {
            text = "Reset counter"
            setOnClickListener {
                prefs.edit().putInt("completed", 0).apply()
                refreshCount()
                status.text = "Counter reset."
            }
        })
        layout.addView(TextView(this).apply {
            text = "\nPrivacy: progress is stored only on this device. Never store passwords or verification codes here. Google may limit account creation and require verification."
            textSize = 12f
            setTextColor(0xFF657086.toInt())
        })
        setContentView(ScrollView(this).apply { addView(layout) })
        refreshCount()
        timer.text = "Session time: 0:00"
    }

    private fun refreshCount() {
        count.text = "Completed signups: ${prefs.getInt("completed", 0)}"
    }

    private fun toggleSession() {
        if (!running) {
            running = true
            startedAt = SystemClock.elapsedRealtime()
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            startButton.text = "End session"
            status.text = "Screen will stay awake while this session is active."
            handler.post(tick)
        } else {
            running = false
            handler.removeCallbacks(tick)
            window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            startButton.text = "Start session (keep screen awake)"
            status.text = "Session ended. Progress remains saved."
        }
    }

    override fun onDestroy() {
        running = false
        handler.removeCallbacks(tick)
        window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        super.onDestroy()
    }
}
