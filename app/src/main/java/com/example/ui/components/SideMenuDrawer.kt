package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Article
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

/**
 * Data representation for an individual item in the navigation menu.
 */
data class DrawerMenuItem(
  val id: String,
  val title: String,
  val iconVector: ImageVector? = null,
  val iconDrawable: Int? = null,
  val hasArrow: Boolean = true
)

/**
 * Category section in the menu.
 */
data class DrawerMenuCategory(
  val title: String,
  val items: List<DrawerMenuItem>
)

/**
 * STRICT MENU STRUCTURE — Matching the user-uploaded reference screenshot exactly:
 *
 * SECTION 1 — MAIN
 * 1. Home
 * 2. Characters
 * 3. Weapons
 * 4. Artifacts
 * 5. Teams
 * 6. Tier List
 * 7. Favorites
 *
 * SECTION 2 — TOOLS
 * 8. Wish Simulator
 * 9. Calculator
 * 10. Redeem Codes
 *
 * SECTION 3 — EXPLORE
 * 11. News & Events
 * 12. Guides
 */
val drawerMenuCategories = listOf(
  DrawerMenuCategory(
    title = "MAIN",
    items = listOf(
      DrawerMenuItem(
        id = "home",
        title = "Home",
        iconDrawable = R.drawable.ic_menu_home,
        hasArrow = true
      ),
      DrawerMenuItem(
        id = "characters",
        title = "Characters",
        iconDrawable = R.drawable.ic_menu_two_people,
        hasArrow = true
      ),
      DrawerMenuItem(
        id = "weapons",
        title = "Weapons",
        iconDrawable = R.drawable.ic_menu_crossed_swords,
        hasArrow = true
      ),
      DrawerMenuItem(
        id = "artifacts",
        title = "Artifacts",
        iconDrawable = R.drawable.ic_menu_flower,
        hasArrow = true
      ),
      DrawerMenuItem(
        id = "teams",
        title = "Teams",
        iconDrawable = R.drawable.ic_menu_teams_group,
        hasArrow = true
      ),
      DrawerMenuItem(
        id = "tier_list",
        title = "Tier List",
        iconDrawable = R.drawable.ic_menu_barchart,
        hasArrow = true
      ),
      DrawerMenuItem(
        id = "favorites",
        title = "Favorites",
        iconVector = Icons.Rounded.Favorite,
        hasArrow = true
      )
    )
  ),
  DrawerMenuCategory(
    title = "TOOLS",
    items = listOf(
      DrawerMenuItem(
        id = "wish_simulator",
        title = "Wish Simulator",
        iconVector = Icons.Rounded.AutoAwesome,
        hasArrow = true
      ),
      DrawerMenuItem(
        id = "calculator",
        title = "Calculator",
        iconVector = Icons.Rounded.Calculate,
        hasArrow = true
      ),
      DrawerMenuItem(
        id = "redeem_codes",
        title = "Redeem Codes",
        iconDrawable = R.drawable.ic_menu_ticket_star,
        hasArrow = true
      )
    )
  ),
  DrawerMenuCategory(
    title = "EXPLORE",
    items = listOf(
      DrawerMenuItem(
        id = "news_events",
        title = "News & Events",
        iconVector = Icons.AutoMirrored.Rounded.Article,
        hasArrow = true
      ),
      DrawerMenuItem(
        id = "guides",
        title = "Guides",
        iconVector = Icons.AutoMirrored.Rounded.MenuBook,
        hasArrow = true
      )
    )
  )
)

/**
 * Premium Genshin-inspired side navigation drawer matching the screenshot strictly:
 * - Top castle winter artwork with glowing spires, bridge, and aurora.
 * - Deep dark navy / midnight Genshin fantasy background.
 * - Section headers (MAIN, TOOLS, EXPLORE) with thin lines and centered crystal stars.
 * - Exact 12 items in exact order with authentic icons and right chevron.
 * - Active pill with soft blue outer glow, frosted glass gradient, and crystal cluster decoration.
 * - Bottom emblem divider with centered 8-pointed star crest, mountain silhouette, lanterns, and ice crystals.
 */
