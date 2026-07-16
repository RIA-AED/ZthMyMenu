package ink.magma.zthMyMenu.listener;

import ink.magma.zthMyMenu.menu.MenuManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PlayerListener implements Listener {
    // 存储玩家开始潜行的时间戳
    private static final long SNEAK_TIMEOUT = 2000;
    private final Map<UUID, Long> sneakTimestamps = new ConcurrentHashMap<>();

    @EventHandler
    public void onPlayerToggleSneak(PlayerToggleSneakEvent event) {
        Player player = event.getPlayer();
        UUID playerUUID = player.getUniqueId();

        if (event.isSneaking()) {
            // 玩家开始潜行，记录时间
            sneakTimestamps.put(playerUUID, System.currentTimeMillis());
        } else {
            // 玩家停止潜行，移除记录
            sneakTimestamps.remove(playerUUID);
        }
    }

    @EventHandler
    public void onPlayerSwapHandItems(PlayerSwapHandItemsEvent event) {
        Player player = event.getPlayer();
        UUID playerUUID = player.getUniqueId();

        Long sneakTime = sneakTimestamps.get(playerUUID);
        if (sneakTime != null) {
            long currentTime = System.currentTimeMillis();

            if ((currentTime - sneakTime) <= SNEAK_TIMEOUT) {
                if (player.hasPermission("zth.mymenu.command.menu")) {
                    event.setCancelled(true);
                    MenuManager.openMenu(player, "quick_menu", null);
                }
                sneakTimestamps.remove(playerUUID, sneakTime);
            }
            else {
                sneakTimestamps.remove(playerUUID, sneakTime);
            }
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        // 玩家下线时，清理记录，防止内存泄漏
        sneakTimestamps.remove(event.getPlayer().getUniqueId());
    }
}
