package me.carson.terrariaItems.projectilesFolder.projectiles;

import me.carson.terrariaItems.projectilesFolder.Projectile;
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

public class SunfuryProjectile extends Projectile {

    private final float speed = 0.9f;
    private final float duration = 15;
    private static final HashMap<UUID, ItemDisplay> sunfuryMap = new HashMap<>();

    public SunfuryProjectile(Plugin plugin) {
        super(plugin, 10, "sunfury_projectile", "SunfuryProjectile", 0, 0, DamageType.PLAYER_ATTACK, new Particle.DustOptions(Color.fromRGB(200, 18, 34), 0.5f), 0);
    }

    @Override
    public void hitEntityEffect(LivingEntity entity, Player player) {
        if(Math.random()<0.25){
            entity.setFireTicks(60);
        }
    }

    @Override
    public void hitBlockEffect(Block block) {

    }

    public boolean sunfuryExists(Player player){
        return sunfuryMap.get(player.getUniqueId())!=null;
    }

    public void createSunfury(Player player) {
        if(sunfuryExists(player)){
            return;
        }

        Location loc = player.getEyeLocation();
        loc.add(new Vector(0,-0.5,0));
        Vector right = loc.getDirection().crossProduct(new Vector(0, 1, 0)).normalize();
        loc.add(right.multiply(0.3));

        loc.add(loc.getDirection().normalize().multiply(0.2));

        Vector dir = player.getEyeLocation().getDirection();

        dir.normalize().multiply(speed);

        loc.setDirection(dir);

        ItemDisplay proj = (ItemDisplay) player.getWorld().spawnEntity(loc, EntityType.ITEM_DISPLAY);

        ItemStack item = new ItemStack(Material.IRON_NUGGET);
        ItemMeta meta = item.getItemMeta();
        meta.setItemModel(new NamespacedKey("terraria", texture));
        item.setItemMeta(meta);

        proj.setItemStack(item);
        NamespacedKey key = new NamespacedKey(plugin, id);
        proj.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, 1);
        proj.setInterpolationDuration(0);
        proj.setTeleportDuration(2);
        proj.setInterpolationDelay(-1);
        faceDirection(proj, dir);
        sunfuryMap.put(player.getUniqueId(),proj);
        moveSunfuryForward(player, proj, dir);
    }

    public void moveSunfuryForward(Player player, ItemDisplay proj, Vector dir) {
        final int[] tick = {0};
        final Vector[] direction = {dir};
        ArrayList<Entity> hitEntities = new ArrayList<>();

        Bukkit.getScheduler().runTaskTimer(plugin, task -> {
            if (proj.isDead()) {
                task.cancel();
                return;
            }

            tick[0]++;
            if (tick[0] >= duration) {
                moveSunfuryBackwards(player, proj, direction[0]);
                task.cancel();
                return;
            }

            //block handling
            Location now = proj.getLocation();
            Location next = now.clone().add(direction[0]);
            float dist = (float) now.distance(next);

            RayTraceResult result = player.getWorld().rayTrace(now, direction[0], dist, FluidCollisionMode.NEVER, true, 0.3, e -> (e.getType() != proj.getType()) && (e != player) && !(hitEntities.contains(e)));
            if (result != null) {
                if (result.getHitBlock() != null) {
                    if (!result.getHitBlock().isPassable() && result.getHitBlockFace() != null) {
                        moveSunfuryBackwards(player, proj, direction[0]);
                        task.cancel();
                        return;
                    }
                }
                if (result.getHitEntity() != null) {
                    if (result.getHitEntity() instanceof LivingEntity target) {
                        if (target.getType() != EntityType.PLAYER) {
                            target.setNoDamageTicks(0);
                        }
                        DamageSource source = DamageSource.builder(damageType).withCausingEntity(player).withDirectEntity(player).build();
                        target.damage((damage), source);
                        hitEntityEffect(target, player);
                        hitEntities.add(target);
                    }
                }
            }
            Vector norm = direction[0].clone().normalize();
            float yaw = (float) Math.toDegrees(Math.atan2(-norm.getX(), norm.getZ()));
            float pitch = (float) Math.toDegrees(Math.asin(-norm.getY()));
            next.setYaw(yaw);
            next.setPitch(pitch);
            proj.teleport(next);

            drawChain(player,proj);
        }, 1L, 1L);
    }

    private void moveSunfuryBackwards(Player player, ItemDisplay proj, Vector dir) {
        final int[] tick = {0};
        final Vector[] direction = {dir};
        ArrayList<Entity> hitEntities = new ArrayList<>();

        Bukkit.getScheduler().runTaskTimer(plugin, task -> {
            if (proj.isDead()) {
                removeSunfury(player, proj);
                task.cancel();
                return;
            }

            tick[0]++;
            if (tick[0] >= duration*1.5) {
                removeSunfury(player, proj);
                task.cancel();
                return;
            }

            Location returnLoc = player.getEyeLocation();
            returnLoc.add(new Vector(0,-0.5,0));
            Vector right = returnLoc.getDirection().crossProduct(new Vector(0, 1, 0)).normalize();
            returnLoc.add(right.multiply(0.3));

            Vector toPlayer = returnLoc.toVector().subtract(proj.getLocation().toVector());
            direction[0] = toPlayer.normalize().multiply(direction[0].length());

            Location now = proj.getLocation();
            Location next = now.clone().add(direction[0]);
            float dist = (float) now.distance(next);

            RayTraceResult result = player.getWorld().rayTrace(now, direction[0], dist, FluidCollisionMode.NEVER, true, 0.3, e -> (e.getType() != proj.getType()) && !(hitEntities.contains(e)));
            if (result != null) {
                if (result.getHitEntity() == player) {
                    removeSunfury(player, proj);
                    task.cancel();
                    return;
                }
                if (result.getHitEntity() != null) {
                    if (result.getHitEntity() instanceof LivingEntity target) {
                        if (target.getType() != EntityType.PLAYER) {
                            target.setNoDamageTicks(0);
                        }
                        DamageSource source = DamageSource.builder(damageType).withCausingEntity(player).withDirectEntity(player).build();
                        target.damage(damage, source);
                        hitEntityEffect(target, player);
                        hitEntities.add(target);
                    }
                }
            }

            Vector norm = direction[0].clone().normalize();
            float yaw = (float) Math.toDegrees(Math.atan2(-norm.getX(), norm.getZ()));
            float pitch = (float) Math.toDegrees(Math.asin(-norm.getY()));
            next.setYaw(yaw);
            next.setPitch(pitch);
            proj.teleport(next);

            proj.teleport(next);

            drawChain(player,proj);
        }, 1L, 1L);
    }

    private void removeSunfury(Player player, ItemDisplay proj) {
        proj.remove();
        sunfuryMap.remove(player.getUniqueId());
    }

    private void drawChain(Player player, ItemDisplay proj) {
        Location start = player.getEyeLocation();

        start.add(0, -0.6, 0);
        Vector right = start.getDirection().crossProduct(new Vector(0, 1, 0)).normalize();
        start.add(right.multiply(0.3));

        Location end = proj.getLocation();

        Vector between = end.toVector().subtract(start.toVector());
        double distance = between.length();
        Vector step = between.normalize().multiply(0.5); // 0.5 = gap between particles

        Location current = start.clone();
        for (double d = 0; d < distance; d += 0.5) {
            player.getWorld().spawnParticle(Particle.DUST, current, 1, 0, 0, 0, 0,particle);
            current.add(step);
        }
    }

}
