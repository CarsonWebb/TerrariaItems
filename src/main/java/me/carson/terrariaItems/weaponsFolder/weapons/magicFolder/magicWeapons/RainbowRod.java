package me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.magicWeapons;

import me.carson.terrariaItems.projectilesFolder.projectiles.RainbowRodProjectile;
import me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.Magic;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class RainbowRod extends Magic {

    private final RainbowRodProjectile rainbowRodProjectile= new RainbowRodProjectile(plugin);

    public RainbowRod(Plugin plugin) {
        super(plugin,"rainbow_rod.name","#FF96FF", Material.DIAMOND,"rainbow_rod","RainbowRod",20,3f,0,0,200,21,"rainbow_rod.lore");
    }

    @Override
    public void rightActivate(Player player) {
        if(rainbowRodProjectile.missileExists(player)){return;}
        if(manaManagerInstance.useMana(player,cost)){
            rainbowRodProjectile.fireRainbow(player,duration);
        }
    }

    public static ItemStack getItem(Plugin plugin) {
        return new RainbowRod(plugin).createItem();
    }

}
