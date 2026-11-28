package com.example.model

enum class TalentType(val label: String) {
  NORMAL_ATTACK("Normal Attack"),
  ELEMENTAL_SKILL("Elemental Skill"),
  ELEMENTAL_BURST("Elemental Burst"),
  PASSIVE_1("1st Ascension Passive"),
  PASSIVE_2("4th Ascension Passive"),
  PASSIVE_UTILITY("Utility Passive"),
}

data class TalentInfo(
  val name: String,
  val type: TalentType,
  val description: String,
  val cooldown: String? = null,
  val energyCost: Int? = null,
)

data class ConstellationNode(
  val level: Int,
  val name: String,
  val description: String,
)

data class CharacterExtendedProfile(
  val baseDef: Int,
  val ascensionStatName: String,
  val ascensionStatValue: String,
  val affiliation: String,
  val birthday: String,
  val specialDish: String,
  val talents: List<TalentInfo>,
  val constellations: List<ConstellationNode>,
  val combatRoleSummary: String,
)

object CharacterDetailProvider {
  fun getProfile(character: Character): CharacterExtendedProfile {
    return profiles[character.id] ?: generateFallbackProfile(character)
  }

  fun calculateStats(character: Character, level: Int): Map<String, String> {
    val scale = when (level) {
      1 -> 0.08f
      20 -> 0.22f
      40 -> 0.42f
      60 -> 0.65f
      70 -> 0.78f
      80 -> 0.89f
      else -> 1.0f // Level 90
    }
    val profile = getProfile(character)
    val calculatedHp = (character.baseHp * scale).toInt()
    val calculatedAtk = (character.baseAtk * scale).toInt()
    val calculatedDef = (profile.baseDef * scale).toInt()

    val ascensionActive = level >= 60
    val statVal = if (ascensionActive) profile.ascensionStatValue else "0.0%"
    val critRateVal = if (profile.ascensionStatName == "CRIT Rate" && ascensionActive) "24.2%" else "5.0%"
    val critDmgVal = if (profile.ascensionStatName == "CRIT DMG" && ascensionActive) "88.4%" else "50.0%"
    val erVal = if (profile.ascensionStatName == "Energy Recharge" && ascensionActive) "132.0%" else "100.0%"
    val emVal = if (profile.ascensionStatName == "Elemental Mastery" && ascensionActive) profile.ascensionStatValue else "0"

    return mapOf(
      "Base HP" to "$calculatedHp",
      "Base ATK" to "$calculatedAtk",
      "Base DEF" to "$calculatedDef",
      "Ascension Stat" to statVal,
      "CRIT Rate" to critRateVal,
      "CRIT DMG" to critDmgVal,
      "Energy Recharge" to erVal,
      "Elemental Mastery" to emVal
    )
  }

