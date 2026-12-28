package dev.ddapa.rpg.core.character;

import java.util.Objects;
import java.util.UUID;

/** Persistent identity and class selection for one RPG character. */
public final class CharacterProfile {
    private final UUID playerId;
    private final CharacterClass characterClass;
    private final long createdAt;

    public CharacterProfile(UUID playerId, CharacterClass characterClass, long createdAt) {
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.characterClass = Objects.requireNonNull(characterClass, "characterClass");
        this.createdAt = createdAt;
    }

    public UUID getPlayerId() { return playerId; }
    public CharacterClass getCharacterClass() { return characterClass; }
    public long getCreatedAt() { return createdAt; }
}
