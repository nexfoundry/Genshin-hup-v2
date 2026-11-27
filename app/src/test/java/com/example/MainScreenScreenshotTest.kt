package com.example

import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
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
class MainScreenScreenshotTest {

  @get:Rule val composeTestRule = createComposeRule()

  @Test
  fun main_screen_screenshot() {
    composeTestRule.setContent { MyApplicationTheme { GenshinHubScreen() } }

    // Robolectric pauses the main looper, so pump it with waitForIdle() between
    // real-time sleeps until the character grid has loaded (or give up).
    val deadline = System.currentTimeMillis() + 60_000
    var loaded = false
    while (!loaded && System.currentTimeMillis() < deadline) {
      composeTestRule.waitForIdle()
      loaded = composeTestRule
        .onAllNodes(hasText("Althea", substring = true), useUnmergedTree = true)
        .fetchSemanticsNodes()
        .isNotEmpty()
      if (!loaded) Thread.sleep(500)
    }
    composeTestRule.waitForIdle()

    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/main_screen.png")
  }
}