  private val profiles = mapOf(
    "ineffa" to CharacterExtendedProfile(
      baseDef = 825,
      ascensionStatName = "CRIT DMG",
      ascensionStatValue = "+38.4%",
      affiliation = "Ancient Fontaine Workshop",
      birthday = "July 16",
      specialDish = "Supercharged Spring Roll",
      combatRoleSummary = "High-voltage Lunar Shielder & Coordinated Electro Sub-DPS with automatic homing burst.",
      talents = listOf(
        TalentInfo(
          name = "Ancient Vanguard Spear",
          type = TalentType.NORMAL_ATTACK,
          description = "Performs up to 5 consecutive spear thrusts infused with crackling lunar energy. Charged Attack consumes 25 Stamina to lunge forward with an electrified spiral drill."
        ),
        TalentInfo(
          name = "Thunderwave Pulse",
          type = TalentType.ELEMENTAL_SKILL,
          description = "Deploys an electrified lunar barrier that absorbs damage scaling with Ineffa's Max HP. While the barrier is active, coordinated Electro arcs fire at nearby opponents every 1.5s.",
          cooldown = "12.0s"
        ),
        TalentInfo(
          name = "Sublime Supernova Blast",
          type = TalentType.ELEMENTAL_BURST,
          description = "Calibrates the orbital workshop cannon, unleashing an apocalyptic Electro beam that deals massive AoE Electro DMG and detonates all existing elemental reactions.",
          cooldown = "15.0s",
          energyCost = 60
        ),
        TalentInfo(
          name = "Kinetic Feedback Dynamo",
          type = TalentType.PASSIVE_1,
          description = "When the Thunderwave barrier absorbs damage, all party members gain 15% ATK bonus for 10 seconds. Can trigger once every 5 seconds."
        ),
        TalentInfo(
          name = "Overclocked Overdrive",
          type = TalentType.PASSIVE_2,
          description = "Increases Ineffa's Electro DMG Bonus by 0.1% for every 100 points of Max HP above 10,000, up to a maximum bonus of 36%."
        ),
        TalentInfo(
          name = "Ancient Workshop Protocol",
          type = TalentType.PASSIVE_UTILITY,
          description = "When crafting Weapon Ascension Materials, has a 25% chance to refund a portion of the crafting materials used."
        )
      ),
      constellations = listOf(
        ConstellationNode(
          level = 1,
          name = "Resonant Capacitor",
          description = "Thunderwave barrier DMG absorption is increased by 25%. When broken or expired, releases an Electro shockwave dealing 180% of Ineffa's ATK."
        ),
        ConstellationNode(
          level = 2,
          name = "High-Voltage Overload",
          description = "Sublime Supernova Blast shreds opponents' Electro RES and Defense by 25% for 12 seconds upon hitting them."
        ),
        ConstellationNode(
          level = 3,
          name = "Orbital Calibration",
          description = "Increases the Level of Sublime Supernova Blast by 3. Maximum upgrade level is 15."
        ),
        ConstellationNode(
          level = 4,
          name = "Arc Discharge Relay",
          description = "Coordinated attacks from Thunderwave barrier restore 3 Energy to all active and off-field party members. Can trigger every 3 seconds."
        ),
        ConstellationNode(
          level = 5,
          name = "Aegis Core Matrix",
          description = "Increases the Level of Thunderwave Pulse by 3. Maximum upgrade level is 15."
        ),
        ConstellationNode(
          level = 6,
          name = "Perpetual Lightning Drive",
          description = "While shielded by Thunderwave Pulse, the active character gains +15% CRIT Rate and +45% CRIT DMG against Electro-affected enemies."
        )
      )
    ),

    "flins" to CharacterExtendedProfile(
      baseDef = 792,
      ascensionStatName = "CRIT Rate",
      ascensionStatValue = "+19.2%",
      affiliation = "Nocturnal Wandering Guild",
      birthday = "October 31",
      specialDish = "Midnight Phantom Stew",
      combatRoleSummary = "High-mobility on-field Electro Hypercarry with stance-switching specter mechanics.",
      talents = listOf(
        TalentInfo(
          name = "Phantom Lance Technique",
          type = TalentType.NORMAL_ATTACK,
          description = "Delivers 6 rapid piercing strikes with the Spirit Lantern spear. Charged attack hurls a ghost spear that pins small opponents."
        ),
        TalentInfo(
          name = "Spirit Lantern Mirage",
          type = TalentType.ELEMENTAL_SKILL,
          description = "Teleports through shadows leaving an ethereal decoy. Enters Nightfall Stance for 10s, converting Normal Attacks to pure Electro DMG and enhancing attack reach.",
          cooldown = "8.0s"
        ),
        TalentInfo(
          name = "Specter Hunt: Midnight Requiem",
          type = TalentType.ELEMENTAL_BURST,
          description = "Opens the spirit gate of the lantern, summoning a devastating tempest of specters that relentlessly strike marked enemies across the field.",
          cooldown = "18.0s",
          energyCost = 70
        ),
        TalentInfo(
          name = "Ethereal Drift",
          type = TalentType.PASSIVE_1,
          description = "During Nightfall Stance, Flins gains +20% Movement SPD and +15% Normal Attack SPD."
        ),
        TalentInfo(
          name = "Soul-Harvest Cascade",
          type = TalentType.PASSIVE_2,
          description = "Defeating an opponent under the effect of Midnight Requiem extends Nightfall Stance by 2.5 seconds, up to a maximum of 6 seconds."
        ),
        TalentInfo(
          name = "Nocturnal Wayfarer",
          type = TalentType.PASSIVE_UTILITY,
          description = "Increases Movement SPD of all party members by 10% between the hours of 18:00 and 06:00."
        )
      ),
      constellations = listOf(
        ConstellationNode(1, "Lantern of the Stray", "Nightfall Stance gains 1 additional charge, and the initial strike deals +30% Electro DMG."),
        ConstellationNode(2, "Veil of Phantoms", "Opponents struck by Midnight Requiem have their DEF reduced by 30% for 10 seconds."),
        ConstellationNode(3, "Shadow Stitcher", "Increases the Level of Spirit Lantern Mirage by 3. Maximum upgrade level is 15."),
        ConstellationNode(4, "Violet Resurgence", "When Flins takes fatal damage, he resists falling and regenerates 40% Max HP while triggering a spectral explosion."),
        ConstellationNode(5, "Ghostly Cadence", "Increases the Level of Specter Hunt: Midnight Requiem by 3. Maximum upgrade level is 15."),
        ConstellationNode(6, "Lord of the Nightfall", "During Nightfall Stance, every 3rd Normal Attack triggers a Spectral Nova dealing 320% Electro ATK.")
      )
    ),

    "alyosha" to CharacterExtendedProfile(
      baseDef = 812,
      ascensionStatName = "CRIT DMG",
      ascensionStatValue = "+38.4%",
      affiliation = "Snezhnaya Frost Wardens",
      birthday = "December 12",
      specialDish = "Northern Frost Roast",
      combatRoleSummary = "Heavy Greatsword Burst DPS capable of catastrophic single-hit Electro strikes.",
      talents = listOf(
        TalentInfo("Northern Greatsword", TalentType.NORMAL_ATTACK, "Executes 4 punishing heavy swings. Charged attack performs continuous spinning strikes ending in a massive downward slash."),
        TalentInfo("Glacial Thunder Cleave", TalentType.ELEMENTAL_SKILL, "Infuses the blade with sub-zero lightning, cleaving forward in a wide arc that launches enemies.", cooldown = "7.5s"),
        TalentInfo("Tempest of the North", TalentType.ELEMENTAL_BURST, "Leaps into the stratosphere and plunges down with divine northern lightning, creating a shattered thunder field for 12s.", cooldown = "16.0s", energyCost = 60),
        TalentInfo("Frost-Forged Edge", TalentType.PASSIVE_1, "Triggering Superconduct increases Alyosha's Physical and Electro DMG by 25% for 8 seconds."),
        TalentInfo("Unyielding Resolve", TalentType.PASSIVE_2, "When HP falls below 50%, Base ATK is boosted by 30% and interruption resistance is drastically increased."),
        TalentInfo("Polar Expedition Mastery", TalentType.PASSIVE_UTILITY, "Reduces the expedition time in Snezhnaya and Mondstadt by 25%.")
      ),
      constellations = listOf(
        ConstellationNode(1, "Frostbite Cleaver", "Glacial Thunder Cleave has its CRIT Rate increased by 15% and inflicts Frost Shock."),
        ConstellationNode(2, "Thunderous Roar", "Opponents inside Tempest of the North have their Physical and Electro RES shredded by 20%."),
        ConstellationNode(3, "Blizzard Stance", "Increases the Level of Glacial Thunder Cleave by 3."),
        ConstellationNode(4, "Glacier Wall", "Gains a frost shield equal to 25% of Max HP upon casting Elemental Burst."),
        ConstellationNode(5, "Crown of the North", "Increases the Level of Tempest of the North by 3."),
        ConstellationNode(6, "Winter Sovereign", "Normal and Charged attacks ignore 40% of the target's Defense while in the tempest field.")
      )
    ),

    "varka" to CharacterExtendedProfile(
      baseDef = 835,
      ascensionStatName = "Anemo DMG Bonus",
      ascensionStatValue = "+28.8%",
      affiliation = "Knights of Favonius",
      birthday = "March 10",
      specialDish = "Knightly Meat Platter",
      combatRoleSummary = "Charismatic Grand Master driving roaring Anemo gales and crowd-sweeping vortexes.",
      talents = listOf(
        TalentInfo("Favonius Sword Feats", TalentType.NORMAL_ATTACK, "Performs 5 commanding sword slashes. Charged attack unleashes two fierce crossing wind blades."),
        TalentInfo("Boreas Gale Force", TalentType.ELEMENTAL_SKILL, "Gathers howling northern winds into the blade and thrusts forward, creating a forward vacuum tunnel.", cooldown = "6.0s"),
        TalentInfo("Wrath of the Northern Wolf", TalentType.ELEMENTAL_BURST, "Manifests the spirit of the Great Wolf, howling across the battlefield and pulling in all opponents with continuous Anemo gales.", cooldown = "15.0s", energyCost = 60),
        TalentInfo("Gale-Rider", TalentType.PASSIVE_1, "Swirl reactions increase the ATK of all party members by 20% for 10 seconds."),
        TalentInfo("Pack Leader", TalentType.PASSIVE_2, "Party members within the burst field gain 15% Anemo DMG and 10% Movement SPD."),
        TalentInfo("Grand Master's Guidance", TalentType.PASSIVE_UTILITY, "Displays the location of nearby resources unique to Mondstadt on the mini-map.")
      ),
      constellations = listOf(
        ConstellationNode(1, "Eye of the Blizzard", "Boreas Gale Force pulls enemies with 50% stronger suction force."),
        ConstellationNode(2, "Pack Sentinel", "Decreases the Anemo RES of opponents struck by Elemental Burst by 25%."),
        ConstellationNode(3, "Knightly Heritage", "Increases the Level of Boreas Gale Force by 3."),
        ConstellationNode(4, "Howling Tempest", "When Swirl is triggered, regenerates 3.5 Energy for all party members."),
        ConstellationNode(5, "Lupine Wrath", "Increases the Level of Wrath of the Northern Wolf by 3."),
        ConstellationNode(6, "Apex Sovereign", "Normal attacks unleash miniature razor winds dealing 80% ATK as Anemo DMG.")
      )
    ),

    "columbina" to CharacterExtendedProfile(
      baseDef = 760,
      ascensionStatName = "HP%",
      ascensionStatValue = "+28.8%",
      affiliation = "Fatui Harbingers",
      birthday = "February 14",
      specialDish = "Ethereal Lullaby Nectar",
      combatRoleSummary = "Mystical Off-field Hydro enabler and team buffer with soothing choral resonance.",
      talents = listOf(
        TalentInfo("Lullaby Threads", TalentType.NORMAL_ATTACK, "Conducts 4 delicate strikes using hydro starlight filaments."),
        TalentInfo("Dreamveil Chorus", TalentType.ELEMENTAL_SKILL, "Summons a floating halo of hydro feathers that orbits the active character, applying Wet and healing allies.", cooldown = "10.0s"),
        TalentInfo("Serenade of the Abyss", TalentType.ELEMENTAL_BURST, "Begins a haunting celestial melody, submerging the domain in ethereal waters and amplifying party Elemental Burst DMG by 30%.", cooldown = "16.0s", energyCost = 70),
        TalentInfo("Submerged Slumber", TalentType.PASSIVE_1, "Hydro feathers restore 20% more HP when the active character is below 50% HP."),
        TalentInfo("Harmonic Echo", TalentType.PASSIVE_2, "Every 1,000 points of Columbina's Max HP increases party Elemental Reaction DMG by 1.2%."),
        TalentInfo("Enigmatic Grace", TalentType.PASSIVE_UTILITY, "Decreases swimming stamina consumption for party members by 20%.")
      ),
      constellations = listOf(
        ConstellationNode(1, "Feathers of Silence", "Dreamveil Chorus summons 2 additional orbiting hydro feathers."),
        ConstellationNode(2, "Sleepwalker's Blessing", "All party members gain 250 Elemental Mastery while within the burst domain."),
        ConstellationNode(3, "Choral Reverie", "Increases the Level of Dreamveil Chorus by 3."),
        ConstellationNode(4, "Nocturne Weave", "When an ally triggers Vaporize or Electro-Charged, regenerates 5 Energy for Columbina."),
        ConstellationNode(5, "Diva of the Deep", "Increases the Level of Serenade of the Abyss by 3."),
        ConstellationNode(6, "Eternal Serenade", "Party members gain +30% CRIT DMG for Hydro and Vaporize attacks during the burst.")
      )
    ),

    "durin" to CharacterExtendedProfile(
      baseDef = 805,
      ascensionStatName = "Pyro DMG Bonus",
      ascensionStatValue = "+28.8%",
      affiliation = "Dragonspine Dragon Core",
      birthday = "December 21",
      specialDish = "Embers of Dragonspine",
      combatRoleSummary = "Furious Pyro Claymore carry fueled by draconic embers and scorching frostburn.",
      talents = listOf(
        TalentInfo("Draconic Cleave", TalentType.NORMAL_ATTACK, "Strikes 4 times with the fiery dragonfang claymore."),
        TalentInfo("Corrupted Flame Slash", TalentType.ELEMENTAL_SKILL, "Slashes with abyssal fire, generating 3 Dragon Core embers that scorch surrounding foes.", cooldown = "8.0s"),
        TalentInfo("Awakening: Draconic Wrath", TalentType.ELEMENTAL_BURST, "Releases the full draconic core within, bathing the arena in primordial flames and entering Dragonfire state.", cooldown = "15.0s", energyCost = 60),
        TalentInfo("Blazing Resilience", TalentType.PASSIVE_1, "Immune to Sheer Cold effects and gains +15% Pyro DMG in low temperature zones."),
        TalentInfo("Draconic Core Overload", TalentType.PASSIVE_2, "Each active Dragon Core ember increases Durin's Normal and Charged Attack DMG by 12%."),
        TalentInfo("Mountain Pathfinder", TalentType.PASSIVE_UTILITY, "Decreases climbing stamina consumption by 20% for your party members.")
      ),
      constellations = listOf(
        ConstellationNode(1, "Draco Ignis Core", "Elemental Skill generates 2 additional embers and refunds 10 Energy."),
        ConstellationNode(2, "Corrupted Embers", "Opponents scorched by Durin suffer -25% Pyro RES for 8 seconds."),
        ConstellationNode(3, "Dragonblood Surge", "Increases the Level of Corrupted Flame Slash by 3."),
        ConstellationNode(4, "Scale of the Wyrm", "Gains a pyro shield that absorbs 20% of Max HP when entering Dragonfire state."),
        ConstellationNode(5, "Primordial Blaze", "Increases the Level of Awakening: Draconic Wrath by 3."),
        ConstellationNode(6, "Calamity of Dragonspine", "In Dragonfire state, all attacks ignore 35% Defense and deal +50% CRIT DMG.")
      )
    ),

    "nefer" to CharacterExtendedProfile(
      baseDef = 745,
      ascensionStatName = "Elemental Mastery",
      ascensionStatValue = "+115",
      affiliation = "Rainforest Canopy Archive",
      birthday = "May 8",
      specialDish = "Verdant Sap Nectar",
      combatRoleSummary = "Elven Dendro enabler weaving primordial vines through trick arrows to seed reactions.",
      talents = listOf(
        TalentInfo("Canopy Bow Art", TalentType.NORMAL_ATTACK, "Looses up to 5 swift arrows. Charged shot plants a Seed of Verdure that sprouts a binding vine after a short delay."),
        TalentInfo("Trickshot: Briar Bloom", TalentType.ELEMENTAL_SKILL, "Fires a ricocheting jade arrow that marks up to 3 opponents, causing Dendro thorns to erupt beneath each mark.", cooldown = "9.0s"),
        TalentInfo("Primordial Rainforest", TalentType.ELEMENTAL_BURST, "Calls down a curtain of emerald arrows, growing a lush canopy field that continuously applies Dendro and boosts party Elemental Mastery.", cooldown = "15.0s", energyCost = 60),
        TalentInfo("Scribe's Insight", TalentType.PASSIVE_1, "Triggering Bloom, Burning or Quicken increases Nefer's Elemental Mastery by 60 for 10s."),
        TalentInfo("Verdant Pulse", TalentType.PASSIVE_2, "Opponents inside the Primordial Rainforest field have their Dendro RES reduced by 20%."),
        TalentInfo("Canopy Forager", TalentType.PASSIVE_UTILITY, "Displays the location of nearby Dendroculi and regional plants on the mini-map.")
      ),
      constellations = listOf(
        ConstellationNode(1, "Seed of Beginnings", "Trickshot: Briar Bloom marks 2 additional opponents."),
        ConstellationNode(2, "Jade Canopy Veil", "Party members inside the burst field gain 80 Elemental Mastery."),
        ConstellationNode(3, "Eternal Leaf", "Increases the Level of Primordial Rainforest by 3. Maximum upgrade level is 15."),
        ConstellationNode(4, "Thorned Reprisal", "When a marked opponent is defeated, Nefer regenerates 6 Energy."),
        ConstellationNode(5, "Archivist's Aim", "Increases the Level of Trickshot: Briar Bloom by 3. Maximum upgrade level is 15."),
        ConstellationNode(6, "Folium Aeterna", "Charged shots against marked opponents trigger a Dendro nova dealing 280% of ATK.")
      )
    ),

    "jahoda" to CharacterExtendedProfile(
      baseDef = 720,
      ascensionStatName = "Energy Recharge",
      ascensionStatValue = "+32.0%",
      affiliation = "Freelance Inventors' Guild",
      birthday = "August 19",
      specialDish = "Copper-Wire Cupcake",
      combatRoleSummary = "Pint-sized inventor commanding floating dynamo orbs that catalyze Electro reactions.",
      talents = listOf(
        TalentInfo("Spanner Swipe", TalentType.NORMAL_ATTACK, "Swings an oversized wrench up to 4 times, each hit charged with static Electro."),
        TalentInfo("Dynamo Orb Deploy", TalentType.ELEMENTAL_SKILL, "Launches a floating electro dynamo orb that zaps nearby opponents every 2s for 12s. Max 2 orbs active.", cooldown = "6.0s"),
        TalentInfo("Megawatt Detonation", TalentType.ELEMENTAL_BURST, "Overloads all active dynamo orbs, detonating them in a chain of massive AoE Electro explosions.", cooldown = "14.0s", energyCost = 50),
        TalentInfo("Overcharge Circuit", TalentType.PASSIVE_1, "Each active dynamo orb increases party Electro DMG by 8%."),
        TalentInfo("Capacitor Bank", TalentType.PASSIVE_2, "Triggering an Electro reaction reduces Dynamo Orb Deploy's cooldown by 1s. Can occur every 3s."),
        TalentInfo("Salvage Savant", TalentType.PASSIVE_UTILITY, "Has a 25% chance to recover materials when crafting gadgets and potions.")
      ),
      constellations = listOf(
        ConstellationNode(1, "Spare Parts", "Max dynamo orbs increased to 3."),
        ConstellationNode(2, "Conductive Genius", "Dynamo orb zaps chain to 1 additional opponent."),
        ConstellationNode(3, "Tinkerer's Touch", "Increases the Level of Dynamo Orb Deploy by 3. Maximum upgrade level is 15."),
        ConstellationNode(4, "Feedback Loop", "Megawatt Detonation refunds 2 Energy per orb detonated."),
        ConstellationNode(5, "Master Blueprint", "Increases the Level of Megawatt Detonation by 3. Maximum upgrade level is 15."),
        ConstellationNode(6, "Machina Fulgur", "After the burst, Jahoda's Normal Attacks are infused with Electro and spawn a mini orb on every 3rd hit.")
      )
    ),

    "lan" to CharacterExtendedProfile(
      baseDef = 790,
      ascensionStatName = "Hydro DMG Bonus",
      ascensionStatValue = "+28.8%",
      affiliation = "Tidekeeper Pilgrimage",
      birthday = "April 2",
      specialDish = "Mistwater Noodle Soup",
      combatRoleSummary = "Fluid Hydro sword-dancer applying cascading Wet fields with undertow slashes.",
      talents = listOf(
        TalentInfo("Cascade Bladeform", TalentType.NORMAL_ATTACK, "Flows through 5 water-mirroring slashes. Charged attack releases a crescent wave that pierces opponents."),
        TalentInfo("Undertow Step", TalentType.ELEMENTAL_SKILL, "Dashes through enemies as a watery afterimage, dealing Hydro DMG and leaving a Tide Mark that explodes after 2s.", cooldown = "7.0s"),
        TalentInfo("Abyssal Waterfall", TalentType.ELEMENTAL_BURST, "Summons a crushing subterranean waterfall, flooding the arena with continuous AoE Hydro DMG for 10s.", cooldown = "15.0s", energyCost = 60),
        TalentInfo("Riptide Rhythm", TalentType.PASSIVE_1, "Every 3rd Normal Attack applies Wet to nearby opponents."),
        TalentInfo("Deep Current", TalentType.PASSIVE_2, "Hydro-related reactions triggered by the party refund 3 Energy to Lan. Can occur every 4s."),
        TalentInfo("Tidecaller's Rest", TalentType.PASSIVE_UTILITY, "Decreases sprinting stamina consumption for party members by 20%.")
      ),
      constellations = listOf(
        ConstellationNode(1, "First Ripple", "Undertow Step gains 1 additional charge."),
        ConstellationNode(2, "Pull of the Deep", "Tide Marks pull nearby opponents toward the blast."),
        ConstellationNode(3, "River's Memory", "Increases the Level of Undertow Step by 3. Maximum upgrade level is 15."),
        ConstellationNode(4, "Monsoon Veil", "During Abyssal Waterfall, Lan takes 30% less DMG and gains +20% Hydro DMG."),
        ConstellationNode(5, "Maris Fluvius", "Increases the Level of Abyssal Waterfall by 3. Maximum upgrade level is 15."),
        ConstellationNode(6, "Ocean's Final Surge", "Cascade Bladeform's finishing strike summons a geyser dealing 300% of ATK as Hydro DMG.")
      )
    ),

    "guizhong" to CharacterExtendedProfile(
      baseDef = 735,
      ascensionStatName = "CRIT Rate",
      ascensionStatValue = "+19.2%",
      affiliation = "Celestial Loom Observatory",
      birthday = "November 11",
      specialDish = "Starlit Silk Pudding",
      combatRoleSummary = "Temporal sorceress buffering allies with thunderous starlight arrays woven through rifts.",
      talents = listOf(
        TalentInfo("Loom of Stars", TalentType.NORMAL_ATTACK, "Weaves 4 bolts of astral lightning from her catalyst."),
        TalentInfo("Riftweave Array", TalentType.ELEMENTAL_SKILL, "Opens a temporal rift that deploys a starlight array, periodically striking the field with Electro and buffing party ATK SPD.", cooldown = "10.0s"),
        TalentInfo("Astral Purpura Descent", TalentType.ELEMENTAL_BURST, "Calls down a constellation of purple thunder stars, dealing sequential AoE Electro DMG and granting the party +25% ATK for 12s.", cooldown = "18.0s", energyCost = 80),
        TalentInfo("Warp Thread", TalentType.PASSIVE_1, "Party members inside the starlight array gain +12% CRIT Rate."),
        TalentInfo("Timeless Weave", TalentType.PASSIVE_2, "When the burst's ATK buff ends, all party members restore 15 Energy."),
        TalentInfo("Weaver's Wardrobe", TalentType.PASSIVE_UTILITY, "Has a 25% chance to refund materials when crafting fabrics and dyes.")
      ),
      constellations = listOf(
        ConstellationNode(1, "First Thread", "Riftweave Array duration increased by 4s."),
        ConstellationNode(2, "Double Helix", "The starlight array strikes 2 opponents simultaneously."),
        ConstellationNode(3, "Cosmic Shuttle", "Increases the Level of Riftweave Array by 3. Maximum upgrade level is 15."),
        ConstellationNode(4, "Nebula Knot", "Astral Purpura Descent also decreases opponents' Electro RES by 20% for 10s."),
        ConstellationNode(5, "Astrum Purpura", "Increases the Level of Astral Purpura Descent by 3. Maximum upgrade level is 15."),
        ConstellationNode(6, "Loom of Fate", "The burst's final star deals 400% of ATK and resets Riftweave Array's cooldown.")
      )
    ),

    "lyra" to CharacterExtendedProfile(
      baseDef = 770,
      ascensionStatName = "HP%",
      ascensionStatValue = "+28.8%",
      affiliation = "Cherry Vale Shrine",
      birthday = "March 29",
      specialDish = "Blossom Honey Mochi",
      combatRoleSummary = "Fox-spirit songstress whose floral ballads mend allies and lull enemies into enchanted sleep.",
      talents = listOf(
        TalentInfo("Petal Volley", TalentType.NORMAL_ATTACK, "Fires up to 4 blossom arrows that scatter healing pollen on hit."),
        TalentInfo("Ballad of Renewal", TalentType.ELEMENTAL_SKILL, "Sings a soothing verse, healing all nearby party members and applying a regenerative bloom for 8s.", cooldown = "12.0s"),
        TalentInfo("Cherry Vale Reverie", TalentType.ELEMENTAL_BURST, "Performs an enchanting floral aria, charming opponents into a brief slumber while restoring heavy HP over 10s.", cooldown = "16.0s", energyCost = 70),
        TalentInfo("Foxglove Grace", TalentType.PASSIVE_1, "Healing from Ballad of Renewal is increased by 25% on allies below 40% HP."),
        TalentInfo("Blossom Chorus", TalentType.PASSIVE_2, "Allies being healed by Lyra gain +15% Dendro DMG and +10% interruption resistance."),
        TalentInfo("Garden Whisper", TalentType.PASSIVE_UTILITY, "Increases the amount of regional plants harvested by 1 when gathering.")
      ),
      constellations = listOf(
        ConstellationNode(1, "Opening Verse", "Ballad of Renewal's bloom duration increased by 4s."),
        ConstellationNode(2, "Lullaby Chord", "Charmed opponents have their DEF reduced by 20% upon waking."),
        ConstellationNode(3, "Bloom Refrain", "Increases the Level of Ballad of Renewal by 3. Maximum upgrade level is 15."),
        ConstellationNode(4, "Petal Shield", "Allies above 80% HP gain a blossom ward absorbing DMG equal to 15% of Lyra's Max HP."),
        ConstellationNode(5, "Vulpes Floris", "Increases the Level of Cherry Vale Reverie by 3. Maximum upgrade level is 15."),
        ConstellationNode(6, "Encore of Spring", "When the burst ends, revive one fallen party member to 30% HP. Can occur once every 15 minutes.")
      )
    ),

    "kael" to CharacterExtendedProfile(
      baseDef = 830,
      ascensionStatName = "CRIT DMG",
      ascensionStatValue = "+38.4%",
      affiliation = "Frostveil Order",
      birthday = "January 17",
      specialDish = "Sentinel's Ration Stew",
      combatRoleSummary = "Disciplined Cryo carry whose silver blade freezes legions mid-advance.",
      talents = listOf(
        TalentInfo("Silver Vanguard Style", TalentType.NORMAL_ATTACK, "Executes 5 precise arming-sword strikes. Charged attack lunges with a piercing frost thrust."),
        TalentInfo("Glacier Fang", TalentType.ELEMENTAL_SKILL, "Performs a rising slash that launches a shard of eternal ice, dealing Cryo DMG and slowing opponents by 30%.", cooldown = "6.5s"),
        TalentInfo("Frostveil Execution", TalentType.ELEMENTAL_BURST, "Unsheathes the full frozen arc of his blade in one devastating draw, dealing massive AoE Cryo DMG and freezing weakened foes.", cooldown = "15.0s", energyCost = 60),
        TalentInfo("Cold Discipline", TalentType.PASSIVE_1, "Kaelen's CRIT Rate increases by 12% against opponents affected by Cryo."),
        TalentInfo("Permafrost Edge", TalentType.PASSIVE_2, "Dealing CRIT DMG with Normal Attacks grants +8% ATK for 6s, stacking up to 3 times."),
        TalentInfo("Sentinel's Vigil", TalentType.PASSIVE_UTILITY, "Increases the party's cold resistance, negating Sheer Cold accumulation in frigid regions.")
      ),
      constellations = listOf(
        ConstellationNode(1, "First Frost", "Glacier Fang's slow becomes a 1.5s freeze on weaker opponents."),
        ConstellationNode(2, "Winter's Edge", "Frostveil Execution deals +40% DMG to Frozen opponents."),
        ConstellationNode(3, "Silver Oath", "Increases the Level of Glacier Fang by 3. Maximum upgrade level is 15."),
        ConstellationNode(4, "Hoarfrost Guard", "After casting the burst, gains a frost barrier absorbing DMG equal to 20% of Max HP."),
        ConstellationNode(5, "Glacies Scutum", "Increases the Level of Frostveil Execution by 3. Maximum upgrade level is 15."),
        ConstellationNode(6, "Absolute Zero Draw", "Every 4th Normal Attack performs a phantom second strike dealing 250% of ATK as Cryo DMG.")
      )
    ),

    "althea" to CharacterExtendedProfile(
      baseDef = 840,
      ascensionStatName = "HP%",
      ascensionStatValue = "+28.8%",
      affiliation = "Solar Paladin Covenant",
      birthday = "June 21",
      specialDish = "Dawnflame Skewers",
      combatRoleSummary = "Sun-forged paladin shielding allies with solar flares while searing shadows with Pyro.",
      talents = listOf(
        TalentInfo("Lance of the Dawn", TalentType.NORMAL_ATTACK, "Performs up to 5 radiant spear strikes. Charged attack hurls a miniature solar flare."),
        TalentInfo("Solar Aegis", TalentType.ELEMENTAL_SKILL, "Raises a blazing aegis that absorbs DMG scaling with Althea's Max HP and scorches attackers with Pyro counter-flames.", cooldown = "12.0s"),
        TalentInfo("Sol Invictus Radiance", TalentType.ELEMENTAL_BURST, "Ascends and crashes down a pillar of concentrated sunlight, dealing massive AoE Pyro DMG and fully restoring the party's shields.", cooldown = "18.0s", energyCost = 70),
        TalentInfo("Paladin's Warmth", TalentType.PASSIVE_1, "Shielded party members gain +15% Pyro DMG."),
        TalentInfo("Corona Guard", TalentType.PASSIVE_2, "Solar Aegis reflects 30% of absorbed DMG back as Pyro DMG."),
        TalentInfo("Path of the Sun", TalentType.PASSIVE_UTILITY, "Decreases gliding stamina consumption for party members by 20%.")
      ),
      constellations = listOf(
        ConstellationNode(1, "Morning Star", "Solar Aegis duration increased by 3s."),
        ConstellationNode(2, "Zenith Blaze", "Counter-flames also heal Althea for 8% of her Max HP."),
        ConstellationNode(3, "Radiant Discipline", "Increases the Level of Solar Aegis by 3. Maximum upgrade level is 15."),
        ConstellationNode(4, "Eclipse Ward", "When Solar Aegis breaks, it detonates for 350% of ATK as Pyro DMG."),
        ConstellationNode(5, "Sol Corona", "Increases the Level of Sol Invictus Radiance by 3. Maximum upgrade level is 15."),
        ConstellationNode(6, "Undying Sun", "While Solar Aegis holds, the active character gains +20% CRIT Rate and immunity to interruption.")
      )
    ),

    "moraxus" to CharacterExtendedProfile(
      baseDef = 875,
      ascensionStatName = "DEF%",
      ascensionStatValue = "+36.0%",
      affiliation = "Antiquity Bedrock Throne",
      birthday = "December 31",
      specialDish = "Amber-Glazed Stone Roast",
      combatRoleSummary = "Ancient Geo sovereign rearing monoliths that absorb cataclysms and crush opposition.",
      talents = listOf(
        TalentInfo("Sovereign's Grandblade", TalentType.NORMAL_ATTACK, "Swings a colossal amber claymore up to 4 times with quake-inducing force."),
        TalentInfo("Monolith Rear", TalentType.ELEMENTAL_SKILL, "Raises a towering Geo monolith that periodically resonates, dealing Geo DMG and generating a crystalline shield for the party.", cooldown = "10.0s"),
        TalentInfo("Cataclysm of Antiquity", TalentType.ELEMENTAL_BURST, "Slams the grandblade into the bedrock, erupting a field of stone spears that deal massive AoE Geo DMG and petrify struck opponents.", cooldown = "16.0s", energyCost = 60),
        TalentInfo("Bedrock Will", TalentType.PASSIVE_1, "Moraxus's DEF increases by 25% while a monolith stands on the field."),
        TalentInfo("Amber Aegis", TalentType.PASSIVE_2, "Crystallize shards picked up by the party grant +10% All Elemental RES for 10s."),
        TalentInfo("Mountain's Memory", TalentType.PASSIVE_UTILITY, "Displays the location of nearby ores and minerals on the mini-map.")
      ),
      constellations = listOf(
        ConstellationNode(1, "First Pillar", "Monolith Rear summons 1 additional monolith."),
        ConstellationNode(2, "Echoing Stone", "Monolith resonance also restores 4 Energy to the party."),
        ConstellationNode(3, "Weight of Ages", "Increases the Level of Monolith Rear by 3. Maximum upgrade level is 15."),
        ConstellationNode(4, "Petrified Dominion", "Petrified opponents take +25% DMG from all sources."),
        ConstellationNode(5, "Rupes Immortalis", "Increases the Level of Cataclysm of Antiquity by 3. Maximum upgrade level is 15."),
        ConstellationNode(6, "Throne of Eternity", "While shielded by crystalline, Moraxus's Normal Attacks deal Geo DMG equal to 120% of his DEF.")
      )
    )
  )

