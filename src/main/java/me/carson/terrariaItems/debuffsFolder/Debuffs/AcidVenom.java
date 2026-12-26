package me.carson.terrariaItems.debuffsFolder.Debuffs;

import me.carson.terrariaItems.debuffsFolder.Debuff;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.damage.DamageSource;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class AcidVenom extends Debuff{

    private static final Set<String> CUSTOM_IMMUNE = Set.of("BossDragon");

    public AcidVenom(Plugin plugin) {
        super(plugin,"AcidVenom",new Particle.DustOptions(Color.fromRGB(148, 77, 157), 1f));
    }

    @Override
    public void applyDebuff(LivingEntity target, int duration) {
        String id = target.getPersistentDataContainer().get(enemyKey, PersistentDataType.STRING);
        if (id != null) {
            if(CUSTOM_IMMUNE.contains(target.getPersistentDataContainer().get(enemyKey, PersistentDataType.STRING))){return;}
        }

        if (getRecord(target, this) == null) {
            spawnParticles(target);
        }
        final int[] tick = {0};
        BukkitTask[] task = new BukkitTask[1];
        task[0]= Bukkit.getScheduler().runTaskTimer(plugin,() -> {
            if(target.isDead()){
                task[0].cancel();
            }
            tick[0]++;
            if(tick[0]%5==0){
                target.setNoDamageTicks(0);
                DamageSource source = DamageSource.builder(DamageType.MAGIC).build();
                target.damage(1,source);
                spawnParticles(target,10);
            }
            if (tick[0] >= duration) {
                removeDebuff(target,this);
                task[0].cancel();
            }
        }, 0, 1);
        addDebuffList(target,this,task[0]);
    }

    @Override
    public void cancelDebuff(LivingEntity target) {

    }

}
