package me.carson.terrariaItems.handlers;

import me.carson.terrariaItems.accesoryFolder.accessories.*;
import me.carson.terrariaItems.materialsFolder.materials.ShadowKey;
import me.carson.terrariaItems.miscFolder.fishingRods.FiberglassFishingPole;
import me.carson.terrariaItems.toolFolder.tools.LivingWoodWand;
import me.carson.terrariaItems.toolFolder.tools.MagicMirror;
import me.carson.terrariaItems.toolFolder.tools.potions.MagicPowerPotion;
import me.carson.terrariaItems.toolFolder.tools.potions.TitanPotion;
import me.carson.terrariaItems.weaponsFolder.weapons.bowFolder.bows.HellwingBow;
import me.carson.terrariaItems.weaponsFolder.weapons.gunFolder.guns.Blowpipe;
import me.carson.terrariaItems.weaponsFolder.weapons.gunFolder.guns.Boomstick;
import me.carson.terrariaItems.weaponsFolder.weapons.gunFolder.guns.Handgun;
import me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.magicWeapons.*;
import me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.melee.*;
import me.carson.terrariaItems.weaponsFolder.weapons.throwableFolder.throwablesFolder.Dynamite;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Container;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockDispenseLootEvent;
import org.bukkit.event.world.LootGenerateEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionType;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

public class DatapackLootHandler implements Listener {

    private final Plugin plugin;
    private final ArrayList<ItemStack> skyIslandPrimary=new ArrayList<>();
    private final ArrayList<ItemStack> jungleShrinePrimary=new ArrayList<>();
    private final ArrayList<ItemStack> cabinPrimary=new ArrayList<>();
    private final ArrayList<ItemStack> dungeonPrimary=new ArrayList<>();
    private final ArrayList<ItemStack> dungeonSecondary=new ArrayList<>();
    private final ArrayList<ItemStack> netherPotions=new ArrayList<>();
    private final ArrayList<ItemStack> shadowPrimary=new ArrayList<>();
    private final ArrayList<ItemStack> surfacePrimary=new ArrayList<>();
    private final ArrayList<ItemStack> pyramidPrimary=new ArrayList<>();