  private fun generateFallbackProfile(character: Character): CharacterExtendedProfile {
    val elem = character.element.displayName
    val elemDmg = "$elem DMG Bonus"
    return CharacterExtendedProfile(
      baseDef = 780,
      ascensionStatName = elemDmg,
      ascensionStatValue = "+28.8%",
      affiliation = "Teyvat Adventurers Guild",
      birthday = "June 1",
      specialDish = "Signature Specialty Delicacy",
      combatRoleSummary = "${character.role} leveraging ${elem} elemental masteries.",
      talents = listOf(
        TalentInfo(
          name = "${character.weapon.displayName} Martial Form",
          type = TalentType.NORMAL_ATTACK,
          description = "Performs up to 5 consecutive weapon strikes tailored to the ${character.weapon.displayName} discipline."
        ),
        TalentInfo(
          name = "${character.name}'s Elemental Surge",
          type = TalentType.ELEMENTAL_SKILL,
          description = "Channels pristine ${elem} energy forward, dealing AoE ${elem} DMG and applying elemental status.",
          cooldown = "8.0s"
        ),
        TalentInfo(
          name = "Grand ${character.constellation} Cataclysm",
          type = TalentType.ELEMENTAL_BURST,
          description = "Unleashes the supreme power of the ${character.constellation}, devastating adversaries with an expansive ${elem} vortex.",
          cooldown = "15.0s",
          energyCost = 60
        ),
        TalentInfo(
          name = "Ascension Insight",
          type = TalentType.PASSIVE_1,
          description = "Triggering ${elem} elemental reactions boosts party ATK by 15% for 10 seconds."
        ),
        TalentInfo(
          name = "Tactical Mastery",
          type = TalentType.PASSIVE_2,
          description = "Increases ${elem} DMG Bonus by 20% when Energy is above 50%."
        ),
        TalentInfo(
          name = "Expedition Prodigy",
          type = TalentType.PASSIVE_UTILITY,
          description = "Decreases expedition duration by 25% when dispatched in their native nation."
        )
      ),
      constellations = (1..6).map { level ->
        ConstellationNode(
          level = level,
          name = "${character.constellation} Node $level",
          description = when (level) {
            1 -> "Enhances ${character.name}'s Elemental Skill with an extra charge and +20% initial DMG."
            2 -> "Reduces opponents' ${elem} RES by 25% when struck by Elemental Burst for 10 seconds."
            3 -> "Increases the Level of Elemental Skill by 3. Maximum upgrade level is 15."
            4 -> "Restores 4 Energy to all party members whenever an elemental reaction is triggered."
            5 -> "Increases the Level of Elemental Burst by 3. Maximum upgrade level is 15."
            else -> "Ultimate unlock: Increases CRIT Rate by 15% and CRIT DMG by 40% during elemental burst."
          }
        )
      }
    )
  }
}

