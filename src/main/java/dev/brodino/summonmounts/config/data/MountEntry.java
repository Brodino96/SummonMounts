package dev.brodino.summonmounts.config.data;

import dev.brodino.summonmounts.items.OcarinaTypes;

public class MountEntry {

    public String id;
    public OcarinaTypes ocarina;
    public float speed;

    public MountEntry(String id, OcarinaTypes ocarina, float speed) {
        this.id = id;
        this.ocarina = ocarina;
        this.speed = speed;
    }
}
