package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt
import com.example.model.Character
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.example.R
import com.example.model.CharacterDetailProvider
import com.example.model.BuildRecommendationProvider
import com.example.model.SampleWeapons
import com.example.model.ascensionPhasesFor
import com.example.model.getExtras
import com.example.model.talentCostAtLevel
import com.example.model.talentLevelUpCost
import com.example.model.WeaponType
import com.example.model.ConstellationNode
import com.example.model.TalentInfo
import com.example.util.rememberSubtleHaptics
import com.example.model.TalentType
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.LocalTextStyle
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

// Irminsul-style neutral palette for the character detail page
private val IrmBg = Color(0xFF080808)
private val IrmCard = Color(0xFF1E1E1E)
private val IrmCardInner = Color(0xFF101010)
private val IrmBorder = Color(0xFF505050)
private val IrmDivider = Color(0xFF2A2A2A)
private val IrmGold = Color(0xFFECD133)
private val IrmGoldSoft = Color(0xFFFFCC33)
private val IrmSub = Color(0xFFCDCDCD)

// irminsul.gg uses the Geist typeface (SIL OFL) - bundled in res/font
private val GeistFamily = FontFamily(
  Font(com.example.R.font.geist_regular, FontWeight.Normal),
  Font(com.example.R.font.geist_medium, FontWeight.Medium),
  Font(com.example.R.font.geist_semibold, FontWeight.SemiBold),
  Font(com.example.R.font.geist_bold, FontWeight.Bold),
)


// irminsul mobile palette (sampled pixel-by-pixel from the user's screenshots)
private val IrmPageBg = Color(0xFF1F1F1F)      // page behind the panels
private val IrmUpperBg = Color(0xFF111111)     // upper panel (intro + stats + ascension)
private val IrmTableBg = Color(0xFF282828)     // stat table card on the upper panel
private val IrmPanelBg = Color(0xFF242424)     // lower panels (talents/passives/constellation)
private val IrmPanelHeader = Color(0xFF080808) // lower panel title bar
private val IrmPanelCard = Color(0xFF1E1E1E)   // cards inside lower panels
private val IrmPanelDivider = Color(0xFF2A2A2A)

// Lower section panel (irminsul mobile): black title bar + hairline, #242424 body, cards inside
@Composable
private fun IrmPanel(
  title: String,
  modifier: Modifier = Modifier,
  content: @Composable ColumnScope.() -> Unit
) {
  Surface(
    shape = RoundedCornerShape(14.dp),
    color = IrmPanelBg,
    modifier = modifier
      .fillMaxWidth()
      .padding(horizontal = 6.dp, vertical = 6.dp)
  ) {
    Column {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(IrmPanelHeader)
      ) {
        Text(
          text = title,
          color = TextPrimary,
          fontSize = 17.sp,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.padding(horizontal = 24.dp, vertical = 14.dp)
        )
      }
      HorizontalDivider(color = IrmPanelDivider, thickness = 1.dp)
      Column(modifier = Modifier.padding(start = 24.dp, end = 24.dp, top = 16.dp, bottom = 20.dp)) {
        content()
      }
    }
  }
}

@Composable
fun CharacterDetailScreen(
  character: Character,
  onDismiss: () -> Unit,
  onFavoriteToggle: (Character) -> Unit,
  modifier: Modifier = Modifier,
  onAddToTeam: (Character) -> Unit = {},
) {
  BackHandler(onBack = onDismiss)

  val subtleHaptics = rememberSubtleHaptics()
  val profile = remember(character.id) { CharacterDetailProvider.getProfile(character) }
  var selectedLevel by remember { mutableIntStateOf(90) }

  // Coordinated hero entrance animation giving a shared-element feel as the card expands
  val heroEntrance = remember { Animatable(0f) }
  LaunchedEffect(character.id) {
    heroEntrance.snapTo(0f)
    heroEntrance.animateTo(
      targetValue = 1f,
      animationSpec = tween(
        durationMillis = 360,
        easing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1.0f)
      )
    )
  }

  CompositionLocalProvider(LocalTextStyle provides TextStyle(fontFamily = GeistFamily)) {
  Box(
    modifier = modifier
      .fillMaxSize()
      .background(IrmPageBg)
      .testTag("screen_character_detail")
  ) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().testTag("detail_list"),
      contentPadding = PaddingValues(
        bottom = 84.dp + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
      )
    ) {
      // irminsul.gg mobile order: top bar -> intro -> stats -> ascension -> dossier -> talents -> passive -> constellation -> build
      item(key = "top_bar_first") {
        DetailTopBar(
          character = character,
          onDismiss = onDismiss,
          onFavoriteToggle = onFavoriteToggle
        )
      }
      item(key = "upper_panel") {
        UpperSection(
          character = character,
          selectedLevel = selectedLevel,
          onLevelSelect = { lvl ->
            subtleHaptics.performToggle()
            selectedLevel = lvl
          }
        )
      }

      item(key = "section_about") {
        AboutSection(character = character, profile = profile)
      }
      item(key = "section_talents") {
        TalentsTabContent(
          character = character,
          talents = profile.talents,
          elementColor = character.element.color
        )
      }
      item(key = "section_constellation") {
        ConstellationTabContent(
          character = character,
          constellations = profile.constellations,
          elementColor = character.element.color
        )
      }
      item(key = "section_build") {
        BuildTabContent(
          character = character,
          elementColor = character.element.color
        )
      }
    }

    // Anchored Character Details Action Bar at the bottom of the detail screen with smooth entrance
    val actionProgress = ((heroEntrance.value - 0.25f) / 0.75f).coerceIn(0f, 1f)
    CharacterDetailActionBar(
      character = character,
      onAddToTeam = onAddToTeam,
      modifier = Modifier
        .align(Alignment.BottomCenter)
        .fillMaxWidth()
        .graphicsLayer {
          alpha = actionProgress
          translationY = (1f - actionProgress) * 24f
        }
    )
  }
  }
}

