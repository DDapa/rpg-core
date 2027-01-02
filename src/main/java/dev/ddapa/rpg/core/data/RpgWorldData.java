package dev.ddapa.rpg.core.data;

import dev.ddapa.rpg.core.character.CharacterClass;
import dev.ddapa.rpg.core.character.CharacterProfile;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/** Server-persistent RPG character registry, stored in the overworld data. */
public final class RpgWorldData extends SavedData {
    private static final String DATA_NAME = "rpg_core_characters";
    private final Map<UUID, CharacterProfile> characters = new HashMap<>();

    public static RpgWorldData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(
                RpgWorldData::load, RpgWorldData::new, DATA_NAME);
    }

    public Optional<CharacterProfile> getCharacter(UUID playerId) {
        return Optional.ofNullable(characters.get(playerId));
    }

    public Map<UUID, CharacterProfile> getCharacters() {
        return Collections.unmodifiableMap(characters);
    }

    public boolean createCharacter(UUID playerId, CharacterClass characterClass) {
        if (characters.containsKey(playerId)) return false;
        characters.put(playerId, new CharacterProfile(playerId, characterClass, System.currentTimeMillis()));
        setDirty();
        return true;
    }

    public boolean addExperience(UUID playerId, long amount) {
        CharacterProfile profile = characters.get(playerId);
        if (profile == null || amount <= 0L) return false;
        boolean changed = profile.addExperience(amount);
        if (changed) setDirty();
        return changed;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        ListTag list = new ListTag();
        for (CharacterProfile profile : characters.values()) {
            CompoundTag entry = new CompoundTag();
            entry.putUUID("PlayerId", profile.getPlayerId());
            entry.putString("Class", profile.getCharacterClass().getId());
            entry.putLong("CreatedAt", profile.getCreatedAt());
            entry.putInt("RpgLevel", profile.getLevel());
            entry.putLong("RpgExperience", profile.getExperience());
            list.add(entry);
        }
        tag.put("Characters", list);
        return tag;
    }

    public static RpgWorldData load(CompoundTag tag) {
        RpgWorldData data = new RpgWorldData();
        ListTag list = tag.getList("Characters", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            CompoundTag entry = list.getCompound(i);
            if (!entry.hasUUID("PlayerId") || !entry.contains("Class", Tag.TAG_STRING)) continue;
            try {
                UUID playerId = entry.getUUID("PlayerId");
                CharacterClass characterClass = CharacterClass.byId(entry.getString("Class"));
                int level = entry.contains("RpgLevel", Tag.TAG_INT) ? entry.getInt("RpgLevel") : 1;
                long experience = entry.contains("RpgExperience", Tag.TAG_LONG) ? entry.getLong("RpgExperience") : 0L;
                data.characters.put(playerId, new CharacterProfile(playerId, characterClass,
                        entry.getLong("CreatedAt"), level, experience));
            } catch (IllegalArgumentException ignored) {
                // Ignore invalid or obsolete entries to keep the world loadable.
            }
        }
        return data;
    }
}
