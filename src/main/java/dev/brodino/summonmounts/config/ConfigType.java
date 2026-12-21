package dev.brodino.summonmounts.config;

import dev.brodino.summonmounts.config.data.IntegrationConfig;
import dev.brodino.summonmounts.config.data.MountEntry;
import dev.brodino.summonmounts.config.data.TimingConfig;
import dev.brodino.summonmounts.items.OcarinaTypes;

import java.util.HashMap;
import java.util.List;

public class ConfigType {

    public List<String> allowedDimensions = List.of("minecraft:overworld");
    public TimingConfig time = new TimingConfig();
    public int heightLimit = 256;
    public int distanceLimit = 64;
    public HashMap<OcarinaTypes, Integer> durability = new HashMap<>(){{
        put(OcarinaTypes.INFERIOR, 64);
        put(OcarinaTypes.LESSER, 64);
        put(OcarinaTypes.MEDIUM, 64);
        put(OcarinaTypes.GREATER, 64);
        put(OcarinaTypes.SUPERIOR, 64);
    }};
    public HashMap<OcarinaTypes, Float> foodRepair = new HashMap<>(){{
        put(OcarinaTypes.INFERIOR, 8.0F);
        put(OcarinaTypes.LESSER, 8.0F);
        put(OcarinaTypes.MEDIUM, 8.0F);
        put(OcarinaTypes.GREATER, 8.0F);
        put(OcarinaTypes.SUPERIOR, 8.0F);
    }};
    public List<MountEntry> mounts = List.of(
            new MountEntry("minecraft:donkey", OcarinaTypes.INFERIOR, 0.18000000715255737F),

            new MountEntry("minecraft:mule", OcarinaTypes.LESSER, 0.2200000137090683F),
            new MountEntry("minecraft:llama", OcarinaTypes.LESSER, 0.2200000137090683F),

            new MountEntry("minecraft:horse", OcarinaTypes.MEDIUM, 0.25999999046325684F),

            new MountEntry("mythicmounts:acencia", OcarinaTypes.GREATER, 0.3100000023841858F),
            new MountEntry("mythicmounts:archelon", OcarinaTypes.GREATER, 0.3100000023841858F),
            new MountEntry("mythicmounts:courierbird", OcarinaTypes.GREATER, 0.3100000023841858F),
            new MountEntry("mythicmounts:direwolf", OcarinaTypes.GREATER, 0.3100000023841858F),
            new MountEntry("mythicmounts:geckotoalizard", OcarinaTypes.GREATER, 0.3100000023841858F),
            new MountEntry("mythicmounts:nightmare", OcarinaTypes.GREATER, 0.3100000023841858F),
            new MountEntry("mythicmounts:nudibranch", OcarinaTypes.GREATER, 0.3100000023841858F),
            new MountEntry("mythicmounts:ridinglizard", OcarinaTypes.GREATER, 0.3100000023841858F),

            new MountEntry("mythicmounts:colelytra", OcarinaTypes.SUPERIOR, 0.3100000023841858F),
            new MountEntry("mythicmounts:dragon", OcarinaTypes.SUPERIOR, 0.3100000023841858F),
            new MountEntry("mythicmounts:firebird", OcarinaTypes.SUPERIOR, 0.3100000023841858F),
            new MountEntry("mythicmounts:griffon", OcarinaTypes.SUPERIOR, 0.3100000023841858F),
            new MountEntry("mythicmounts:moth", OcarinaTypes.SUPERIOR, 0.3100000023841858F),
            new MountEntry("mythicmounts:netherbat", OcarinaTypes.SUPERIOR, 0.3100000023841858F)
    );
    public IntegrationConfig integrations = new IntegrationConfig();
}