@Composable
fun CharacterDetailActionBar(
  character: Character,
  onAddToTeam: (Character) -> Unit,
  modifier: Modifier = Modifier,
) {
  val subtleHaptics = rememberSubtleHaptics()

  Surface(
    modifier = modifier
      .fillMaxWidth()
      .testTag("character_detail_action_bar"),
    color = Color(0xF2101010),
    shadowElevation = 8.dp
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .windowInsetsPadding(WindowInsets.navigationBars)
        .padding(horizontal = 16.dp, vertical = 12.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column(
        modifier = Modifier.weight(1f, fill = false),
        verticalArrangement = Arrangement.Center
      ) {
        Text(
          text = character.name,
          color = TextPrimary,
          fontSize = 15.sp,
          fontWeight = FontWeight.Bold,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
        Text(
          text = "${character.role} • ${character.constellation}",
          color = IrmSub,
          fontSize = 11.5.sp,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }

      Spacer(modifier = Modifier.width(12.dp))

      Button(
        onClick = {
          subtleHaptics.performPartyAdd()
          onAddToTeam(character)
        },
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = IrmGold,
          contentColor = Color.White
        ),
        modifier = Modifier
          .height(44.dp)
          .testTag("detail_btn_add_team")
      ) {
        Icon(
          imageVector = Icons.Default.Groups,
          contentDescription = null,
          modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "Add to Party",
          fontSize = 13.sp,
          fontWeight = FontWeight.SemiBold
        )
      }
    }
  }
}

@Composable
private fun DetailHeroHeader(
  character: Character,
  profile: com.example.model.CharacterExtendedProfile,
  onDismiss: () -> Unit,
  onFavoriteToggle: (Character) -> Unit,
  heroEntranceProgress: Float = 1f,
) {
  Box(
    modifier = Modifier
      .fillMaxWidth()
      .height(280.dp)
  ) {
    // Character Portrait Canvas with subtle expansion matching shared-element aesthetic
    CharacterPortraitArt(
      character = character,
      modifier = Modifier
        .fillMaxSize()
        .graphicsLayer {
          val scale = 0.93f + 0.07f * heroEntranceProgress
          scaleX = scale
          scaleY = scale
          alpha = (0.25f + 0.75f * heroEntranceProgress).coerceIn(0f, 1f)
        }
    )

    // Dark Bottom Gradient for Text Legibility
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(
              Color.Transparent,
              Color(0x880E0E11),
              IrmBg
            ),
            startY = 100f
          )
        )
    )

    // Top Navigation Icons with fade-in
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .windowInsetsPadding(WindowInsets.statusBars)
        .padding(horizontal = 12.dp, vertical = 8.dp)
        .graphicsLayer {
          alpha = heroEntranceProgress
        },
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      IconButton(
        onClick = onDismiss,
        modifier = Modifier
          .size(40.dp)
          .clip(CircleShape)
          .background(Color(0x990E0E11))
          .border(1.dp, IrmBorder, CircleShape)
          .testTag("detail_back_btn")
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.ArrowBack,
          contentDescription = "Back",
          tint = Color.White,
          modifier = Modifier.size(20.dp)
        )
      }

      Row(verticalAlignment = Alignment.CenterVertically) {
        val subtleHaptics = rememberSubtleHaptics()
        IconButton(
          onClick = {
            subtleHaptics.performToggle()
            onFavoriteToggle(character)
          },
          modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color(0x990E0E11))
            .border(1.dp, IrmBorder, CircleShape)
            .testTag("detail_fav_btn")
        ) {
          Icon(
            imageVector = if (character.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            contentDescription = "Favorite",
            tint = if (character.isFavorite) Color(0xFFF43F5E) else Color.White,
            modifier = Modifier.size(20.dp)
          )
        }

        Spacer(modifier = Modifier.width(8.dp))

        IconButton(
          onClick = onDismiss,
          modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color(0x990E0E11))
            .border(1.dp, IrmBorder, CircleShape)
            .testTag("detail_close_btn")
        ) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Close",
            tint = Color.White,
            modifier = Modifier.size(20.dp)
          )
        }
      }
    }

    // Bottom Content on Hero with smooth upward glide and fade
    Column(
      modifier = Modifier
        .align(Alignment.BottomStart)
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 12.dp)
        .graphicsLayer {
          alpha = heroEntranceProgress
          translationY = (1f - heroEntranceProgress) * 20f
        }
    ) {
      // Stars
      Row(verticalAlignment = Alignment.CenterVertically) {
        repeat(character.rarity) {
          Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = null,
            tint = IrmGold,
            modifier = Modifier.size(16.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(2.dp))

      Text(
        text = character.name,
        color = TextPrimary,
        fontSize = 26.sp,
        fontWeight = FontWeight.Bold
      )

      Text(
        text = character.title,
        color = TextPrimary,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Italic
      )

      Spacer(modifier = Modifier.height(10.dp))

      // Badges
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        ElementBadge(element = character.element, size = 26.dp)
        BadgePill(text = character.element.displayName, color = character.element.color)
        BadgePill(text = character.weapon.displayName, color = Color(0xFFA6A6B0))
        BadgePill(text = character.role, color = IrmGold)
      }
    }
  }
}

