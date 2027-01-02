package dev.ddapa.rpg.core.character;

import java.util.Objects;
import java.util.UUID;

/** Persistent identity, class selection and progression for one RPG character. */
public final class CharacterProfile {
    private final UUID playerId;
    private final CharacterClass characterClass;
    private final long createdAt;
    private int level;
    private long experience;

    public CharacterProfile(UUID playerId, CharacterClass characterClass, long createdAt) {
        this(playerId, characterClass, createdAt, 1, 0L);
    }

    public CharacterProfile(UUID playerId, CharacterClass characterClass, long createdAt,
                            int level, long experience) {
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.characterClass = Objects.requireNonNull(characterClass, "characterClass");
        this.createdAt = createdAt;
        this.level = Math.max(1, level);
        this.experience = Math.max(0L, experience);
        normalizeProgress();
    }

    public UUID getPlayerId() { return playerId; }
    public CharacterClass getCharacterClass() { return characterClass; }
    public long getCreatedAt() { return createdAt; }
    public int getLevel() { return level; }
    public long getExperience() { return experience; }

    /** XP required to advance from the current level; quadratic growth. */
    public long getExperienceToNextLevel() {
        return 100L + 50L * (long) level * (long) level;
    }

    public boolean addExperience(long amount) {
        if (amount <= 0L) return false;
        long before = experience;
        experience = Math.addExact(experience, amount);
        normalizeProgress();
        return experience != before;
    }

    private void normalizeProgress() {
        while (experience >= getExperienceToNextLevel() && level <  capLevel()) {
            experience -= getExperienceToNextLevel();
            level++;
        }
        if (level >= capLevel()) experience = 0L;
    }

    private static int capLevel() { return 100; }
}
