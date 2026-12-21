package dev.brodino.summonmounts.items;

public enum OcarinaTypes {
    INFERIOR(20.0F, 0.18000000715255737D),
    LESSER(30.0F, 0.2200000137090683D),
    MEDIUM(40.0F, 0.25999999046325684D),
    GREATER(50.0F, 0.3100000023841858D),
    SUPERIOR(50.0F, 0.3100000023841858D);

    private final float defaultMaxHealth;
    private final double defaultSpeed;

    OcarinaTypes(float maxHealth, double speed) {
        this.defaultMaxHealth = maxHealth;
        this.defaultSpeed = speed;
    }

    public float getDefaultMaxHealth() { return this.defaultMaxHealth; }
    public double getDefaultSpeed() { return this.defaultSpeed; }
}
