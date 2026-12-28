# RPG Core

Central character data module for the modular Minecraft RPG server.

## Target
- Minecraft 1.18.2
- Forge 40.3.12
- Java 17

## Current foundation
- Defines Warrior, Archer and Priest class profiles.
- Defines class weapon access: Warrior (sword, knuckles), Archer (bow), Priest (staff).
- Stores one character per Minecraft player UUID in overworld SavedData.
- Prevents creating a second character for the same UUID.
- Class selection is stored in the character profile and has no ordinary in-game change operation.

## Relative class profiles
These are balancing tiers, not final gameplay values:
- Warrior: health 2, mana 2, damage 2.
- Archer: health 1, mana 1, damage 3.
- Priest: health 1, mana 3, damage 2 (magical).

Concrete health, mana and damage numbers will be set when the combat/stat systems are implemented.

## Skills
Skill definitions and execution belong to the future `rpg-skills` module. This core provides class identity for associating four starter skills with each class.

## Build
Use Java 17 and Gradle 7.5.1: `gradle --no-daemon build`.
