# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [2.2.1] - 2026-12-02

### Fixed

- Fixed a crash on 26.x Fabric when a datapack or mod used `/data merge` on mobs (for example Matcha Flavoured).

## [2.2.0] - 2026-11-22

### Fixed

- Fixed pet enchantments disabled in the config still showing up in the enchanting table.
- Fixed village pet shop chests being empty.
- Fixed tamed pets (like rabbits) standing still instead of wandering when set to Wander.
- Fixed Quark foxhounds following their owner when set to Wander.
- Fixed enchantments turned on or off in the in-game config menu not taking effect until the game was restarted.
- Fixed the Swing Through Pets option not doing anything when turned off.

## [2.1.0] - 2026-11-13

### Added

- Pet enchantment values (like Health Boost's extra health or Chain Lightning's chain count) can now be changed with
  datapacks through the `redomesticate:pet_values` effect in each enchantment's JSON file.
- Jade now shows the owner of pets tamed through Redomesticate.

### Fixed

- Fixed tamed Alex's Mobs pets ignoring Sit, Follow and Wander commands, and grizzly bears and elephants no longer being
  rideable.
- Fixed parrots told to sit while in water flying away in their sitting pose.
- Fixed Extra Health and other collar effects being lost on vanilla pets (like wolves and cats) after reloading the
  world.

## [2.0.2] - 2026-11-11

### Fixed

- Fixed the mod failing to load on newer NeoForge 26.3 versions.

## [2.0.1] - 2026-11-10

### Fixed

- Fixed a possible server crash when an enchanted pet unloaded.
- Fixed pets staying babies for a while after Curse of Immaturity was removed.
- Fixed a crash when applying Curse of Immaturity to a pet that can't be a baby.
- Fixed wild camels being treated as tamed pets.

## [2.0.0] - 2026-11-05

### Added

- Support for Minecraft 26.1, 26.2, and 26.3 (Fabric and NeoForge).

### Fixed

- Fixed Deflecting and Intimidation effects not showing on dedicated servers.
- Fixed missing name for the Animal Tamer villager profession.
- Backend cleanups.

## [1.11.2] - 2026-10-12

### Fixed

- Performance improvements.

## [1.11.1] - 2026-10-10

### Fixed

- Fixed memory leak.

## [1.11.0] - 2026-09-16

### Fixed

- Fixed issues with pets not respawning on dedicated servers.
- Backend cleanups.

## [1.10.1] - 2026-07-27

### Fixed

- Axolotls no longer eat buckets when being tamed.

## [1.10.0] - 2026-07-23

### Fixed

- Fixed crash with EasyNPCs.
- Collar tags are now enchantable with Curse of Vanishing and Binding.

## [1.9.5] - 2026-07-21

### Fixed

- Fixed wild Fox behaviour.

## [1.9.4] - 2026-07-20

### Changed

- Reworked interaction handler to prioritize modded interactions when shift is held.

## [1.9.3] - 2026-07-08

### Fixed

- Fixed crash with Mekanism cardboard boxes.

## [1.9.2] - 2026-07-07

### Fixed

- Pets without beds now drop collar tags on death.
- Fixed Axolotl data being lost when bucketed.
- Fixed client-server desync for active pet collar enchantments.

## [1.9.1] - 2026-07-06

### Changed

- Pet Beds are now waterloggable.

### Fixed

- Properly fixed pets randomly attacking wild versions of themselves.

## [1.9.0] - 2026-06-22

### Changed

- Switched to `command_whitelist` instead of `command_blacklist` for mobs that can use the trinary command system.

### Fixed

- Reworked and improved pet bed syncing/claiming.

## [1.8.4] - 2026-06-22

### Fixed

- Fixed possible ConcurrentModificationException related to pet beds.

## [1.8.3] - 2026-06-14

### Fixed

- Fixed tamed Axolotls sometimes attacking owners.

## [1.8.2] - 2026-06-14

### Changed

- Added Companions entities to the default blacklist.

### Fixed

- Fixed pet beds not properly clearing.
- Fixed issues with modded tamable horses.

## [1.8.1] - 2026-06-07

### Changed

- Added more entities to the default blacklist (@JuanPacoPedrodelaMar).

## [1.8.0] - 2026-06-02

### Added

- Pets can now be configured to have a "home radius" where they won't wander outside.
- Added more modded entries to the default command blacklist.

### Fixed

- Fixed desync with Fox sitting states.

## [1.7.2] - 2026-05-31

### Fixed

- Fixed typo in the Ice and Fire CE integration.

## [1.7.1] - 2026-05-31

### Fixed

- Additional performance improvements.

### Changed

- Increased enchantability of Collar Tags.

## [1.7.0] - 2026-05-31

### Added

- Added config options to enable/disable every enchantment from the mod.

### Fixed

- Performance improvements.
- Fixed tamed Foxes not sitting when trinary commands are disabled.

## [1.6.1] - 2026-05-30

### Added

- Taming and transforming datapacks can now specify required entity data.
    - Format: `"required_data": "{MyData: 1b}"`

### Fixed

- Fixed further issues with Caverns & Chasms Rats.

## [1.6.0] - 2026-05-30

### Fixed

- Fixed tamed Fox behaviour.
- Fixed issues with Ice & Fire Community Edition.

## [1.5.0] - 2026-05-29

### Changed

- Improved Wayward Lantern performance.

### Fixed

- Fixed Cat sitting model.
- Fixed issues with tamed Wolf AI.
- Fixed crash with Caverns and Chasms Rats.
- Fixed pets sometimes changing variants when using Pet Beds.
- Fixed issues with Scorched Guns mobs.
- Fixed race condition with Wayward Lantern teleportation.

## [1.4.0] - 2026-05-26

### Added

- Ocelots are now tamable like they once were in Vanilla, using raw fishes (anything in the `#minecraft:cat_food` tag).
- Added a config option to disable pet teleportation.
- Added a config option to stop pets from attacking when their health dips below a specific threshold (default 20%).

### Changed

- Added collar tags to `#c:enchantables`.
- Adjusted loot table weights.

### Fixed

- Fixed Feather on a Stick held model not being cast.

## [1.3.1] - 2026-05-16

### Fixed

- Fixed baby animals being unkillable.
- Fixed shifting not bypassing swing through pets.

## [1.3.0] - 2026-05-14

### Added

- Added `command_blacklist` tag for entities that shouldn't use the trinary command system.

### Fixed

- Fixed invalid data crash on loot generation.

## [1.2.0] - 2026-05-14

### Fixed

- Fixed buggy Shield behaviour.
- Fixed various behaviour regressions from Domestication Innovation.

## [1.1.0] - 2026-05-14

### Fixed

- Fixed missing Command Drum recipe.
- Pet Beds now follow the vanilla dye order in the creative tab.
- Fixed Pet Beds not acting as Villager workstations on Fabric.
- Fixed missing tags for some curses.

## [1.0.1] - 2026-05-13

### Fixed

- Renamed "disk jockey" to "disc jockey".

## [1.0.0] - 2026-05-13

- Initial release.