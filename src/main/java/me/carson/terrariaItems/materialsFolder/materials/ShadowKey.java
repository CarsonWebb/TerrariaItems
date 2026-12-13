package me.carson.terrariaItems.materialsFolder.materials;

import me.carson.terrariaItems.materialsFolder.Material;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.block.DoubleChest;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.loot.LootTable;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

public class ShadowKey extends Material implements Listener {

    public ShadowKey(Plugin plugin) {
        super(plugin,"shadow_key.name","#FFFFFF", org.bukkit.Material.BRICK,"shadow_key","ShadowKey","shadow_key.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new ShadowKey(plugin).createItem();
        ItemMeta meta= item.getItemMeta();
        NamespacedKey KEY_ID = new NamespacedKey(plugin, "key_id");
        meta.getPersistentDataContainer().set(KEY_ID, PersistentDataType.STRING, "shadow_key");
        item.setItemMeta(meta);
        return item;
    }

    private boolean isShadowChest(Chest chest) {
        LootTable table = chest.getLootTable();
        return table != null && String.valueOf(table.getKey()).equals("ti_pack:chests/shadow_chest");
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        if (e.getAction() != Action.RIGHT_CLICK_BLOCK || e.getHand() != EquipmentSlot.HAND) return;
        if (!(e.getClickedBlock().getState() instanceof Chest chest)) return;
        if (!isShadowChest(chest) || !isShadowKey(e.getItem())) return;
        chest.setLock(null);
        chest.update();
    }

    @EventHandler
    public void onShadowChestBreak(BlockBreakEvent event) {
        if (!(event.getBlock().getState() instanceof Chest chest)) return;
        if (isShadowChest(chest)) event.setCancelled(true);
    }

    private boolean isShadowKey(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        return "shadow_key".equals(item.getItemMeta().getPersistentDataContainer().get(new NamespacedKey(plugin, "key_id"), PersistentDataType.STRING));
    }

}