@Composable
private fun DetailTopBar(
  character: Character,
  onDismiss: () -> Unit,
  onFavoriteToggle: (Character) -> Unit,
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 10.dp, vertical = 4.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    IconButton(onClick = onDismiss, modifier = Modifier.testTag("detail_back_button")) {
      Icon(
        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
        contentDescription = "Back",
        tint = TextPrimary
      )
    }
    Row {
      IconButton(
        onClick = { onFavoriteToggle(character) },
        modifier = Modifier.testTag("detail_favorite_button")
      ) {
        Icon(
          imageVector = if (character.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
          contentDescription = "Favorite",
          tint = if (character.isFavorite) Color(0xFFF43F5E) else TextPrimary
        )
      }
      IconButton(onClick = onDismiss, modifier = Modifier.testTag("detail_close_button")) {
        Icon(
          imageVector = Icons.Default.Close,
          contentDescription = "Close",
          tint = TextPrimary
        )
      }
    }
  }
}

// Upper panel (irminsul mobile): intro + Stats + Ascension on one #111111 rounded panel
@Composable
private fun UpperSection(
  character: Character,
  selectedLevel: Int,
  onLevelSelect: (Int) -> Unit,
) {
  val stats = remember(character.id, selectedLevel) {
    CharacterDetailProvider.calculateStats(character, selectedLevel)
  }
  val profile = remember(character.id) {
    CharacterDetailProvider.getProfile(character)
  }
  val phases = remember(character.id) { CharacterDetailProvider.ascensionPhasesFor(character) }
  var selectedPhase by remember { mutableIntStateOf(0) } // 0 = totals
  // Placeholder item icons cropped from the user's own irminsul capture
  val ascIcons = listOf(
    R.drawable.ic_mock_asc_0, R.drawable.ic_mock_asc_1, R.drawable.ic_mock_asc_2,
    R.drawable.ic_mock_asc_3, R.drawable.ic_mock_asc_4, R.drawable.ic_mock_asc_5,
    R.drawable.ic_mock_asc_6, R.drawable.ic_mock_asc_7, R.drawable.ic_mock_asc_8,
    R.drawable.ic_mock_asc_9
  )

  Surface(
    shape = RoundedCornerShape(14.dp),
    color = IrmUpperBg,
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 6.dp, vertical = 6.dp)
  ) {
    Column {
      // Intro: stars + name + title + badges + description
      Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 18.dp)) {
        Row {
          repeat(character.rarity) {
            Icon(
              imageVector = Icons.Filled.Star,
              contentDescription = null,
              tint = IrmGold,
              modifier = Modifier.size(15.dp)
            )
          }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = character.name,
          color = TextPrimary,
          fontSize = 24.sp,
          fontWeight = FontWeight.Bold
        )
        Text(
          text = character.title,
          color = IrmSub,
          fontSize = 13.sp,
          fontWeight = FontWeight.Bold,
          fontStyle = FontStyle.Italic
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          BadgePill(text = character.element.displayName, color = character.element.color)
          BadgePill(text = character.weapon.displayName, color = Color(0xFFA6A6B0))
          BadgePill(text = character.role, color = IrmGold)
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
          text = character.description,
          color = IrmSub,
          fontSize = 13.sp,
          lineHeight = 19.sp
        )
      }

      // Stats
      Text(
        text = "Stats",
        color = TextPrimary,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 24.dp)
      )
      Spacer(modifier = Modifier.height(14.dp))
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 24.dp)
      ) {
        Text(
          text = "Lv. $selectedLevel",
          color = TextPrimary,
          fontSize = 12.5.sp,
          fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.width(14.dp))
        Slider(
          value = selectedLevel.toFloat(),
          onValueChange = { onLevelSelect(it.roundToInt().coerceIn(1, 90)) },
          valueRange = 1f..90f,
          modifier = Modifier
            .weight(1f)
            .testTag("level_slider"),
          colors = SliderDefaults.colors(
            thumbColor = IrmGold,
            activeTrackColor = IrmGold,
            inactiveTrackColor = IrmPanelDivider
          )
        )
      }
      Spacer(modifier = Modifier.height(12.dp))
      Surface(
        shape = RoundedCornerShape(8.dp),
        color = IrmTableBg,
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 24.dp)
      ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)) {
          IrmStatRow(Icons.Filled.Favorite, "Base HP", stats["Base HP"] ?: "${character.baseHp}")
          IrmRowDivider()
          IrmStatRow(Icons.Default.Bolt, "Base ATK", stats["Base ATK"] ?: "${character.baseAtk}")
          IrmRowDivider()
          IrmStatRow(Icons.Default.Security, "Base DEF", stats["Base DEF"] ?: "${profile.baseDef}")
          IrmRowDivider()
          IrmStatRow(Icons.Filled.Star, "CRIT Rate", stats["CRIT Rate"] ?: "5.0%")
          IrmRowDivider()
          IrmStatRow(Icons.Default.AutoAwesome, "CRIT DMG", stats["CRIT DMG"] ?: "50.0%")
        }
      }

      Spacer(modifier = Modifier.height(26.dp))

      // Ascension
      Text(
        text = "Ascension",
        color = TextPrimary,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 24.dp)
      )
      Spacer(modifier = Modifier.height(12.dp))
      val gridItems: List<String> = if (selectedPhase == 0) {
        // Totals across all phases (irminsul mobile: mora + gems + boss + specialty + commons)
        val totals = linkedMapOf("Mora" to 420000)
        phases.forEach { p ->
          p.materials.forEach { m ->
            val n = m.substringBefore("x ").toIntOrNull() ?: 0
            val name = m.substringAfter("x ")
            totals[name] = (totals[name] ?: 0) + n
          }
        }
        totals.map { (matName, n) -> if (matName == "Mora") "%,d".format(n) else "$n" }
      } else {
        val phase = phases[selectedPhase - 1]
        listOf(phase.mora) + phase.materials.map { it.substringBefore("x ") }
      }
      Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        gridItems.chunked(5).forEachIndexed { rowIdx, rowItems ->
          Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            rowItems.forEachIndexed { colIdx, count ->
              val gidx = rowIdx * 5 + colIdx
              Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
              ) {
                Image(
                  painter = painterResource(ascIcons[gidx % ascIcons.size]),
                  contentDescription = null,
                  contentScale = ContentScale.Crop,
                  modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(4.dp))
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                  text = count,
                  color = TextPrimary,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  maxLines = 1
                )
              }
            }
            repeat(5 - rowItems.size) { Spacer(modifier = Modifier.weight(1f)) }
          }
          Spacer(modifier = Modifier.height(8.dp))
        }
      }

      Spacer(modifier = Modifier.height(6.dp))
      Slider(
        value = selectedPhase.toFloat(),
        onValueChange = { selectedPhase = it.roundToInt().coerceIn(0, 6) },
        valueRange = 0f..6f,
        steps = 5,
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 24.dp)
          .testTag("ascension_phase_slider"),
        colors = SliderDefaults.colors(
          thumbColor = IrmGold,
          activeTrackColor = IrmGold,
          inactiveTrackColor = IrmPanelDivider
        )
      )
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        listOf("20", "40", "50", "60", "70", "80", "90").forEachIndexed { i, label ->
          val isEnd = i == 0 || i == 6
          Text(
            text = label,
            color = if (isEnd) TextPrimary else IrmSub,
            fontSize = if (isEnd) 11.5.sp else 10.sp,
            fontWeight = if (isEnd) FontWeight.Bold else FontWeight.Medium
          )
        }
      }
      Spacer(modifier = Modifier.height(20.dp))
    }
  }
}