@Composable
fun SideMenuDrawer(
  selectedDestination: String = "Home",
  onDismiss: () -> Unit,
  onMenuItemClick: (String) -> Unit,
  onSupportClick: ((String) -> Unit)? = null,
  modifier: Modifier = Modifier,
  drawerWidthDp: Dp = 310.dp,
  progress: Float = 1f,
  visible: Boolean = progress > 0f,
  onDragStarted: (() -> Unit)? = null,
  onDragDelta: ((Float) -> Unit)? = null,
  onDragStopped: ((Float) -> Unit)? = null
) {
  // Outer container translating horizontally according to touch drag progress
  Box(
    modifier = modifier
      .width(drawerWidthDp)
      .fillMaxHeight()
      .windowInsetsPadding(WindowInsets.statusBars.only(WindowInsetsSides.Top))
      .graphicsLayer {
        translationX = (progress - 1f) * drawerWidthDp.toPx()
      }
  ) {
    Surface(
      modifier = Modifier
        .fillMaxSize()
        .shadow(
          elevation = 24.dp,
          shape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp),
          spotColor = Color(0x99000000),
          ambientColor = Color(0xFF040816)
        )
        .clip(RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp))
        .border(
          width = 1.2.dp,
          brush = Brush.verticalGradient(
            colors = listOf(
              Color(0x9960A5FA), // Glowing sky blue at top
              Color(0x66818CF8), // Periwinkle mid glow
              Color(0x4D38BDF8), // Cyan edge accent
              Color(0x201E3A8A)  // Deep navy edge fade
            )
          ),
          shape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp)
        )
        .draggable(
          state = rememberDraggableState { delta ->
            if (onDragDelta != null) {
              onDragDelta(delta)
            } else if (delta < -12f) {
              onDismiss()
            }
          },
          onDragStarted = {
            onDragStarted?.invoke()
          },
          onDragStopped = { velocity ->
            if (onDragStopped != null) {
              onDragStopped(velocity)
            }
          },
          orientation = Orientation.Horizontal
        )
        .clickable(
          interactionSource = remember { MutableInteractionSource() },
          indication = null,
          onClick = {}
        )
        .testTag("side_menu_panel"),
      shape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp),
      color = Color(0xFF040816)
    ) {
      Box(modifier = Modifier.fillMaxSize()) {
        // 1. User-uploaded background image (R.drawable.menu_bg_drawer_final)
        Image(
          painter = painterResource(id = R.drawable.menu_bg_drawer_final),
          contentDescription = "Menu Background",
          contentScale = ContentScale.Crop,
          alignment = Alignment.TopCenter,
          modifier = Modifier.fillMaxSize()
        )

        // 2. Subtle soft dark overlay to ensure menu items and typography are 100% legible
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(
              Brush.verticalGradient(
                0.0f to Color.Transparent,
                0.16f to Color(0x24040816),
                0.35f to Color(0x4D040816),
                0.80f to Color(0x4D040816),
                0.92f to Color(0x1F040816),
                1.0f to Color.Transparent
              )
            )
        )

        // 3. Scrollable Menu Content preserving screenshot proportions
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(
            bottom = 24.dp + WindowInsets.navigationBars.only(WindowInsetsSides.Bottom).asPaddingValues().calculateBottomPadding()
          )
        ) {
          // Top Spacer allowing the winter castle, spires, bridge, and aurora from the uploaded background to shine through
          item(key = "castle_top_spacer") {
            Spacer(modifier = Modifier.height(180.dp))
          }

          // Sections and Menu Items
          drawerMenuCategories.forEachIndexed { index, category ->
            // Section Header: MAIN, TOOLS, EXPLORE
            item(key = "section_header_${category.title}") {
              MenuSectionHeader(
                title = category.title,
                modifier = Modifier.padding(
                  top = if (index == 0) 10.dp else 22.dp,
                  bottom = 8.dp
                )
              )
            }

            // Menu Items in this section
            items(
              items = category.items,
              key = { item -> "menu_item_${item.id}" }
            ) { item ->
              val isSelected = item.title.equals(selectedDestination, ignoreCase = true) ||
                (selectedDestination == "Home" && item.id == "home")

              MenuItemRow(
                item = item,
                isSelected = isSelected,
                onItemClick = onMenuItemClick
              )
            }
          }

          // Central Fantasy/Crystal Emblem Divider
          item(key = "bottom_emblem_divider") {
            Spacer(modifier = Modifier.height(20.dp))
            BottomEmblemDivider()
            // Bottom space allowing the snowy mountain ridge, street lanterns, and ice crystals from the uploaded artwork to be seen
            Spacer(modifier = Modifier.height(70.dp))
          }
        }
      }
    }
  }
}

