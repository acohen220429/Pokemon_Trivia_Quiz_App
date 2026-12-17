package com.example.pokemontriviaquiz

object QuestionRepository {

    /**
     * Retrieves questions for a specific difficulty level.
     * The questions are shuffled to ensure a randomized quiz experience every session.
     */
    fun getQuestions(difficulty: String = PreferencesManager.DIFFICULTY_EASY): List<Question> {
        val targetDifficulty = when (difficulty.uppercase()) {
            PreferencesManager.DIFFICULTY_MEDIUM -> Difficulty.MEDIUM
            PreferencesManager.DIFFICULTY_HARD -> Difficulty.HARD
            else -> Difficulty.EASY
        }
        return getAllQuestions()
            .filter { it.difficulty == targetDifficulty }
            .shuffled()
    }

    fun getAllQuestions(): List<Question> {
        return listOf(
            // ==================== EASY QUESTIONS (25 Questions) ====================
            Question(
                id = 1,
                questionText = "What element type is Pikachu?",
                options = listOf("Fire", "Electric", "Water", "Grass"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 2,
                questionText = "Which Pokémon is listed as #001 in the Kanto Pokédex?",
                options = listOf("Charmander", "Squirtle", "Bulbasaur", "Pikachu"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 3,
                questionText = "Which large Pokémon is known for sleeping and blocking roads?",
                options = listOf("Snorlax", "Jigglypuff", "Slakoth", "Abra"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 4,
                questionText = "What dual typing does Charizard have in its standard form?",
                options = listOf("Fire / Dragon", "Fire / Flying", "Pure Fire", "Dragon / Flying"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 5,
                questionText = "Which Pokémon evolves into Raichu?",
                options = listOf("Pichu", "Eevee", "Pikachu", "Meowth"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 6,
                questionText = "Which type is super effective against Water-type Pokémon?",
                options = listOf("Fire", "Ground", "Grass", "Rock"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 7,
                questionText = "What dual typing does Gengar have?",
                options = listOf("Ghost / Poison", "Pure Ghost", "Dark / Ghost", "Ghost / Psychic"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 8,
                questionText = "Which Pokémon is known as the 'Evolution Pokémon' because of its many evolution forms?",
                options = listOf("Ditto", "Eevee", "Mew", "Togepi"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 9,
                questionText = "Which legendary Pokémon was created in a laboratory from cloned DNA?",
                options = listOf("Lugia", "Rayquaza", "Mewtwo", "Arceus"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 10,
                questionText = "Which Pokémon type is immune to Electric-type attacks?",
                options = listOf("Rock", "Steel", "Ground", "Grass"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 11,
                questionText = "Which Pokémon puts people to sleep with its soothing singing voice?",
                options = listOf("Clefairy", "Jigglypuff", "Psyduck", "Togepi"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 12,
                questionText = "Which Pokémon is the Fire-type starter in Generation 1 (Kanto region)?",
                options = listOf("Squirtle", "Bulbasaur", "Charmander", "Cyndaquil"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 13,
                questionText = "What type of Pokémon is Magikarp?",
                options = listOf("Water", "Normal", "Dragon", "Flying"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 14,
                questionText = "Which powerful sea serpent Pokémon does Magikarp evolve into at level 20?",
                options = listOf("Goldeen", "Gyarados", "Feebas", "Milotic"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 15,
                questionText = "What element typing does Geodude have?",
                options = listOf("Rock / Ground", "Pure Rock", "Ground / Fighting", "Steel / Rock"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 16,
                questionText = "Which legendary bird Pokémon is an Ice / Flying type?",
                options = listOf("Zapdos", "Moltres", "Articuno", "Lugia"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 17,
                questionText = "What dual typing does Bulbasaur have?",
                options = listOf("Pure Grass", "Grass / Poison", "Grass / Bug", "Grass / Ground"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 18,
                questionText = "Which starter Pokémon is the Water-type choice in the Johto region (Gen 2)?",
                options = listOf("Squirtle", "Totodile", "Mudkip", "Piplup"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 19,
                questionText = "Which Pokémon wears the skull of its deceased mother and carries a bone?",
                options = listOf("Marowak", "Cubone", "Diglett", "Machop"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 20,
                questionText = "What Evolution Stone is required to evolve Pikachu into Raichu?",
                options = listOf("Moon Stone", "Thunder Stone", "Fire Stone", "Leaf Stone"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 21,
                questionText = "Which Pokémon is famous for transforming into an exact copy of any opponent?",
                options = listOf("Mew", "Ditto", "Zoroark", "Smeargle"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 22,
                questionText = "What is the primary typing of Psyduck?",
                options = listOf("Water / Psychic", "Pure Water", "Pure Psychic", "Normal / Water"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 23,
                questionText = "Which element type is Psychic-type super effective against?",
                options = listOf("Steel", "Poison", "Dark", "Normal"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 24,
                questionText = "Which evolution of Eevee is a Water-type Pokémon?",
                options = listOf("Jolteon", "Flareon", "Vaporeon", "Espeon"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.EASY
            ),
            Question(
                id = 25,
                questionText = "Which starter Pokémon in Generation 3 (Hoenn) is a Fire-type?",
                options = listOf("Torchic", "Treecko", "Mudkip", "Cyndaquil"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY
            ),

            // ==================== MEDIUM QUESTIONS (25 Questions) ====================
            Question(
                id = 101,
                questionText = "Which item is required to evolve Slowpoke into Slowking when traded?",
                options = listOf("Water Stone", "King's Rock", "Dragon Scale", "Dusk Stone"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 102,
                questionText = "Which Pokémon is known as the 'Disaster Pokémon'?",
                options = listOf("Absol", "Lucario", "Tyranitar", "Zoroark"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 103,
                questionText = "What is the dual typing of Lucario?",
                options = listOf("Fighting / Steel", "Fighting / Normal", "Steel / Psychic", "Pure Fighting"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 104,
                questionText = "Which Pokémon is listed as #151 in the Kanto Pokédex?",
                options = listOf("Mewtwo", "Mew", "Dragonite", "Moltres"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 105,
                questionText = "What element typing does Mimikyu have?",
                options = listOf("Ghost / Fairy", "Dark / Fairy", "Ghost / Normal", "Pure Ghost"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 106,
                questionText = "Which evolution item is used to evolve Scyther into Scizor when traded?",
                options = listOf("Metal Coat", "Up-Grade", "Razor Claw", "King's Rock"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 107,
                questionText = "What dual typing does Tyranitar possess?",
                options = listOf("Rock / Dark", "Ground / Dark", "Rock / Ground", "Dragon / Dark"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 108,
                questionText = "Which ability prevents a Pokémon from flinching in battle?",
                options = listOf("Inner Focus", "Sturdy", "Levitate", "Pressure"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 109,
                questionText = "Which Pokémon is known as the 'Aura Pokémon'?",
                options = listOf("Lucario", "Riolu", "Mew", "Gallade"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 110,
                questionText = "What typing does Gardevoir have starting in Generation 6?",
                options = listOf("Psychic / Fairy", "Pure Psychic", "Psychic / Ghost", "Fairy / Normal"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 111,
                questionText = "Which Berry reduces super-effective Fire-type damage when held?",
                options = listOf("Occa Berry", "Passho Berry", "Wacan Berry", "Yache Berry"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 112,
                questionText = "Which held item doubles the Attack and Special Attack stats of Pikachu?",
                options = listOf("Light Ball", "Choice Band", "Eviolite", "Muscle Band"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 113,
                questionText = "Which Evolution Stone evolves Eevee into Leafeon starting in Generation 8?",
                options = listOf("Leaf Stone", "Sun Stone", "Moss Stone", "Plant Stone"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 114,
                questionText = "What is the primary dual typing of Rotom's Wash form?",
                options = listOf("Electric / Ghost", "Electric / Water", "Pure Water", "Water / Ghost"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 115,
                questionText = "Which legendary Pokémon is known as the 'Iron Will Pokémon'?",
                options = listOf("Terrakion", "Virizion", "Cobalion", "Keldeo"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 116,
                questionText = "What evolution stone is used to evolve Togetic into Togekiss?",
                options = listOf("Sun Stone", "Moon Stone", "Shiny Stone", "Dawn Stone"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 117,
                questionText = "Which dual typing combination does Swampert have?",
                options = listOf("Pure Water", "Water / Ground", "Water / Fighting", "Water / Ice"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 118,
                questionText = "What is the signature ghost-type move of Decidueye?",
                options = listOf("Spirit Shackles", "Leaf Blade", "Shadow Sneak", "Arrow Shot"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 119,
                questionText = "Which element type is completely immune to the Poison status condition?",
                options = listOf("Steel", "Fire", "Rock", "Ground"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 120,
                questionText = "Which legendary Pokémon is known as the 'Guardian of the Seas'?",
                options = listOf("Kyogre", "Lugia", "Manaphy", "Suicune"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 121,
                questionText = "What typing does the Royal Sword Pokémon, Aegislash, possess?",
                options = listOf("Steel / Ghost", "Steel / Dark", "Pure Steel", "Ghost / Fighting"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 122,
                questionText = "Which Pokémon evolves directly into Dragonite at level 55?",
                options = listOf("Dratini", "Dragonair", "Bagon", "Shelgon"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 123,
                questionText = "Which status condition reduces a Pokémon's physical Attack stat by 50% in battle?",
                options = listOf("Paralysis", "Burn", "Poison", "Sleep"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 124,
                questionText = "What type is the pseudo-legendary Pokémon Garchomp?",
                options = listOf("Dragon / Ground", "Dragon / Flying", "Ground / Rock", "Pure Dragon"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),
            Question(
                id = 125,
                questionText = "Which item boosts Defense and Sp. Def by 50% when held by a non-fully evolved Pokémon?",
                options = listOf("Eviolite", "Leftovers", "Assault Vest", "Heavy-Duty Boots"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM
            ),

            // ==================== HARD QUESTIONS (25 Questions) ====================
            Question(
                id = 201,
                questionText = "What is the base Speed stat of Ninjask?",
                options = listOf("140", "160", "180", "150"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 202,
                questionText = "Which tropical region is Pokémon Sun and Moon set in?",
                options = listOf("Hoenn", "Sinnoh", "Alola", "Kalos"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 203,
                questionText = "Which ability doubles a Pokémon's Speed stat during rain weather?",
                options = listOf("Drizzle", "Swift Swim", "Rain Dish", "Hydration"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 204,
                questionText = "Which legendary Pokémon introduced in Gen 4 has Ghost / Dragon typing?",
                options = listOf("Dialga", "Palkia", "Giratina", "Darkrai"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 205,
                questionText = "Which item increases the power of Super Effective moves by 20%?",
                options = listOf("Life Orb", "Choice Band", "Expert Belt", "Muscle Band"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 206,
                questionText = "What is the exact weight of Cosmoem despite its tiny 0.1m size?",
                options = listOf("999.9 kg", "500.0 kg", "100.0 kg", "750.5 kg"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 207,
                questionText = "What is the Hidden Ability of Greninja that changes its typing to match used moves?",
                options = listOf("Torrent", "Battle Bond", "Protean", "Libero"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 208,
                questionText = "What Pokédex entry number is assigned to the Alpha Pokémon, Arceus, in the National Pokédex?",
                options = listOf("#493", "#490", "#500", "#487"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 209,
                questionText = "Which Pokémon holds the joint-highest Base Defense stat (230) alongside Steelix?",
                options = listOf("Aggron", "Shuckle", "Cloyster", "Regirock"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 210,
                questionText = "Which move has 100% accuracy and a 30% chance to burn the target?",
                options = listOf("Flamethrower", "Scald", "Fire Blast", "Will-O-Wisp"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 211,
                questionText = "Which Berry halves incoming super-effective Ice-type damage when held?",
                options = listOf("Yache Berry", "Occa Berry", "Passho Berry", "Babiri Berry"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 212,
                questionText = "What dual typing is the unique move 'Flying Press' treated as during damage calculation?",
                options = listOf("Fighting and Flying", "Pure Fighting", "Pure Flying", "Normal and Flying"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 213,
                questionText = "Which ability prevents all status conditions on the user during harsh sunlight?",
                options = listOf("Solar Power", "Chlorophyll", "Leaf Guard", "Drought"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 214,
                questionText = "What is the base power of the ground-type move Earthquake?",
                options = listOf("90", "100", "110", "120"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 215,
                questionText = "Which Pokémon is the only one capable of learning the move 'Chatter'?",
                options = listOf("Chatot", "Murkrow", "Pidgeot", "Squawkabilly"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 216,
                questionText = "What held item prevents a Pokémon from taking damage from entry hazards like Stealth Rock?",
                options = listOf("Air Balloon", "Safety Goggles", "Heavy-Duty Boots", "Clear Amulet"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 217,
                questionText = "What is the trigger requirement to activate the ability 'Moxie'?",
                options = listOf("Taking damage", "Knocking out a Pokémon", "Switching into battle", "Entering low HP"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 218,
                questionText = "Which weather condition prevents all active Pokémon from becoming Frozen?",
                options = listOf("Rain", "Harsh Sunlight", "Sandstorm", "Snow"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 219,
                questionText = "Which dual typing combination had NO weaknesses prior to the Gen 6 Fairy type introduction?",
                options = listOf("Dark / Ghost", "Dragon / Ground", "Normal / Ghost", "Steel / Fairy"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 220,
                questionText = "What Base Stat Total (BST) do standard pseudo-legendary Pokémon (like Dragonite) possess?",
                options = listOf("580", "600", "680", "720"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 221,
                questionText = "Which held item boosts Special Defense by 50% but prevents the user from using status moves?",
                options = listOf("Choice Specs", "Eviolite", "Assault Vest", "Focus Band"),
                correctAnswerIndex = 2,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 222,
                questionText = "What is the base accuracy percentage of the powerful fighting-type move 'Focus Blast'?",
                options = listOf("70%", "80%", "85%", "60%"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 223,
                questionText = "Which electric-type move allows the user to inflict damage and immediately switch out?",
                options = listOf("U-turn", "Volt Switch", "Flip Turn", "Parting Shot"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 224,
                questionText = "What is the signature ability of Mimikyu that protects it from the first damaging hit?",
                options = listOf("Fluffy", "Disguise", "Sturdy", "Illusion"),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD
            ),
            Question(
                id = 225,
                questionText = "Which Ultra Beast Pokémon has the Code Name UB-01 Symbiont?",
                options = listOf("Nihilego", "Buzzwole", "Pheromosa", "Xurkitree"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD
            )
        )
    }
}
