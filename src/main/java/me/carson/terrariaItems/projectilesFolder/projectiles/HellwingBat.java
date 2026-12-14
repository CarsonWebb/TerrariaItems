package me.carson.terrariaItems.projectilesFolder.projectiles;

import me.carson.terrariaItems.projectilesFolder.Projectile;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class HellwingBat extends Projectile {

    public HellwingBat(Plugin plugin) {
        super(plugin, 0,  "hellwing_bat", "HellwingBat",99,0, DamageType.ARROW,new Particle.DustOptions(Color.fromRGB(138, 2, 41), 0.5f),0);
    }

    @Override
    public void hitEntityEffect(LivingEntity entity, Player player) {

    }

    @Override
    public void hitBlockEffect(Block block) {

    }
}
