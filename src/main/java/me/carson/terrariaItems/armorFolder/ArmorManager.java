package me.carson.terrariaItems.armorFolder;

import me.carson.terrariaItems.armorFolder.armors.cactusArmor.CactusBoots;
import me.carson.terrariaItems.armorFolder.armors.cactusArmor.CactusChestplate;
import me.carson.terrariaItems.armorFolder.armors.cactusArmor.CactusHelmet;
import me.carson.terrariaItems.armorFolder.armors.cactusArmor.CactusLeggings;
import me.carson.terrariaItems.armorFolder.armors.desertProwlerArmor.DesertProwlerHat;
import me.carson.terrariaItems.armorFolder.armors.desertProwlerArmor.DesertProwlerLeggings;
import me.carson.terrariaItems.armorFolder.armors.desertProwlerArmor.DesertProwlerPants;
import me.carson.terrariaItems.armorFolder.armors.desertProwlerArmor.DesertProwlerShirt;
import me.carson.terrariaItems.armorFolder.armors.forbiddenArmor.*;
import me.carson.terrariaItems.armorFolder.armors.frostArmor.FrostBoots;
import me.carson.terrariaItems.armorFolder.armors.frostArmor.FrostBreastplate;
import me.carson.terrariaItems.armorFolder.armors.frostArmor.FrostHelmet;
import me.carson.terrariaItems.armorFolder.armors.frostArmor.FrostLeggings;
import me.carson.terrariaItems.armorFolder.armors.hallowedArmor.*;
import me.carson.terrariaItems.armorFolder.armors.jungleArmor.JungleHat;
import me.carson.terrariaItems.armorFolder.armors.jungleArmor.JungleLeggings;
import me.carson.terrariaItems.armorFolder.armors.jungleArmor.JunglePants;
import me.carson.terrariaItems.armorFolder.armors.jungleArmor.JungleShirt;
import me.carson.terrariaItems.armorFolder.armors.molluskArmor.*;
import me.carson.terrariaItems.armorFolder.armors.moltenArmor.*;
import me.carson.terrariaItems.armorFolder.armors.necroArmor.NecroBreastplate;
import me.carson.terrariaItems.armorFolder.armors.necroArmor.NecroGreaves;
import me.carson.terrariaItems.armorFolder.armors.necroArmor.NecroHelmet;
import me.carson.terrariaItems.armorFolder.armors.necroArmor.NecroLeggings;
import me.carson.terrariaItems.armorFolder.armors.shadowArmor.*;
import me.carson.terrariaItems.armorFolder.armors.timArmor.WizardHat;
import me.carson.terrariaItems.armorFolder.armors.umbraphileArmor.*;
import me.carson.terrariaItems.debuffsFolder.DebuffManager;
import me.carson.terrariaItems.handlers.ItemRegistry;
import me.carson.terrariaItems.listeners.ArmorChangeEvent;
import org.bukkit.Bukkit;
import org.bukkit.GameRule;
import org.bukkit.NamespacedKey;
import org.bukkit.damage.DamageType;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.projectiles.ProjectileSource;

import java.util.*;

public class ArmorManager implements Listener {

    private final HashMap<String, Armor> armorList = new HashMap<>();
    private final NamespacedKey armorKey;
    protected final Plugin plugin;
    private static ArmorManager instance;
    private final ItemRegistry itemRegistry=ItemRegistry.getInstance();
    public final DebuffManager debuffManager=DebuffManager.getInstance();
    private final NamespacedKey armorIDKey;
    private static final Set<EntityDamageEvent.DamageCause> HALLOWED_COUNTERABLE_CAUSES = Set.of(
            EntityDamageEvent.DamageCause.ENTITY_ATTACK,
            EntityDamageEvent.DamageCause.PROJECTILE,
            EntityDamageEvent.DamageCause.ENTITY_EXPLOSION,
            EntityDamageEvent.DamageCause.ENTITY_SWEEP_ATTACK,
            EntityDamageEvent.DamageCause.LIGHTNING,
            EntityDamageEvent.DamageCause.MAGIC,
            EntityDamageEvent.DamageCause.SONIC_BOOM,
            EntityDamageEvent.DamageCause.DRAGON_BREATH
    );
    private static final Set<EntityDamageEvent.DamageCause> MOLTEN_COUNTERABLE_CAUSES = Set.of(
            EntityDamageEvent.DamageCause.FIRE_TICK,
            EntityDamageEvent.DamageCause.CAMPFIRE,
            EntityDamageEvent.DamageCause.FIRE
    );

