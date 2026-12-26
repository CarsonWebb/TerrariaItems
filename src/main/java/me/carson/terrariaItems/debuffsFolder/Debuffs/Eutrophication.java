package me.carson.terrariaItems.debuffsFolder.Debuffs;

import me.carson.terrariaItems.debuffsFolder.Debuff;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.Set;

public class Eutrophication extends Debuff{

    private static final Set<String> CUSTOM_IMMUNE = Set.of("BossDragon");

    public Eutrophication(Plugin plugin) {
        super(plugin,"Eutrophication",new Particle.DustOptions(Color.fromRGB(39, 111, 150), 1f));
    }

    @Override
    public void applyDebuff(LivingEntity target, int duration) {
        String id = target.getPersistentDataContainer().get(enemyKey, PersistentDataType.STRING);
        if (id != null) {
            if(CUSTOM_IMMUNE.contains(target.getPersistentDataContainer().get(enemyKey, PersistentDataType.STRING))){return;}
        }
        if (getRecord(target, this) == null) {
            spawnParticles(target);
            target.getAttribute(Attribute.MOVEMENT_SPEED).addModifier(new AttributeModifier(new NamespacedKey(plugin,"eutrophication_move_speed"),-99, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        }
        BukkitTask[] task = new BukkitTask[1];
        task[0]= Bukkit.getScheduler().runTaskLater(plugin, () -> {
            cancelDebuff(target);
        }, duration);
        addDebuffList(target,this,task[0]);
    }

    @Override
    public void cancelDebuff(LivingEntity target) {
        target.getAttribute(Attribute.MOVEMENT_SPEED).removeModifier(new AttributeModifier(new NamespacedKey(plugin,"eutrophication_move_speed"),-99, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        removeDebuff(target,this);
    }
}
