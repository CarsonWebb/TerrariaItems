package me.carson.terrariaItems.projectilesFolder.projectiles;

import me.carson.terrariaItems.projectilesFolder.Projectile;
import me.carson.terrariaItems.weaponsFolder.weapons.gunFolder.guns.Boomstick;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.damage.DamageSource;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.*;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

public class MagicMissileProjectile extends Projectile {

    private static final HashMap<UUID, ItemDisplay> missileMap = new HashMap<>();

    public MagicMissileProjectile(Plugin plugin) {
        super(plugin, 8,  "magic_missile_projectile", "MagicMissileProjectile",0,0, DamageType.LIGHTNING_BOLT,new Particle.DustOptions(Color.fromRGB(0, 150, 255), 1f),0);
    }

    @Override
    public void hitEntityEffect(LivingEntity entity, Player player) {

    }

    @Override
    public void hitBlockEffect(Block block) {

    }

    public boolean missileExists(Player player){
        return missileMap.get(player.getUniqueId())!=null;
    }

    public void fireMissile(Player player,float speed,float duration){
        if(missileExists(player)){
            return;
        }
        player.getWorld().playSound(player.getLocation(), "terraria:falling_star", 0.5F, 1.0F);
        Location loc = player.getEyeLocation();
        loc.add(loc.getDirection().normalize().multiply(0.3));

        Vector dir = player.getEyeLocation().getDirection();

        dir.normalize().multiply(speed);

        loc.setDirection(dir);

        ItemDisplay proj = (ItemDisplay) player.getWorld().spawnEntity(loc, EntityType.ITEM_DISPLAY);

        ItemStack item = new ItemStack(Material.IRON_NUGGET);
        ItemMeta meta=item.getItemMeta();
        meta.setItemModel(new NamespacedKey("terraria", texture));
        item.setItemMeta(meta);

        proj.setItemStack(item);
        NamespacedKey key = new NamespacedKey(plugin, id);
        proj.getPersistentDataContainer().set(key, PersistentDataType.INTEGER,1);
        proj.setInterpolationDuration(0);
        proj.setTeleportDuration(2);
        proj.setInterpolationDelay(-1);
        faceDirection(proj, dir);
        missileMap.put(player.getUniqueId(),proj);
        moveMissile(player,duration,proj,dir);
    }

    private void moveMissile(Player player,float duration,ItemDisplay proj, Vector dir){
        final int[] tick = {0};
        final Vector[] direction = {dir};

        Bukkit.getScheduler().runTaskTimer(plugin, task -> {
            if (proj.isDead()) {
                missileMap.remove(player.getUniqueId());
                task.cancel();
                return;
            }

            tick[0]++;
            if (tick[0] >= duration) {
                proj.remove();
                missileMap.remove(player.getUniqueId());
                task.cancel();
                return;
            }

            direction[0]=getVector(proj.getLocation(),getDestination(player,proj)).normalize().multiply(1);

            //block handling
            Location now = proj.getLocation();
            Location next = now.clone().add(direction[0]);
            float dist= (float) now.distance(next);

            RayTraceResult result= player.getWorld().rayTrace(now,direction[0],dist,FluidCollisionMode.NEVER,true,0.1, e -> (e.getType() != proj.getType())&&(e!=player));
            if(result!=null){
                if(result.getHitBlock()!=null){
                    if(!result.getHitBlock().isPassable() && result.getHitBlockFace()!=null){
                        proj.remove();
                        missileMap.remove(player.getUniqueId());
                        task.cancel();
                        return;
                    }
                }
                if(result.getHitEntity()!=null){
                    if(result.getHitEntity() instanceof LivingEntity target){
                        int temp= target.getMaximumNoDamageTicks();
                        if(target.getType()!=EntityType.PLAYER){
                            target.setMaximumNoDamageTicks(0);
                        }
                        DamageSource source = DamageSource.builder(damageType).withCausingEntity(player).withDirectEntity(player).build();
                        target.damage((damage),source);
                        hitEntityEffect(target,player);
                        target.setMaximumNoDamageTicks(temp);
                        proj.remove();
                        missileMap.remove(player.getUniqueId());
                        task.cancel();
                        return;
                    }
                }
            }
            Vector norm = direction[0].clone().normalize();
            float yaw = (float) Math.toDegrees(Math.atan2(-norm.getX(), norm.getZ()));
            float pitch = (float) Math.toDegrees(Math.asin(-norm.getY()));
            next.setYaw(yaw);
            next.setPitch(pitch);
            proj.teleport(next);

            if (particle != null&&tick[0]>2) {
                proj.getWorld().spawnParticle(Particle.DUST, now, 1, 0, 0, 0, 0,particle);
            }
        }, 1L, 1L);
    }

    private Location getDestination(Player player, ItemDisplay proj){
        RayTraceResult result= player.getWorld().rayTrace(player.getEyeLocation(),player.getEyeLocation().getDirection(),250,FluidCollisionMode.NEVER,true,0.1, e -> (e.getType() != proj.getType())&&(e!=player));
        if(result==null){
            return  player.getEyeLocation().clone().add(player.getEyeLocation().getDirection().clone().multiply(250));
        }else{
            return result.getHitPosition().toLocation(player.getWorld());
        }
    }

    public Vector getVector(Location from, Location to) {
        return to.toVector().subtract(from.toVector());
    }

}
