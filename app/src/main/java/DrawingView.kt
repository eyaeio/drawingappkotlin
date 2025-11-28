package com.example.drawingapp

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View

class DrawingView(context: Context, attrs: AttributeSet) : View(context, attrs) {

    // Drawing tools
    private var drawPath: Path = Path()
    private var drawPaint: Paint = Paint()
    private var canvasPaint: Paint = Paint(Paint.DITHER_FLAG)
    private lateinit var drawCanvas: Canvas
    private lateinit var canvasBitmap: Bitmap

    // Drawing properties
    private var currentColor: Int = Color.BLACK
    private var brushSize: Int = 10
    private var isEraser: Boolean = false

    // Store all paths for undo functionality (optional)
    private val paths = ArrayList<PathData>()

    // Data class to store path information
    data class PathData(val path: Path, val paint: Paint)

    init {
        setupDrawing()
    }

    private fun setupDrawing() {
        drawPaint.color = currentColor
        drawPaint.isAntiAlias = true
        drawPaint.strokeWidth = brushSize.toFloat()
        drawPaint.style = Paint.Style.STROKE
        drawPaint.strokeJoin = Paint.Join.ROUND
        drawPaint.strokeCap = Paint.Cap.ROUND
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        canvasBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        drawCanvas = Canvas(canvasBitmap)
        drawCanvas.drawColor(Color.WHITE) // White background
    }

    override fun onDraw(canvas: Canvas) {
        canvas.drawBitmap(canvasBitmap, 0f, 0f, canvasPaint)
        canvas.drawPath(drawPath, drawPaint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val touchX = event.x
        val touchY = event.y

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                drawPath.moveTo(touchX, touchY)
            }

            MotionEvent.ACTION_MOVE -> {
                drawPath.lineTo(touchX, touchY)
            }

            MotionEvent.ACTION_UP -> {
                drawCanvas.drawPath(drawPath, drawPaint)
                paths.add(PathData(Path(drawPath), Paint(drawPaint)))
                drawPath.reset()
            }

            else -> return false
        }

        invalidate()
        return true
    }

    fun setColor(colorHex: String) {
        isEraser = false
        currentColor = Color.parseColor(colorHex)
        drawPaint.color = currentColor
    }

    fun setBrushSize(size: Int) {
        brushSize = size
        drawPaint.strokeWidth = brushSize.toFloat()
    }

    fun setEraser() {
        isEraser = true
        drawPaint.color = Color.WHITE
    }

    fun clearCanvas() {
        drawCanvas.drawColor(Color.WHITE)
        paths.clear()
        invalidate()
    }

    fun undo() {
        if (paths.isNotEmpty()) {
            paths.removeAt(paths.size - 1)
            redrawCanvas()
        }
    }

    private fun redrawCanvas() {
        drawCanvas.drawColor(Color.WHITE)
        for (pathData in paths) {
            drawCanvas.drawPath(pathData.path, pathData.paint)
        }
        invalidate()
    }
}