data class BuildRecommendation(
  val bestWeaponId: String,
  val altWeaponId: String,
  val artifactSetIds: List<String>,
  val sandsStat: String,
  val gobletStat: String,
  val circletStat: String,
)

object BuildRecommendationProvider {

  private val weaponPicks = mapOf(
    "ineffa" to ("engulfing" to "the_catch"),
    "flins" to ("homa" to "the_catch"),
    "alyosha" to ("gravestone" to "serpent_spine"),
    "varka" to ("mistsplitter" to "favonius_sword"),
    "columbina" to ("floating_dreams" to "sacrificial_fragments"),
    "durin" to ("redhorn" to "serpent_spine"),
    "nefer" to ("aqua" to "rust"),
    "jahoda" to ("kagura" to "sacrificial_fragments"),
    "lan" to ("mistsplitter" to "favonius_sword"),
    "guizhong" to ("kagura" to "sacrificial_fragments"),
    "lyra" to ("aqua" to "rust"),
    "kael" to ("hararan" to "favonius_sword"),
    "althea" to ("homa" to "the_catch"),
    "moraxus" to ("redhorn" to "serpent_spine"),
  )

  private val fallbackWeaponByType = mapOf(
    WeaponType.SWORD to ("mistsplitter" to "favonius_sword"),
    WeaponType.POLEARM to ("homa" to "the_catch"),
    WeaponType.BOW to ("aqua" to "rust"),
    WeaponType.CLAYMORE to ("gravestone" to "serpent_spine"),
    WeaponType.CATALYST to ("kagura" to "sacrificial_fragments"),
  )

