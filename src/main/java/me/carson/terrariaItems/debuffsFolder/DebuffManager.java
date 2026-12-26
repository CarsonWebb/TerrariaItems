package me.carson.terrariaItems.debuffsFolder;

import me.carson.terrariaItems.debuffsFolder.Debuffs.*;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;

public class DebuffManager {

    private final Map<String,Debuff> debuffMap=new HashMap<>();
    private static DebuffManager instance;
    public final Plugin plugin;

    public DebuffManager(Plugin plugin){
        this.plugin = plugin;

        debuffMap.put("Freezing",new Freezing(plugin));
        debuffMap.put("Ichor",new Ichor(plugin));
        debuffMap.put("AcidVenom",new AcidVenom(plugin));
        debuffMap.put("Eutrophication",new Eutrophication(plugin));
        debuffMap.put("BrokenArmor",new BrokenArmor(plugin));
        debuffMap.put("Bleed",new Bleed(plugin));
        debuffMap.put("Frostbite",new Frostbite(plugin));
    }

    public Debuff getDebuff(String debuffID){
        return debuffMap.get(debuffID);
    }

    public static void initialize(JavaPlugin plugin) {
        instance = new DebuffManager(plugin);
    }

    public static DebuffManager getInstance() {
        return instance;
    }

}