    public DatapackLootHandler(Plugin plugin){
        this.plugin=plugin;

        ItemStack fireRes = new ItemStack(Material.POTION);
        PotionMeta fireMeta = (PotionMeta) fireRes.getItemMeta();
        fireMeta.setBasePotionType(PotionType.FIRE_RESISTANCE);
        fireRes.setItemMeta(fireMeta);

        ItemStack featherFall = new ItemStack(Material.POTION);
        PotionMeta featherMeta = (PotionMeta) featherFall.getItemMeta();
        featherMeta.setBasePotionType(PotionType.SLOW_FALLING);
        featherFall.setItemMeta(featherMeta);

        ItemStack invis = new ItemStack(Material.POTION);
        PotionMeta invisMeta = (PotionMeta) invis.getItemMeta();
        invisMeta.setBasePotionType(PotionType.INVISIBILITY);
        invis.setItemMeta(invisMeta);

        skyIslandPrimary.addAll(Set.of(Starfury.getItem(plugin),RedBalloon.getItem(plugin),LuckyHorseshoe.getItem(plugin)));
        jungleShrinePrimary.addAll(Set.of(AnkletOfTheWind.getItem(plugin),Boomstick.getItem(plugin),FeralClaws.getItem(plugin),FiberglassFishingPole.getItem(plugin)));
        cabinPrimary.addAll(Set.of(BandOfRegeneration.getItem(plugin),MagicMirror.getItem(plugin),CloudInABottle.getItem(plugin),LavaCharm.getItem(plugin), Mace.getItem(plugin)));
        dungeonPrimary.addAll(Set.of(CobaltShield.getItem(plugin), Handgun.getItem(plugin), Muramasa.getItem(plugin), MagicMissile.getItem(plugin), AquaScepter.getItem(plugin), BlueMoon.getItem(plugin)));
        dungeonSecondary.addAll(Set.of(ShadowKey.getItem(plugin)));
        netherPotions.addAll(Set.of(TitanPotion.getItem(plugin), MagicPowerPotion.getItem(plugin),fireRes,featherFall,invis));
        shadowPrimary.addAll(Set.of(Flamelash.getItem(plugin), HellwingBow.getItem(plugin), FlowerOfFire.getItem(plugin), Sunfury.getItem(plugin)));
        surfacePrimary.addAll(Set.of(Aglet.getItem(plugin), Blowpipe.getItem(plugin), WandOfSparking.getItem(plugin)));
        pyramidPrimary.addAll(Set.of(SandstormInABottle.getItem(plugin)));

        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onGenerateLoot(LootGenerateEvent event) {
        String table= String.valueOf(event.getLootTable().getKey());
        Bukkit.getLogger().info("Generating loot: "+table);

        switch (table){
            case "ti_pack:chests/sky_island" -> {
                addLoot(event.getLoot(),skyIslandPrimary);
            }
            case "ti_pack:chests/jungle_shrine" -> {
                addLoot(event.getLoot(),jungleShrinePrimary);
            }
            case "ti_pack:chests/underground_cabin", "minecraft:chests/abandoned_mineshaft" -> {
                addLoot(event.getLoot(),cabinPrimary);
            }
            case "ti_pack:pots/nether_pot" -> {
                swapLoot(event.getLoot(),netherPotions);
            }
            case "ti_pack:chests/shadow_chest" -> {
                addLoot(event.getLoot(),shadowPrimary);
                if(Math.random()<0.33){
                    event.getLoot().add(Dynamite.getItem(plugin));
                }
                if(Math.random()<0.66){
                    addLoot(event.getLoot(),netherPotions);
                    addLoot(event.getLoot(),netherPotions);
                }
            }
            case "ti_pack:chests/living_tree" -> {
                event.getLoot().add(LivingWoodWand.getItem(plugin));
            }
            case "minecraft:chests/simple_dungeon"->{
                addLoot(event.getLoot(),dungeonPrimary);
                if(Math.random()<0.33){
                    addLoot(event.getLoot(),dungeonSecondary);
                }
            }
            case "minecraft:chests/abandoned_camp_common_chest","minecraft:chests/pillager_outpost","minecraft:chests/ruined_portal" -> {
                addLoot(event.getLoot(),surfacePrimary);
            }
            case "minecraft:chests/desert_pyramid" -> {
                if(Math.random()<0.25){
                    addLoot(event.getLoot(),pyramidPrimary);
                }
            }
            case "minecraft:chests/village/village_armorer","minecraft:chests/village/village_butcher","minecraft:chests/village/village_cartographer","minecraft:chests/village/village_desert_house","minecraft:chests/village/village_fisher","minecraft:chests/village/village_fletcher","minecraft:chests/village/village_mason","minecraft:chests/village/village_plains_house","minecraft:chests/village/village_savanna_house","minecraft:chests/village/village_shepherd","minecraft:chests/village/village_snowy_house","minecraft:chests/village/village_taiga_house","minecraft:chests/village/village_tannery","minecraft:chests/village/village_temple","minecraft:chests/village/village_toolsmith","minecraft:chests/village/village_weaponsmith" -> {
                if(Math.random()<0.75){
                    addLoot(event.getLoot(),surfacePrimary);
                }
            }
        }
    }

    @EventHandler
    public void onVaultDispense(BlockDispenseLootEvent event) {
        if (event.getBlock().getType() != Material.VAULT) return;
        List<ItemStack> loot = event.getDispensedLoot();
        loot.add(getRandom(dungeonPrimary));
        if(Math.random()<0.33){
            loot.add(getRandom(dungeonSecondary));
        }
    }

    private void swapLoot(List<ItemStack> loot, ArrayList<ItemStack> itemList) {
        for (int i = 0; i < loot.size(); i++) {
            ItemStack stack = loot.get(i);
            if (stack != null && stack.getType() == Material.BRICK) {
                loot.set(i, getRandom(itemList));
            }
        }
    }

    private ItemStack getRandom(ArrayList<ItemStack> list) {
        int rand = ThreadLocalRandom.current().nextInt(list.size());
        return list.get(rand).clone();
    }

    private void addLoot(List<ItemStack> loot, ArrayList<ItemStack> itemList){
        if (itemList.isEmpty()) return;
        loot.add(getRandom(itemList));
    }

}