  private fun artifactPicksFor(character: Character): List<String> {
    val role = character.role.lowercase()
    val elemental = when (character.element) {
      ElementType.PYRO -> "crimson_witch_of_flames"
      ElementType.CRYO -> "blizzard_strayer"
      ElementType.ELECTRO -> "thundering_fury"
      ElementType.DENDRO -> "deepwood_memories"
      ElementType.GEO -> "tenacity_of_the_millelith"
      ElementType.HYDRO -> "emblem_of_severed_fate"
      ElementType.ANEMO -> "viridescent_venerer"
      ElementType.ALL -> "gladiators_finale"
    }
    val secondary = when {
      role.contains("healer") || role.contains("shielder") || role.contains("tank") -> "tenacity_of_the_millelith"
      role.contains("buffer") || role.contains("enabler") || role.contains("applicator") -> "noblesse_oblige"
      role.contains("sub-dps") || role.contains("reactionist") -> "emblem_of_severed_fate"
      else -> "gladiators_finale"
    }
    return listOf(elemental, secondary).distinct()
  }

  private fun statPriorityFor(character: Character): Triple<String, String, String> {
    val role = character.role.lowercase()
    return when {
      role.contains("healer") -> Triple("HP%", "HP%", "Healing Bonus")
      role.contains("shielder") || role.contains("tank") -> Triple("HP% or DEF%", "HP% or DEF%", "HP% or DEF%")
      role.contains("buffer") || role.contains("enabler") || role.contains("applicator") || role.contains("reactionist") ->
        Triple("Energy Recharge", "Elemental Mastery", "CRIT Rate")
      else -> Triple("ATK%", "${character.element.displayName} DMG Bonus", "CRIT Rate / CRIT DMG")
    }
  }

