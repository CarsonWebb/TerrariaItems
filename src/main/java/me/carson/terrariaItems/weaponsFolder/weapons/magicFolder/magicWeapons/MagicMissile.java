package me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.magicWeapons;

import me.carson.terrariaItems.projectilesFolder.projectiles.AmethystBolt;
import me.carson.terrariaItems.projectilesFolder.projectiles.MagicMissileProjectile;
import me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.Magic;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class MagicMissile extends Magic {

    private final MagicMissileProjectile magicMissileProjectile= new MagicMissileProjectile(plugin);

    public MagicMissile(Plugin plugin) {
        super(plugin,"magic_missile.name","#96FF96", Material.AMETHYST_SHARD,"magic_missile","MagicMissile",20,1.2f,8,0,200,14,"magic_missile.lore");
    }

    @Override
    public void rightActivate(Player player) {
        if(magicMissileProjectile.missileExists(player)){return;}
        if(manaManagerInstance.useMana(player,cost)){
            magicMissileProjectile.fireMissile(player,speed,duration);
        }
    }

    public static ItemStack getItem(Plugin plugin) {
        return new MagicMissile(plugin).createItem();
    }

}
