package me.carson.terrariaItems.materialsFolder;


import me.carson.terrariaItems.handlers.ItemRegistry;
import me.carson.terrariaItems.materialsFolder.materials.*;
import me.carson.terrariaItems.materialsFolder.materials.bullets.BubonicRound;
import me.carson.terrariaItems.materialsFolder.materials.bullets.EmptyBullet;
import me.carson.terrariaItems.materialsFolder.materials.bullets.ExplodingBullet;
import me.carson.terrariaItems.materialsFolder.materials.bullets.MusketBall;
import me.carson.terrariaItems.materialsFolder.materials.souls.*;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.HashMap;

public class MaterialManager implements Listener {

    private static MaterialManager instance;
    public final HashMap<String, ItemStack> bulletItemList = new HashMap<>();
    public final ArrayList<Material> materialList = new ArrayList<>();
    public final NamespacedKey bulletKey;
    private final ItemRegistry itemRegistry=ItemRegistry.getInstance();

    public MaterialManager(Plugin plugin) {
        Bukkit.getPluginManager().registerEvents(new ShadowKey(plugin), plugin);

        bulletKey = new NamespacedKey(plugin, "custom_item_id");

        bulletItemList.put("MusketBall", MusketBall.getItem(plugin));
        bulletItemList.put("ExplodingBullet", ExplodingBullet.getItem(plugin));
        bulletItemList.put("BubonicRound", BubonicRound.getItem(plugin));

        materialList.add(new BubonicRound(plugin));
        materialList.add(new EmptyBullet(plugin));
        materialList.add(new ExplodingBullet(plugin));
        materialList.add(new MusketBall(plugin));
        materialList.add(new SoulOfFright(plugin));
        materialList.add(new SoulOfLight(plugin));
        materialList.add(new SoulOfNight(plugin));
        materialList.add(new SoulOfMight(plugin));
        materialList.add(new SoulOfSight(plugin));
        materialList.add(new ArmoredCavefish(plugin));
        materialList.add(new DemoniteBar(plugin));
        materialList.add(new Ebonkoi(plugin));
        materialList.add(new FallenStar(plugin));
        materialList.add(new ForbiddenFragment(plugin));
        materialList.add(new FrostCore(plugin));
        materialList.add(new HallowedBar(plugin));
        materialList.add(new Hellstone(plugin));
        materialList.add(new HellstoneBar(plugin));
        materialList.add(new Hemopiranha(plugin));
        materialList.add(new IllegalGunParts(plugin));
        materialList.add(new Ruby(plugin));
        materialList.add(new UnholyCore(plugin));
        materialList.add(new MolluskHusk(plugin));

        itemRegistry.addFromMaterials(materialList);
    }

    public ItemStack getBulletItem(ItemStack item){
        if(item==null|| !item.hasItemMeta()){return null;}
        String accessoryId= item.getItemMeta().getPersistentDataContainer().get(bulletKey, PersistentDataType.STRING);
        return bulletItemList.get(accessoryId);
    }


    public static void initialize(JavaPlugin plugin) {
        instance = new MaterialManager(plugin);
    }

    public static MaterialManager getInstance() {
        return instance;
    }
}