  fun getFor(character: Character): BuildRecommendation {
    val (best, alt) = weaponPicks[character.id] ?: fallbackWeaponByType.getValue(character.weapon)
    val (sands, goblet, circlet) = statPriorityFor(character)
    return BuildRecommendation(
      bestWeaponId = best,
      altWeaponId = alt,
      artifactSetIds = artifactPicksFor(character),
      sandsStat = sands,
      gobletStat = goblet,
      circletStat = circlet,
    )
  }
}

// ---------------------------------------------------------------------------
// Character lore extras (nation, release, voice actors, ascension materials)
// and irminsul-style ascension / talent cost data
// ---------------------------------------------------------------------------

data class LoreExtras(
  val nation: String,
  val releaseDate: String,
  val voiceActorEn: String,
  val voiceActorJp: String,
  val localSpecialty: String,
  val bossDrop: String,
  val commonDrop: String,
  val talentBook: String,
  val talentScaling: List<String>,
)

data class AscensionPhase(
  val label: String,
  val mora: String,
  val materials: List<String>,
)

private val gemNameByElement = mapOf(
  ElementType.PYRO to "Agnidus Agate",
  ElementType.HYDRO to "Varunada Lazurite",
  ElementType.ELECTRO to "Vajrada Amethyst",
  ElementType.DENDRO to "Nagadus Emerald",
  ElementType.CRYO to "Shivada Jade",
  ElementType.GEO to "Prithiva Topaz",
  ElementType.ANEMO to "Vayuda Turquoise",
)