/**
 * Top Castle Header displaying the fantasy winter castle scene.
 */
@Composable
fun TopCastleHeader(
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(195.dp)
  ) {
    // Castle scene asset from the uploaded background
    Image(
      painter = painterResource(id = R.drawable.menu_bg_drawer_final),
      contentDescription = "Winter Castle Scene",
      contentScale = ContentScale.Crop,
      alignment = Alignment.TopCenter,
      modifier = Modifier.fillMaxSize()
    )

    // Smooth gradient blend at the bottom into the dark navy menu
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(80.dp)
        .align(Alignment.BottomCenter)
        .background(
          Brush.verticalGradient(
            colors = listOf(
              Color.Transparent,
              Color(0x99040816),
              Color(0xFF040816)
            )
          )
        )
    )
  }
}

/**
 * Exact section header presentation matching reference screenshot:
 * SECTION TITLE
 * ────── ✦ ──────
 */
@Composable
fun MenuSectionHeader(
  title: String,
  modifier: Modifier = Modifier
) {
  Row(
    modifier = modifier
      .fillMaxWidth()
      .padding(horizontal = 22.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    // Section Label in small uppercase with letter spacing
    Text(
      text = title,
      style = TextStyle(
        color = Color(0xFFA5C4E8),
        fontSize = 11.5.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 3.5.sp
      )
    )

    Spacer(modifier = Modifier.width(12.dp))

    // Thin decorative line leading to star
    Box(
      modifier = Modifier
        .weight(0.4f)
        .height(1.dp)
        .background(
          Brush.horizontalGradient(
            colors = listOf(
              Color(0x204A729E),
              Color(0x667DA5D3)
            )
          )
        )
    )

    // Decorative 4-pointed crystal star symbol
    FourPointCrystalStar(
      modifier = Modifier
        .padding(horizontal = 6.dp)
        .size(11.dp),
      color = Color(0xFFD6EBFF)
    )

    // Thin decorative line extending to the right edge
    Box(
      modifier = Modifier
        .weight(1f)
        .height(1.dp)
        .background(
          Brush.horizontalGradient(
            colors = listOf(
              Color(0x667DA5D3),
              Color(0x104A729E)
            )
          )
        )
    )
  }
}

/**
 * 4-pointed decorative crystal star symbol with cardinal points and luminous core.
 */
@Composable
fun FourPointCrystalStar(
  modifier: Modifier = Modifier,
  color: Color = Color(0xFFD6EBFF)
) {
  Canvas(modifier = modifier) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val rx = size.width / 2f
    val ry = size.height / 2f

    // Soft aura
    drawCircle(
      brush = Brush.radialGradient(
        colors = listOf(color.copy(alpha = 0.55f), Color.Transparent),
        radius = rx * 1.4f
      )
    )

    // Cardinal 4-pointed star
    val starPath = Path().apply {
      moveTo(cx, cy - ry)
      cubicTo(cx + rx * 0.18f, cy - ry * 0.18f, cx + rx * 0.18f, cy - ry * 0.18f, cx + rx, cy)
      cubicTo(cx + rx * 0.18f, cy + ry * 0.18f, cx + rx * 0.18f, cy + ry * 0.18f, cx, cy + ry)
      cubicTo(cx - rx * 0.18f, cy + ry * 0.18f, cx - rx * 0.18f, cy + ry * 0.18f, cx - rx, cy)
      cubicTo(cx - rx * 0.18f, cy - ry * 0.18f, cx - rx * 0.18f, cy - ry * 0.18f, cx, cy - ry)
      close()
    }
    drawPath(starPath, color = color)

    // Bright center diamond core
    val centerCore = Path().apply {
      val c = rx * 0.28f
      moveTo(cx, cy - c)
      lineTo(cx + c, cy)
      lineTo(cx, cy + c)
      lineTo(cx - c, cy)
      close()
    }
    drawPath(centerCore, color = Color.White)
  }
}

