package me.carson.terrariaItems.toolFolder.tools;

import me.carson.terrariaItems.toolFolder.Tool;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Orientable;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class LivingWoodWand extends Tool implements Listener {

    private static final Map<Material,Material> woodMap= new HashMap<>(Map.of());
    private final HashMap<UUID, Long> lastClickTime = new HashMap<>();

    static {
        pair(Material.OAK_LOG, Material.STRIPPED_OAK_LOG);
        pair(Material.SPRUCE_LOG, Material.STRIPPED_SPRUCE_LOG);
        pair(Material.BIRCH_LOG, Material.STRIPPED_BIRCH_LOG);
        pair(Material.JUNGLE_LOG, Material.STRIPPED_JUNGLE_LOG);
        pair(Material.ACACIA_LOG, Material.STRIPPED_ACACIA_LOG);
        pair(Material.DARK_OAK_LOG, Material.STRIPPED_DARK_OAK_LOG);
        pair(Material.MANGROVE_LOG, Material.STRIPPED_MANGROVE_LOG);
        pair(Material.CHERRY_LOG, Material.STRIPPED_CHERRY_LOG);
        pair(Material.PALE_OAK_LOG, Material.STRIPPED_PALE_OAK_LOG);
        pair(Material.OAK_WOOD, Material.STRIPPED_OAK_WOOD);
        pair(Material.SPRUCE_WOOD, Material.STRIPPED_SPRUCE_WOOD);
        pair(Material.BIRCH_WOOD, Material.STRIPPED_BIRCH_WOOD);
        pair(Material.JUNGLE_WOOD, Material.STRIPPED_JUNGLE_WOOD);
        pair(Material.ACACIA_WOOD, Material.STRIPPED_ACACIA_WOOD);
        pair(Material.DARK_OAK_WOOD, Material.STRIPPED_DARK_OAK_WOOD);
        pair(Material.MANGROVE_WOOD, Material.STRIPPED_MANGROVE_WOOD);
        pair(Material.CHERRY_WOOD, Material.STRIPPED_CHERRY_WOOD);
        pair(Material.PALE_OAK_WOOD, Material.STRIPPED_PALE_OAK_WOOD);
        pair(Material.CRIMSON_STEM, Material.STRIPPED_CRIMSON_STEM);
        pair(Material.WARPED_STEM, Material.STRIPPED_WARPED_STEM);
        pair(Material.CRIMSON_HYPHAE, Material.STRIPPED_CRIMSON_HYPHAE);
        pair(Material.WARPED_HYPHAE, Material.STRIPPED_WARPED_HYPHAE);
        pair(Material.BAMBOO_BLOCK, Material.STRIPPED_BAMBOO_BLOCK);
    }

    public LivingWoodWand(Plugin plugin){
        super(plugin,"living_wood_wand.name","#9696FF", Material.STICK,"living_wood_wand","LivingWoodWand",0,"living_wood_wand.lore");
    }

    @Override
    public void rightActivate(Player player) {

    }
    @EventHandler
    public void onRightClick(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        if (event.getHand() != EquipmentSlot.HAND) return;
        if (event.getItem() == null) return;
        if(!event.getItem().equals(getItem(plugin))){return;}

        Block block = event.getClickedBlock();
        if (block == null) return;

        Material target = woodMap.get(block.getType());
        if (target == null) return;

        long now = System.currentTimeMillis();
        UUID id = event.getPlayer().getUniqueId();
        if (now - lastClickTime.getOrDefault(id, 0L) < 100) return;
        lastClickTime.put(id, now);

        BlockData oldData = block.getBlockData();
        BlockData newData = target.createBlockData();
        if (oldData instanceof Orientable from && newData instanceof Orientable to) {
            to.setAxis(from.getAxis());
        }
        block.setBlockData(newData);
    }
    @Override
    public void cooldownEffect(Player player) {
        //N/A
    }



    public static ItemStack getItem(Plugin plugin) {
        return new LivingWoodWand(plugin).createItem();
    }

    private static void pair(Material normal, Material stripped) {
        woodMap.put(normal, stripped);
        woodMap.put(stripped, normal);
    }
}
