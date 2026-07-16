package ink.magma.zthMyMenu.menu;

import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@SuppressWarnings("UnstableApiUsage")
public final class MenuManager {
    private static final Map<String, Menu> menus = new ConcurrentHashMap<>();
    private static Plugin plugin;

    public static void initialize(Plugin plugin) {
        MenuManager.plugin = plugin;
    }

    /**
     * 注册一个新菜单
     *
     * @param menu 要注册的菜单实例
     */
    public static void registerMenu(Menu menu) {
        menus.put(menu.getId(), menu);
    }

    /**
     * 获取所有已注册菜单的ID列表
     *
     * @return 菜单ID的Set集合
     */
    public static java.util.Set<String> getMenuIds() {
        return Set.copyOf(menus.keySet());
    }

    /**
     * 为玩家打开一个指定ID的菜单
     *
     * @param player   目标玩家
     * @param menuId   目标菜单的ID
     */
    public static void openMenu(Player player, String menuId) {
        player.getScheduler().execute(plugin, () -> {
            Menu menu = menus.get(menuId);
            if (menu == null) {
                player.sendMessage(Component.text("Menu not found: " + menuId, NamedTextColor.RED));
                return;
            }

            String parentId = menu.getParentId();
            Menu parentMenu = parentId == null ? null : menus.get(parentId);
            player.showDialog(menu.createDialog(player, parentMenu));
        }, null, 1L);
    }
}
