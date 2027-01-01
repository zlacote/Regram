package com.regram.messenger

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.PorterDuff
import android.graphics.RectF
import android.graphics.Shader
import android.net.Uri
import android.view.View
import androidx.core.graphics.ColorUtils
import org.telegram.messenger.AndroidUtilities
import org.telegram.messenger.ApplicationLoader
import org.telegram.messenger.FileLog
import org.telegram.messenger.ImageReceiver
import org.telegram.messenger.MediaController
import org.telegram.messenger.UserConfig
import org.telegram.messenger.Utilities
import org.telegram.ui.Components.AnimatedFileDrawable
import java.io.File
import java.lang.ref.WeakReference

/** The picture, GIF or video behind the header of the chat list. */
object Banner {

    private val file: File get() = File(ApplicationLoader.getFilesDirFixed(), "regram_banner")
    private val paint = Paint(Paint.FILTER_BITMAP_FLAG)
    private val fadePaint = Paint()
    private val rect = RectF()

    private var checked = false
    private var exists = false

    // still picture or music cover
    private var file1: Bitmap? = null
    private var source: Bitmap? = null
    private var shown: Bitmap? = null
    private var shownBlur = -1

    // GIF or video
    private var animation: AnimatedFileDrawable? = null
    private var receiver: ImageReceiver? = null
    private var parent: WeakReference<View>? = null
    private var frame: Bitmap? = null
    private var frameKey = 0L
    private var paused = false

    private var luminance = -1f
    private var fadeColor = 0
    private var fadeBottom = 0f

    @JvmStatic
    val isSet: Boolean
        get() {
            if (cover() != null) return true
            if (!checked) {
                checked = true
                exists = file.exists()
            }
            return exists
        }

    private fun cover(): Bitmap? {
        if (!RegramPrefs.coverBanner) return null
        val player = MediaController.getInstance()
        if (player.playingMessageObject?.isMusic != true) return null
        return player.audioInfo?.cover?.takeUnless { it.isRecycled }
    }

    fun set(uri: Uri): Boolean = try {
        val resolver = ApplicationLoader.applicationContext.contentResolver
        val type = resolver.getType(uri).orEmpty()
        val animated = type.startsWith("video/") || type == "image/gif"
        val temp = File(file.path + ".tmp")
        resolver.openInputStream(uri)!!.use { input -> temp.outputStream().use { input.copyTo(it) } }
        val ok = (animated || decode(temp) != null) && temp.renameTo(file)
        temp.delete()
        if (ok) {
            RegramPrefs.bannerAnimated = animated
            reload()
        }
        ok
    } catch (e: Exception) {
        FileLog.e(e)
        false
    }

    /** No frames are decoded while the chat list is not the screen in front. */
    @JvmStatic
    fun setPaused(value: Boolean) {
        paused = value
        receiver?.let {
            it.allowStartAnimation = !value
            if (value) it.stopAnimation() else it.startAnimation()
        }
    }

    fun remove() {
        file.delete()
        reload()
    }

    private fun reload() {
        checked = false
        file1 = null
        source = null
        shown = null
        shownBlur = -1
        receiver?.clearImage()
        receiver?.onDetachedFromWindow()
        receiver = null
        animation = null
        frame = null
        frameKey = 0
        luminance = -1f
    }

    private fun decode(from: File): Bitmap? {
        val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(from.path, options)
        if (options.outWidth <= 0) return null
        options.inSampleSize = 1
        while (options.outWidth / options.inSampleSize > 1600 || options.outHeight / options.inSampleSize > 1600) {
            options.inSampleSize *= 2
        }
        options.inJustDecodeBounds = false
        return BitmapFactory.decodeFile(from.path, options)
    }

    private fun measureLuminance(bitmap: Bitmap) {
        val small = Bitmap.createScaledBitmap(bitmap, 8, 8, true)
        var sum = 0.0
        for (x in 0 until 8) for (y in 0 until 5) sum += ColorUtils.calculateLuminance(small.getPixel(x, y) or Color.BLACK)
        luminance = (sum / 40).toFloat()
    }

    /** White or black, whichever reads on the banner; 0 while unknown. */
    @JvmStatic
    fun contentColor(backgroundColor: Int): Int {
        if (luminance < 0) return 0
        val dim = RegramPrefs.bannerDim / 100f
        val result = luminance * (1f - dim) + ColorUtils.calculateLuminance(backgroundColor).toFloat() * dim
        // the luminance at which white and black text contrast equally is about 0.18
        return if (result > 0.3f) Color.BLACK else Color.WHITE
    }

    private fun place(width: Int, sourceWidth: Int, sourceHeight: Int) {
        // scaled against a fixed height, so that the picture does not zoom while the header collapses
        val height = AndroidUtilities.statusBarHeight + AndroidUtilities.dp(200f)
        val scale = maxOf(width / sourceWidth.toFloat(), height / sourceHeight.toFloat())
        rect.set(0f, 0f, sourceWidth * scale, sourceHeight * scale)
        rect.offset((width - rect.width()) / 2f, (height - rect.height()) / 2f)
    }

