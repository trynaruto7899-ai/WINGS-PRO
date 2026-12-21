package com.wings.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val gold = Color.rgb(240, 190, 55)
    private val black = Color.rgb(12, 12, 15)
    private val panel = Color.rgb(35, 35, 40)

    private lateinit var content: LinearLayout

    private fun makeBg(color: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = 18f
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            showSensitivity()
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "WINGS PRO startup error: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun makeText(
        value: String,
        size: Float,
        color: Int
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            setPadding(12, 15, 12, 15)
        }
    }

    private fun makeButton(
        value: String,
        action: () -> Unit
    ): Button {
        return Button(this).apply {
            text = value
            textSize = 14f
            setTextColor(Color.BLACK)
            background = makeBg(gold)
            setOnClickListener { action() }
        }
    }

    private fun setup(title: String) {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 15, 16, 12)
            setBackgroundColor(black)
        }

        val heading = makeText(
            "🦅 WINGS PRO",
            28f,
            gold
        )

        heading.typeface = Typeface.DEFAULT_BOLD
        root.addView(heading)

        root.addView(
            makeText(title, 19f, Color.WHITE)
        )

        val scroll = ScrollView(this)

        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(5, 10, 5, 10)
        }

        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                -1, 0, 1f
            )
        )

        val navigation = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        navigation.addView(
            makeButton("SENSITIVITY") {
                showSensitivity()
            },
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        navigation.addView(
            makeButton("WINGS AI") {
                showAI()
            },
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        root.addView(navigation)

        setContentView(root)
    }

    private fun showSensitivity() {

        setup("SENSITIVITY GENERATOR")

        content.addView(
            makeText("SELECT YOUR GAME", 18f, gold)
        )

        val games = Spinner(this)

        games.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf(
                "Blood Strike",
                "Free Fire",
                "PUBG Mobile",
                "Call of Duty"
            )
        )

        content.addView(games)

        content.addView(
            makeText("MOBILE MODEL", 17f, gold)
        )

        val model = EditText(this).apply {
            hint = "Enter your mobile model"
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            background = makeBg(panel)
            setPadding(15, 10, 15, 10)
        }

        content.addView(model)

        content.addView(
            makeText("RAM", 17f, gold)
        )

        val ram = Spinner(this)

        ram.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf(
                "2 GB",
                "3 GB",
                "4 GB",
                "6 GB",
                "8 GB",
                "12 GB",
                "16 GB"
            )
        )

        content.addView(ram)

        content.addView(
            makeButton("GENERATE SENSITIVITY") {

                val phone = model.text.toString().trim()

                if (phone.isEmpty()) {

                    model.error = "Enter mobile model"

                } else {

                    val result = """
                        GAME: ${games.selectedItem}
                        PHONE: $phone
                        RAM: ${ram.selectedItem}

                        Recommended starting values:

                        General: 90
                        Red Dot: 85
                        2X Scope: 80
                        4X Scope: 70
                        Sniper: 50
                        Free Look: 75

                        Adjust these values
                        according to your gameplay.
                    """.trimIndent()

                    content.addView(
                        makeText(result, 16f, gold)
                    )
                }
            }
        )
    }

    private fun showAI() {

        setup("WINGS AI ASSISTANT")

        content.addView(
            makeText(
                "🦅 WINGS AI",
                25f,
                gold
            )
        )

        content.addView(
            makeText(
                "Ask anything about any game!",
                17f,
                Color.WHITE
            )
        )

        val question = EditText(this).apply {
            hint = "Write your gaming question..."
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            background = makeBg(panel)
            minLines = 3
            setPadding(15, 15, 15, 15)
        }

        content.addView(question)

        content.addView(
            makeButton("ASK WINGS AI") {

                if (question.text.toString().trim().isEmpty()) {
                    question.error = "Write a question first"
                } else {
                    Toast.makeText(
                        this,
                        "AI connection coming next!",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        )
    }
}
