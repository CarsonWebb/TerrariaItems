package me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.magicWeapons;

import me.carson.terrariaItems.projectilesFolder.projectiles.AmethystBolt;
import me.carson.terrariaItems.projectilesFolder.projectiles.MagicMissileProjectile;
import me.carson.terrariaItems.projectilesFolder.projectiles.WaterStream;
import me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.Magic;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class AquaScepter extends Magic {

    private final WaterStream waterStream= new WaterStream(plugin);

    public AquaScepter(Plugin plugin) {
        super(plugin,"aqua_scepter.name","#96FF96", Material.PRISMARINE_CRYSTALS,"aqua_scepter","AquaScepter",0,0.9f,4,0,100,7,"aqua_scepter.lore");
    }

    @Override
    public void rightActivate(Player player) {
        if(manaManagerInstance.useMana(player,cost)){
            waterStream.createWaterStream(player,speed,duration);
            player.getWorld().playSound(player.getLocation(), "terraria:magic_use_3", 1.0F, 1.0F);
        }
    }

    public static ItemStack getItem(Plugin plugin) {
        return new AquaScepter(plugin).createItem();
    }

}