/**
 * Menu Item Row handling both the active highlighted pill and inactive clean row.
 */
@Composable
fun MenuItemRow(
  item: DrawerMenuItem,
  isSelected: Boolean,
  onItemClick: (String) -> Unit
) {
  if (isSelected) {
    // ACTIVE ITEM: Translucent blue glass pill, soft blue glow, white icon/text, right crystal cluster & chevron
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 3.dp)
    ) {
      // Soft outer ambient blue glow halo
      Box(
        modifier = Modifier
          .matchParentSize()
          .padding(horizontal = 1.dp)
          .graphicsLayer {
            alpha = 0.85f
          }
          .background(
            Brush.horizontalGradient(
              colors = listOf(
                Color(0x3338BDF8),
                Color(0x5560A5FA),
                Color(0x2238BDF8),
                Color.Transparent
              )
            ),
            shape = RoundedCornerShape(26.dp)
          )
      )

      // The glowing glass pill
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .shadow(
            elevation = 12.dp,
            shape = RoundedCornerShape(26.dp),
            spotColor = Color(0x6638BDF8),
            ambientColor = Color(0x401E3A8A)
          )
          .clip(RoundedCornerShape(26.dp))
          .background(
            Brush.horizontalGradient(
              colors = listOf(
                Color(0xB31E3A8A), // Deep translucent navy/blue
                Color(0x8C2563EB), // Vibrant blue glass
                Color(0x4D38BDF8), // Ice blue glass accent
                Color(0x331E293B)  // Soft fade on right
              )
            )
          )
          .border(
            width = 1.2.dp,
            brush = Brush.horizontalGradient(
              colors = listOf(
                Color(0xCCBAE6FD), // Luminous ice blue border at left
                Color(0x9960A5FA), // Periwinkle mid
                Color(0x6638BDF8), // Soft cyan
                Color(0x331D4ED8)  // Fading dark blue border at far right
              )
            ),
            shape = RoundedCornerShape(26.dp)
          )
          .clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = ripple(color = Color.White.copy(alpha = 0.2f)),
            onClick = { onItemClick(item.title) }
          )
          .padding(start = 18.dp, end = 16.dp, top = 11.dp, bottom = 11.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Bright icon with soft halo
        Box(contentAlignment = Alignment.Center) {
          Canvas(modifier = Modifier.size(28.dp)) {
            drawCircle(
              brush = Brush.radialGradient(
                colors = listOf(Color(0x6693C5FD), Color.Transparent),
                radius = size.width * 0.5f
              )
            )
          }
          if (item.iconDrawable != null) {
            Icon(
              painter = painterResource(id = item.iconDrawable),
              contentDescription = item.title,
              tint = Color.White,
              modifier = Modifier.size(22.dp)
            )
          } else if (item.iconVector != null) {
            Icon(
              imageVector = item.iconVector,
              contentDescription = item.title,
              tint = Color.White,
              modifier = Modifier.size(22.dp)
            )
          }
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Title text in bold white
        Text(
          text = item.title,
          color = Color.White,
          fontSize = 16.5.sp,
          fontWeight = FontWeight.SemiBold,
          modifier = Modifier.weight(1f)
        )

        // Subtle crystal decoration on the right side of the pill
        SelectedCrystalCluster(
          modifier = Modifier
            .padding(end = 6.dp)
            .size(width = 24.dp, height = 20.dp)
        )

        // Chevron on far right
        Icon(
          imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
          contentDescription = "Navigate to ${item.title}",
          tint = Color(0xFFE0F2FE),
          modifier = Modifier.size(18.dp)
        )
      }
    }
  } else {
    // INACTIVE ITEM: Clean transparent row, aligned icons, light blue/white text, subtle chevron
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 2.dp)
        .clip(RoundedCornerShape(12.dp))
        .clickable(
          interactionSource = remember { MutableInteractionSource() },
          indication = ripple(color = Color(0x3360A5FA)),
          onClick = { onItemClick(item.title) }
        )
        .padding(start = 18.dp, end = 16.dp, top = 10.dp, bottom = 10.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Inactive Icon
      if (item.iconDrawable != null) {
        Icon(
          painter = painterResource(id = item.iconDrawable),
          contentDescription = item.title,
          tint = Color(0xFFD6E3F4),
          modifier = Modifier.size(22.dp)
        )
      } else if (item.iconVector != null) {
        Icon(
          imageVector = item.iconVector,
          contentDescription = item.title,
          tint = Color(0xFFD6E3F4),
          modifier = Modifier.size(22.dp)
        )
      }

      Spacer(modifier = Modifier.width(16.dp))

      // Inactive Title
      Text(
        text = item.title,
        color = Color(0xFFD6E3F4),
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.weight(1f)
      )

      // Far right chevron
      Icon(
        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
        contentDescription = null,
        tint = Color(0x6694A3B8),
        modifier = Modifier.size(18.dp)
      )
    }
  }
}

