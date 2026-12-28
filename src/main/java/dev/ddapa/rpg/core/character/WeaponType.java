package dev.ddapa.rpg.core.character;

import java.util.EnumSet;
import java.util.Set;

public enum WeaponType {
    SWORD, KNUCKLES, BOW, STAFF;

    public static Set<WeaponType> availableFor(CharacterClass characterClass) {
        switch (characterClass) {
            case WARRIOR: return EnumSet.of(SWORD, KNUCKLES);
            case ARCHER: return EnumSet.of(BOW);
            case PRIEST: return EnumSet.of(STAFF);
            default: throw new IllegalStateException("Unhandled class: " + characterClass);
        }
    }

    public static boolean isAllowed(CharacterClass characterClass, WeaponType weapon) {
        return availableFor(characterClass).contains(weapon);
    }
}
