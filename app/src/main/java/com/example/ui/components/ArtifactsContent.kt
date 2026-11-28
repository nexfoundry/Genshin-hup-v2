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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ArtifactSet
import com.example.model.SampleArtifactSets
import com.example.ui.theme.BackgroundNavy
import com.example.ui.theme.CardBorderNavy
import com.example.ui.theme.CardNavy
import com.example.ui.theme.PurpleLight
import com.example.ui.theme.StarGold
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun ArtifactsContent(
  onArtifactClick: (ArtifactSet) -> Unit,
  modifier: Modifier = Modifier,
) {
  val sets = SampleArtifactSets.list

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(BackgroundNavy)
      .testTag("screen_artifacts"),
    contentPadding = PaddingValues(start = 16.dp, top = 12.dp, end = 16.dp, bottom = 120.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    // Header: title + set counter, matching the Characters section header
    item(key = "artifacts_header") {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = "Artifact Sets",
            color = TextPrimary,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = (-0.2).sp
          )
          Spacer(modifier = Modifier.size(8.dp))
          Text(
            text = "${sets.size} Sets",
            color = TextSecondary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal
          )
        }
      }
      Spacer(modifier = Modifier.height(6.dp))
    }

    itemsIndexed(
      items = sets,
      key = { _, set -> set.id }
    ) { _, set ->
      ArtifactSetCard(set = set, onClick = onArtifactClick)
    }
  }
}

@Composable
private fun ArtifactSetCard(
  set: ArtifactSet,
  onClick: (ArtifactSet) -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(14.dp))
      .testTag("artifact_card_${set.id}"),
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = CardNavy),
    border = BorderStroke(1.dp, CardBorderNavy),
    onClick = { onClick(set) }
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(
          Brush.verticalGradient(
            listOf(Color(0x1AA855F7), Color.Transparent)
          )
        )
        .padding(12.dp)
    ) {
      Column {
        // Top row: set badge + rarity stars (WeaponCard styling)
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = Color(0xFF0F1528),
            border = BorderStroke(1.dp, Color(0xFF253050))
          ) {
            Text(
              text = "Artifact Set",
              color = Color(0xFFC4D1EA),
              fontSize = 11.sp,
              fontWeight = FontWeight.Medium,
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
            )
          }

          Row(verticalAlignment = Alignment.CenterVertically) {
            repeat(set.rarity) {
              Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = StarGold,
                modifier = Modifier.size(13.dp)
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
          text = set.name,
          color = TextPrimary,
          fontSize = 15.sp,
          fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        ArtifactBonusRow(label = "2-Piece", bonus = set.twoPieceBonus)

        Spacer(modifier = Modifier.height(6.dp))

        ArtifactBonusRow(label = "4-Piece", bonus = set.fourPieceBonus)
      }
    }
  }
}

@Composable
private fun ArtifactBonusRow(
  label: String,
  bonus: String,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.Top
  ) {
    Surface(
      shape = RoundedCornerShape(6.dp),
      color = Color(0xFF1E1538),
      border = BorderStroke(1.dp, PurpleLight.copy(alpha = 0.4f))
    ) {
      Text(
        text = label,
        color = PurpleLight,
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
      )
    }
    Spacer(modifier = Modifier.size(8.dp))
    Text(
      text = bonus,
      color = TextSecondary,
      fontSize = 12.sp,
      lineHeight = 17.sp,
      modifier = Modifier.weight(1f)
    )
  }
}
