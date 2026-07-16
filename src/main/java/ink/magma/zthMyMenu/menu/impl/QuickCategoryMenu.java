package ink.magma.zthMyMenu.menu.impl;

import ink.magma.zthMyMenu.menu.Menu;
import ink.magma.zthMyMenu.menu.MenuHelper;
import io.papermc.paper.dialog.Dialog;
import io.papermc.paper.registry.data.dialog.ActionButton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import javax.annotation.Nullable;
import java.util.List;

@SuppressWarnings("UnstableApiUsage")
abstract class QuickCategoryMenu implements Menu {
    @Override
    public final String getParentId() {
        return "quick_menu";
    }

    protected abstract Material icon();

    protected abstract Component description();

    protected abstract List<ActionButton> actions();

    @Override
    public final Dialog createDialog(Player player, @Nullable Menu parentMenu) {
        return MenuHelper.menuDialog(
                getName(), icon(), description(), actions(), 2, parentMenu);
    }

    protected final ActionButton command(String label, String command, String tooltip) {
        return MenuHelper.commandButton(
                Component.text(label, NamedTextColor.WHITE),
                Component.text(tooltip, NamedTextColor.GRAY),
                command
        );
    }

    protected final ActionButton link(String label, String url, String tooltip) {
        return MenuHelper.linkButton(
                Component.text(label, NamedTextColor.GREEN),
                Component.text(tooltip, NamedTextColor.GRAY),
                url
        );
    }

    protected final ActionButton menu(String label, String menuId, String tooltip) {
        return MenuHelper.navigationButton(
                Component.text(label, NamedTextColor.AQUA),
                Component.text(tooltip, NamedTextColor.GRAY),
                menuId
        );
    }
}
