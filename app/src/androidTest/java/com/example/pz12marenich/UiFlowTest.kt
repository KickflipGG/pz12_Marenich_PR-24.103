package com.example.pz12marenich

import android.content.res.Configuration
import android.graphics.Bitmap
import android.os.Bundle
import android.view.accessibility.AccessibilityNodeInfo
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream

@RunWith(AndroidJUnit4::class)
class UiFlowTest {

    private val instrumentation = InstrumentationRegistry.getInstrumentation()

    private fun shot(name: String) {
        Thread.sleep(700)
        val bitmap: Bitmap = instrumentation.uiAutomation.takeScreenshot()
        val dir = File(
            instrumentation.targetContext.getExternalFilesDir(null),
            "shots"
        ).apply { mkdirs() }
        FileOutputStream(File(dir, name)).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }
    }

    private fun root(): AccessibilityNodeInfo? = instrumentation.uiAutomation.rootInActiveWindow

    private fun traverse(
        node: AccessibilityNodeInfo?,
        predicate: (AccessibilityNodeInfo) -> Boolean
    ): AccessibilityNodeInfo? {
        if (node == null) return null
        if (predicate(node)) return node
        for (index in 0 until node.childCount) {
            val child = node.getChild(index) ?: continue
            traverse(child, predicate)?.let { return it }
        }
        return null
    }

    private fun findText(text: String): AccessibilityNodeInfo? =
        traverse(root()) { it.text?.toString() == text }

    private fun findDesc(desc: String): AccessibilityNodeInfo? =
        traverse(root()) { it.contentDescription?.toString() == desc }

    private fun findEditable(): AccessibilityNodeInfo? =
        traverse(root()) { it.isEditable || it.className?.toString() == "android.widget.EditText" }

    private fun waitFor(timeoutMs: Long = 10000, predicate: () -> Boolean) {
        val end = System.currentTimeMillis() + timeoutMs
        while (System.currentTimeMillis() < end) {
            if (predicate()) return
            Thread.sleep(200)
        }
        error("Таймаут ожидания условия")
    }

    private fun clickNode(node: AccessibilityNodeInfo, label: String) {
        var current: AccessibilityNodeInfo? = node
        while (current != null) {
            if (current.isClickable && current.performAction(AccessibilityNodeInfo.ACTION_CLICK)) {
                Thread.sleep(500)
                return
            }
            if (current.performAction(AccessibilityNodeInfo.ACTION_CLICK)) {
                Thread.sleep(500)
                return
            }
            current = current.parent
        }
        error("Не удалось выполнить ACTION_CLICK: $label")
    }

    private fun clickText(text: String) {
        waitFor { findText(text) != null }
        clickNode(findText(text)!!, text)
    }

    private fun clickDesc(desc: String) {
        waitFor { findDesc(desc) != null }
        clickNode(findDesc(desc)!!, desc)
    }

    @Test
    fun flow() {
        val dark = (instrumentation.targetContext.resources.configuration.uiMode and
            Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
        val prefix = if (dark) "dark" else "light"

        instrumentation.uiAutomation
            .executeShellCommand("am start -n com.example.pz12marenich/.MainActivity")
            .close()
        waitFor(15000) { findText("Побег из Шоушенка") != null }
        shot("${prefix}_01_catalog.png")

        clickText("Побег из Шоушенка")
        waitFor { findText("О фильме") != null }
        shot("${prefix}_02_detail.png")

        clickText("В избранное")
        waitFor { findText("Убрать из избранного") != null }
        shot("${prefix}_03_detail_favorite.png")

        clickDesc("Назад")
        waitFor { findText("Кинокаталог") != null }
        clickDesc("Избранное")
        waitFor { findText("Избранное") != null }
        waitFor { findText("Побег из Шоушенка") != null }
        shot("${prefix}_04_favorites.png")

        clickDesc("Назад")
        waitFor { findText("Кинокаталог") != null }
        clickText("По рейтингу")
        Thread.sleep(700)
        shot("${prefix}_05_sorted.png")

        waitFor { findEditable() != null }
        val field = findEditable()!!
        field.performAction(AccessibilityNodeInfo.ACTION_FOCUS)
        val args = Bundle().apply {
            putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, "Матрица")
        }
        check(field.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args)) {
            "ACTION_SET_TEXT не сработал"
        }
        waitFor(8000) { findText("Побег из Шоушенка") == null }
        waitFor { findText("Матрица") != null }
        check(findText("Побег из Шоушенка") == null) { "Поиск не отфильтровал список" }
        shot("${prefix}_06_search.png")
    }
}
