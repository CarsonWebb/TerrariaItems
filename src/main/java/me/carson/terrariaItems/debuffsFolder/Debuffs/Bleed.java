package me.carson.terrariaItems.debuffsFolder.Debuffs;

import me.carson.terrariaItems.debuffsFolder.Debuff;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.damage.DamageSource;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.Set;

public class Bleed extends Debuff{

    private static final Set<String> CUSTOM_IMMUNE = Set.of("BossDragon","BossWither","UndeadMiner","RuneWizard","BossWarden","ArmoredSkeleton","IceGolem","PossessedArmor","SkeletonArcher","SandElemental","Werewolf","Tim");
    private static final Set<EntityType> VANILLA_IMMUNE = Set.of(EntityType.BEE,EntityType.SKELETON,EntityType.WITHER_SKELETON,EntityType.SKELETON_HORSE,EntityType.SLIME,EntityType.VEX,EntityType.ALLAY,EntityType.IRON_GOLEM);

    public Bleed(Plugin plugin) {
        super(plugin,"Bleed",new Particle.DustOptions(Color.fromRGB(255, 27, 5), 1f));
    }

    @Override
    public void applyDebuff(LivingEntity target, int duration) {
        String id = target.getPersistentDataContainer().get(enemyKey, PersistentDataType.STRING);
        if (id != null) {
            if(CUSTOM_IMMUNE.contains(target.getPersistentDataContainer().get(enemyKey, PersistentDataType.STRING))){return;}
        }
        if(VANILLA_IMMUNE.contains(target.getType())){return;}
        if(target instanceof Player player){
            if(accessoryManager().hasAccessory(player,"AdhesiveBandage")){return;}
            if(accessoryManager().hasAccessory(player,"MedicatedBandage")){return;}
            if(accessoryManager().hasAccessory(player,"AnkhCharm")){return;}
            if(accessoryManager().hasAccessory(player,"AnkhShield")){return;}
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
            if(tick[0]%20==0){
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

    @EventHandler
    public void onRegen(EntityRegainHealthEvent event) {
        if (!(event.getEntity() instanceof LivingEntity entity)) return;
        if(hasDebuff(entity,this)){
            event.setCancelled(true);
        }
    }

}
