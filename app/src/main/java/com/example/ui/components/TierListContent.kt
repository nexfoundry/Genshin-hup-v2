package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Character
import com.example.model.SampleCharacters
import com.example.ui.theme.BackgroundNavy
import com.example.ui.theme.CardBorderNavy
import com.example.ui.theme.CardNavy
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.StarGold
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private data class TierGroup(
  val tier: String,
  val label: String,
  val color: Color,
  val characterIds: List<String>,
)

private val tierGroups = listOf(
  TierGroup(
    tier = "S",
    label = "Meta Defining",
    color = Color(0xFFFBBF24),
    characterIds = listOf("flins", "varka", "columbina")
  ),
  TierGroup(
    tier = "A",
    label = "Strong Picks",
    color = PurplePrimary,
    characterIds = listOf("ineffa", "durin", "nefer", "lyra", "kael")
  ),
  TierGroup(
    tier = "B",
    label = "Solid Options",
    color = Color(0xFF38BDF8),
    characterIds = listOf("alyosha", "jahoda", "lan", "guizhong", "althea", "moraxus")
  ),
)

@Composable
fun TierListContent(
  onCharacterClick: (Character) -> Unit,
  modifier: Modifier = Modifier,
) {
  val charactersById = remember { SampleCharacters.list.associateBy { it.id } }

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(BackgroundNavy)
      .testTag("screen_tier_list"),
    contentPadding = PaddingValues(start = 16.dp, top = 12.dp, end = 16.dp, bottom = 120.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    // Header: title + subtitle, matching the Characters section header
    item(key = "tier_header") {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
          text = "Tier List",
          color = TextPrimary,
          fontSize = 17.sp,
          fontWeight = FontWeight.Bold,
          letterSpacing = (-0.2).sp
        )
        Spacer(modifier = Modifier.size(8.dp))
        Text(
          text = "Meta Rankings",
          color = TextSecondary,
          fontSize = 12.sp,
          fontWeight = FontWeight.Normal
        )
      }
      Spacer(modifier = Modifier.height(6.dp))
    }

    tierGroups.forEach { group ->
      item(key = "tier_badge_${group.tier}") {
        TierBadge(group = group)
      }
      itemsIndexed(
        items = group.characterIds.mapNotNull { charactersById[it] },
        key = { _, char -> "tier_${group.tier}_${char.id}" }
      ) { index, char ->
        TierCharacterRow(
          rank = index + 1,
          character = char,
          tierColor = group.color,
          onClick = onCharacterClick
        )
      }
    }
  }
}

@Composable
private fun TierBadge(group: TierGroup) {
  Row(
    verticalAlignment = Alignment.CenterVertically,
    modifier = Modifier.padding(top = 6.dp)
  ) {
    Box(
      modifier = Modifier
        .size(34.dp)
        .clip(RoundedCornerShape(10.dp))
        .background(group.color.copy(alpha = 0.16f)),
      contentAlignment = Alignment.Center
    ) {
      Text(
        text = group.tier,
        color = group.color,
        fontSize = 17.sp,
        fontWeight = FontWeight.Bold
      )
    }
    Spacer(modifier = Modifier.size(10.dp))
    Column {
      Text(
        text = "Tier ${group.tier}",
        color = TextPrimary,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold
      )
      Text(
        text = group.label,
        color = TextMuted,
        fontSize = 11.sp
      )
    }
  }
}

@Composable
private fun TierCharacterRow(
  rank: Int,
  character: Character,
  tierColor: Color,
  onClick: (Character) -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(14.dp))
      .testTag("tier_row_${character.id}"),
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = CardNavy),
    border = BorderStroke(1.dp, CardBorderNavy),
    onClick = { onClick(character) }
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Rank number
      Box(
        modifier = Modifier
          .size(24.dp)
          .clip(CircleShape)
          .background(tierColor.copy(alpha = 0.14f)),
        contentAlignment = Alignment.Center
      ) {
        Text(
          text = "#$rank",
          color = tierColor,
          fontSize = 11.sp,
          fontWeight = FontWeight.Bold
        )
      }

      Spacer(modifier = Modifier.size(10.dp))

      // Portrait (existing artwork pipeline, CardNavy fallback)
      Box(
        modifier = Modifier
          .size(46.dp)
          .clip(RoundedCornerShape(10.dp))
          .background(CardNavy)
      ) {
        CharacterPortraitArt(
          character = character,
          modifier = Modifier.fillMaxSize()
        )
      }

      Spacer(modifier = Modifier.size(10.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = character.name,
          color = TextPrimary,
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold
        )
        Text(
          text = character.role,
          color = TextSecondary,
          fontSize = 11.sp
        )
      }

      ElementBadge(
        element = character.element,
        size = 26.dp
      )

      Spacer(modifier = Modifier.size(8.dp))

      Row(verticalAlignment = Alignment.CenterVertically) {
        repeat(character.rarity) {
          Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            tint = StarGold,
            modifier = Modifier.size(11.dp)
          )
        }
      }
    }
  }
}
