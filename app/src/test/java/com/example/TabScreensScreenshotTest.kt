package com.example

import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNode
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import com.example.ui.GenshinHubScreen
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
class TabScreensScreenshotTest {

  @get:Rule val composeTestRule = createComposeRule()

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

  @Test
  fun artifacts_screen_screenshot() {
    composeTestRule.setContent { MyApplicationTheme { GenshinHubScreen() } }
    composeTestRule.waitForIdle()
    composeTestRule.onNode(hasTestTag("nav_tab_artifacts")).performClick()
    waitForText("Noblesse Oblige")
    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/artifacts_screen.png")
  }

  @Test
  fun tier_list_screen_screenshot() {
    composeTestRule.setContent { MyApplicationTheme { GenshinHubScreen() } }
    composeTestRule.waitForIdle()
    composeTestRule.onNode(hasTestTag("nav_tab_tier_list")).performClick()
    waitForText("Meta Defining")
    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/tier_list_screen.png")
  }
}
