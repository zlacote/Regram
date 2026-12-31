package com.regram.messenger

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.net.Uri
import org.telegram.messenger.AndroidUtilities
import org.telegram.messenger.ApplicationLoader
import org.telegram.messenger.FileLog
import org.telegram.messenger.Utilities
import java.io.File

/** The picture behind the header of the chat list. */
object Banner {

    private val file: File get() = File(ApplicationLoader.getFilesDirFixed(), "regram_banner")
    private val paint = Paint(Paint.FILTER_BITMAP_FLAG)
    private val rect = RectF()

    private var bitmap: Bitmap? = null
    private var loaded = false

    @JvmStatic
    val isSet: Boolean get() = load() != null

    fun set(uri: Uri): Boolean = try {
        val temp = File(file.path + ".tmp")
        ApplicationLoader.applicationContext.contentResolver.openInputStream(uri)!!.use { input ->
            temp.outputStream().use { input.copyTo(it) }
        }
        val ok = decode(temp) != null && temp.renameTo(file)
        temp.delete()
        reload()
        ok
    } catch (e: Exception) {
        FileLog.e(e)
        false
    }

    fun remove() {
        file.delete()
        reload()
    }

    fun reload() {
        loaded = false
        bitmap = null
    }

    private fun decode(source: File): Bitmap? {
        val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(source.path, options)
        if (options.outWidth <= 0) return null
        options.inSampleSize = 1
        while (options.outWidth / options.inSampleSize > 1600 || options.outHeight / options.inSampleSize > 1600) {
            options.inSampleSize *= 2
        }
        options.inJustDecodeBounds = false
        return BitmapFactory.decodeFile(source.path, options)
    }

    private fun load(): Bitmap? {
        if (loaded) return bitmap
        loaded = true
        try {
            if (!file.exists()) return null
            var result = decode(file) ?: return null
            val blur = RegramPrefs.bannerBlur
            if (blur > 0) {
                val small = Bitmap.createScaledBitmap(result, maxOf(1, result.width / 4), maxOf(1, result.height / 4), true)
                    .copy(Bitmap.Config.ARGB_8888, true)
                Utilities.stackBlurBitmap(small, 1 shl blur) // 2, 4, 8
                result = small
            }
            bitmap = result
        } catch (e: Throwable) {
            FileLog.e(e)
        }
        return bitmap
    }

    /** Draws the picture over (0, 0, width, bottom); dimColor is what it is dimmed with. */
    @JvmStatic
    fun draw(canvas: Canvas, width: Int, bottom: Float, dimColor: Int, alpha: Float) {
        val source = load() ?: return
        // scaled against a fixed height, so that the picture does not zoom while the header collapses
        val height = AndroidUtilities.statusBarHeight + AndroidUtilities.dp(200f)
        val scale = maxOf(width / source.width.toFloat(), height / source.height.toFloat())
        rect.set(0f, 0f, source.width * scale, source.height * scale)
        rect.offset((width - rect.width()) / 2f, (height - rect.height()) / 2f)
        canvas.save()
        canvas.clipRect(0f, 0f, width.toFloat(), bottom)
        paint.alpha = (alpha * 255).toInt()
        canvas.drawBitmap(source, null, rect, paint)
        val dim = (alpha * RegramPrefs.bannerDim * 0.2f * 255).toInt().coerceIn(0, 255)
        canvas.drawColor((dimColor and 0x00ffffff) or (dim shl 24))
        canvas.restore()
    }
}
