package com.wings.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*
import android.graphics.drawable.GradientDrawable

class MainActivity : Activity() {

    private val gold = Color.rgb(235, 185, 65)
    private val black = Color.rgb(12, 12, 15)
    private val panel = Color.rgb(29, 29, 34)

    private lateinit var root: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showSensitivity()
    }

    private fun background(color: Int, radius: Float = 15f): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
        }
    }

    private fun text(
        value: String,
        size: Float = 16f,
        color: Int = Color.WHITE
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            setPadding(12, 12, 12, 12)
        }
    }

    private fun button(value: String, action: () -> Unit): Button {
        return Button(this).apply {
            text = value
            textSize = 14f
            setTextColor(Color.BLACK)
            background = background(gold, 16f)
            setOnClickListener { action() }
        }
    }

    private fun setup(title: String) {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 15, 18, 12)
            setBackgroundColor(black)
        }

        val heading = text("🦅 WINGS PRO", 27f, gold)
        heading.typeface = Typeface.DEFAULT_BOLD
        root.addView(heading)

        root.addView(text(title, 17f, Color.WHITE))

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val scroll = ScrollView(this)
        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                -1, 0, 1f
            )
        )

        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 0)
        }

        nav.addView(
            button("SENSITIVITY") { showSensitivity() },
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        nav.addView(
            button("WINGS AI") { showAI() },
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        root.addView(nav)
        setContentView(root)

        currentContent = content
    }

    private lateinit var currentContent: LinearLayout

    private fun showSensitivity() {
        setup("SENSITIVITY GENERATOR")

        currentContent.addView(text("SELECT YOUR GAME", 18f, gold))

        val games = listOf(
            "Blood Strike",
            "Free Fire",
            "PUBG Mobile",
            "Call of Duty"
        )

        val game = Spinner(this)
        game.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            games
        )
        currentContent.addView(game)

        currentContent.addView(text("MOBILE MODEL", 16f, gold))

        val model = EditText(this).apply {
            hint = "Enter mobile model name"
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            background = background(panel)
            setPadding(15, 12, 15, 12)
        }
        currentContent.addView(model)

        currentContent.addView(text("MOBILE RAM", 16f, gold))

        val ram = Spinner(this)
        ram.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf("2 GB", "3 GB", "4 GB", "6 GB", "8 GB", "12 GB", "16 GB")
        )
        currentContent.addView(ram)

        currentContent.addView(
            button("GENERATE SENSITIVITY") {
                val phone = model.text.toString().trim()

                if (phone.isEmpty()) {
                    Toast.makeText(
                        this,
                        "Enter your mobile model",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    val result = """
                        GAME: ${game.selectedItem}
                        PHONE: $phone
                        RAM: ${ram.selectedItem}

                        Recommended starting profile:

                        General: 90
                        Red Dot: 85
                        2X Scope: 80
                        4X Scope: 70
                        Sniper: 50
                        Free Look: 75

                        These are starting suggestions.
                        Adjust according to your gameplay.
                    """.trimIndent()

                    currentContent.addView(
                        text(result, 16f, gold)
                    )
                }
            }
        )
    }

    private fun showAI() {
        setup("WINGS AI ASSISTANT")

        currentContent.addView(
            text("🦅 ASK ANYTHING ABOUT GAMING", 18f, gold)
        )

        val question = EditText(this).apply {
            hint = "Ask anything about any game..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            background = background(panel)
            minLines = 3
            gravity = Gravity.TOP
            setPadding(15, 15, 15, 15)
        }

        currentContent.addView(question)

        currentContent.addView(
            button("ASK WINGS AI") {
                if (question.text.toString().trim().isEmpty()) {
                    Toast.makeText(
                        this,
                        "Please enter your question",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        this,
                        "AI connection will be added next!",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        )

        currentContent.addView(
            text(
                "Gaming tips • Game guides • Sensitivity help",
                14f,
                gold
            )
        )
    }
}
