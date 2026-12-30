# 1.2
**Requires Tridot 1.1.9**

## Valoria (1.21.1 & 1.20.1)
# **Added**
- Added Bloom layer to Wicked Scorpion glowing eyes
- Added Bloom layer to Troll & Corrupted Troll glowing eyes
- Added Bloom layer to Pixies
- Added Bloom layer to Devils
- Added Bloom layer to Magmatic Golem
- Added Bloom layer to Nature Golem
- Added Bloom layer to River Golem
- Added Bloom layer to Haunted Merchant
- Added Crypt Lantern Recipe
- Added Wicked Tombstone Pillar Recipe
- Added Spawn Eggs creative tab
- Added Void Taint Lantern recipe
- Added Abyssal Lantern recipe
- Added Valoria Canyons/Rifts generation
- Added Soul Catcher Enchantment
- Added Ghostbuster advancement
- Added Depth Heart
- Added Medicated Depth Heart
- Added Nihility Heart
- Added Medicated Nihility Heart
- Added Elemental Heart
- Added Abyssal Core Lantern
- Added Polished Ambane Stone Wall
- Added Polished Limestone Wall
- Added Cleansing Anchor
- Added Smelting recipe for Pearlium
- Added Alloy of the Void advancement
- Added Hazmat advancement
- Added World Purifier advancement
- Added Void Traveler advancement
- Added Heart of Abyss advancement
- Added Elementalist advancement
- Added Prismatic Barrier advancement
- Added Avatar advancement
- Added Rift Traveler advancement
- Added Forged advancement
- Added Paladin advancement
- Added Magmatic Forgery advancement
- Added Key-chain advancement
- Added Heart of Depths advancement
- Added Brewery advancement
- Added Prospector advancement
- Added Archaeologist advancement
- Added Samurai advancement
- Added Fallen? You sure? advancement
- Added Miss-click advancement
- Added Cleanse advancement
- Added Goblin Spawnable tag
- Added Troll Spawnable tag
- Added Sorcerer Spawnable tag
- Added Warmonger
- Added Warmonger Spawn Egg
- Added Warper
- Added Warper Spawn Egg
- Added Corrupted Gar (`valoria:corrupted_gar`), a predatory Valoria fish that hunts other fish, featuring 5 glowing pattern variants × 16 colors (80 variations) and spawning in `ocean_wastes`, `river`, `coast`, and `void_shore`
- Added Bucket of Corrupted Gar (`valoria:corrupted_gar_bucket`), preserving pattern and color variants
- Added Corrupted gar food items
- Added Leather scavenger armor
- Added Iron scavenger armor
- Added Golden scavenger armor
- Added Diamond scavenger armor
- Added Netherite scavenger armor
- Added Scavenger taming & riding (2 players, can float)
- Added Ash lantern
- Added Imps
- Added 2 new Valoria music tracks (`Hope` and `Humming`)

# **Changed**
- Aloe plants now drop aloe pieces, this will be changed in future
- Nerfed Dryador Movement speed...
- Removed Damage indicators, all have been moved into separate **Indicate** mod
- Restored old damage display on Mannequin
- Improved Devil textures and fixed a bug 
- Improved Valoria generation now it should be more differ from Overworld that it was based on
- Improved Valoria Tree generation
- Improved Soul Collection particles inspired by the Sift dimension
- Changed rarities of Elemental Hearts to fit other Elemental items
- Removed Pixie pet from the game, probably pet system will be deleted entirely as it does not have any reason to exist currently
  - It was planned as patreon & partially free feature, but i don't have enough time to implement it correctly and priorities was shifed
- Simplified Clarity Vial recipe
- Simplified Cleansing Flask recipe
- Simplified Respirator recipe
- Simplified Healing Vial recipe
- Simplified Healing Flask recipe
- Simplified Healing Elixir recipe
- Replaced Blackstone in Valoria with Ambane Stone
- Reworked Golem cores to act more like a attacking accessory rather than a copy of elemental hearts
- Reworked Void Crystal
- Updated Elemental charm and Elemental Hearts
- Split Fortress progression into Heart of the Fortress (finding Valoria Fortress under The Forgotten Lands), Key-chain, and Obelisk (defeating Wicked Crystal)
- Grouped Heart of Harmony, Heart of Flames, and Heart of Depths directly under Colorful Crystal
- Improved animations of Scavenger // Thanks to Kerdo I had to rewrite this to GeckoLib >:c
- Changed Scavenger baby size from 0.7f → 0.5f
- Updated Spawn Egg colors to better match entity textures and improve visual distinction (`Magmatic Golem`, `Scorcher`, `Scorchling`, `Scavenger`, `Wicked Scorpion`, `Swamp Wanderer`, `Draugr`, `Troll`, `Maggot`)
- Increased Goblin strong-player avoidance damage threshold to `8.0`
- Improved texture of Scavenger
- Buffed Devils, changed health from 35 to 40
- Nerfed Firron movement speed
- Buffed Firron health from 1250 to 1500
- Adjusted Scourge hitbox
- Updated GeckoLib version and min required version since it's way better
- Assigned Valoria music tracks (`Hope`, `Humming`, `Arriving`, `Rising`) across the remaining Valoria biomes (`ocean_wastes`, `river`, `coast`, `void_shore`, `void_barren`, `void_desert`, `void_hills`, `void_peaks`), replacing vanilla music placeholders
- Mossy tombstone blocks will appear in the Crypts
- 
# **Fixed**
- Fixed Nether plants can be set on fire
- Fixed Item icon of Crypt lantern
- Fixed Scourge can be spawned as a jockey riding a Chicken
- Fixed Scourge crashing the game when damaged
- Fixed Double Nether Plants generation
- Fixed Packet hack in Firron Triple Sweep Attack
- Fixed Corrupted Well generation
- Fixed Blood Vine item model
- Fixed Suspicious Tombstone item model
- Fixed Void Roots item model
- Fixed Reinforced Meat Pillar model
- Fixed Button item models
- Fixed Void Sandstone model
- Fixed Void Cut Sandstone model
- Fixed Void Chiseled Sandstone model
- Fixed missing Valoria biomes in worldgen biome tags so ores, structures, and small ruins generate across the dimension
- Fixed possible issues with NPC targeting King Crab because of is Enemy check
- Fixed possible issues with NPC targeting Elemental Golems because of is Enemy check
- Fixed Goblins, Trolls and Sorcerers were able to spawn in no entity spawn biomes such as Mushroom islands
- Fixed Draugrs interrupting bow/melee attacks due to stroll and look goal priorities overriding combat goals
- Fixed multiple mobs (`Goblin`, `Corrupted`, `Troll`, `Haunted Merchant`, `King Crab`, `Wicked Scorpion`, `Devil`, `Scavenger`) losing target focus
- Fixed summon minions (`Crystal`, `Flesh Sentinel`, `Undead`) having `FollowOwnerGoal` registered in `targetSelector` instead of `goalSelector`
- Fixed Laser projectile losing its damage value on chunk unload or world reload
- Fixed Spell projectile losing its ignite state, fire duration, and client-synced color on chunk unload or world reload
- Fixed Hammer texture preventing mipmap generation
- Fixed Valoria plants dropping unconditionally without Shears or Silk Touch

# 1.1.3
**Requires Tridot 1.1.3 - 1.1.5**

## Valoria (1.21.1 & 1.20.1)
# **Added**
- Added `INSTAKILL` Max Nihility action that kills player bypassing invulnerability
- Added Codex hints for Elemental Cores (`Nature Core`, `Aquarius Core`, `Infernal Core`, `Void Core`)