/**
 * Subtle crystal decoration cluster on the right side of the active pill.
 */
@Composable
fun SelectedCrystalCluster(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height

    // Main sharp crystal shard (angled ~45 degrees pointing up-left)
    val facetLeft = Path().apply {
      moveTo(w * 0.70f, h * 0.05f)
      lineTo(w * 0.50f, h * 0.55f)
      lineTo(w * 0.75f, h * 0.95f)
      close()
    }
    val facetRight = Path().apply {
      moveTo(w * 0.70f, h * 0.05f)
      lineTo(w * 0.95f, h * 0.50f)
      lineTo(w * 0.75f, h * 0.95f)
      close()
    }
    drawPath(facetLeft, color = Color(0xE6E0F2FE))
    drawPath(facetRight, color = Color(0x9938BDF8))
    drawLine(
      color = Color.White,
      start = Offset(w * 0.70f, h * 0.05f),
      end = Offset(w * 0.75f, h * 0.95f),
      strokeWidth = 1.2.dp.toPx()
    )

    // Smaller secondary crystal shard (lower left)
    val subFacetLeft = Path().apply {
      moveTo(w * 0.35f, h * 0.35f)
      lineTo(w * 0.20f, h * 0.70f)
      lineTo(w * 0.40f, h * 0.95f)
      close()
    }
    val subFacetRight = Path().apply {
      moveTo(w * 0.35f, h * 0.35f)
      lineTo(w * 0.55f, h * 0.65f)
      lineTo(w * 0.40f, h * 0.95f)
      close()
    }
    drawPath(subFacetLeft, color = Color(0xCCE0F2FE))
    drawPath(subFacetRight, color = Color(0x800284C7))

    // Tiny 4-pointed sparkle star near the crystal tip
    val cx = w * 0.25f
    val cy = h * 0.25f
    val r = 2.dp.toPx()
    drawLine(Color.White, Offset(cx - r * 1.5f, cy), Offset(cx + r * 1.5f, cy), strokeWidth = 1.dp.toPx())
    drawLine(Color.White, Offset(cx, cy - r * 1.5f), Offset(cx, cy + r * 1.5f), strokeWidth = 1.dp.toPx())
  }
}

/**
 * Centered fantasy/crystal emblem with thin horizontal lines and circular nodes.
 * ───────o─── ✦ ───o───────
 */
