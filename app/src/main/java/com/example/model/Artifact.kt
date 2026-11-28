package com.example.model

data class ArtifactSet(
  val id: String,
  val name: String,
  val rarity: Int = 5,
  val twoPieceBonus: String,
  val fourPieceBonus: String,
)

object SampleArtifactSets {
  val list = listOf(
    ArtifactSet(
      id = "noblesse_oblige",
      name = "Noblesse Oblige",
      twoPieceBonus = "Elemental Burst DMG +20%.",
      fourPieceBonus = "Using an Elemental Burst increases all party members' ATK by 20% for 12s. This effect cannot stack."
    ),
    ArtifactSet(
      id = "deepwood_memories",
      name = "Deepwood Memories",
      twoPieceBonus = "Dendro DMG Bonus +15%.",
      fourPieceBonus = "After Elemental Skills or Bursts hit opponents, the targets' Dendro RES will be decreased by 30% for 8s. This effect can be triggered even when off-field."
    ),
    ArtifactSet(
      id = "golden_troupe",
      name = "Golden Troupe",
      twoPieceBonus = "Elemental Skill DMG +20%.",
      fourPieceBonus = "Elemental Skill DMG +25%. When not on the field, Elemental Skill DMG increases by an additional 25%."
    ),
    ArtifactSet(
      id = "marechaussee_hunter",
      name = "Marechaussee Hunter",
      twoPieceBonus = "Normal and Charged Attack DMG +15%.",
      fourPieceBonus = "When current HP increases or decreases, CRIT Rate increases by 12% for 5s. Max 3 stacks."
    ),
    ArtifactSet(
      id = "emblem_of_severed_fate",
      name = "Emblem of Severed Fate",
      twoPieceBonus = "Energy Recharge +20%.",
      fourPieceBonus = "Increases Elemental Burst DMG by 25% of Energy Recharge. A maximum of 75% bonus DMG can be obtained this way."
    ),
    ArtifactSet(
      id = "crimson_witch_of_flames",
      name = "Crimson Witch of Flames",
      twoPieceBonus = "Pyro DMG Bonus +15%.",
      fourPieceBonus = "Increases Overloaded, Burning, and Burgeon DMG by 40%. Increases Vaporize and Melt DMG by 15%. Using an Elemental Skill increases the 2-Piece Set Bonus by 50% of its starting value for 10s. Max 3 stacks."
    ),
    ArtifactSet(
      id = "blizzard_strayer",
      name = "Blizzard Strayer",
      twoPieceBonus = "Cryo DMG Bonus +15%.",
      fourPieceBonus = "When a character attacks an opponent affected by Cryo, their CRIT Rate increases by 20%. If the opponent is Frozen, CRIT Rate increases by an additional 20%."
    ),
    ArtifactSet(
      id = "thundering_fury",
      name = "Thundering Fury",
      twoPieceBonus = "Electro DMG Bonus +15%.",
      fourPieceBonus = "Increases DMG caused by Overloaded, Electro-Charged, Superconduct, and Hyperbloom by 40%, and the DMG Bonus conferred by Aggravate by 20%."
    ),
    ArtifactSet(
      id = "viridescent_venerer",
      name = "Viridescent Venerer",
      twoPieceBonus = "Anemo DMG Bonus +15%.",
      fourPieceBonus = "Increases Swirl DMG by 60%. Decreases opponent's Elemental RES to the element infused in the Swirl by 40% for 10s."
    ),
    ArtifactSet(
      id = "tenacity_of_the_millelith",
      name = "Tenacity of the Millelith",
      twoPieceBonus = "HP +20%.",
      fourPieceBonus = "When an Elemental Skill hits an opponent, the ATK of all nearby party members increases by 20% and their Shield Strength increases by 30% for 3s. This effect can be triggered once every 0.5s and works off-field."
    ),
    ArtifactSet(
      id = "gladiators_finale",
      name = "Gladiator's Finale",
      twoPieceBonus = "ATK +18%.",
      fourPieceBonus = "If the wielder uses a Sword, Claymore or Polearm, increases their Normal Attack DMG by 35%."
    ),
    ArtifactSet(
      id = "wanderers_troupe",
      name = "Wanderer's Troupe",
      twoPieceBonus = "Elemental Mastery +80.",
      fourPieceBonus = "Increases Charged Attack DMG by 35% if the character uses a Catalyst or a Bow."
    ),
  )
}
