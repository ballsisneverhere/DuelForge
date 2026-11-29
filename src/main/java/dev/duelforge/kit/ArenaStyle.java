package dev.duelforge.kit;

import org.bukkit.configuration.ConfigurationSection;

/**
 * Look of the flat arena that is built for a kit (kits.yml: arena: {...}).
 * type: flat (walled field), platform (floating square, fall = death) or sumo (small round floating ring).
 */
public final class ArenaStyle {
    public String name = "&7Arena";
    public String type = "flat";
    public String floor = "STONE", floor2 = "STONE", accent = "STONE", wall = "STONE", pillar = "STONE", light = "NONE";
    public int size = 22;
    public int wallHeight = 3;
    /** 1 = extra tall pillars for cover (used by kits with a bow / crossbow). */
    public int cover = 0;

    public static ArenaStyle parse(ConfigurationSection s) {
        ArenaStyle a = new ArenaStyle();
        a.name = s.getString("name", a.name);
        a.type = s.getString("type", "flat").toLowerCase();
        a.floor = s.getString("floor", a.floor);
        a.floor2 = s.getString("floor2", a.floor);
        a.accent = s.getString("accent", a.floor2);
        a.wall = s.getString("wall", a.floor);
        a.pillar = s.getString("pillar", a.wall);
        a.light = s.getString("light", a.light);
        a.size = Math.max(10, Math.min(40, s.getInt("size", a.size)));
        a.wallHeight = Math.max(1, Math.min(8, s.getInt("wall-height", a.wallHeight)));
        a.cover = Math.max(0, Math.min(1, s.getInt("cover", 0)));
        return a;
    }
}
