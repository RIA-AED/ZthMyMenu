package ink.magma.zthMyMenu;

import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;

import ink.magma.zthMyMenu.command.CommandManager;
import ink.magma.zthMyMenu.listener.PlayerListener;
import ink.magma.zthMyMenu.menu.MenuManager;
import ink.magma.zthMyMenu.menu.impl.AccessibilityMenu;
import ink.magma.zthMyMenu.menu.impl.MySpawnMenu;
import ink.magma.zthMyMenu.menu.impl.PreferencesMenu;
import ink.magma.zthMyMenu.menu.impl.QuickMenu;
import ink.magma.zthMyMenu.menu.impl.ServicesMenu;
import ink.magma.zthMyMenu.menu.impl.ToolsMenu;
import ink.magma.zthMyMenu.menu.impl.TravelMenu;
import net.milkbowl.vault.economy.Economy;

public final class ZthMyMenu extends JavaPlugin {
    public static Economy econ = null;

    @Override
    public void onLoad() {
        registerPermission("zth.mymenu.command.menu", PermissionDefault.TRUE);
        registerPermission("zth.mymenu.command.open", PermissionDefault.TRUE);
        registerPermission("zth.mymenu.command.list", PermissionDefault.OP);
        registerPermission("zth.mymenu.command.reload", PermissionDefault.OP);
    }

    @Override
    public void onEnable() {
        // Plugin startup logic
        if (!setupEconomy()) {
            getLogger().warning("Vault not found! Economy features will be disabled.");
        }

        MenuManager.initialize(this);

        // 注册所有菜单
        registerMenus();

        // 注册所有命令
        CommandManager.register(this);

        // 注册事件监听器
        getServer().getPluginManager().registerEvents(new PlayerListener(), this);
    }

    private void registerMenus() {
        MenuManager.registerMenu(new QuickMenu());
        MenuManager.registerMenu(new TravelMenu());
        MenuManager.registerMenu(new ToolsMenu());
        MenuManager.registerMenu(new PreferencesMenu());
        MenuManager.registerMenu(new ServicesMenu());
        MenuManager.registerMenu(new AccessibilityMenu());
        MenuManager.registerMenu(new MySpawnMenu());
        // 未来可以在这里注册更多菜单
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        econ = rsp.getProvider();
        return econ != null;
    }

    private void registerPermission(String name, PermissionDefault defaultValue) {
        if (getServer().getPluginManager().getPermission(name) == null) {
            getServer().getPluginManager().addPermission(new Permission(name, defaultValue));
        }
    }
}
