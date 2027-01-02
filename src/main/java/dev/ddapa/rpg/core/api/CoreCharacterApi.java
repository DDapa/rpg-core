package dev.ddapa.rpg.core.api;

import dev.ddapa.rpg.api.RpgApi;
import dev.ddapa.rpg.api.character.CharacterCreationResult;
import dev.ddapa.rpg.api.character.CharacterData;
import dev.ddapa.rpg.core.character.CharacterClass;
import dev.ddapa.rpg.core.character.CharacterProfile;
import dev.ddapa.rpg.core.data.RpgWorldData;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public final class CoreCharacterApi implements RpgApi {
    @Override
    public Optional<CharacterData> getCharacter(ServerPlayer player) {
        if (player == null || player.getServer() == null) return Optional.empty();
        return RpgWorldData.get(player.getServer()).getCharacter(player.getUUID()).map(this::toApiData);
    }

    @Override
    public CharacterCreationResult createCharacter(ServerPlayer player, String classId) {
        if (player == null || player.getServer() == null) return CharacterCreationResult.INVALID_PLAYER;
        final CharacterClass characterClass;
        try {
            characterClass = CharacterClass.byId(classId == null ? "" : classId);
        } catch (IllegalArgumentException ex) {
            return CharacterCreationResult.INVALID_CLASS;
        }
        boolean created = RpgWorldData.get(player.getServer()).createCharacter(player.getUUID(), characterClass);
        return created ? CharacterCreationResult.CREATED : CharacterCreationResult.ALREADY_EXISTS;
    }

    @Override
    public boolean addExperience(ServerPlayer player, long amount) {
        if (player == null || player.getServer() == null || amount <= 0L) return false;
        return RpgWorldData.get(player.getServer()).addExperience(player.getUUID(), amount);
    }

    private CharacterData toApiData(CharacterProfile profile) {
        return new CharacterData(profile.getPlayerId(), profile.getCharacterClass().getId(),
                profile.getCharacterClass().getDisplayName(), profile.getCreatedAt(),
                profile.getLevel(), profile.getExperience(), profile.getExperienceToNextLevel());
    }
}
