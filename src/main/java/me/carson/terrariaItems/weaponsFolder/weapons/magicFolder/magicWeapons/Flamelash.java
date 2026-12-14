package me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.magicWeapons;

import me.carson.terrariaItems.projectilesFolder.projectiles.FlamelashProjectile;
import me.carson.terrariaItems.projectilesFolder.projectiles.MagicMissileProjectile;
import me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.Magic;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class Flamelash extends Magic {

    private final FlamelashProjectile flamelashProjectile= new FlamelashProjectile(plugin);

    public Flamelash(Plugin plugin) {
        super(plugin,"flamelash.name","#FFC896", Material.BLAZE_ROD,"flamelash","Flamelash",20,1.5f,0,0,200,21,"flamelash.lore");
    }

    @Override
    public void rightActivate(Player player) {
        if(flamelashProjectile.missileExists(player)){return;}
        if(manaManagerInstance.useMana(player,cost)){
            flamelashProjectile.fireFlamelash(player,speed,duration);
        }
    }

    public static ItemStack getItem(Plugin plugin) {
        return new Flamelash(plugin).createItem();
    }

}
