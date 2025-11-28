package com.example.drawingapp

import android.os.Bundle
import android.widget.ImageButton
import android.widget.SeekBar
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Declare views
    private lateinit var drawingView: DrawingView
    private lateinit var btnRed: ImageButton
    private lateinit var btnBlue: ImageButton
    private lateinit var btnGreen: ImageButton
    private lateinit var btnYellow: ImageButton
    private lateinit var btnBlack: ImageButton
    private lateinit var btnWhite: ImageButton
    private lateinit var btnClear: ImageButton
    private lateinit var btnEraser: ImageButton
    private lateinit var seekBarBrushSize: SeekBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        drawingView = findViewById(R.id.drawingView)
        btnRed = findViewById(R.id.btnRed)
        btnBlue = findViewById(R.id.btnBlue)
        btnGreen = findViewById(R.id.btnGreen)
        btnYellow = findViewById(R.id.btnYellow)
        btnBlack = findViewById(R.id.btnBlack)
        btnWhite = findViewById(R.id.btnWhite)
        btnClear = findViewById(R.id.btnClear)
        btnEraser = findViewById(R.id.btnEraser)
        seekBarBrushSize = findViewById(R.id.seekBarBrushSize)

        // Set up color button listeners
        btnRed.setOnClickListener {
            drawingView.setColor("#F44336")
        }

        btnBlue.setOnClickListener {
            drawingView.setColor("#2196F3")
        }

        btnGreen.setOnClickListener {
            drawingView.setColor("#4CAF50")
        }

        btnYellow.setOnClickListener {
            drawingView.setColor("#FFEB3B")
        }

        btnBlack.setOnClickListener {
            drawingView.setColor("#000000")
        }

        btnWhite.setOnClickListener {
            drawingView.setColor("#FFFFFF")
        }

        // Clear button
        btnClear.setOnClickListener {
            drawingView.clearCanvas()
        }

        // Eraser button
        btnEraser.setOnClickListener {
            drawingView.setEraser()
        }

        // Brush size seekbar
        seekBarBrushSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // Minimum brush size is 5, maximum is 50
                val brushSize = 5 + (progress * 45 / 100)
                drawingView.setBrushSize(brushSize)
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                // Not needed
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                // Not needed
            }
        })

        // Set default brush size
        seekBarBrushSize.progress = 20
    }
}