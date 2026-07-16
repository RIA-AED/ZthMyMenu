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
public final class AccessibilityMenu implements Menu {
    @Override
    public String getId() {
        return "accessibility";
    }

    @Override
    public String getName() {
        return "辅助功能";
    }

    @Override
    public String getParentId() {
        return "quick_preferences";
    }

    @Override
    public Dialog createDialog(Player player, @Nullable Menu parentMenu) {
        List<ActionButton> actions = List.of(
                MenuHelper.commandButton(
                        Component.text("切换到本地聊天", NamedTextColor.DARK_AQUA),
                        Component.text("消息仅发送到当前大洲, 下次登录时失效.", NamedTextColor.GRAY),
                        "/local"
                ),
                MenuHelper.commandButton(
                        Component.text("切换到世界聊天", NamedTextColor.DARK_AQUA),
                        Component.text("消息发送到全服, 这是每次进入服务器的默认状态.", NamedTextColor.GRAY),
                        "/global"
                )
        );

        return MenuHelper.menuDialog(
                getName(),
                Material.GOAT_HORN,
                Component.text("选择聊天消息的可见范围.", NamedTextColor.GRAY),
                actions,
                2,
                parentMenu
        );
    }
}