    private fun drawStill(canvas: Canvas, width: Int, original: Bitmap) {
        if (source !== original) {
            source = original
            shown = null
            measureLuminance(original)
        }
        val blur = RegramPrefs.bannerBlur
        if (shown == null || shownBlur != blur) {
            shownBlur = blur
            shown = if (blur == 0) original else {
                val small = Bitmap.createScaledBitmap(original, maxOf(1, original.width / 4), maxOf(1, original.height / 4), true)
                    .copy(Bitmap.Config.ARGB_8888, true)
                Utilities.stackBlurBitmap(small, blur)
                small
            }
        }
        val bitmap = shown ?: return
        place(width, bitmap.width, bitmap.height)
        canvas.drawBitmap(bitmap, null, rect, paint)
    }

    private fun drawAnimated(view: View, canvas: Canvas, width: Int, alpha: Float) {
        val drawable = animation ?: AnimatedFileDrawable(
            file, true, 0, 0, null, null, null, 0, UserConfig.selectedAccount, false, 720, 720, null
        ).also { animation = it }
        var target = receiver
        if (target == null || parent?.get() !== view) {
            target?.onDetachedFromWindow()
            target = ImageReceiver(view)
            target.onAttachedToWindow()
            target.allowStartAnimation = !paused
            target.setImageBitmap(drawable)
            receiver = target
            parent = WeakReference(view)
        }
        place(width, maxOf(1, drawable.intrinsicWidth), maxOf(1, drawable.intrinsicHeight))
        target.setImageCoords(rect.left, rect.top, rect.width(), rect.height())
        val blur = RegramPrefs.bannerBlur
        if (blur == 0) {
            target.alpha = alpha
            target.draw(canvas)
        } else {
            val w = maxOf(1, width / 4)
            val h = maxOf(1, (AndroidUtilities.statusBarHeight + AndroidUtilities.dp(200f)) / 4)
            var buffer = frame?.takeIf { it.width == w && it.height == h }
            if (buffer == null) {
                buffer = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                frame = buffer
                frameKey = 0
            }
            // the list redraws far more often than the animation changes: blur each frame once
            val shownFrame = drawable.animatedBitmap
            val key = if (shownFrame == null) 0L else
                (System.identityHashCode(shownFrame).toLong() shl 32) or (shownFrame.generationId.toLong() shl 8) or blur.toLong()
            target.alpha = 1f
            if (key == 0L || key != frameKey) {
                buffer.eraseColor(0)
                val small = Canvas(buffer)
                small.scale(0.25f, 0.25f)
                target.draw(small)
                Utilities.stackBlurBitmap(buffer, blur)
                frameKey = key
            } else {
                // drawn outside the screen, so that the animation goes on to its next frame
                canvas.save()
                canvas.clipRect(0f, 0f, 1f, 1f)
                target.draw(canvas)
                canvas.restore()
            }
            rect.set(0f, 0f, w * 4f, h * 4f)
            canvas.drawBitmap(buffer, null, rect, paint)
        }
        if (luminance < 0) drawable.animatedBitmap?.let { measureLuminance(it) }
    }

    /** Draws the banner over (0, 0, width, bottom), fading into backgroundColor towards the bottom. */
    @JvmStatic
    fun draw(view: View, canvas: Canvas, width: Int, bottom: Float, backgroundColor: Int, alpha: Float) {
        if (!isSet || width <= 0 || bottom <= 0) return
        try {
            canvas.save()
            canvas.clipRect(0f, 0f, width.toFloat(), bottom)
            paint.alpha = (alpha * 255).toInt()
            val cover = cover()
            when {
                cover != null -> drawStill(canvas, width, cover)
                RegramPrefs.bannerAnimated -> {
                    if (source != null) {
                        source = null
                        luminance = -1f
                    }
                    drawAnimated(view, canvas, width, alpha)
                }
                else -> drawStill(canvas, width, file1 ?: decode(file)?.also { file1 = it } ?: return canvas.restore())
            }
            val dim = (alpha * RegramPrefs.bannerDim * 2.55f).toInt().coerceIn(0, 255)
            canvas.drawColor(ColorUtils.setAlphaComponent(backgroundColor, dim), PorterDuff.Mode.SRC_OVER)
            if (fadeColor != backgroundColor || fadeBottom != bottom) {
                fadeColor = backgroundColor
                fadeBottom = bottom
                fadePaint.shader = LinearGradient(
                    0f, bottom * 0.5f, 0f, bottom,
                    ColorUtils.setAlphaComponent(backgroundColor, 0), ColorUtils.setAlphaComponent(backgroundColor, 255),
                    Shader.TileMode.CLAMP
                )
            }
            fadePaint.alpha = (alpha * 255).toInt()
            canvas.drawRect(0f, 0f, width.toFloat(), bottom, fadePaint)
            canvas.restore()
        } catch (e: Throwable) {
            FileLog.e(e)
        }
    }
}