# **Changed** 
- Decreased Sorcerer projectile velocity and damage from 6 to 3, by watching `devankaw` (https://youtu.be/JUHHETLOWuw) let's play i thought that they're a bit overpowered
- `KILL` Max Nihility action now casts a Nihility damage in value of `Float.MAX_VALUE` this should give player a chance to survive using Totem of Undying or other items that prevents death 
- Changed Pearlium Codex entry unlock item from `Pearlium Ingot` to `Oceanic Pearl`
- Improved Codex sidebar hierarchy readability with depth-based background shading and lighter hover highlight
- Clarified Codex hint descriptions for `Pyratite`, `Ancient Metals`, `Troll`, `Corrupted`, and `Draugr`
- Rebalanced random Codex page (`valoria:page`) drops: excluded boss & Fortress spoilers (`Necromancer`, `Dryador`, `Firron`, `Wicked Crystal`, `Void Fortress`) and added gems (`Amber`, `Amethyst`, `Sapphire`, `Ruby`), `Pearlium`, and `Ancient Metals`
- Updated `The End` Codex pages across all localizations with current development status

# **Fixed**
- Fixed Entity Rendering registry crash (Thread-safe)
- Fixed Item Property registry crash (Thread-safe)
- Fixed Nihility tick on player death
- Fixed Codex Button mouse input & hovering
- Fixed Codex tooltip was rendered underneath Codex frames
- Fixed missing Codex hint bindings for `Jade`, `Pearlium`, and `Colossi Remains`
- Codex optimization

# 1.1.2
**Requires Tridot 1.1.3 - 1.1.5**

## Tridot (1.21.1 & 1.20.1)
# **Fixed**
- Fixed projectile trails position mismatch
- Removed Text Color Allocation

## Valoria (1.21.1 & 1.20.1)
# **Added**
- Added Samurai Toolset:
  - Samurai Pickaxe, Samurai Axe, Samurai Shovel, and Samurai Hoe (crafted on the Heavy Workbench using Ancient Ingots)
  - Samurai Multi-Tool (shapeless recipe combining all 4 samurai tools)
- Added Oceanic Pearl (`valoria:oceanic_pearl`): dropped by underwater Pearlium Ore and found in submerged ruins, shipwrecks, and buried treasure chests
- Added Alchemy recipe for Pearlium Ingot (Alchemy Station Tier 1): transmutes Oceanic Pearl + Copper Ingot + Gold Ingot + Oceanic Shell into 2 Pearlium Ingots
- Added Alchemy recipes for Potions:
  - **Tier 1**: Water Breathing ×3 (8:00; Oceanic Pearls, Kelp, Turtle Scute) and Night Vision ×3 (8:00; Overworld route with 6 Amethyst Shards + 3 Glow Ink Sacs, or cheaper Valoria route with Amethyst Shard + Glow Violet Sprout)
  - **Tier 2**: Fire Resistance (8:00; 1x with Magma Blocks + 3 Infernal Stones + Infernal Core, or 4x batch with Devil Heart + Infernal Stone + 2 Infernal Cores), Aloe Potion ×3 (Aloe Pieces, Nature Gifts, Nature Core), Regeneration ×4 batch (Harmony Heart, Nature Gifts, 2 Nature Cores), Haste (2:00; Runic Dust, Amber Gems, Cobalt Ingot, Magma Cream), and Dolphin's Grace (40s; 18 Oceanic Pearls, 10 Oceanic Shells, Kelp, 2 Aquarius Cores)
  - **Tier 3**: Nihility Protection I (2:00; Cleansing Vial, Nihility Shards, Abyssal Glowfern, Void Core)
- Added Pearlium Shovel, Pearlium Hoe, and Pearlium Multi-Tool
- Built-in Aqua Affinity: Pearlium tools (Sword, Pickaxe, Axe, Shovel, Hoe, Multi-Tool) and Depth armor now negate both the 5x underwater mining penalty and the floating/swimming penalty
- Added crafting recipe for Aquarius Upgrade Smithing Template (Pearlium Ingot, Aquarius Ingots, Oceanic Shells) and its duplication recipe

# **Changed** 
- Pearlium Ore now drops Oceanic Pearls (2–5, scales with Fortune) instead of raw metal ingots
- Changed Cobalt ore generation, made it way much more rare
- Changed Cobalt ore generation type, now it's triangled, Best height for mining -32.
- Improved ocean Crystal Disks (`crystal_disk`) and Pearlium Ore spawning: Crystal Disks now generate more frequently
- Reworked Pearlium Tier: increased durability (750), damage (2.5), and enchantability (18) to serve as a high-enchantability oceanic exploration set
- Rebalanced Tool & Armor Tiers progression:
  - Rebalanced Cobalt Tier: adjusted mining speed (8.25) and damage (3.0) to sit properly between Diamond (8.0) and Netherite (9.0)
  - Upgraded Samurai Tier to Level 3 (Diamond level) with increased durability (1750) and normalized mining speed (7.0)
  - Rebalanced high-end and late-game tool mining speeds across the board to prevent game-breaking instant breaking (Ethereal: 8.5, Black Gold: 6.0, Blaze Reap: 10.0, Nature: 8.5, Depth/Aquarius: 8.5, Infernal: 10.0, Jade: 11.0, Spider: 11.0, Pyratite: 12.0, Blood: 13.0, Void/Nihility: 14.0, Phantom: 15.0)
  - Increased durability for Blaze Reap (2000), Spider (3252), and Blood (3631) tiers
  - Standardized durability across decorative event tiers (Holiday, Halloween, Lunar: 1250)
  - Reworked Valoria ore mining tier requirements: Jade Ore, Picrite Jade Ore, Wicked Amethyst Ore, and Infernal Blocks now require Tier 4 (Netherite/Infernal), while Pyratite Ore, Block, and Crystal require Tier 5 (Jade+)
- Rebalanced Ancient Shard sources: increased drop in Crypt chests to 2–6, Necromancer Crypt to 4–10 (weight 10), and buffed Archaeology (Crypt & Desert) to 2–8 (weight 7) as the primary source
- Significantly improved world generation speed across Valoria underground biomes by optimizing custom ore replacement rules (migrated from blockstate matching to direct block matching)
- Cleaned up obsolete static worldgen files and legacy data files
- Updated textures for Samurai Katana

# **Fixed**
- Fixed Jade Ore failing to generate in Picrite
- Fixed Pearlium Ore failing to generate: restored target biomes to `#minecraft:is_ocean` (was erroneously targeting Valoria biomes)
- Fixed Infernal and Netherite items (weapons, tools, Curios accessories, blocks, and materials) burning in fire and lava by adding `.fireResistant()` to their item properties
- Fixed `NEEDS_NATURE_TOOL` pointing to `needs_pearlium_tool`, synchronized `SortedTier` block tag order with `ItemTierRegistry` harvest levels, and fixed `ethereal_multi_tool` using `COBALT` tier instead of `ETHEREAL`

## 1.21.1 Specific
# **Added**
- Added custom Map icons

# 1.1.1.1
**Requires Tridot 1.1.3**

# **Fixed**

## Valoria (1.21.1 & 1.20.1)
- Fixed JEI Crusher packet handling if JEI wasn't installed [#87]

---

## 1.21.1 Specific
# **Fixed**
- Fixed StackOverflow when Poison effect was applied to Shadewood spider [#88]

# 1.1.1
**Requires Tridot 1.1.3**

# **Fixed**

### Tridot API
- Changed all the effects list to EffectAppliers this should reduce allocations
- Fixed Client Bossbar list cleanup
- Fixed Armor HUD rendering with multiple rows of hearts, and both of Armor HUD's is being rendered now
- Optimized RayCast with pooling and mutable vectors
- Allocation reduce in rendering and other things this should improve Min FPS stability (That means GC stutters reduce) and memory usage significantly especially on Low-end devices (Tested with 4 GB ram)
- Fixed possible NPE's inside DotStyle this should resolve issues with LootBeams and ItemBorders installed
- General API cleanup

## Valoria (1.21.1 & 1.20.1)
- Fixed Rift Ring ignoring item cd
- Added Void Slate Recipes
- Improved Heavy Anvil
- Added Heavy Anvil recipe to crush gems into Runic Dust
- Restored Stone Geode and Dirt Geode drops from Ephemarite (fixes missing geode drops after datagen transition)
- Restored missing drops corrupted during datagen transition:
  - Crystals in Geodes (Amber, Amethyst, Ruby, Sapphire, Pyratite): now drop gems/pyratite normally, or crystal block with Silk Touch (was dropping crystal block only)
  - Multi-count Ores (Jade Ore, Picrite Jade Ore, Pearlium Ore, Wicked Amethyst Ore, Dormant Crystals): restored 2-5/1-3 drops and Fortune scaling (Dormant Crystals now drop Uncharged Shards!)
  - Flesh Remains: restored 2-5 Remains drop with Fortune scaling
  - Aloe Small: restored Aloe Piece drop (drops Aloe Small block only when sheared)
  - Eye Blocks (Eye Flesh, Eye Meat, Eye Stone): restored Eye Chunk drops (Silk Touch drops block)
  - Removed stale generated pot loot tables shadowing dungeon pots and fixed empty/air drops for Shade Branch and Violet Sprout
- Added dungeon loot for necklaces: Golden & Netherite Rogue Necklaces in Bastions, Iron Rogue Necklace in Pillager Outposts & Mineshafts, Iron Armor Necklace in Dungeons, Iron Wealth Necklace in Desert Pyramids
- Added smithing upgrade recipes for Netherite Rogue Necklace and Netherite Armor Necklace
- Fixed typo in Crimtane Axe recipe and added missing Crimtane Shovel recipe (Crimtane Multi-Tool is now craftable)
- Reworked Rune of Curses now its should be more usable

---

## 1.21.1 Specific
# **Fixed**
- Fixed projectile damage attribute loading on ranged weapons
- Data cleanup for NeoForge 1.21.1
- Fixed Heavy Anvil overlay rendering

# 1.1.0.7
**Requires Tridot 1.0.177**

# **Fixed**

### 1.21
- Fixed Custom Arrow pickup loot [#86]
- Fixed Particle rendering
- Fixed Custom Recipe loading
- Fixed Server loading, was caused by old metadata inside Tridot
- Fixed Dryador attack, now Player will be stunned correctly
- Fixed Tridot packet handling
- Fixed some of datagen issues
- Fixed Spectral Blade attack speed

### 1.20.1
- Fixed Particle rendering
- Fixed Dryador attack, now Player will be stunned correctly
- Fixed some of datagen issues
- Fixed Spectral Blade attack speed

# 1.1.0.6
**Requires Tridot 1.0.175**

# **Added**
- Added `#valoria:hammers` tag
- Added Hammers to `#forge:tools` tag
- Added Hammers to `#minecraft:tools` tag

# **Fixed**
- Fixed incorrect model rotation for Quantum Reaper
- Fixed incorrect model rotation for Corpsecleaver
- Fixed incorrect model rotation for Silken Blade
- Fixed incorrect model for Silken Kunai
- Fixed incorrect model for Samurai Kunai and Poisoned Samurai Kunai
- Fixed incorrect model for Bone Shuriken
- Fixed incorrect model for Crystal Shard
- Fixed incorrect model for Prospectors Pick
- Fixed incorrect Item Tab for Hammers

# 1.1.0.5
**Requires Tridot 1.0.174**

# **Changed**
- Resprited Suspicious tombstone
- Decreased Suspicious tombstone chance

# **Fixed**
- Fixed Suspicious Ice generation
- Fixed Suspicious Ice Blockstate
- Fixed Suspicious Tombstone Blockstate
- Fixed Bow incorrect draw time
- Fixed Vanilla archaeology loot was generated inside Crypt in some of sus blocks

# 1.1.0.4.1
**Requires Tridot 1.0.174**

# **Fixed**
- Fixed Mod loading, now refmap SHOULD be applied 

# 1.1.0.4
**Requires Tridot 1.0.174**

# **Fixed**
- Fixed Server crash on API side
- Fixed Pot Generation

# 1.1.0.3

# **Fixed**
- Fixed Very rare server crashing related to Screenshake
- Fixed Pillar rotations
- Fixed Jewelry Bag, now it's works as intended
- Fixed Jade recipes duplication
- Fixed Tall nether plants placement (backport from 1.21)

# 1.1.0.1

# **Fixed**
- Fixed Server crashing

# 1.1.0

# **Added**
- Added Invulnerability frames to Katana dash
- Added 4 tiers of Hammers: Bronze, Black Gold, Infernal, and Void
- Added unique leap and ground smash ability for Hammers with custom animated expanding shockwave particle
- Added 5 specialized enchantments for Hammers:
  - **Shock Absorption**: mitigates fall damage during hammer smash (up to 100% on level III)
  - **Concussion**: stuns and staggers targets in the impact radius for 0.2s - 0.8s
  - **Repulsion**: launches enemies far away and upward from the epicenter of the smash
  - **Collapse**: inverts knockback to pull enemies towards the player and slows them for 2s
  - **Sundering**: shatters enemy armor upon impact for 5s
- Added **Sundered** status effect (reduces armor rating, dynamically supporting percentage-based armor)
- Added 4 tiers of Heavy Anvils (Bronze, Black Gold, Infernal, Void) with an interactive forging minigame, dynamic sweet-spot, instability meter, and 3D item rendering on the anvil
- Added **Rift Ring** accessory with custom Rift shaders and mechanics
- Added `Rings` and `Necklaces` pages to the `Jewelry` section of the Codex, and connected them directly to the gem pages using the new grey dashed `linkTo` lines
- Added `addRecipe(ResourceLocation loc)` method to `GeneralPage` for precise control over which specific recipe is displayed in the Codex
- Added Codex pages for all gems (Amber, Amethyst, Sapphire, Ruby) that unlock automatically upon obtaining them for the first time, detailing their spawn locations and uses
- Added Heavy Workbench recipe to craft an Amethyst Gem from 4 Wicked Amethysts
- Added a new Codex page about the Nihility (Void) effect, which automatically unlocks with a warning tooltip when a player takes critical void damage
- Added new models and visual states for looted Sarcophagus
- Added magical sparkle particles to opened but unlooted Sarcophagus
- Added Server Config option `enableFirstJoinReward` to toggle the Starter Bundle reward on first world join
- Added `valoria:first_join_reward` LootCondition to support data-driven toggling of the Starter Bundle reward

# **Fixed**
- Fixed Valoria portal frame duping
- Fixed Water Bubble can stun King Crab
- Fixed Multiblock LootTable 
- Fixed Swamp Wanderer possible but rare possibility to crash the game
- Fixed Magmatic generation
- Fixed Fortress generation
- Fixed Sarcophagus loot duping
- Fixed Incorrect model generation for Tiered accessories
- Fixed Alchemy Station (Tier 1) wasn't added to mineable with axe tag
- Fixed Layering issues inside Codex
- Fixed multiblock blocks (like Sarcophagus and tall plants) dropping items when broken in Creative mode
- Fixed Crypt structure generating one block too low and occasionally eating large chunks of surface terrain
- Fixed Abilities sound mismatching

# **Changed**
- Moved Sarcophagus mob equipment and Halloween logic from hardcode to `sarcophagus_gear.json` loot table
- Refactored entity spawning and gear distribution logic using data-driven LootTables
- Increased the Sarcophagus open sound volume
- Optimized Sarcophagus logic to only process on the server side
- Moved Curio Curses effects from hardcode to `valoria:curses` tag to allow data-driven configuration
- Moved PotBlock mob spawning from hardcode (Silverfish) to `valoria:pot_spawns` entity type tag
- Changed several drops to be guaranteed (Nihility shard for Corrupted Troll & Wicked Scorpion, Pain crystal for Corrupted, Oceanic Shell for King Crab)
- Reduced Dryador movement speed
- Removed annoying banners from Codex, replaced with 2 small buttons near home button

# 1.0.4.2

# **Fixed**
- Fixed crash related to Swamp wanderer spawning
- Fixed multiblock blocks (like Sarcophagus and tall plants) dropping items when broken in Creative mode
- Fixed Crypt structure generating one block too low and occasionally eating large chunks of surface terrain

# **Changed**
- Added tags to most of Valoria materials

# 1.0.4.1

# **Added**
- Added Heavy Workbench recipes for Crimtane Tools and Armor
- Added Heavy Workbench recipes for Pyratite Armor
- Added Bows and Crossbows to Forge and Tridot tags
- Added Pyratite Plate item
- Added recipes for elemental bows and crossbows to the Heavy Workbench
- Added upgrade recipes for elemental shields to the Manipulator
- Added visual tooltips and on-hit effects for custom arrows (Nature, Aquarius, Infernal, Wicked, Pyratite, Soul)
- Added Jade bow and Jade crossbow recipes
- Added Bronze shield recipe
- Added Nature shield recipe
- Added Aquarius shield recipe
- Added Infernal shield recipe
- Added Void shield recipe
- Added Crimtane shield recipe
- Added Spider shield recipe
- Added Keybinds to Curio accessories and Curio 

# **Fixed**
- Fixed Cattail model, datagen generated wrong one
- Fixed Jade bow and Jade crossbow data tags
- Fixed some of the shields had misplaced placement in hands
- Fixed Pixie spawn egg texture

# **Changed**
- Updated and tweaked models for curved shields (Pyratite, Spider, Void, and basic Curved Shield)
- Adjusted Shadewood Spider and King Crab loot tables (better drop chances and Looting scaling)
- Changed Spider Helmet recipe
- Changed Spider Chestplate recipe
- Changed Spider Leggings recipe
- Changed Spider Boots recipe
- Changed Shadewood drops
- King Crabs are neutral now
- Resorted Heavy Workbench and Alchemy recipes

# 1.0.4

# **Added**
- Added Rot immune tag
- Added Sun, Moon, and Celestial necklaces
- Added Small block icon to Boss Summonable items to show an actual block where it needs to be used
- Added additional tooltip line to Gunpowder charge describing its use
- Added Wicked Shield to Wicked Crystal LootTable
- Added another init layer to Alchemy Station and Heavy Workbench just to be sure everything inits
- Added Draugr Shield to Draugr LootTable
- Added Desert Pot
- Added Cave Pot
- Added Deepslate Pot
- Added Moon Necklace
- Added Sun Necklace
- Added Celestial Necklace
- Added ServerConfig values to edit Pot spawn chances and tries per chunk
- Added 2 new advancements that will describe damage scaling
- Added Stone Crusher JEI
- Added Firron LootTable to JER Compat (i hope it will reduce amount of question related to Valoria portal shards)

# **Fixed**
- Fixed Possible issues with Bandages
- Fixed Glove rendering to cache Model on Layer creation this will significantly improve optimization
- Fixed Glove rendering to use Forge Event instead of a mixin and copy Arm rotations properly to increase compatibility with other mods (Tested with TACZ)
- Fixed Alchemy Stations breaking process
- Fixed Alchemy Stations wrong particles
- Fixed Wrong BlockState key for Heavy Workbench preventing from Loot drop
- Fixed Incorrect sound for Tombstone Spikes Trap
- Fixed Knockback resistance values for Necklaces
- Fixed Thread locking due to incorrect Nihility math calculations
- Fixed Damage reduction formula in Shields
- Fixed Rare crash while displaying damage text
- Fixed Nihility decaying too fast
- Fixed Multiple same enchantment can be applied to the same item on Enchantment table
- Fixed Fortress chest loot
- Fixed Alchemy Station and Heavy Workbench recipe loading
- Fixed Apotheosis & other mods that applies modifiers to items missing tooltip lines
- Fixed Adhesive bandage missing curio tags
- Fixed rare crash caused by missing type of Maggot entity
- Fixed Meat cutter was healing without depending on blocked damage
- Fixed Murasama description
- Fixed Rune of Cold description
- Fixed Nihility Overlay rendering when no nihility was present
- Fixed SoundEvent bug when CooldownNotify items wasn't playing sound on Cooldown end (Katanas, Scythes...)
- Fixed Shade blossom aging
- Fixed Necromancer healing math on Knockback spell
- Fixed Firron Rushing
- Fixed Firron stun animation
- Fixed Scythe radius attribute for elemental scythes
- Fixed Memory leaks
- Fixed Capability syncs

# **Changed**
- Updated and improved tooltips for Eye, Sun, Moon, and Celestial necklaces
- Converted project to Data Gen, cleaned up some trash files
- Nerfer Overdrive enchantment (Max: 30% -> 10%)
- Reworked Shields
- Reworked Pot LootTables
- Reworked Eye Necklace
- Reworked Keg for better understanding
- Changed Healing flask recipe
- Slightly Increased Ent spawn
- Slightly Decreased Nature Golem spawn
- Mob balance changes
- Mob spawnrate changes
- Increased Ancient shard generation chances
- Increased Nature Gift drop from Nature Golems
- Increased Oceanic shell drop from River Golems
- Updated Chinese Translation
- Optimized Curse runes
- Optimized Pot generation
- Improved (Reworked) Russian translation by Kerdo
- Improved and Updated Ukrainian locale
- Improved Boss Summonable, now it's a proper area rendering
- Improved Nihility Monitor tooltip description so it will be less confusing
- Improved Crossbow description
- Improved Dash Visual
- Removed Blaze Powder from Long Pot
- Removed netherite scrap drop from Decorated Crypt Pot

# 1.0.3.2

# **Added** 
- Added missing translations
- Added Patreon button to Codex

# **Fixed**
- Fixed missing SoundEvent - valoria:sounds/ambient/valoria/forest/addition1.ogg
- Fixed fetching patrons from Dev branch, was a test.
- Fixed Firron Rendering inside Trophy and Codex

# **Changed**
- Improved Codex progression button
- Decreased rotation speed of Boss inside Boss trophy item

# 1.0.3.1

# **Fixed**
- Fixed server crash
- Fixed pages tag
- Fixed Wicked Crystal LootTable

# 1.0.3

# **Added**
- Added Void Slate Runes
- Added Percent Armor translations due to confusion
- Added missing translation to valoria:void_desert
- Added Ancient Stone to Stone Crusher recipes, an additional way to receive Ancient Shards
- Added Zooming to Codex
- Added Combat Fundamentals page to Codex
- Added a lot of new pages to Codex
- Added Respirator recipe
- Added Gas mask recipe
- Added Cutscenes
- Added Firron Boss
- Added Quantum Reaper to Valoria Fortress LootTable (previously unobtainable)
- Added Void key to Wicked Crystal drop (This will prevent players from being stuck inside a Boss arena if Minecraft decides not to generate stupid buttons)

# **Fixed**
- Fixed possible Packet Hack allowing users to dupe items using Codex reward system that is currently WIP
- Fixed possible Packet Hack allowing users to upgrade Alchemy Station using cheapest materials directly upgrading from levels 1 -> 3 
- Fixed Ent Attack delays
- Fixed Troll animations
- Fixed font Unicode conflicts with other mods - reported by muon (μ⁻)
- Fixed rare crash on UnlockableCondition check - reported by muon (μ⁻)
- Fixed Harvest level mismatch on some tools
- Fixed Manipulator Sound stuttering on multiple blocks working
- Fixed Accessories breaking particles
- Fixed Accessories breaking logic
- Fixed Stun Effect rarely crashing the game
- Fixed Overlays causing FPS drop on low-end PCs
- Some sounds were mixed after compression
- Zero damage projectiles with Projectile damage attribute
- Fixed Pot Shape causing lags
- Fixed some rare crashes
- Fixed Night Vision rune duration desync
- LootBag wasn't giving player the first item in the loot list - Thanks for reporting to Bela Clove

# **Changes**
- Improved Codex hints
- Reduced Wicked Scorpion spawn rate
- Increased Shade Blossom generation (Common now)
- Specific codex pages were removed, now there's only random one, if all the pages are unlocked it will be consumed for player experience
- Improved Boss Structure Generation: Valoria boss structures are now guaranteed to generate in a radius around the world spawn rate (similar to vanilla Strongholds).
- Optimized radial attacks
- Improved Codex entries hovering
- Improved Codex entry pages (Added scrolling, images, entity renderers, recipes...)
- Improved Codex entries clicking interaction
- Nerfed King Crab (damage and health)
- Decreased Devil health
- Increased Devil loot
- Kiln now can be crafted using any of Ephemarite type stone
- Increased Shade blossom generation
- Removed Diamonds from Pot
- Decreased Iron drop from Pot
- Decreased Ent spawn rate
- Increased Ent loot
- Improvements to Codex UIX
- Reduced Gaib roots generation count
- Increased Gaib roots drop count
- Increased food rot interval 3s -> 10 min
- Changes to Accessories breaking logic to make it more predictable
```
# Swords & Katanas
    Soul Reaver [Rebalance]
        DMG: 8 ➔ 7 🔻
        SPD: 1.2 ➔ 1.6 🔺

    Lunar Sword [Nerfed]
        DMG: 16 ➔ 7 🔻
        SPD: 2.0 ➔ 1.6 🔻

    Wraith Katana [Nerfed]
        DMG: 7 ➔ 5 🔻

# Axes
    Holiday Axe [Buff]
        DMG: 4 ➔ 8 🔺

    Dread Axe [Nerfed]
        DMG: 10.5 ➔ 8 🔻
        SPD: 1.2 ➔ 1.0 🔻

# Scythes
    Reaper Scythe [Nerfed]
        DMG: 13 ➔ 11 🔻
        SPD: 1.0 ➔ 0.75 🔻

    Lunar Scythe [Nerfed]
        DMG: 16 ➔ 11 🔻
        SPD: 1.0 ➔ 0.75 🔻
```
# 1.0.2.10

# **Fixed**

- Fixed Curios API crashing when Valoria accessories equipped in other entities

# 1.0.2.9

# **Fixed**

- Fixed Alchemy Station Upgrading on Server

# 1.0.2.8

# **Fixed**

- Fixed Alchemy Station Upgrading
- Fixed Ents targetting Minecolonies Citizens
- Fixed Scorpion spit duping after dimension travel
- Fixed Accessories effect synchronization issues 

# **Changes**
 
 - Codex Improvements
 - Packet Rate Limiting: Implemented a robust rate-limit system for all gameplay packets (Crafting, Alchemy, Curios, Skills). Prevents packet spam exploits and potential server lag.

# 1.0.2.7

# **Fixed**
- Fixed Alchemy Station missing recipe
- Fixed Lunar Katana missing in-hand model
- Chinese translation fixes

# 1.0.2.6

# **Added**

- Added Fortress Locator
- Added Draugr Spawnable with tag
- Added Goblin Spawnable with tag
- Added From Sarcophagus Spawnable with tag
- Added From Sarcophagus Halloween Spawnable with tag

# **Fixed**
- Fixed, Loot bags didn't disappear after use, causing duping of items
- Fixed Percent Armor display, added configs (Tridot)

# **Changes**

- Translation changes, now every new line will appear at the  end of the Lang file, those were added automatically and sorted alphabetically earlier 
- Difficulty Scaling: The Nihility system is now tied to World Difficulty
- Decreased Amber, Sapphire, Ruby ore gems drop count
- Reduced mod size ~37MB -> ~33MB
- Converted spawnables _(List of items Entity can spawn with)_ to Item Tags
    - ModPack creators can now decide with which items Entity can spawn with

# 1.0.2.5

# **Added**

- Added Netherite Necklace Wealth upgrading recipe
- Added Codex Progression config (Server // Per world)
    - Includes toggle and update interval
- Added Food Rot config (Server // Per world)
    - Includes toggle and rotting interval
- Added Nihility System config (Server // Per world)
    - Includes toggle, accumulation/decay rates, damage multiplier, and critical blindness effect
- Added Entity Weakness (Golems — Pickaxes, Ents — Axes)
- Added Extra attack for Ent
- Added Extra Additions and Mood sounds to the Valoria biomes
- Added Lunar Items
- Added Red Envelopes
- Added Firework Tube

# **Fixed**

- Fixed Scourge Walking animation Cycle
- Fixed Troll Walking Cycle
- Fixed Devil Walking Cycle
- Fixed Scavenger Walking Cycle
- Fixed Empty enchanted book dropping from Decorated Crypt Pot

# **Changes**

- Config changes
  - Now players (Server hosts) can decide if Nihility, foodRot is enabled in specific world
- Removed Boss checklist from codex (was an experiment)
- Changed Devil Walk animation
- Changed Ent Walk animation
- Tweaks to Scourge animation
- Some improvements to the Scavenger AI
- Some Pathfinding improvements to the Ent
- Wicked Scorpions will only Spit at players for optimization purposes
- Decreased Troll Damage 8 → 6
- Decreased Ent Damage 10 → 4
- Decreased Ent Health 75 → 50
- Decreased Elemental Golems damage 10 → 5
- Reduced Scourge Shadow Texture
- Reduced Troll Shadow Texture
- Enlarged Scavenger Shadow Texture
- Enlarged Wicked Scorpion Shadow Texture
- Enlarged Dryador Shadow Texture
- Changes to Elemental Golems texture

# 1.0.2.4

# **Added**

- Added Nature Golem (3 variants)
- Added River Golem
- Added Upgrade Sounds to Alchemy Stations

# **Fixed**

- Fixed Alchemy Station Upgrading (tier 2 → tier 3)
- Fixed Visual bug in Alchemy Station
- Fixed bug where Necromancer music disc ends withing 4.5 seconds
- Fixed Ent stuttering (Still should be reworked)
- Fixed Empty tag creation on item hover, preventing some items from stacking without hover
- Fixed Alchemy Station returning to the Inventory after upgrade (Duping)

# **Changes**

- Compressed all the sounds — Reduced mod size (**52MB -> ~34MB**)
- Decreased Scorpion Spit Damage

# 1.0.2.3

# **Requires Tridot 1.0.126**

## **CRITICAL PERFORMANCE UPDATE:**

- Fixed a major issue causing low FPS on integrated graphics (Intel/AMD APUs).
- Performance increased from ~30 FPS to ~200 FPS in reported cases.

# **Added**

- Added Alchemy Stations (Upgrade-able up to 4 tiers)
- Added Config value to disable Nihility
- Added Shade Blossom seeds
- Added Shade Blossom growing stages (0→4)
- Added Bookshelf books tag to Codex & Necromancer Grimoire

# **Translation**

- Translated to French
- Translated to Chinese
- Translated to Traditional Chinese

# **Fixed**

- Fixed Bombs reset their radius after rejoining the world
- Fixed Spears converting to Stone spear on broke
- Fixed Iron Chain repair with Gold
- Fixed Gloves Rendering
- Fixed Stone Crusher item updating
- Fixed Elemental Manipulator Visual bugs
- Fixed Devils tried to shoot at player even if not seen directly
- Fixed Piston Pushing causes Heavy Workbench to break its parts
- Fixed Server crashing on throwing Spectral blade
- Fixed Blaze Reap tooltip

# **Technical Changes**

- Reworked Heavy Workbench
- Converted all Spear to Builder (Technical change)
- Converted Stone Crusher Tool to data (Can be useful for pack creators)
- Removal of codex tooltip link

# **Changes**

- Gunpowder and Pyratite charges are stackable now
- Fallen Crown can be right click equipped
- Shade Blossom will drop petals on bonemeal
- Decreased Upgrading time in Elemental Manipulator
- Flesh cyst now has a limit of spawnable Sentinels
- Blazereap buff
- Improved description of the Ethereal Sword
- Food rot revamp

# Balance Changes

Early game:

```
Fallen Collector: 25% (No changes)
Marsh: 20% (No changes)
Black Gold: 20% (No changes)

```

Mid-game (Buffs):

```
⬆️ Cobalt: 25% ➔ 45% (+20%)
➖ Samurai: 35% (No changes)
⬆️ Ethereal: 30% ➔ 50% (+20%)

```

Late-game (Buffs):

```
⬆️ Nature: 40% ➔ 55% (+15%)
⬆️ Depth: 45% ➔ 60% (+15%)
⬆️ Infernal: 50% ➔ 65% (+15%)

```

End-game:
```
🔻 Spider: 55% ➔ 50% (-5%).
⬆️ Pyratite: 50% ➔ 62% (+12%)
⬆️ Crimtane: 60% ➔ 68% (+8%)
⬆️ Void (Awakened): 65% ➔ 70% (+5%)
⬆️ Phantasm: 70% ➔ 80% (+10%)

```
# 1.0.1

# Added

- Added Eye necklace
- Added Halloween Elixir
- Added Rogue Necklace
- Added neaw trades to Haunted Merchant
- Added Starter bundle

# Fixed

- Fixed minions causing triggering a lot of test attacks to nearby players
- Fixed Uncommon tooltips not using default Valoria style (Obscure tooltips)
- Fixed Client crushing on rendering Damage Numbers
- Fixed Heavy Workbench tooltip sizing
- Fixed Heavy Workbench tooltip material rendering
- Fixed Fire Immunity items protecting from lava (not intended behavior)
- Fixed Katana Piercing Damage
- Fixed Corpsecleaver ranged damage

# Changes

- Reworked Accessories
- Reworked Corpsecleaver ability
- Chains are wearables now
- Changed Samurai Belt crafting recipe
- Valoria portal recipe will result in 12 portal blocks for a while (it’s will be changed in the future)
- Gamerule valoria:foodRot was removed, changed into CommonConfig value

# Rebalanced

- Rabalanced Accessories (Rings, necklaces)
- Rebalanced Weapons
- Nerfed Iron Gloves
- Nerfed Golden Gloves
- Nerfed Diamond Gloves
- Nerfed Netherite Gloves
- Nerfed Magmatic Gauntlet
- Nerfed Skeletal Vambrace
- Nerfed Magmatic Vambrace

# 1.0

# Added

- Wicked Amethyst block uncrafting recipe
- Soul Shard block uncrafting recipe
- Uncharged Shard block uncrafting recipe
- Added Description to Gaib Roots
- Added Ephemarite, stone cutting recipe from Ephemarite Low
- Added extra Limestone, stone cutting recipes
- Added Unstable Core
- Added Page uncrafting recipe to Paper
- Added animations to Harmony Heart, Devil Heart, Medicated Harmony Heart, Medicated Devil Heart
- Added particles to Elemental Charm
- Added Tinting to Aloe
- Added growing small bushes of Aloe near Tall Aloe
- Added Obscure Tooltips Compat
- Added Spider Chitin
- Added Icy Scythe Skin
- Added Lotus Scythe Skin
- Added Boss Trophies
- Added Elemental Damage System
- Added Target Dummy Compat
- Added Devil Meat
- Added Stone Crusher JEI Description
- Added Stone Crusher Codex Page
- Added Magmatic Halls Dungeon
- Added Sapphire Geode
- Added Black Gold block
- Added Brick recipe from smelting Rune in Kiln
- Added King Crab
- Added Crab Shell
- Added Crab Claw
- Added Crawhook
- Added Crab Buckler
- Added Crab Legs
- Added Cooked Crab Legs
- Added Nature Crossbow
- Added Aquarius Crossbow
- Added Infernal Crossbow
- Added Void Crossbow
- Added Phantasm Crossbow
- Added Corrupted Well Structure (Built and suggested by Auriny)
- Added Flesh Altar Structure (Built and suggested by Auriny)
- Added Nihility Meter
- Added Nihility Monitor
- Added Void Crystal Talisman
- Added Draugr Shield
- Added Soul Infuser
- Added Vanilla changes config cause of changing vanilla shield behaviour
- Added Rot
    - Non-valoria food will rot on dimension changing to Valoria.
- Added Cleansing Vial
- Added Cleansing Flask
- Added Cleansing Elixir
- Added Healing Vial
- Added Healing Flask
- Added Healing Elixir
- Added Hard Workbench
- Added Fallen Collector Armor (Was a skin previously)
- Added Cobalt Multi Tool
- Added Ethereal Multi Tool
- Added Crimtane Multi Tool
- Added Jade Multi Tool
- Added Nature Multi Tool
- Added Depth Multi Tool
- Added Infernal Multi Tool
- Added Void Multi Tool
- Added Double Void Vine
- Added Texture Variants for some Blocks and Plants
- Added Extra generation features
- Added tags

  #valoria:spears
  #valoria:katanas
  #valoria:throwables
  #valoria:scythes
  #valoria:rapiers
  #valoria:multi_tools

- Added new 2 item tabs: Valoria Tools, Valoria - Consumables
- Added new Gamerule `valoria:foodRot`, default: true — non-valoria dimension food will rot on teleporting to Valoria

# Fixed

- Fixed Arrow desync
- Fixed duping of resources using minions
- Fixed BlazeReap
- Fixed Enchantments Compatibility
- Fixed an issue where weapon abilities could harm players in PvE areas
- Fixed Magma Sword charging
- Crimtane Armor can be trimmed now
- Fixed Keg taking out 2 items from player
- Fixed ItemBorders crashing
- Fixed Hit Effect Applying
- Fixed Soul Collector
- Fixed Drinks Saturation
- Fixed Cup and Bottle Waterlog
- Fixed Potted Dreadwood sapling model
- Fixed Codex Inversed Drag
- Fixed Fire inflicting accessories can set on fire mobs using projectiles
- Fixed Idle Animations of Entities
- Fixed Void Grass dropping Void Stone on breaking with Silk touch
- Fixed Manipulator Random Loss of Cores on reload
- Fixed Bugged Rune of Curses description
- Fixed Pearlium Tags
- Fixed Reinforced Meat Pillar Tags
- Fixed Cysts trying to spawn entities is Peaceful
- Fixed Void Sand (Partially)
- Fixed Crash in Codex when pressing Down Arrow or Left Arrow keys

# Changes

- Reworked Armor Effects
- Reworked Shadewood Branch
- Inversed mouse scrolling in Codex
- Black Gold recipe is now shapeless
- Medicated Devil Heart recipe is now shapeless
- Medicated Harmony Heart recipe is now shapeless
- Magmatic Gauntlet recipe is now shapeless
- Magmatic Vambrace recipe is now shapeless
- Removed Armor breaking of effect applying
- Resprited Aloe, Small Aloe
- Resprited Void Brick
- Resprited Cracked Void Brick
- Resprited Chiseled Void Brick
- Resprited Chiseled Void Bricks
- Changed Rarity of Spider items
- Spider Armor is now crafted from Spider Chitin
- Changed Valoria Portal Frame Model
- Sorted Block Item Tab
- Added Fire Texture back on Infernal Ingot (was asked by a community to revert this change)
- Changes Shield rotations
- Reworked Shields
- Changed Structure chances, more frequent small structures
- Reduced Cyst particles
- Changed Void Sand Update Delay
- Tinkerer’s table is hidden now (will be deleted or reworked)
- Changed Samurai Armor model
- Changed Phantasm Armor model
- Reworked Item Descriptions
- Reworked Bossbars

# Rebalanced

- Rebalanced Food
- Rebalanced Flesh Sentinel loot
- Rebalanced Corrupted loot
- Rebalanced Fortress loot
- Rebalanced Pot LootTable
- Rebalanced Long Pot LootTable (buff)
- Rebalanced CryptPot LootTable (buff)
- Rebalanced Ephemarite LootTable (buff)
- Rebalanced Ephemarite Low LootTable (buff)
- Rebalanced Dirt Geode LootTable (buff)
- Rebalanced Stone Geode LootTable (buff)
- Rebalanced Crypt Archaeology LootTable (buff)
- Nerfed Rune Amount in LootTables
- Nerfed Renewal
- Nerfed Exhaustion
- Nerfed Wicked Crystal Minions damage — 8 → 6
- Nerfed Wicked Crystal Minions projectile velocity — 1.85 → 1.25
- Crystallized deep ruins more frequent now
- Decreased Aloe generation

# 0.9.9

# Added

- Added Warden Skin for Scythe

# Fixed

- Prevent multiple bosses from being summoned at the same altar (nearby)
- Fixed Crash on mouse scroll in Book gui

# Changes

- Rebalanced Experience reward from smelting bricks
- Rebalanced Nature gift dropping from Dryador treasure bag
- Rebalanced Ent LootTable
- Rebalanced Devil LootTable

# 0.9.8

# Fixed

- Fixed server crashing

# 0.9.7

# Added

- Added Translation keys to Dreadwood
- Added Description to Bandages
- Added Pixie summon book to Dryador Treasure Bag
- Added Ability to Phantasm Bow
- Added Update Checker
- Added Page opening through item in Codex

# Fixed

- Fixed Dreadwood Hanging sign
- Fixed bug when Bleeding damaged the player ignoring immunity
- Fixed Arrows hit sync
- Fixed Arrows causing massive lags underwater / on bubble columns
- Fixed Bug when opening Keg Screen, block / item was used.

# Changes

- Reworked Item Tiers
- Jade ore, Picrite Jade ore and Pyratite ore can be gathered with cobalt+ tier
- Reworked Soul Collector a bit
- Halloween Items now receiving extra souls on kill
- Changed Corrupted Particles
- Crimtane Armor now applies Exhaustion to target with 25% chance
- Rebalanced Void Scythe
- Improved most of tooltips
- Improved homing movement in Soul Arrow
- Cobalt spawns in size up to 4 blocks
- Codex changes and improvements

# 0.9.6

# Fixed

- Fixed Server Crashing

# 0.9.5

# Added

- Added Corrupted
- Added Flesh particles
- Added Dreadwood set
- Added Pull Towards Attack for Wicked Crystal

# Fixed

- Fixed Air dashing using Scythes
- Fixed Gaib Roots Generation
- Fixed Aloe Generation
- Fixed Dryador Animations

# Changes

- Wicked Crystal changes:
    - Lifetime of Crystal minions was changed from 325 → 375
    - Radial Attack distance was decreased to 6
    - Radial Attack Crystal count was changed from 10 → 12
    - Crystal Storm Attack spread was changed from 4 → 6
    - Crystal Storm Attack speed was changed from 0.4 → 0.3
    - Crystal Rain Attack count was changed from 32 → 45
    - Crystal Rain Attack spawn height was changed from 4 → 2

# 0.9.2

# Added

- Added new page to Codex describing receiving of new pages
- Added description to Spectral Blade
- Added description to Corpsecleaver
- Added description to Shurikens
- Added description to Coral Reef
- Added description to Beast Scythe
- Added description to Pyratite Spear
- Added description to Pyratite Armor
- Added new painting called Mountain Landscape

# Fixed

- Fixes incorrect mood sound id in biomes
- Fixed Soul Collector disappearing on full inventory
- Fixed Toast centering
- Fixed Wicked Crystal Phase transition
- Fixed Valoria Teleporter position

# Changes

- Page toast are being updated now
- Reworked Page toast
- Changed Skin trims and Skin fragments description
- Follow range of Shadewood spiders was decreased from 20 to 18

# 0.9.1

# Added

- Added Pyratite ore Smelting recipe
- Added Pyratite ore Blasting recipe
- Added Jade ore Smelting recipe
- Added Jade ore Blasting recipe
- Added Picrite Jade ore Smelting recipe
- Added Picrite Jade ore Blasting recipe
- Added Dormant Crystals Smelting recipe
- Added Dormant Crystals Blasting recipe
- Added Extra hints to Codex
- Added Bloodsight Monocle repairing recipe
- Added Arrow dispensing behaviour
- Added Unlocked page tooltip
- Added Crypt map dropping from Sorcerers at night
- Added Experience dropping from Bosses
- Added Idle sounds to Troll
- Added Death sounds to Troll
- Added Jade Armor trim material
- Added Pyratite Armor trim material
- Added Crimtane Armor trim material
- Added Ethereal Armor trim material
- Added Black Gold Armor to Trimmable Armors

# Fixed

- Fixes in Russian language suggested by Auriny
- Fixed Crit percent display in non-English locales
- Fixed Player had a way to equip lesser and default rune of the same type
- Fixed Player was able to put a whole stack into Pedestals
- Fixed Tridot Loot Conditions preventing events from starting
- Fixed Devil spawning on Nether Wart
- Fixed Output duping in Keg

# Changes

- Rebalanced Samurai Belt
- Rebalanced Talismans
- Reworked runes
- Rare items such as Hearts or Elemental crystal has it’s own loot pool now
- Rebalanced Ent and Devil LootTable, chances are much higher now (again)
- Inversed mouse scrolling in the Codex
- Reworked Wicked Crystal LootTable, divided some items to sequence of pools
- Reworked Dryador LootTable, divided some items to sequence of pools
- Reworked Necromancer LootTable, divided some items to sequence of pools
- Reworked Corrupted Troll LootTable, much higher chance to get a Void key
- Reworked Scourge LootTable, much higher chance to get a Oceanic Shell
- Reworked Swamp Wanderer LootTable, much higher chance to get a Oceanic Shell
- Rare items including Hearts, Elemental crystal and that sorta stuff applies to looting chance modifier
- Reworked LootTables
- Removed shadow from Wicked Crystal (Suggested by Auriny)
- Reworked Troll sounds

# 0.9

# Added

- Added Crimtane Armor Recipe

# Fixed

- Elemental arrows were unable to use
- Nature Arrow recipe has been fixed
- Russian translate changes suggester by Auriny
- Crash while loading the game in big modpacks

# Changes

- Arrows crafting recipe has been changed and balanced
- Glaive recipe has been balanced
- Rebalanced Cobalt
- Ents are neutral mobs now

# 0.8

# Added

- Added new Trades for Villagers
- Added Crimtane
- Added Screenshake to Throwable bombs
- Added Uncrafting recipe of Ancient Ingot
- Added Samurai Kunai Recipe
- Added Glaive Recipe
- Added Shurikens
- Added Progression tracking
- Added Jade Recipes
- Added `*SHOW_TOASTS` to client config*
- Added Recipes to Arrows
- Added Extra items to Wicked Crystal LootTable
- Added Elemental Arrows
- Added Elemental Spears
- Added Crypt Archaeology LootTable

# Fixed

- Fixed: Gaib Roots now check both of blocks to spawn
- Fixed: Bombs now discards when hits Entities
- Fixed Screenshake after explosions
- Fixed Glaive tooltip, glaive cant be thrown!
- Fixed Spectral Blade stucking in new chunks
- Fixed Bronze Items now repairs with Bronze Ingot
- Fixed Goblin Item in Hand offset
- Fixed Goblin Idle Animation
- Fixed Rendering issues in Jewelry bag
- Fixed Lags caused by falling sand in Valoria
- Fixed Bug where all crystal shards were consumed on thrown
- Fixed Jade Ore
- Fixed Various crashes

# Changes

- Reduced spawning chance of Gaib Roots
- Changed Rarity of Accessories
- Resprited Elemental Cores
- Resprited Elemental Ingots
- Renamed Archaeology Table to Tinkerers Workbench
- Changed recipe of Silken Kunai
- Rebalanced Kunai’s
- Kunai’s are stackable now
- Changed Trail for Soul Arrow
- Gunpowder charges crafted changed: 2 → 4
- Reworked Lexicon → Codex
- Resprited Ancient Shard
- Resprited Ancient Ingot
- Resprited Jade
- Changed LootTables
- Bow of Darkness now shoot Wicked Arrows

# v0.7

# Translations

- Polish Translation
- Ukrainian Translation
- Improved Russian Translation

# Fixed

- Fixed Cryptic Altar Rendering
- Fixed `LootItem`, now depends on Player Luck
- Fixed bug when Cryptic Altar consumes a whole stack
- Fixed Treasure bag spawning position
- Fixed Necromancer’s Movement
- Fixed Necromancer Crypt Pools
- Fixed Infernal Items Sorting in Creative Tab
- Fixed Cryptic altar is unbreakable now
- Fixed Phantom cooldown
- Fixed Bossbar rendering
- Fixed Cobalt LootTable
- Fixed Black Gold Ingot Recipe
- Fixed Jeweler Translate
- Fixed Zombie Villager Jeweler
- Fixed Crashing when using an item with a Stun effect
- Fixed Crafting stations drops
- Fixed Stun
- Fixed Necromancer Music Disc
- Fixed Ephemarite LootTables
- Fixed Void taint tinting model
- Fixed Deepslate cobalt ore drops Sapphire ore
- Fixed Crash on using Jewelry Bag
- Fixed Armor model rendering with custom model skins
- Fixed Blood Veins
- Fixed Rune of Accuracy
- Fixed Devil Spawn
- Fixed Shadewood Spiders Spawn

# Gamerules

- Added `valoria:disableBossDungeonGriefing` - disables block breaking / placing, in boss dungeons
- Added `valoria:trapActivating` - disables trap activating

# Added

- JEI Compat Changes
- Jer Compat
- Added Ethereal Items Recipes
- Added Crystal Blocks
- Added Wicked Crystal (Boss)
- Added Crystals
- Added Ent
- Added Pot generation chance configuration
- Added Elemental Crystal
- Added Elemental Manipulator Recipe
- Added Armor Template (For elemental progression)
- Added Leather Belt Recipe
- Added Amethyst Gem Recipe
- Added Kiln
- Added Ancient Stone set
- Added Ancient Geode
- Added Lesser Runes
- Added Crypt Map Trading (Tier 2)
- Added Necromancer Crypt Map Trading (Tier 3)
- Added Shadewood tree Root’s Generation
- Added Eldritch tree Root’s Generation
- Added Void Shore BIome
- Added Void Peaks Biome
- Added Void Hills Biome
- Added Void Desert Biome
- Added River Biome
- Added Void Sand
    - Added Void Sandstone
    - Added Void Cut Sandstone
    - Added Void Chiseled Sandstone
    - Added Smooth Void Sandstone
- Added Pyratite Crystal Generation
- Added Sounds to Sorcerer
- Added Runic Dust
- Added Runes Recipes
- Added JEI informations
- Added Scourge
- Added Exhaustion Effect
- Added Renewal Effect
- Added Maggots
- Added Zombie transformation to Swamp Wanderer in Swamps
- Added Ethereal Armor
- Added Marsh Armor
- Added Marsh Cloth
- Added KubeJS Compat
- Added Boss Configs
- Added Nuggets (Bronze, Cobalt, Black Gold)
- Added Devil’s Heart
- Added Harmony Heart
- Added Bandage
- Added Medicated Devil Heart
- Added Medicated Harmony Heart
- Added Elemental Charm
- Added Skeletal Vambrace
- Added Magmatic Vambrace
- Added Magmatic Gauntlet
- Added Cobbled Shale Bricks
- Added Cobbled Shale Spikes Trap
- Added Cobbled Shale Firecharge Trap
- Added Wicked Fortress
- Added extra durability to Accessories
- Added Tooltips to Pickaxes (Proposed by players)
- Added Iron Ring Amber Recipe
- Added Pyratite Arrow
- Added Pyratite Armor
- Added Custom model to Infernal, Void, Phantasm Armors
- Added Offsets to Bottles and Cups
- Added Offsets to Pots
- Added Dryador (Boss)
- Added Pixie
- Added Pyratite Crystal gen
- Added Gaib Roots Gen
- Added Sounds to Devils
- Added Crown of Harmony
- Added Descriptions to some of items

# Removal

- Removed Drink related achievements
- Removed Spider Eggs

# Changes

- Changed Boss Music to Music category from Hostile
- Changed Dungeon Music to Music category from Ambient
- Necromancer Treasure bag now has 2 rolls ( <3 Auriny and your Luck )
- Necromancer now hurts player depending on health rather than static 15
- Changed Cobalt Ore, generated count 2 → 8
- Nerfed Necromancer Crypt LootTable:
    - Runes generated from (min: 2, max: 6) → (min: 0, max: 3);
    - Raw Cobalt generated from (min: 1, max: 6) → (min: 1, max: 4);
    - Removed Trash
- Removed Trash from Crypt LootTable
- Removed Fall damage from Devils
- Removed Lexicon Trading from Cartographer
- Moved Percent Armor Bar
- Necromancer no longer check for the Day condition
- Undeads now ignore damage from Necromancer
- Nerfed Silken Wakizashi - 3 Dash Dist. → 1.5 Dash Dist.
- Nerfed Necromancer
- Reduced Goblin spawn chance
- Optimized Sorcerer Spell
- Reduced Pot spawn chance
- Buffed Runes
- Switched to Overwold Biome Generation
- Rebalanced  Villager Trades
- Rebalanced  Armors
- Changed sounds
- Count of amber ore changed from 5 to 3
- Count of sapphire ore changed from 4 to 3
- Size of ruby ore changed from 2 to 4
- Goblins now drop Bronze nuggets, ingot will be a rare drop
- Traps can be activated be an Item
- Elemental Manipulator saves item enchantments
- Changed Sorcerer Spell Color to Brown
- Buffed Sorcerer
- Changed crafting time of Jewelry Recipes
- Reworked Percent Armor
- Reworked Tipsy effect
- Reworked Pyratite Spear
- Reworked Manipulator
- Nerfed Bleeding a bit
- Bleeding enchantment now compatible with Sharpness
- Rebalanced Items
- Bonemeal now can be used on Aloe and Gaib Roots

# 0.6.4

# Fixed

- Fixed missing particles in Abyssal Glowfern
- Fixed mischeck of large model in Wraith katana and Wakizashi, which caused missing model
- Fixed missing sounds
- Fixed crashing issues
- Fixed server crash when using Beast Scythe
- Fixed render types in bottles and cups
- Fixed Elemental Manipulator particles
- Fixed miss-texture of Polished Deep Marble
- Fixed Corpsecleaver healing
- Fixed bug where some of the Necromancer's spells were interruptible
- FIxed Rendering of Blazereap Overlay
- Fixed `Unknown recipe category: [!!!com.mojang.logging.LogUtils$1ToString@aa0770f=>java.lang.NullPointerException`
- Fixed and Optimized Bomb’s
- Fixed model mismatch in Mossy pots
- Fixed a bug where katanas without a large model couldn't receive skins
- Fixed https://github.com/IriDark/Valoria/issues/16
- Fixed https://github.com/IriDark/Valoria/issues/19
- Fixed https://github.com/IriDark/Valoria/issues/20
- Fixed https://github.com/IriDark/Valoria/issues/21
- Fixed https://github.com/IriDark/Valoria/issues/22
- Fixed https://github.com/IriDark/Valoria/issues/23
- Fixed https://github.com/IriDark/Valoria/issues/25
- Fixed https://github.com/IriDark/Valoria/issues/27
- Fixed https://github.com/IriDark/Valoria/issues/28
- Fixed https://github.com/IriDark/Valoria/issues/29
- Fixed Phantom ability
- Fixed Projectiles
- Fixed Crypt generation
- Fixed `CrushableBlockEntit` non-Thread safe crash
- Fixed FireTrap Particles
- Fixed Crashing when equipping non-armor items with some of Valoria Armor
    - `Caused by: java.lang.ClassCastException: class net.minecraft.world.item.StandingAndWallBlockItem cannot be cast to class net.minecraft.world.item.ArmorItem (net.minecraft.world.item.StandingAndWallBlockItem and net.minecraft.world.item.ArmorItem are in module`
- Fixed Armor Trims

# Added

- Added Day & Night Cycle to Valoria
- Added Infernal Spear
- Added Jeweler Profession
- Added Loop Sound for Elemental Manipulator
- Added Meat content that includes:
    - New Mob - Flesh Sentinel
    - New Item
    - New Block types
    - New Biome
    - New Cave biome
- Added Flowers to `replaceables` tags
- Added `Shadewood Branch` Generation
- Added leaf vine decoration to `Fancy Shadewood Tree`
- Added Glow layer for Dormant Crystals
- Added Bag opening sound
- Added Corrupted Troll
- Added Bossbar to Necromancer
- Added Biome and Panorama Music
- Added Spider Armor
- Added Dash Enchantment
- Added Overdrive Enchantment
- Added Necromancer Treasure Bag
- Added Functionality to Archaeology Table
- Added Relic Gold
- Added Empty Totem | Winglet | Gazer
- Added Skin fragments
- Added Ancient Shard
- Added Samurai Belt
- Added Succubus spawn
- Added Bronze Item tier
- Added Necromancer’s Crypt
- Added Necromancer Summonable - Necromancer’s Grimoire
- Added Cryptic Altar
- Added Ethereal Items (Pre-nether items dropped from Necromancer boss)
- Added Sorcerer

# Changed

- Increased spawn rate of Shadewood Spiders
- Replaced Skeletons with Trolls in Shade Forest
- Tagged all the biomes
- Updated some structures and added processors to them
- Balance changes
- Changed foliage color in Shade Forest
- Reworked Loot Dropping items
- Reworked Succubus and renamed to Devil
- Plants are glowing brighter now
- Traps cant be activated on Peaceful difficulty (QoL)

# Resprited

- Resprited Corpsecleaver
- Resprited Meat Block
- Resprited Eye Meat

## Technical changes

- Updated JEI to **15.20.0.105**
- Lang cleanup | Improved some langs
- Optimized some Loottables
- Reworked Registration of Blocks

# 0.6.2 - 0.6.3

## New Features and Additions

- Added Trolls and Succubus mobs
- Introduced Suspicious Ice and Suspicious Iceberg generation
- Added Experience drop from Mobs
- Implemented Epic Fight compatibility (to be released as datapack)
- Added new items: Crypt Lantern, Sake, Halloween Items
- Introduced Pyratite block and Crystal
- Added functionality to Soul Collector
- Implemented Custom Panorama
- Added GUI and sounds to Kegs
- Expanded Valoria Dimension with more biomes
- Introduced Elemental Smithing Templates
- Added shader rendering to Valoria Portal
- Implemented new skins

## Fixes and Optimizations

- Fixed various model loading issues for Prospector's Pick
- Resolved tag loading problems for impact projectiles and smoke particles
- Fixed Cattail and Pot generation
- Addressed server crashing issues
- Fixed Goblin animations and Pot item models
- Resolved smoke and Necromancer particles
- Fixed bug with coffee stacking
- Corrected Murasama's "dash_distance" attribute usage
- Fixed Undead moving AI
- Resolved Loyalty enchantment issues on Spears
- Fixed Glover rendering and Valoria Portal Frames
- Addressed Piercing and Spears rotations
- Fixed projectile damage through FTB Chunks privates
- Corrected Rune of Cold functionality
- Fixed server crash when putting a Shard into a Void Pillar
- Adjusted small offset of placed items on Jewelry table

## Balance Changes

- Nerfed Runes
- Buffed Silken Kunai
- Decreased cooldown time for Scythes
- Reduced Goblin bone drop rate
- Lowered Gunpowder droprate from Ephemarite crushing
- Decreased Geode droprate from Ephemarite mining
- Buffed Katanas
- Adjusted Tipsy effect balance

## Reworks and Changes

- Reworked Goblins, Scythes, Katanas, Murasama
- Overhauled Overlay Rendering and items
- Reworked Bleeding FX, Kegs, Projectiles
- Changed Necromancer Fangs to Devourer
- Reworked Bows and Elemental Progression
- Changed Item Tabs Sorting
- Made drinks placeable and stackable up to 64
- Animated Goblins
- Resprited all drinks, Cobalt Ingot, and Bow of Darkness

## Removals

- Deleted Geodites (drops moved to ephemarite)
- Removed Void Crystal
- Deleted unused "needs_iron_tool" tag

## Technical Updates

- Updated to Forge 47.2.20
- Valoria now requires Fluffy Fur
- Optimized Katanas and Murasama
- Added Silk touch drops to Crystals
- Implemented Goblin Model Configuration
- Added "in-hand" Models to Katanas (Contributed by Kerdo)
- Added Crypt Pots (Contributed by Kerdo)
- Added Glow Layer to some Blocks and Items
- Katanas can't be used in offhand now

# 0.6.1

## New Features and Additions

- Now Valoria requires Lodestone
- Added Custom Voxel shapes to some blocks
- Added Firefly-like particles, spawned in Shadeforest
- Added Particles for Bandages
- Added Shade Blossom
- Added Shade Blossom Bandage
- Added Pots Generation
- Added some sort of Necromancy

## Reworks and Changes

- Various playability changes
- Reworked Stone Crusher (A bit)
- Reworked Accessories
- Reworked BlazeReap
- Reworked Bandages
- Decreased amount of bones dropped from Goblins
- Nerfed Tipsy Effect:
    - Armor: 35% → 10%
    - Damage: 45% → 15%
- ID change: "pick" → "prospectors_pick"
- Changed spawnables in Valoria dimension

## Visual Updates

- Resprited Gazers, totems, winglets
- Resprited Bandages
- Resprited Effects

## Bug Fixes

- Fixed Katanas and Scythes
- Fixed Scythe Attributes
- Fixed infinite use of Katana
- Fixed Gloves rendering
- Fixed Void armor craft recipe

## Balance Changes

- Changed incompatibility of "Bleeding" enchantment from "Sweeping Edge" to "Sharpness"

## Optimizations

- Optimized Gloves code

## Miscellaneous

- Added some Recipes
- Updated mods.toml

# 0.6

## New Features and Additions

- Added functionality for ALL runes
- Added Jade compatibility
- Added compatibility for Enchantment Descriptions
- Added 2 attributes to Prospector's Pick
- Added a new painting: "The Starry Night" by Vincent Van Gogh
- Added entities to vanilla tags
- Added cooldown for Phantom
- Added ColorMapping for plants
- Added Flammable property to wooden blocks
- Added ores to Forge tags
- Added Shadewood branch
- Added Void Taint
- Added The Valoria Dimension with numerous new features:
    - New flora: Violet Sprout, Glow Violet Sprout, Glowfern, Voidvine
    - New fauna: Void Serpents
    - New blocks: Eye Stone, Eye Meat, Voidtaint Lantern, Abyssal Lantern, Deep Marble
    - New items: Eye Chunk, Tainted Roots, Tainted Berries
    - New structures: Wicked Amethyst Gen, Dormant Crystals Gen, Eldritch tree
    - New biomes: Shadewood forest, Void Barren, Ecotone
- Added Fancy Shadewood Tree
- Added Pearlium generation
- Added Crystal disk generation
- Added modded stone variants to Stone Tool Materials tag
- Added animation to some blocks
- Added mod armor to all tags (armors are now trimmable)
- Added armor trim materials
- Added bow zooming functionality
- Added Vanishable property to most items
- Added Ukrainian language support
- Reintroduced and reworked Swamp Wanderer
- Added Shadewood Boat and Chest Boat
- Added Elemental Manipulator crafts
- Added new commands: "addAllPages" and "removeAllPages"
- Added Necromancer and Undead
- Added description to scythes
- Added particles to Manipulator
- Added Valoria ingots to Forge tag #ingots
- Added Shadewood Fence and Fence Gate
- Added Quark compatibility
- Added building blocks for Ephemarite (slabs, stairs, walls)
- Added Void traps
- Added custom arrows and bows
- Added Umbral Activator block
- Added Keg crafting recipe
- Added sword actions to Katanas
- Added ambient particles to some items

## Reworks and Changes

- Reworked Keg
- Reworked Umbral Blocks (formerly Keyblocks)
- Updated Curio slot registry to newer JSON-based system
- Reworked Curio items
- Reworked Lexicon
- Rebalanced mod
- Reworked Shadewood tree
- Reworked Void Grass
- Improved Goblin AI and model (now Humanoid, can hold items)
- Reworked Kunais
- Improved Item2DRenderer for better mod compatibility
- Reworked Sarcophagus
- Reworked Mannequin
- Reworked Accessories
- Reworked Spears

## Visual Updates

- Resprited: Void stone, Uncharged Shard, Wicked Amethyst (block and item), Soul shard, Cattail, Bloodhound, Murasama, Yamato, Shadewood Planks and related items, Katanas, Scythes

## Renamed Items

- Uncharged Stone → Uncharged Shard
- Soulstone → Soul shard
- Amethyst (mod version) → Wicked Amethyst
- Keyblocks → Umbral Blocks

## Gameplay Changes

- Prospector's Pick now breaks ICE blocks much faster
- Server-sided most particles
- Golden accessories now make Piglins neutral
- Accessories will be damaged when player is attacked
- Goblins can now spawn with and take weapons in hand
- Necklaces will change size depending on armor

## Bug Fixes

- Fixed various misspellings in sound tooltips and JEI
- Corrected "Coffe" to "Coffee"
- Fixed 1 pixel Y offset in JEI
- Fixed Plants LootTable
- Fixed Baby Goblins
- Fixed bug where Goblins tried to attack creative players when hurt
- Fixed loud sound bug with multiple items in cooldown
- Fixed necklaces size relative to player's second layer
- Fixed entity attributes
- Fixed crash related to HitResult.getType() MISS (Blazereap)
- Fixed server errors in KatanaItem and CorpsecleaverItem
- Fixed "/valoria addPage/removePage" command server error
- Fixed damage from Scythes/Katanas bypassing armor and FTB Chunks
- Corrected Bloodhound icon 1 pixel offset in GUI
- Fixed Mannequin visual bugs
- Fixed second GUI slot in JEI recipes
- Fixed Katana dash damaging through walls
- Fixed Katanas for double-clicking mice
- Corrected flower pot offsets

## Balance Changes

- Changed Stonecrusher recipe
- Adjusted Eternity opacity after Phantom ability
- Changed attributes maximum value for vanilla armor
- Modified Aloe Bandage animations
- Adjusted hitboxes for all modded entities (vanilla parity)
- Increased chance of receiving a charge when hitting an enemy with Infernal Sword (5% → 10%)
- Increased chance of stunning the target when hitting with Club (5% → 7%)
- Changed Corpsecleaver and HoundItem (Bloodhound sword) to SwordItem class
- Updated ability sounds
- Converted time in JEI recipes to seconds
- Adjusted Block Tab sorting
- Modified Crypt LootTable
- Decreased Limestone spawn chance
- Reduced particle count for Mannequin interactions

## Technical Updates

- Updated Forge version to 1.20.1-47.2.16
- Optimized: Quicksand Fog Rendering, CurioItemProperty, Infernal Sword, Scythe Items, Lexicon Page Item, Mannequin, Weapons abilities

## Miscellaneous

- Added modded stone variants to Stone Tool Materials tag
- Added various items to Forge tags

# 0.5.2.1

- Added Functional to Bloodsight monocle
- Fixed Ephemarite boulders gen
- Fixed Radius enchantment
- Added tetra compat
- Balance changes
- Fixed Wine translate
- Changed Ephemarite boulders gen
- Changed Crypts gen

# 0.5.2

- Added Just Enough Effect Descriptions (JEED) Compat
- Fixed Effect coloring
- Changed Tipsy effect bonuses
- Alcohol now adds nausea to player
- Added Mead Bottle to tags - Alcohol, Bottle Drinks
- Removed Kvass from tag - Alcohol
- Resprited & Changed model of Elegant Pedestal
- Added Elegant Pedestal Recipe
- Redone Drinks Registers
- Added drinks a potion like tooltips
- Balance changes
- Changed Creative Tab Textures
- Changed Jeweler Table recipe (a little)
- Deleted Skully Pedestal (cuz its cringe tbh, most likely will be replaced with something nicer)
- Updated RU lang
- Updated ENG lang
- Fixed Jeweler table recipes JEI compat
- Added Animated progress arrow in jei
- Changed Voxel shape of Pedestal
- Fixed shadewood hanging sign
- Added most of blocks to vanilla tags
- Changed Hanging Shadewood sign texture
- Added Hanging Shadewood sign recipe
- Changed Decorated Bronze lamp model
- Changed Tomb model
- Changed Tomb texture
- Fixed Waterlogged state for Tomb
- Sorted JEI by Time of crafting
- Added New Blocks
- Fixed misspell: Vine -> Wine
- Fixed Overlay render layers
- Mod Blocks now work with Beacon
- Added new dungeon to oceans (A crystallized deep ruin that have drowned spawner inside but it cannot spawn with trident in hand)
- Changed Manipulator model & texture & Voxelshape
- Added Manipulator gui
- Redone Stone Crusher so its now json powered
- Did a smelting recipes for raw cobalt
- Pickaxe used in Crusher now will be damaged by 5 units
- Fixed a bug that item can disappear in pedestals, keg & crusher when inventory is full
- Added ephemarite gen (stone that can be crashed in crusher to get a rune with a chance)
- Decreased goblin spawn chance
- Keg now returns empty bottle if honey bottle is used, to take back honey from a keg you'll need the glass bottle
- Fixed dupe when keg wtih a drink's inside was broken it will drop
  these drink's so you'll dont need to collect these items with specific
  item
- Resprited armor models

# 0.5.1

- Fixed Server Crashing
- Added JEI compat
- Added Jewelry Recipes
- Fixed Keg Brewing Recipes
- Fixed Stonecrusher Item Rendering
- Added Recipes for most of Blocks
- Added Stonecutting recipes
- Resprited some of items
- Marked Lexicon for REDO (very wip thingie btw, all pages will be open until redo)

And more!