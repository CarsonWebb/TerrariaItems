package me.carson.terrariaItems.debuffsFolder;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import me.carson.terrariaItems.accesoryFolder.AccessoryManager;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.*;

public abstract class Debuff implements Listener {

    public final Plugin plugin;
    protected final String debuffID;
    protected final Particle.DustOptions particle;
    private record debuffRecord(Debuff debuff,BukkitTask task) {}
    private final Multimap<LivingEntity, debuffRecord> debuffList= ArrayListMultimap.create();
    public final NamespacedKey enemyKey;

    protected AccessoryManager accessoryManager() {
        return AccessoryManager.getInstance();
    }

    public Debuff(Plugin plugin,String debuffID, Particle.DustOptions particle){
        this.plugin=plugin;
        this.debuffID=debuffID;
        this.particle = particle;

        enemyKey = new NamespacedKey(plugin, "custom_enemy");
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    public abstract void applyDebuff(LivingEntity target, int duration);

    public abstract void cancelDebuff(LivingEntity target);

    public void spawnParticles(LivingEntity entity){
        entity.getWorld().spawnParticle(Particle.DUST, entity.getEyeLocation(), 30, 0.5, 0.5, 0.5, 0,particle);
    }

    public void spawnParticles(LivingEntity entity,int count){
        entity.getWorld().spawnParticle(Particle.DUST, entity.getEyeLocation(), count, 0.5, 0.5, 0.5, 0,particle);
    }

    public debuffRecord getRecord(LivingEntity entity,Debuff debuff){
        if(!debuffList.containsKey(entity)){
            return null;
        } else{
            for(debuffRecord record: debuffList.get(entity)){
                if(Objects.equals(record.debuff, debuff)){
                    return record;
                }
            }
        }
        return null;
    }

    public void addDebuffList(LivingEntity entity, Debuff debuff, BukkitTask bukkitTask){
        debuffRecord record= getRecord(entity,debuff);
        if(record!=null){
            record.task.cancel();
            debuffList.remove(entity,record);
        }
        debuffList.put(entity,new debuffRecord(debuff,bukkitTask));
    }

    public void removeDebuff(LivingEntity entity, Debuff debuff){
        debuffRecord record= getRecord(entity,debuff);
        if(record!=null){
            record.task.cancel();
            debuffList.remove(entity,record);
        }
    }

    public Boolean hasDebuff(LivingEntity entity, Debuff debuffID){
        if(!debuffList.containsKey(entity)){return false;}
        for(debuffRecord record:debuffList.get(entity)){
            if(record.debuff.equals(debuffID)){
                return true;
            }
        }
        return false;
    }

    private void clearAll(LivingEntity entity) {
        Collection<debuffRecord> removed = debuffList.removeAll(entity); // detached copy
        for (debuffRecord record : removed) {
            record.task.cancel();
            record.debuff.cancelDebuff(entity);
        }
    }

    @EventHandler
    public void onPLayerJoin(PlayerJoinEvent event) {
        clearAll(event.getPlayer());
    }

    @EventHandler
    public void onPlayerRespawn(PlayerRespawnEvent event) {
        clearAll(event.getPlayer());
    }

}
