package dev.ddapa.rpg.core.character;

/** Permanent class choice made when a character is created. */
public enum CharacterClass {
    WARRIOR("warrior", "Воин", 2, 2, 2, DamageType.PHYSICAL),
    ARCHER("archer", "Лучник", 1, 1, 3, DamageType.PHYSICAL),
    PRIEST("priest", "Жрец", 1, 3, 2, DamageType.MAGICAL);

    private final String id;
    private final String displayName;
    private final int healthProfile;
    private final int manaProfile;
    private final int damageProfile;
    private final DamageType primaryDamageType;

    CharacterClass(String id, String displayName, int healthProfile, int manaProfile,
                   int damageProfile, DamageType primaryDamageType) {
        this.id = id;
        this.displayName = displayName;
        this.healthProfile = healthProfile;
        this.manaProfile = manaProfile;
        this.damageProfile = damageProfile;
        this.primaryDamageType = primaryDamageType;
    }

    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public int getHealthProfile() { return healthProfile; }
    public int getManaProfile() { return manaProfile; }
    public int getDamageProfile() { return damageProfile; }
    public DamageType getPrimaryDamageType() { return primaryDamageType; }

    public static CharacterClass byId(String id) {
        for (CharacterClass value : values()) {
            if (value.id.equalsIgnoreCase(id)) return value;
        }
        throw new IllegalArgumentException("Unknown character class: " + id);
    }
}