@Composable
private fun IrmSectionHeader(text: String) {
  Text(
    text = text,
    color = TextPrimary,
    fontSize = 20.sp,
    fontWeight = FontWeight.Bold
  )
}

@Composable
private fun IrmRowDivider() {
  HorizontalDivider(color = IrmDivider, modifier = Modifier.padding(vertical = 9.dp))
}

@Composable
private fun IrmStatRow(
  icon: ImageVector,
  label: String,
  value: String,
  valueColor: Color = TextPrimary,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = IrmSub,
      modifier = Modifier.size(15.dp)
    )
    Spacer(modifier = Modifier.width(10.dp))
    Text(
      text = label,
      color = TextPrimary,
      fontSize = 12.5.sp,
      fontWeight = FontWeight.Bold,
      modifier = Modifier.weight(1f)
    )
    Text(
      text = value,
      color = valueColor,
      fontSize = 12.5.sp,
      fontWeight = FontWeight.Bold
    )
  }
}

@Composable
private fun SecondaryStatRow(label: String, value: String) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Text(
      text = label,
      color = TextSecondary,
      fontSize = 12.sp
    )
    Text(
      text = value,
      color = TextPrimary,
      fontSize = 12.5.sp,
      fontWeight = FontWeight.SemiBold
    )
  }
}