private val loreExtrasById = mapOf(
  "ineffa" to LoreExtras("Fontaine", "December 18, 2025 (5.8)", "Cassidy Eaves", "Aoi Kanzaki", "Lunarcrystal Filament", "Thunderclap Dynamo Core", "Clockwork Cog", "Order", listOf("5-Hit Combo: 448.2% ATK", "Barrier Absorb: 21.6% Max HP + 2,610; Arc DMG: 96.4% ATK", "Beam DMG: 672.0% ATK + Reaction Detonation: 120.0% ATK")),
  "flins" to LoreExtras("Nod-Krai", "November 4, 2026 (7.2)", "Rowan Ashford", "Kaito Ishikawa", "Specter Lantern Moth", "Nightfall Wraith Heart", "Wraith Shards", "Vagrancy", listOf("6-Hit Combo: 512.8% ATK", "Stance Strike: 288.5% ATK; Decoy DMG: 132.0% ATK", "Specter Tempest: 8 Hits x 108.4% ATK")),
  "alyosha" to LoreExtras("Snezhnaya", "October 15, 2025 (5.6)", "Marcus Hale", "Daiki Yamashita", "Frostbitten Ironrose", "Permafrost Warhorn", "Recruit's Insignia", "Conflict", listOf("4-Hit Combo: 623.5% ATK", "Cleave DMG: 342.7% ATK", "Plunge DMG: 745.0% ATK + Field DMG: 92.0% ATK/s")),
  "varka" to LoreExtras("Mondstadt", "September 10, 2025 (5.4)", "Elliot Byrne", "Tomokazu Sugita", "Windwheel Aster", "Boreas Fang", "Hilichurl Masks", "Freedom", listOf("5-Hit Combo: 486.1% ATK", "Vacuum Thrust: 364.2% ATK", "Wolf Howl: 154.0% ATK/s for 6s")),
  "columbina" to LoreExtras("Snezhnaya", "January 7, 2026 (6.0)", "Seren Valois", "Sakura Tange", "Glimmering Frostpetal", "Harbinger's Teardrop", "Fatui Insignias", "Ballad", listOf("4-Hit Combo: 298.4% ATK", "Feather Orbit: 84.2% ATK/tick; Heal: 6.2% Max HP + 720", "Domain DMG: 420.0% ATK; Burst Amp: +30%")),
  "durin" to LoreExtras("Mondstadt", "August 20, 2025 (5.3)", "Kai Drayton", "Yuki Kaji", "Dragonspine Emberbloom", "Corrupted Dragon Core", "Fatui Insignias", "Resistance", listOf("4-Hit Combo: 598.3% ATK", "Ember Slash: 318.9% ATK x3", "Dragonfire Infusion: +45% Pyro Infused DMG")),
  "nefer" to LoreExtras("Sumeru", "March 18, 2026 (6.4)", "Priya Raghavan", "Inori Minase", "Jade Canopy Bud", "Overgrown Brambleheart", "Fungal Spores", "Praxis", listOf("5-Hit Combo: 402.6% ATK", "Thorn Eruption: 176.4% ATK per mark", "Arrow Curtain: 96.8% ATK x12; EM Buff: +120")),
  "jahoda" to LoreExtras("Fontaine", "April 22, 2026 (6.5)", "Poppy Ellison", "Rie Kugimiya", "Subdetection Gear", "Prototype Turbofan", "Clockwork Cog", "Equity", listOf("4-Hit Combo: 356.8% ATK", "Orb Zap: 118.6% ATK per zap", "Detonation: 385.0% ATK per orb")),
  "lan" to LoreExtras("Liyue", "February 11, 2026 (6.2)", "Nathan Chao", "Soma Saito", "Mistveil Lotus", "Abyssal Undertow Pearl", "Whopperflower Nectar", "Gold", listOf("5-Hit Combo: 468.9% ATK", "Dash DMG: 262.4% ATK; Tide Mark: 184.0% ATK", "Waterfall: 132.5% ATK x8 waves")),
  "guizhong" to LoreExtras("Liyue", "May 27, 2026 (6.7)", "Aurelia Chen", "Kana Hanazawa", "Starlight Silk Cocoon", "Temporal Loom Spindle", "Samachurl Scrolls", "Prosperity", listOf("4-Hit Combo: 342.1% ATK", "Array Strike: 148.0% ATK; ATK SPD: +18%", "Thunder Stars: 7 x 156.0% ATK; ATK Buff: +25%")),
  "lyra" to LoreExtras("Inazuma", "June 24, 2026 (6.8)", "Hazel Mori", "Aoi Yuki", "Sakura Foxpetal", "Kitsune Spiritbell", "Spectral Husks", "Elegance", listOf("4-Hit Combo: 318.7% ATK", "Heal: 8.4% Max HP + 980; Regen: 3.2% Max HP/s", "Aria Heal: 42.0% Max HP over 10s")),
  "kael" to LoreExtras("Mondstadt", "July 15, 2026 (6.9)", "Dorian Frost", "Nobunaga Shimazaki", "Silverthorn Icecap", "Frostveil Commander's Seal", "Recruit's Insignia", "Diligence", listOf("5-Hit Combo: 524.3% ATK", "Ice Shard: 396.8% ATK; Slow: 30%", "Draw Slash: 812.0% ATK")),
  "althea" to LoreExtras("Natlan", "August 26, 2026 (7.0)", "Valeria Solano", "Rie Takahashi", "Sunscorched Marigold", "Eclipsed Corona Fragment", "Saurian Claws", "Light", listOf("5-Hit Combo: 498.6% ATK", "Aegis Absorb: 24.0% Max HP + 2,950; Counter: 88.0% ATK", "Sun Pillar: 698.0% ATK + Shield Refresh")),
  "moraxus" to LoreExtras("Liyue", "September 30, 2026 (7.1)", "Aldous Rockwell", "Tomokazu Seki", "Amberheart Geode", "Bedrock Sovereign Sigil", "Treasure Hoarder Insignias", "Glory", listOf("4-Hit Combo: 588.4% ATK", "Monolith: 268.0% ATK; Resonance: 134.0% ATK", "Stone Spears: 620.0% ATK + Petrify 4s")),
)

