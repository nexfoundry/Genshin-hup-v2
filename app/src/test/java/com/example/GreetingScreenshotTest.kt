package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
class GreetingScreenshotTest {

  @get:Rule val composeTestRule = createComposeRule()

  @Test
  fun greeting_screenshot() {
    composeTestRule.setContent { MyApplicationTheme { Greeting("Robolectric") } }

    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/greeting.png")
  }

  @Test
  fun top_header_screenshot() {
    composeTestRule.setContent {
      MyApplicationTheme {
        com.example.ui.components.TopHeader()
      }
    }

    composeTestRule.onRoot().captureRoboImage(filePath = "src/test/screenshots/top_header.png")
  }

  @Test
  fun elemental_icons_screenshot() {
    val elements = listOf(
      com.example.model.ElementType.PYRO,
      com.example.model.ElementType.HYDRO,
      com.example.model.ElementType.ANEMO,
      com.example.model.ElementType.ELECTRO,
      com.example.model.ElementType.DENDRO,
      com.example.model.ElementType.CRYO,
      com.example.model.ElementType.GEO
    )
    composeTestRule.setContent {
      MyApplicationTheme {
        androidx.compose.foundation.layout.Column(
          modifier = androidx.compose.ui.Modifier
            .fillMaxWidth()
            .background(androidx.compose.ui.graphics.Color(0xFF070B19))
            .padding(24.dp),
          horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
          verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(20.dp)
        ) {
          androidx.compose.material3.Text(
            text = "GENSHIN HUB — ELEMENTAL ICONS",
            color = androidx.compose.ui.graphics.Color.White,
            fontSize = 18.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
          )
          // Row 1: With Badge Background
          androidx.compose.foundation.layout.Row(
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
          ) {
            elements.forEach { el ->
              androidx.compose.foundation.layout.Column(
                horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(6.dp)
              ) {
                com.example.ui.components.ElementBadge(
                  element = el,
                  size = 44.dp,
                  showBackground = true
                )
                androidx.compose.material3.Text(
                  text = el.displayName,
                  color = el.color,
                  fontSize = 11.sp,
                  fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold
                )
              }
            }
          }
          // Row 2: Raw Vector Icons without circle badge
          androidx.compose.foundation.layout.Row(
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
          ) {
            elements.forEach { el ->
              com.example.ui.components.ElementBadge(
                element = el,
                size = 44.dp,
                showBackground = false
              )
            }
          }
        }
      }
    }

    composeTestRule.onRoot().captureRoboImage(filePath = "../elemental_icons_used.png")
  }
}
