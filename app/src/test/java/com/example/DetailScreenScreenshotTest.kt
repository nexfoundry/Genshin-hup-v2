package com.example

import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import com.example.model.SampleCharacters
import com.example.ui.components.CharacterDetailScreen
import com.example.ui.theme.MyApplicationTheme
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = RobolectricDeviceQualifiers.Pixel8, sdk = [36])
class DetailScreenScreenshotTest {

  @get:Rule val composeTestRule = createComposeRule()

  private fun setDetailContent() {
    composeTestRule.setContent {
      MyApplicationTheme {
        CharacterDetailScreen(
          character = SampleCharacters.list.first { it.id == "ineffa" },
          onDismiss = {},
          onFavoriteToggle = {}
        )
      }
    }
    composeTestRule.waitForIdle()
    Thread.sleep(600)
    composeTestRule.waitForIdle()
  }

  private fun waitForText(text: String, timeoutMs: Long = 20_000) {
    val deadline = System.currentTimeMillis() + timeoutMs
    var found = false
    while (!found && System.currentTimeMillis() < deadline) {
      composeTestRule.waitForIdle()
      found = composeTestRule
        .onAllNodes(hasText(text, substring = true), useUnmergedTree = true)
        .fetchSemanticsNodes()
        .isNotEmpty()
      if (!found) Thread.sleep(300)
    }
    composeTestRule.waitForIdle()
  }

  private fun scrollTo(text: String) {
    composeTestRule
      .onNode(hasTestTag("detail_list"))
      .performScrollToNode(hasText(text, substring = true))
    composeTestRule.waitForIdle()
    Thread.sleep(400)
    composeTestRule.waitForIdle()
  }

  @Test
  fun detail_top_screenshot() {
    setDetailContent()
    waitForText("Ineffa")
    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/detail_top.png")
  }

  @Test
  fun detail_stats_screenshot() {
    setDetailContent()
    waitForText("Ineffa")
    scrollTo("CRIT Rate")
    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/detail_stats.png")
  }

  @Test
  fun detail_ascension_screenshot() {
    setDetailContent()
    waitForText("Ineffa")
    scrollTo("420,000")
    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/detail_ascension.png")
  }

  @Test
  fun detail_talents_screenshot() {
    setDetailContent()
    waitForText("Ineffa")
    scrollTo("Skill Scaling")
    composeTestRule.onNodeWithText("Skill Scaling", substring = true, useUnmergedTree = true).performClick()
    composeTestRule.waitForIdle()
    Thread.sleep(400)
    composeTestRule.waitForIdle()
    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/detail_talents.png")
  }

  @Test
  fun detail_cost_screenshot() {
    setDetailContent()
    waitForText("Ineffa")
    scrollTo("Level Up Cost")
    composeTestRule.onNodeWithText("Level Up Cost", substring = true, useUnmergedTree = true).performClick()
    composeTestRule.waitForIdle()
    Thread.sleep(400)
    composeTestRule.waitForIdle()
    scrollTo("Total to Lv.")
    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/detail_cost.png")
  }

  @Test
  fun detail_constellation_screenshot() {
    setDetailContent()
    waitForText("Ineffa")
    scrollTo("Resonant Capacitor")
    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/detail_constellation.png")
  }

  @Test
  fun detail_build_screenshot() {
    setDetailContent()
    waitForText("Ineffa")
    scrollTo("STAT PRIORITY")
    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/detail_build.png")
  }
}