@Composable
fun BottomEmblemDivider(
  modifier: Modifier = Modifier,
  color: Color = Color(0xFF7DA5D3)
) {
  Canvas(modifier = modifier.fillMaxWidth().height(28.dp)) {
    val w = size.width
    val h = size.height
    val cy = h / 2f
    val cx = w / 2f

    // Left line from 22.dp to cx - 22.dp
    val lineBrushLeft = Brush.horizontalGradient(
      colors = listOf(Color.Transparent, color.copy(alpha = 0.30f), color.copy(alpha = 0.60f)),
      startX = 22.dp.toPx(),
      endX = cx - 20.dp.toPx()
    )
    drawLine(
      brush = lineBrushLeft,
      start = Offset(22.dp.toPx(), cy),
      end = Offset(cx - 20.dp.toPx(), cy),
      strokeWidth = 1.dp.toPx()
    )

    // Left circular node
    drawCircle(
      color = color.copy(alpha = 0.85f),
      radius = 2.dp.toPx(),
      center = Offset(cx - 36.dp.toPx(), cy)
    )

    // Right line from cx + 20.dp to w - 22.dp
    val lineBrushRight = Brush.horizontalGradient(
      colors = listOf(color.copy(alpha = 0.60f), color.copy(alpha = 0.30f), Color.Transparent),
      startX = cx + 20.dp.toPx(),
      endX = w - 22.dp.toPx()
    )
    drawLine(
      brush = lineBrushRight,
      start = Offset(cx + 20.dp.toPx(), cy),
      end = Offset(w - 22.dp.toPx(), cy),
      strokeWidth = 1.dp.toPx()
    )

    // Right circular node
    drawCircle(
      color = color.copy(alpha = 0.85f),
      radius = 2.dp.toPx(),
      center = Offset(cx + 36.dp.toPx(), cy)
    )

    // Central 8-pointed star crystal emblem
    val emblemRadius = 11.dp.toPx()
    drawCircle(
      brush = Brush.radialGradient(
        colors = listOf(Color(0x8038BDF8), Color(0x331E3A8A), Color.Transparent),
        center = Offset(cx, cy),
        radius = emblemRadius * 1.8f
      )
    )

    // 4 Cardinal Points
    val cardinalPath = Path().apply {
      moveTo(cx, cy - emblemRadius)
      cubicTo(cx + emblemRadius * 0.16f, cy - emblemRadius * 0.16f, cx + emblemRadius * 0.16f, cy - emblemRadius * 0.16f, cx + emblemRadius, cy)
      cubicTo(cx + emblemRadius * 0.16f, cy + emblemRadius * 0.16f, cx + emblemRadius * 0.16f, cy + emblemRadius * 0.16f, cx, cy + emblemRadius)
      cubicTo(cx - emblemRadius * 0.16f, cy + emblemRadius * 0.16f, cx - emblemRadius * 0.16f, cy + emblemRadius * 0.16f, cx - emblemRadius, cy)
      cubicTo(cx - emblemRadius * 0.16f, cy - emblemRadius * 0.16f, cx - emblemRadius * 0.16f, cy - emblemRadius * 0.16f, cx, cy - emblemRadius)
      close()
    }
    drawPath(cardinalPath, color = Color(0xFFDDF0FF))

    // 4 Diagonal Points
    val diagLen = emblemRadius * 0.58f
    val diagWidth = emblemRadius * 0.12f
    val diagPath = Path().apply {
      moveTo(cx + diagLen, cy - diagLen)
      lineTo(cx + diagWidth, cy)
      lineTo(cx + diagLen, cy + diagLen)
      lineTo(cx, cy + diagWidth)
      lineTo(cx - diagLen, cy + diagLen)
      lineTo(cx - diagWidth, cy)
      lineTo(cx - diagLen, cy - diagLen)
      lineTo(cx, cy - diagWidth)
      close()
    }
    drawPath(diagPath, color = Color(0xFF93C5FD))

    // Inner diamond core
    val innerDiamond = Path().apply {
      val c = emblemRadius * 0.28f
      moveTo(cx, cy - c)
      lineTo(cx + c, cy)
      lineTo(cx, cy + c)
      lineTo(cx - c, cy)
      close()
    }
    drawPath(innerDiamond, color = Color.White)
  }
}

/**
 * Bottom icy artwork with snowy mountains, glowing lanterns, and rising crystal clusters.
 */