// -------------------------------------------------------------
// TAB 2: TALENTS
// -------------------------------------------------------------
@Composable
private fun TalentsTabContent(
  character: Character,
  talents: List<TalentInfo>,
  elementColor: Color,
) {
  val combatTalents = talents.filter {
    it.type in listOf(TalentType.NORMAL_ATTACK, TalentType.ELEMENTAL_SKILL, TalentType.ELEMENTAL_BURST)
  }
  val passiveTalents = talents.filter {
    it.type in listOf(TalentType.PASSIVE_1, TalentType.PASSIVE_2, TalentType.PASSIVE_UTILITY)
  }
  // Placeholder talent/passive icons cropped from the user's own irminsul capture
  val talentIcons = listOf(R.drawable.ic_mock_talent_0, R.drawable.ic_mock_talent_1, R.drawable.ic_mock_talent_2)
  val passiveIcons = listOf(
    R.drawable.ic_mock_passive_1, R.drawable.ic_mock_passive_2,
    R.drawable.ic_mock_passive_3, R.drawable.ic_mock_passive_4
  )

  IrmPanel(title = "Combat Talents") {
    val extras = remember(character.id) { CharacterDetailProvider.getExtras(character) }
    val naWeaponRows = when (character.weapon) {
      WeaponType.SWORD -> listOf("Charged Attack DMG: 2x 80.4% ATK", "Plunging Attack DMG: 63.9% ATK")
      WeaponType.CLAYMORE -> listOf("Charged Attack DMG: 68.5% ATK/s spin", "Plunging Attack DMG: 74.6% ATK")
      WeaponType.POLEARM -> listOf("Charged Attack DMG: 121.6% ATK", "Plunging Attack DMG: 63.9% ATK")
      WeaponType.BOW -> listOf("Charged Attack DMG: 124.0% ATK aimed", "Plunging Attack DMG: 56.8% ATK")
      WeaponType.CATALYST -> listOf("Charged Attack DMG: 147.2% ATK", "Plunging Attack DMG: 56.8% ATK")
    }
    // irminsul mobile: round gold-ringed icon selector, one talent shown at a time
    if (combatTalents.isNotEmpty()) {
      var selectedTalentIdx by remember { mutableIntStateOf(0) }
      Row(
        horizontalArrangement = Arrangement.spacedBy(40.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        combatTalents.forEachIndexed { idx, t ->
          val isSel = idx == selectedTalentIdx
          Image(
            painter = painterResource(talentIcons[idx % talentIcons.size]),
            contentDescription = t.type.label,
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .size(44.dp)
              .clip(CircleShape)
              .border(
                width = if (isSel) 2.5.dp else 1.5.dp,
                color = if (isSel) IrmGold else IrmGold.copy(alpha = 0.55f),
                shape = CircleShape
              )
              .clickable { selectedTalentIdx = idx }
              .testTag("talent_selector_$idx")
          )
        }
      }
      Spacer(modifier = Modifier.height(14.dp))
      val talent = combatTalents[selectedTalentIdx]
      val rows = (extras.talentScaling.getOrNull(selectedTalentIdx)?.split("; ") ?: emptyList()) +
        (if (selectedTalentIdx == 0) naWeaponRows else emptyList())
      TalentCard(
        character = character,
        talent = talent,
        elementColor = elementColor,
        scalingRows = rows,
        iconRes = talentIcons[selectedTalentIdx % talentIcons.size]
      )
    }
  }

  IrmPanel(title = "Passive Talents") {
    passiveTalents.forEachIndexed { idx, talent ->
      TalentCard(
        character = character,
        talent = talent,
        elementColor = elementColor,
        iconRes = passiveIcons[idx % passiveIcons.size]
      )
      if (idx < passiveTalents.size - 1) Spacer(modifier = Modifier.height(10.dp))
    }
  }
}

@Composable
private fun TalentCard(
  character: Character,
  talent: TalentInfo,
  elementColor: Color,
  scalingRows: List<String> = emptyList(),
  iconRes: Int = R.drawable.ic_mock_talent_0,
) {
  val isPassive = talent.type in listOf(TalentType.PASSIVE_1, TalentType.PASSIVE_2, TalentType.PASSIVE_UTILITY)
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("talent_card_${talent.name.lowercase().replace(" ", "_")}")
  ) {
    if (!isPassive) {
      // irminsul: gold type label above the talent card
      Text(
        text = talent.type.label,
        color = IrmGoldSoft,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold
      )
      Spacer(modifier = Modifier.height(4.dp))
    }

    // Card (irminsul mobile: round gold-ringed icon + name + description)
    Surface(
      shape = RoundedCornerShape(10.dp),
      color = IrmPanelCard,
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(modifier = Modifier.padding(16.dp)) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.fillMaxWidth()
        ) {
          Image(
            painter = painterResource(iconRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .size(44.dp)
              .clip(CircleShape)
              .border(2.dp, IrmGold, CircleShape)
          )
          Spacer(modifier = Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = talent.name,
              color = TextPrimary,
              fontSize = 16.sp,
              fontWeight = FontWeight.Bold
            )
            if (isPassive) {
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = talent.type.label,
                color = IrmGoldSoft,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
              )
            }
          }
          Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            talent.cooldown?.let { cd ->
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = IrmCardInner
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Timer,
                    contentDescription = null,
                    tint = IrmSub,
                    modifier = Modifier.size(11.dp)
                  )
                  Spacer(modifier = Modifier.width(3.dp))
                  Text(text = cd, color = IrmSub, fontSize = 10.sp)
                }
              }
            }
            talent.energyCost?.let { cost ->
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = IrmCardInner
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Bolt,
                    contentDescription = null,
                    tint = elementColor,
                    modifier = Modifier.size(11.dp)
                  )
                  Spacer(modifier = Modifier.width(3.dp))
                  Text(text = "$cost Energy", color = elementColor, fontSize = 10.sp)
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (talent.type == TalentType.NORMAL_ATTACK) {
          // irminsul mobile: NA description split into gold sub-headed blocks
          val sentences = talent.description.split(". ").map { it.trimEnd('.') }.filter { it.isNotBlank() }
          val subBlocks = listOf(
            "Normal Attack" to (sentences.getOrNull(0) ?: talent.description),
            "Charged Attack" to (sentences.getOrNull(1) ?: sentences.getOrNull(0) ?: talent.description),
            "Plunging Attack" to "Plunges from mid-air to strike the ground below, damaging opponents along the path and dealing AoE DMG upon impact"
          )
          subBlocks.forEachIndexed { idx, (sub, body) ->
            if (idx > 0) Spacer(modifier = Modifier.height(10.dp))
            Text(
              text = sub,
              color = TextPrimary,
              fontSize = 12.5.sp,
              fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
              text = body,
              color = IrmSub,
              fontSize = 13.sp,
              lineHeight = 20.sp
            )
          }
        } else {
          Text(
            text = talent.description,
            color = IrmSub,
            fontSize = 13.sp,
            lineHeight = 21.sp
          )
        }
      }
    }

    if (!isPassive) {
      // Expandable rows (irminsul mobile: collapsed rows with chevrons)
      var scalingOpen by rememberSaveable { mutableStateOf(false) }
      var costOpen by rememberSaveable { mutableStateOf(false) }
      var talentLevel by rememberSaveable { mutableIntStateOf(10) }

      if (scalingRows.isNotEmpty()) {
        Spacer(modifier = Modifier.height(10.dp))
        ExpandableRow(
          label = "Skill Scaling",
          expanded = scalingOpen,
          accent = IrmGold,
          onToggle = { scalingOpen = !scalingOpen },
          testTag = "talent_scaling_toggle"
        )
        if (scalingOpen) {
          Spacer(modifier = Modifier.height(8.dp))
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = IrmPanelCard,
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
              scalingRows.forEachIndexed { index, row ->
                val label = row.substringBefore(": ")
                val value = row.substringAfter(": ", "")
                if (index > 0) {
                  HorizontalDivider(color = IrmDivider, modifier = Modifier.padding(vertical = 6.dp))
                }
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween
                ) {
                  Text(
                    text = label,
                    color = TextPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                  )
                  Text(
                    text = value,
                    color = TextPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                  )
                }
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))
      ExpandableRow(
        label = "Level Up Cost",
        expanded = costOpen,
        accent = IrmGold,
        onToggle = { costOpen = !costOpen },
        testTag = "talent_cost_toggle"
      )
      if (costOpen) {
        val cost = remember(character.id, talentLevel) {
          CharacterDetailProvider.talentCostAtLevel(character, talentLevel)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
        ) {
          (1..10).forEach { lvl ->
            val isSelected = talentLevel == lvl
            Box(
              modifier = Modifier
                .clip(RoundedCornerShape(9.dp))
                .background(if (isSelected) IrmGold else IrmCardInner)
                .clickable { talentLevel = lvl }
                .padding(horizontal = 12.dp, vertical = 6.dp)
                .testTag("talent_level_chip_$lvl"),
              contentAlignment = Alignment.Center
            ) {
              Text(
                text = "$lvl",
                color = if (isSelected) Color(0xFF141414) else IrmSub,
                fontSize = 12.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
              )
            }
          }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = IrmPanelCard,
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "Total to Lv. $talentLevel",
                color = TextPrimary,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.SemiBold
              )
              Text(
                text = "${cost.mora} Mora",
                color = IrmGold,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold
              )
            }
            Spacer(modifier = Modifier.height(6.dp))
            cost.materials.forEach { mat ->
              Text(
                text = mat,
                color = TextSecondary,
                fontSize = 11.5.sp,
                lineHeight = 16.sp
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun ExpandableRow(
  label: String,
  expanded: Boolean,
  accent: Color,
  onToggle: () -> Unit,
  testTag: String,
) {
  Row(
    verticalAlignment = Alignment.CenterVertically,
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(8.dp))
      .clickable(onClick = onToggle)
      .padding(horizontal = 4.dp, vertical = 12.dp)
      .testTag(testTag)
  ) {
    Icon(
      imageVector = if (expanded) Icons.Default.KeyboardArrowDown else Icons.Default.KeyboardArrowRight,
      contentDescription = if (expanded) "Collapse" else "Expand",
      tint = accent,
      modifier = Modifier.size(18.dp)
    )
    Spacer(modifier = Modifier.width(6.dp))
    Text(
      text = label,
      color = TextPrimary,
      fontSize = 13.sp,
      fontWeight = FontWeight.Bold
    )
  }
}

// -------------------------------------------------------------
// TAB 3: CONSTELLATIONS
// -------------------------------------------------------------
@Composable
private fun ConstellationTabContent(
  character: Character,
  constellations: List<ConstellationNode>,
  elementColor: Color,
) {
  // Placeholder constellation icons cropped from the user's own irminsul capture
  val consIcons = listOf(
    R.drawable.ic_mock_cons_1, R.drawable.ic_mock_cons_2, R.drawable.ic_mock_cons_3,
    R.drawable.ic_mock_cons_4, R.drawable.ic_mock_cons_5, R.drawable.ic_mock_cons_6
  )

  IrmPanel(title = "Constellation") {
    constellations.forEachIndexed { idx, node ->
      Surface(
        shape = RoundedCornerShape(8.dp),
        color = IrmPanelCard,
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 9.dp)
          .testTag("constellation_node_${node.level}")
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          verticalAlignment = Alignment.Top
        ) {
          Image(
            painter = painterResource(consIcons[idx % consIcons.size]),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .size(44.dp)
              .clip(CircleShape)
              .border(2.dp, IrmGold, CircleShape)
          )

          Spacer(modifier = Modifier.width(14.dp))

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "${node.level}. ${node.name}",
              color = TextPrimary,
              fontSize = 15.sp,
              fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = node.description,
              color = TextSecondary,
              fontSize = 12.5.sp,
              lineHeight = 18.sp
            )
          }
        }
      }
    }
  }
}

