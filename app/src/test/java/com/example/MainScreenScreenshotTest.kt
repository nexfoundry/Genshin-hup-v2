package com.example

import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodes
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

    runCatching {
      composeTestRule.waitUntil(timeoutMillis = 15_000) {
        composeTestRule
          .onAllNodes(hasText("Ineffa", substring = true), useUnmergedTree = true)
          .fetchSemanticsNodes()
          .isNotEmpty()
      }
    }
    composeTestRule.waitForIdle()

    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/main_screen.png")
  }
}