private val fallbackExtras = LoreExtras("Teyvat", "2026", "TBA", "TBA", "Regional Specialty", "Weekly Boss Drop", "Common Materials", "Ballad", listOf("Combo: 450.0% ATK", "Skill: 280.0% ATK", "Burst: 600.0% ATK"))

fun CharacterDetailProvider.getExtras(character: Character): LoreExtras =
  loreExtrasById[character.id] ?: fallbackExtras

fun CharacterDetailProvider.ascensionPhasesFor(character: Character): List<AscensionPhase> {
  val gem = gemNameByElement[character.element] ?: "Brilliant Diamond"
  val extras = getExtras(character)
  val t1 = extras.commonDrop
  val t2 = extras.commonDrop.replace(Regex("s$"), "") + " II"
  val t3 = extras.commonDrop.replace(Regex("s$"), "") + " III"
  return listOf(
    AscensionPhase("Ascension 1 (Lv. 20-40)", "20,000", listOf("1x $gem Sliver", "3x ${extras.localSpecialty}", "3x $t1")),
    AscensionPhase("Ascension 2 (Lv. 40-50)", "40,000", listOf("3x $gem Fragment", "2x ${extras.bossDrop}", "10x ${extras.localSpecialty}", "15x $t1")),
    AscensionPhase("Ascension 3 (Lv. 50-60)", "60,000", listOf("6x $gem Fragment", "4x ${extras.bossDrop}", "20x ${extras.localSpecialty}", "12x $t2")),
    AscensionPhase("Ascension 4 (Lv. 60-70)", "80,000", listOf("3x $gem Chunk", "8x ${extras.bossDrop}", "30x ${extras.localSpecialty}", "18x $t2")),
    AscensionPhase("Ascension 5 (Lv. 70-80)", "100,000", listOf("6x $gem Chunk", "12x ${extras.bossDrop}", "45x ${extras.localSpecialty}", "12x $t3")),
    AscensionPhase("Ascension 6 (Lv. 80-90)", "120,000", listOf("6x $gem Gemstone", "20x ${extras.bossDrop}", "60x ${extras.localSpecialty}", "24x $t3")),
  )
}

data class TalentLevelUpCost(
  val mora: String,
  val materials: List<String>,
)

fun CharacterDetailProvider.talentLevelUpCost(character: Character): TalentLevelUpCost =
  talentCostAtLevel(character, 10)

// Cumulative cost to raise one combat talent from Lv. 1 to the given level
// (canonical Genshin per-level totals; material names resolved per character).
private data class TalentCostRow(
  val mora: Long, val teach: Int, val guide: Int, val phil: Int,
  val c1: Int, val c2: Int, val c3: Int, val boss: Int, val crown: Int,
)

private val talentCostCumulative = listOf(
  TalentCostRow(0, 0, 0, 0, 0, 0, 0, 0, 0),                 // Lv. 1 (base)
  TalentCostRow(12500, 3, 0, 0, 6, 0, 0, 0, 0),
  TalentCostRow(30000, 3, 2, 0, 6, 3, 0, 0, 0),
  TalentCostRow(55000, 3, 6, 0, 6, 7, 0, 0, 0),
  TalentCostRow(85000, 3, 12, 0, 6, 13, 0, 0, 0),
  TalentCostRow(122500, 3, 21, 0, 6, 22, 0, 0, 0),
  TalentCostRow(242500, 3, 21, 4, 6, 22, 4, 1, 0),
  TalentCostRow(502500, 3, 21, 10, 6, 22, 10, 2, 0),
  TalentCostRow(952500, 3, 21, 22, 6, 22, 19, 4, 0),
  TalentCostRow(1652500, 3, 21, 38, 6, 22, 31, 6, 1),       // Lv. 10
)

fun CharacterDetailProvider.talentCostAtLevel(character: Character, level: Int): TalentLevelUpCost {
  val extras = getExtras(character)
  val row = talentCostCumulative[level.coerceIn(1, 10) - 1]
  val t2 = extras.commonDrop.replace(Regex("s$"), "") + " II"
  val t3 = extras.commonDrop.replace(Regex("s$"), "") + " III"
  val mats = mutableListOf<String>()
  if (row.teach > 0) mats += "${row.teach}x Teachings of ${extras.talentBook}"
  if (row.guide > 0) mats += "${row.guide}x Guide to ${extras.talentBook}"
  if (row.phil > 0) mats += "${row.phil}x Philosophies of ${extras.talentBook}"
  if (row.c1 > 0) mats += "${row.c1}x ${extras.commonDrop}"
  if (row.c2 > 0) mats += "${row.c2}x $t2"
  if (row.c3 > 0) mats += "${row.c3}x $t3"
  if (row.boss > 0) mats += "${row.boss}x ${extras.bossDrop}"
  if (row.crown > 0) mats += "${row.crown}x Crown of Insight"
  return TalentLevelUpCost(
    mora = String.format(java.util.Locale.US, "%,d", row.mora),
    materials = mats
  )
}