// -------------------------------------------------------------
// TAB 4: OVERVIEW & LORE
// -------------------------------------------------------------
@Composable
private fun AboutSection(
  character: Character,
  profile: com.example.model.CharacterExtendedProfile,
) {
  val extras = remember(character.id) { CharacterDetailProvider.getExtras(character) }

  // Dossier (irminsul mobile: label left, value right, dark card)
  val dossierRows = listOf(
    "Constellation" to character.constellation,
    "Nation" to extras.nation,
    "Birthday" to profile.birthday,
    "Release" to extras.releaseDate,
    "Voice Actor (EN)" to extras.voiceActorEn,
    "Voice Actor (JP)" to extras.voiceActorJp
  )
  Surface(
    shape = RoundedCornerShape(14.dp),
    color = IrmUpperBg,
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 6.dp)
  ) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
      dossierRows.forEach { (label, value) ->
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = label,
            color = TextPrimary,
            fontSize = 12.5.sp,
            fontWeight = FontWeight.Medium
          )
          Text(
            text = value,
            color = TextPrimary,
            fontSize = 12.5.sp,
            fontWeight = FontWeight.Bold
          )
        }
      }
    }
  }
}

@Composable
private fun BuildTabContent(
  character: Character,
  elementColor: Color,
) {
  val build = remember(character.id) { BuildRecommendationProvider.getFor(character) }
  val weaponsById = remember { SampleWeapons.list.associateBy { it.id } }
  val artifactsById = remember { com.example.model.SampleArtifactSets.list.associateBy { it.id } }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 8.dp)
  ) {
    IrmSectionHeader("Build")
    Spacer(modifier = Modifier.height(10.dp))
    // Recommended weapons
    Text(
      text = "RECOMMENDED WEAPONS",
      color = TextMuted,
      fontSize = 10.5.sp,
      fontWeight = FontWeight.Bold,
      letterSpacing = 0.8.sp
    )
    Spacer(modifier = Modifier.height(8.dp))

    weaponsById[build.bestWeaponId]?.let { weapon ->
      BadgePill(text = "Best in Slot", color = elementColor)
      Spacer(modifier = Modifier.height(6.dp))
      WeaponCard(weapon = weapon, onClick = {})
    }
    Spacer(modifier = Modifier.height(8.dp))
    weaponsById[build.altWeaponId]?.let { weapon ->
      BadgePill(text = "Alternative", color = Color(0xFF38BDF8))
      Spacer(modifier = Modifier.height(6.dp))
      WeaponCard(weapon = weapon, onClick = {})
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Recommended artifact sets
    Text(
      text = "RECOMMENDED ARTIFACTS",
      color = TextMuted,
      fontSize = 10.5.sp,
      fontWeight = FontWeight.Bold,
      letterSpacing = 0.8.sp
    )
    Spacer(modifier = Modifier.height(8.dp))

    build.artifactSetIds.mapNotNull { artifactsById[it] }.forEachIndexed { index, set ->
      if (index > 0) Spacer(modifier = Modifier.height(8.dp))
      ArtifactSetCard(set = set, onClick = {})
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Stat priority
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(8.dp),
      colors = CardDefaults.cardColors(containerColor = IrmCard)
    ) {
      Column(modifier = Modifier.padding(14.dp)) {
        Text(
          text = "STAT PRIORITY",
          color = TextMuted,
          fontSize = 10.5.sp,
          fontWeight = FontWeight.Bold,
          letterSpacing = 0.8.sp
        )
        Spacer(modifier = Modifier.height(10.dp))
        SecondaryStatRow("Sands", build.sandsStat)
        HorizontalDivider(color = Color(0xFF26262E), modifier = Modifier.padding(vertical = 8.dp))
        SecondaryStatRow("Goblet", build.gobletStat)
        HorizontalDivider(color = Color(0xFF26262E), modifier = Modifier.padding(vertical = 8.dp))
        SecondaryStatRow("Circlet", build.circletStat)
      }
    }
  }
}

@Composable
private fun BadgePill(text: String, color: Color) {
  Surface(
    shape = RoundedCornerShape(6.dp),
    color = color.copy(alpha = 0.15f),
    border = BorderStroke(1.dp, color.copy(alpha = 0.4f))
  ) {
    Text(
      text = text,
      color = color,
      fontSize = 11.sp,
      fontWeight = FontWeight.Medium,
      modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
    )
  }
}