@Composable
fun BottomIcyArtwork(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier.fillMaxWidth().height(105.dp)) {
    val w = size.width
    val h = size.height

    // Atmospheric blue/cyan nebula glow
    drawRect(
      brush = Brush.verticalGradient(
        colors = listOf(Color.Transparent, Color(0x331E3A8A), Color(0x550F172A))
      )
    )

    drawCircle(
      brush = Brush.radialGradient(
        colors = listOf(Color(0x3338BDF8), Color.Transparent),
        center = Offset(w * 0.5f, h * 0.8f),
        radius = w * 0.6f
      )
    )

    // Silhouetted mountain ridges
    val mountainPath = Path().apply {
      moveTo(0f, h * 0.60f)
      lineTo(w * 0.25f, h * 0.45f)
      lineTo(w * 0.55f, h * 0.65f)
      lineTo(w * 0.85f, h * 0.40f)
      lineTo(w, h * 0.50f)
      lineTo(w, h)
      lineTo(0f, h)
      close()
    }
    drawPath(mountainPath, color = Color(0xFF04091A))

    // Snow ridge crest highlight
    val snowRidge = Path().apply {
      moveTo(0f, h * 0.60f)
      lineTo(w * 0.25f, h * 0.45f)
      lineTo(w * 0.55f, h * 0.65f)
      lineTo(w * 0.85f, h * 0.40f)
      lineTo(w, h * 0.50f)
    }
    drawPath(
      snowRidge,
      color = Color(0x80BAE6FD),
      style = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round)
    )

    // Warm glowing street lanterns
    val lanterns = listOf(
      Offset(w * 0.22f, h * 0.52f),
      Offset(w * 0.32f, h * 0.68f),
      Offset(w * 0.68f, h * 0.62f)
    )
    for (lantern in lanterns) {
      drawCircle(
        brush = Brush.radialGradient(
          colors = listOf(Color(0x99F59E0B), Color(0x33F59E0B), Color.Transparent),
          center = lantern,
          radius = 12.dp.toPx()
        )
      )
      drawCircle(
        color = Color(0xFFFEF08A),
        radius = 2.dp.toPx(),
        center = lantern
      )
    }

    // Ice crystal cluster from bottom right
    val rightCrystalMain = Path().apply {
      moveTo(w * 0.84f, h * 0.30f)
      lineTo(w * 0.94f, h * 0.65f)
      lineTo(w * 0.88f, h)
      lineTo(w * 0.78f, h * 0.70f)
      close()
    }
    drawPath(rightCrystalMain, color = Color(0xCC38BDF8))
    drawLine(
      color = Color(0xFFE0F2FE),
      start = Offset(w * 0.84f, h * 0.30f),
      end = Offset(w * 0.86f, h),
      strokeWidth = 1.5.dp.toPx()
    )

    val rightCrystalSub = Path().apply {
      moveTo(w * 0.72f, h * 0.55f)
      lineTo(w * 0.78f, h * 0.75f)
      lineTo(w * 0.74f, h)
      lineTo(w * 0.68f, h * 0.80f)
      close()
    }
    drawPath(rightCrystalSub, color = Color(0x990284C7))

    // Ice crystal cluster from bottom left
    val leftCrystal = Path().apply {
      moveTo(w * 0.08f, h * 0.40f)
      lineTo(w * 0.16f, h * 0.75f)
      lineTo(w * 0.10f, h)
      lineTo(w * 0.02f, h * 0.80f)
      close()
    }
    drawPath(leftCrystal, color = Color(0xCC38BDF8))
    drawLine(
      color = Color(0xFFE0F2FE),
      start = Offset(w * 0.08f, h * 0.40f),
      end = Offset(w * 0.10f, h),
      strokeWidth = 1.2.dp.toPx()
    )

    // Frost lines along bottom
    drawLine(
      color = Color(0x40BAE6FD),
      start = Offset(w * 0.65f, h * 0.85f),
      end = Offset(w * 0.85f, h * 0.75f),
      strokeWidth = 1.dp.toPx()
    )
    drawLine(
      color = Color(0x33BAE6FD),
      start = Offset(w * 0.12f, h * 0.88f),
      end = Offset(w * 0.35f, h * 0.95f),
      strokeWidth = 1.dp.toPx()
    )
  }
}
