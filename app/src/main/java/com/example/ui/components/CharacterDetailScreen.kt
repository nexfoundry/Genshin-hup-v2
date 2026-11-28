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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.graphicsLayer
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Character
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
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

// Irminsul-style neutral palette for the character detail page
private val IrmBg = Color(0xFF0E0E11)
private val IrmCard = Color(0xFF1B1B20)
private val IrmCardAlt = Color(0xFF141419)
private val IrmBorder = Color(0xFF2C2C34)
private val IrmDivider = Color(0xFF26262E)
private val IrmGold = Color(0xFFF2B84B)
private val IrmSub = Color(0xFFA6A6B0)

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

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(IrmBg)
      .testTag("screen_character_detail")
  ) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().testTag("detail_list"),
      contentPadding = PaddingValues(
        bottom = 84.dp + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
      )
    ) {
      // 1. Hero Header & Portrait with expanding shared-element transition
      item(key = "hero_header") {
        DetailHeroHeader(
          character = character,
          profile = profile,
          onDismiss = onDismiss,
          onFavoriteToggle = onFavoriteToggle,
          heroEntranceProgress = heroEntrance.value
        )
      }

      // 2. Sections in irminsul.gg order: about -> stats -> ascension -> talents -> passive -> constellation -> build
      item(key = "section_about") {
        AboutSection(character = character, profile = profile)
      }
      item(key = "section_stats") {
        StatsTabContent(
          character = character,
          selectedLevel = selectedLevel,
          onLevelSelect = { lvl ->
            subtleHaptics.performToggle()
            selectedLevel = lvl
          }
        )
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
    color = Color(0xF2090E20),
    border = BorderStroke(1.dp, IrmBorder),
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
        color = IrmSub,
        fontSize = 13.sp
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
private fun StatsTabContent(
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
  val extras = remember(character.id) { CharacterDetailProvider.getExtras(character) }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 8.dp)
  ) {
    IrmSectionHeader("Stats")
    Spacer(modifier = Modifier.height(10.dp))

    // Level selector (irminsul slider adapted to mobile chips)
    val levels = listOf(1, 20, 40, 60, 70, 80, 90)
    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      items(levels) { lvl ->
        val isSelected = selectedLevel == lvl
        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (isSelected) IrmGold else IrmCard)
            .border(
              1.dp,
              if (isSelected) IrmGold else IrmBorder,
              RoundedCornerShape(10.dp)
            )
            .clickable { onLevelSelect(lvl) }
            .padding(horizontal = 14.dp, vertical = 7.dp)
            .testTag("level_chip_$lvl"),
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = "Lv. $lvl",
            color = if (isSelected) Color(0xFF141414) else IrmSub,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(14.dp))

    // Stat rows (irminsul table style: icon + label left, value right)
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(14.dp),
      colors = CardDefaults.cardColors(containerColor = IrmCard),
      border = BorderStroke(1.dp, IrmBorder)
    ) {
      Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
        IrmStatRow(Icons.Filled.Favorite, "Base HP", stats["Base HP"] ?: "${character.baseHp}")
        IrmRowDivider()
        IrmStatRow(Icons.Default.Bolt, "Base ATK", stats["Base ATK"] ?: "${character.baseAtk}")
        IrmRowDivider()
        IrmStatRow(Icons.Default.Security, "Base DEF", stats["Base DEF"] ?: "${profile.baseDef}")
        IrmRowDivider()
        IrmStatRow(Icons.Filled.Star, "CRIT Rate", stats["CRIT Rate"] ?: "5.0%")
        IrmRowDivider()
        IrmStatRow(Icons.Default.AutoAwesome, "CRIT DMG", stats["CRIT DMG"] ?: "50.0%")
        IrmRowDivider()
        IrmStatRow(Icons.Default.Timer, "Energy Recharge", stats["Energy Recharge"] ?: "100.0%")
        IrmRowDivider()
        IrmStatRow(Icons.Default.Groups, "Elemental Mastery", stats["Elemental Mastery"] ?: "0")
        IrmRowDivider()
        IrmStatRow(
          Icons.Default.MilitaryTech,
          "${profile.ascensionStatName} (Ascension)",
          if (selectedLevel >= 60) (stats["Ascension Stat"] ?: profile.ascensionStatValue) else "Unlocks at Lv. 60",
          valueColor = if (selectedLevel >= 60) character.element.color else IrmSub
        )
      }
    }

    Spacer(modifier = Modifier.height(20.dp))

    // Ascension section (irminsul: totals chips + per-phase costs)
    IrmSectionHeader("Ascension")
    Spacer(modifier = Modifier.height(10.dp))

    val commonBase = extras.commonDrop.replace(Regex("s$"), "")
    val totalChips = listOf(
      "420,000 Mora",
      "168x ${extras.localSpecialty}",
      "46x ${extras.bossDrop}",
      "18x ${extras.commonDrop}",
      "30x ${commonBase} II",
      "36x ${commonBase} III"
    )
    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      items(totalChips) { chip ->
        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(IrmCardAlt)
            .border(1.dp, IrmBorder, RoundedCornerShape(10.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp)
        ) {
          Text(
            text = chip,
            color = IrmGold,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.SemiBold
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(14.dp),
      colors = CardDefaults.cardColors(containerColor = IrmCard),
      border = BorderStroke(1.dp, IrmBorder)
    ) {
      Column(modifier = Modifier.padding(14.dp)) {
        CharacterDetailProvider.ascensionPhasesFor(character).forEachIndexed { index, phase ->
          if (index > 0) {
            HorizontalDivider(color = IrmDivider, modifier = Modifier.padding(vertical = 10.dp))
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = phase.label,
              color = TextPrimary,
              fontSize = 12.5.sp,
              fontWeight = FontWeight.SemiBold
            )
            Text(
              text = "${phase.mora} Mora",
              color = IrmGold,
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Bold
            )
          }
          Spacer(modifier = Modifier.height(4.dp))
          phase.materials.forEach { mat ->
            Text(
              text = mat,
              color = IrmSub,
              fontSize = 11.5.sp,
              lineHeight = 16.sp
            )
          }
        }
      }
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
      color = IrmSub,
      fontSize = 13.sp,
      modifier = Modifier.weight(1f)
    )
    Text(
      text = value,
      color = valueColor,
      fontSize = 13.sp,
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
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 8.dp)
  ) {
    val combatTalents = talents.filter {
      it.type in listOf(TalentType.NORMAL_ATTACK, TalentType.ELEMENTAL_SKILL, TalentType.ELEMENTAL_BURST)
    }
    val passiveTalents = talents.filter {
      it.type in listOf(TalentType.PASSIVE_1, TalentType.PASSIVE_2, TalentType.PASSIVE_UTILITY)
    }

    IrmSectionHeader("Combat Talents")
    Spacer(modifier = Modifier.height(10.dp))

    val extras = remember(character.id) { CharacterDetailProvider.getExtras(character) }
    val naWeaponRows = when (character.weapon) {
      WeaponType.SWORD -> listOf("Charged Attack DMG: 2x 80.4% ATK", "Plunging Attack DMG: 63.9% ATK")
      WeaponType.CLAYMORE -> listOf("Charged Attack DMG: 68.5% ATK/s spin", "Plunging Attack DMG: 74.6% ATK")
      WeaponType.POLEARM -> listOf("Charged Attack DMG: 121.6% ATK", "Plunging Attack DMG: 63.9% ATK")
      WeaponType.BOW -> listOf("Charged Attack DMG: 124.0% ATK aimed", "Plunging Attack DMG: 56.8% ATK")
      WeaponType.CATALYST -> listOf("Charged Attack DMG: 147.2% ATK", "Plunging Attack DMG: 56.8% ATK")
    }
    combatTalents.forEachIndexed { index, talent ->
      val rows = (extras.talentScaling.getOrNull(index)?.split("; ") ?: emptyList()) +
        (if (index == 0) naWeaponRows else emptyList())
      TalentCard(
        talent = talent,
        elementColor = elementColor,
        scalingRows = rows
      )
      Spacer(modifier = Modifier.height(10.dp))
    }

    Spacer(modifier = Modifier.height(10.dp))

    IrmSectionHeader("Passive Talents")
    Spacer(modifier = Modifier.height(10.dp))

    passiveTalents.forEach { talent ->
      TalentCard(talent = talent, elementColor = elementColor)
      Spacer(modifier = Modifier.height(10.dp))
    }

    Spacer(modifier = Modifier.height(10.dp))

    // Talent level-up cost (1 -> 10, irminsul-style with level selector)
    var talentLevel by remember { mutableIntStateOf(10) }
    val cost = remember(character.id, talentLevel) { CharacterDetailProvider.talentCostAtLevel(character, talentLevel) }
    IrmSectionHeader("Level Up Cost")
    Spacer(modifier = Modifier.height(4.dp))
    Text(
      text = "Per combat talent, cumulative from Lv. 1",
      color = IrmSub,
      fontSize = 11.5.sp
    )
    Spacer(modifier = Modifier.height(8.dp))
    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(6.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      items((1..10).toList()) { lvl ->
        val isSelected = talentLevel == lvl
        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(9.dp))
            .background(if (isSelected) IrmGold else IrmCard)
            .border(1.dp, if (isSelected) IrmGold else IrmBorder, RoundedCornerShape(9.dp))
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
    Spacer(modifier = Modifier.height(10.dp))
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(14.dp),
      colors = CardDefaults.cardColors(containerColor = IrmCard),
      border = BorderStroke(1.dp, IrmBorder)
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

@Composable
private fun TalentCard(
  talent: TalentInfo,
  elementColor: Color,
  scalingRows: List<String> = emptyList(),
) {
  Card(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("talent_card_${talent.name.lowercase().replace(" ", "_")}"),
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = IrmCard),
    border = BorderStroke(1.dp, IrmBorder)
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        BadgePill(
          text = talent.type.label,
          color = when (talent.type) {
            TalentType.NORMAL_ATTACK -> Color(0xFFA6A6B0)
            TalentType.ELEMENTAL_SKILL -> elementColor
            TalentType.ELEMENTAL_BURST -> IrmSub
            else -> IrmGold
          }
        )

        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          talent.cooldown?.let { cd ->
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = Color(0xFF141419)
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.Timer,
                  contentDescription = null,
                  tint = TextMuted,
                  modifier = Modifier.size(11.dp)
                )
                Spacer(modifier = Modifier.width(3.dp))
                Text(text = cd, color = TextSecondary, fontSize = 10.sp)
              }
            }
          }

          talent.energyCost?.let { cost ->
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = Color(0xFF141419)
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

      Spacer(modifier = Modifier.height(8.dp))

      Text(
        text = talent.name,
        color = TextPrimary,
        fontSize = 15.sp,
        fontWeight = FontWeight.Bold
      )

      Spacer(modifier = Modifier.height(6.dp))

      Text(
        text = talent.description,
        color = TextSecondary,
        fontSize = 12.5.sp,
        lineHeight = 18.sp
      )
      if (scalingRows.isNotEmpty()) {
        Spacer(modifier = Modifier.height(10.dp))
        Surface(
          shape = RoundedCornerShape(10.dp),
          color = Color(0xFF141419),
          border = BorderStroke(1.dp, Color(0xFF2C2C34))
        ) {
          Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
            Text(
              text = "SKILL SCALING (Lv. 10)",
              color = TextMuted,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              letterSpacing = 0.8.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            scalingRows.forEachIndexed { index, row ->
              val label = row.substringBefore(": ")
              val value = row.substringAfter(": ", "")
              if (index > 0) {
                HorizontalDivider(color = Color(0xFF26262E), modifier = Modifier.padding(vertical = 5.dp))
              }
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text(
                  text = label,
                  color = TextSecondary,
                  fontSize = 11.5.sp,
                  modifier = Modifier.weight(1f)
                )
                Text(
                  text = value,
                  color = IrmGold,
                  fontSize = 11.5.sp,
                  fontWeight = FontWeight.SemiBold
                )
              }
            }
          }
        }
      }
    }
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
  val subtleHaptics = rememberSubtleHaptics()
  var activeNodes by remember { mutableIntStateOf(6) }

  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 8.dp)
  ) {
    IrmSectionHeader("Constellation")
    Spacer(modifier = Modifier.height(2.dp))
    Text(
      text = character.constellation,
      color = IrmSub,
      fontSize = 12.sp
    )
    Spacer(modifier = Modifier.height(10.dp))

    constellations.forEach { node ->
      val isUnlocked = node.level <= activeNodes
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 4.dp)
          .clickable {
            subtleHaptics.performToggle()
            activeNodes = if (activeNodes == node.level) node.level - 1 else node.level
          }
          .testTag("constellation_node_${node.level}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
          containerColor = if (isUnlocked) IrmCard else Color(0xFF101014)
        ),
        border = BorderStroke(
          1.dp,
          if (isUnlocked) elementColor.copy(alpha = 0.6f) else IrmBorder
        )
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
          verticalAlignment = Alignment.Top
        ) {
          // Roman numeral badge
          Box(
            modifier = Modifier
              .size(36.dp)
              .clip(CircleShape)
              .background(if (isUnlocked) elementColor.copy(alpha = 0.2f) else Color(0xFF141419))
              .border(
                1.dp,
                if (isUnlocked) elementColor else Color(0xFF2C2C34),
                CircleShape
              ),
            contentAlignment = Alignment.Center
          ) {
            Text(
              text = "C${node.level}",
              color = if (isUnlocked) elementColor else TextMuted,
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold
            )
          }

          Spacer(modifier = Modifier.width(12.dp))

          Column(modifier = Modifier.weight(1f)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = node.name,
                color = if (isUnlocked) TextPrimary else TextSecondary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
              )

              if (isUnlocked) {
                Icon(
                  imageVector = Icons.Filled.Star,
                  contentDescription = "Unlocked",
                  tint = IrmGold,
                  modifier = Modifier.size(14.dp)
                )
              }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
              text = node.description,
              color = if (isUnlocked) TextSecondary else TextMuted,
              fontSize = 12.sp,
              lineHeight = 17.sp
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
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 8.dp)
  ) {
    // Description (irminsul: plain text under the header chips)
    Text(
      text = character.description,
      color = IrmSub,
      fontSize = 13.sp,
      lineHeight = 19.sp
    )

    Spacer(modifier = Modifier.height(14.dp))

    // Dossier card (irminsul sidebar: label left, value right)
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(14.dp),
      colors = CardDefaults.cardColors(containerColor = IrmCard),
      border = BorderStroke(1.dp, IrmBorder)
    ) {
      Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
        SecondaryStatRow("Constellation", character.constellation)
        IrmRowDivider()
        SecondaryStatRow("Nation", extras.nation)
        IrmRowDivider()
        SecondaryStatRow("Birthday", profile.birthday)
        IrmRowDivider()
        SecondaryStatRow("Release", extras.releaseDate)
        IrmRowDivider()
        SecondaryStatRow("Voice Actor (EN)", extras.voiceActorEn)
        IrmRowDivider()
        SecondaryStatRow("Voice Actor (JP)", extras.voiceActorJp)
        IrmRowDivider()
        SecondaryStatRow("Affiliation", profile.affiliation)
        IrmRowDivider()
        SecondaryStatRow("Signature Dish", profile.specialDish)
        IrmRowDivider()
        SecondaryStatRow("Weapon", character.weapon.displayName)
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
      shape = RoundedCornerShape(14.dp),
      colors = CardDefaults.cardColors(containerColor = IrmCard),
      border = BorderStroke(1.dp, IrmBorder)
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