    public ArmorManager(Plugin plugin) {
        armorKey = new NamespacedKey(plugin, "custom_item_id");
        armorIDKey=new NamespacedKey(plugin, "armor_id");
        this.plugin=plugin;

        armorList.put("ShadowHelmet",new ShadowHelmet(plugin));
        armorList.put("ShadowScalemail",new ShadowScalemail(plugin));
        armorList.put("ShadowLeggings",new ShadowLeggings(plugin));
        armorList.put("ShadowGreaves",new ShadowGreaves(plugin));
        armorList.put("ShadowElytra",new ShadowElytra(plugin));
        armorList.put("MoltenHelmet",new MoltenHelmet(plugin));
        armorList.put("MoltenChestplate",new MoltenChestplate(plugin));;
        armorList.put("MoltenLeggings",new MoltenLeggings(plugin));
        armorList.put("MoltenBoots",new MoltenBoots(plugin));
        armorList.put("MoltenElytra",new MoltenElytra(plugin));
        armorList.put("HallowedHelmet",new HallowedHelmet(plugin));
        armorList.put("HallowedMask",new HallowedMask(plugin));
        armorList.put("HallowedHeadgear",new HallowedHeadgear(plugin));
        armorList.put("HallowedChestplate",new HallowedChestplate(plugin));
        armorList.put("HallowedLeggings",new HallowedLeggings(plugin));
        armorList.put("HallowedBoots",new HallowedBoots(plugin));
        armorList.put("HallowedElytra",new HallowedElytra(plugin));
        armorList.put("CactusHelmet",new CactusHelmet(plugin));
        armorList.put("CactusChestplate",new CactusChestplate(plugin));
        armorList.put("CactusLeggings",new CactusLeggings(plugin));
        armorList.put("CactusBoots",new CactusBoots(plugin));
        armorList.put("JungleHat",new JungleHat(plugin));
        armorList.put("JungleShirt",new JungleShirt(plugin));
        armorList.put("JungleLeggings",new JungleLeggings(plugin));
        armorList.put("JunglePants",new JunglePants(plugin));
        armorList.put("NecroHelmet",new NecroHelmet(plugin));
        armorList.put("NecroBreastplate",new NecroBreastplate(plugin));
        armorList.put("NecroLeggings",new NecroLeggings(plugin));
        armorList.put("NecroGreaves",new NecroGreaves(plugin));
        armorList.put("ForbiddenMask",new ForbiddenMask(plugin));
        armorList.put("ForbiddenRobes",new ForbiddenRobes(plugin));
        armorList.put("ForbiddenLeggings",new ForbiddenLeggings(plugin));
        armorList.put("ForbiddenTreads",new ForbiddenTreads(plugin));
        armorList.put("FrostHelmet",new FrostHelmet(plugin));
        armorList.put("FrostBreastplate",new FrostBreastplate(plugin));
        armorList.put("FrostLeggings",new FrostLeggings(plugin));
        armorList.put("FrostBoots",new FrostBoots(plugin));
        armorList.put("WizardHat",new WizardHat(plugin));
        armorList.put("DesertProwlerHat",new DesertProwlerHat(plugin));
        armorList.put("DesertProwlerShirt",new DesertProwlerShirt(plugin));
        armorList.put("DesertProwlerLeggings",new DesertProwlerLeggings(plugin));
        armorList.put("DesertProwlerPants",new DesertProwlerPants(plugin));
        armorList.put("ForbiddenCirclet",new ForbiddenCirclet(plugin));
        armorList.put("UmbraphileBoots",new UmbraphileBoots(plugin));
        armorList.put("UmbraphileHood",new UmbraphileHood(plugin));
        armorList.put("UmbraphileLeggings",new UmbraphileLeggings(plugin));
        armorList.put("UmbraphileRegalia",new UmbraphileRegalia(plugin));
        armorList.put("UmbraphileElytra",new UmbraphileElytra(plugin));
        armorList.put("MolluskShellmet",new MolluskShellmet(plugin));
        armorList.put("MolluskShellplate",new MolluskShellplate(plugin));
        armorList.put("MolluskShelleggings",new MolluskShelleggings(plugin));
        armorList.put("MolluskBoots",new MolluskBoots(plugin));
        armorList.put("MolluskElytra",new MolluskElytra(plugin));


        itemRegistry.addFromArmor(armorList);
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    public Armor getArmorPiece(ItemStack item){
        if(item==null|| !item.hasItemMeta()){return null;}
        String armorId= item.getItemMeta().getPersistentDataContainer().get(armorKey, PersistentDataType.STRING);
        return armorList.get(armorId);
    }

    @EventHandler
    public void onArmorChange(ArmorChangeEvent event){
        Player player = event.getPlayer();
        ItemStack old = event.getOldItem();
        ItemStack current = event.getNewItem();
        if(getArmorPiece(old)!=null){getArmorPiece(old).deactivateArmorEffect(player);}
        if(getArmorPiece(current)!=null){getArmorPiece(current).activateArmorEffect(player);}
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        if(player.getWorld().getGameRuleValue(GameRule.KEEP_INVENTORY)){return;}
        for (ItemStack armor : player.getInventory().getArmorContents()) {
            if(getArmorPiece(armor)!=null){
                getArmorPiece(armor).deactivateArmorEffect(player);}
        }
    }

    @EventHandler
    public void onAttack(EntityDamageByEntityEvent event){
        DamageType damageType=event.getDamageSource().getDamageType();
        if ((event.getDamager() instanceof Player player)){
            String armorSet= getArmorSet(player);
            if(armorSet==null){return;}
            switch (armorSet){
                case "frost_armor" -> {
                    if(damageType==DamageType.ARROW||damageType==DamageType.PLAYER_ATTACK){
                        debuffManager.getDebuff("Frostbite").applyDebuff((LivingEntity) event.getEntity(),100);
                    }else if(event.getDamager() instanceof Projectile projectile) {
                        ProjectileSource source = projectile.getShooter();
                        if (!(source ==player)) {return;}
                        debuffManager.getDebuff("Frostbite").applyDebuff((LivingEntity) event.getEntity(),100);
                    }
                }
                default -> {
                    return;
                }
            }
        } else if ((event.getEntity() instanceof Player player)) {
            String armorSet= getArmorSet(player);
            if(armorSet==null){return;}
            switch (armorSet){
                case "cactus_armor" -> {
                    if(!(event.getDamager() instanceof LivingEntity entity)){return;}
                    entity.damage(4,player);
                }
                default -> {
                    return;
                }
            }
        }else if((event.getDamager() instanceof AbstractArrow arrow)){
            if (!(arrow.getShooter() instanceof Player player)) return;
            if(damageType==DamageType.TRIDENT){return;}
            String armorSet= getArmorSet(player);
            if(armorSet==null){return;}
            switch (armorSet){
                case "frost_armor" -> {
                    debuffManager.getDebuff("Frostbite").applyDebuff((LivingEntity) event.getEntity(),100);
                }
                default -> {
                    return;
                }
            }
        }
    }

    @EventHandler
    public void onPlayerDamage(EntityDamageEvent event){
        if ((event.getEntity() instanceof Player player)) {
            String armorSet= getArmorSet(player);
            if(armorSet==null){return;}
            switch (armorSet){
                case "molten_armor" ->{
                    if(MOLTEN_COUNTERABLE_CAUSES.contains(event.getCause())){
                        event.setCancelled(true);
                    }
                }
                case "hallowed_armor" -> {
                    if(event.getCause() != EntityDamageEvent.DamageCause.ENTITY_ATTACK){return;}
                    PlayerInventory inv = player.getInventory();
                    ItemStack chestplate =inv.getChestplate();
                    if(chestplate==null){return;}
                    if(!player.hasCooldown(chestplate)){
                        if (HALLOWED_COUNTERABLE_CAUSES.contains(event.getCause())){
                            player.setCooldown(chestplate,600);
                            event.setCancelled(true);
                        }
                    }
                }
                default -> {
                    return;
                }
            }
        }
    }

    private String getArmorSet(Player player){
        PlayerInventory inv = player.getInventory();

        ItemStack helmet = inv.getHelmet();
        ItemStack chest = inv.getChestplate();
        ItemStack legs = inv.getLeggings();
        ItemStack boots = inv.getBoots();
        if(helmet==null||chest==null||legs==null||boots==null){return null;}

        ItemMeta hMeta = helmet.getItemMeta();
        ItemMeta cMeta = chest.getItemMeta();
        ItemMeta lMeta = legs.getItemMeta();
        ItemMeta bMeta = boots.getItemMeta();
        if(hMeta==null||cMeta==null||lMeta==null||bMeta==null){return null;}

        String hID= hMeta.getPersistentDataContainer().get(armorIDKey,PersistentDataType.STRING);
        String cID= hMeta.getPersistentDataContainer().get(armorIDKey,PersistentDataType.STRING);
        String lID= hMeta.getPersistentDataContainer().get(armorIDKey,PersistentDataType.STRING);
        String bID= hMeta.getPersistentDataContainer().get(armorIDKey,PersistentDataType.STRING);
        if(hID==null||cID==null||lID==null||bID==null){return null;}

        if(hID.equals(cID)&&hID.equals(lID)&&hID.equals(bID)){
            return hID;
        }
        return null;
    }

    public static void initialize(JavaPlugin plugin) {
        instance = new ArmorManager(plugin);
    }

    public static ArmorManager getInstance() {
        return instance;
    }
}
