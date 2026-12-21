package dev.brodino.summonmounts.config.data;

import dev.brodino.summonmounts.items.OcarinaTypes;

public class MountEntry {

    public String id;
    public OcarinaTypes ocarina;
    public double speed;

    public MountEntry(String id, OcarinaTypes ocarina, double speed) {
        this.id = id;
        this.ocarina = ocarina;
        this.speed = speed;
    }
}
