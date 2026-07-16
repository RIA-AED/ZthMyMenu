package ink.magma.zthMyMenu.menu.impl;

import ink.magma.zthMyMenu.ZthMyMenu;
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
public final class QuickMenu implements Menu {
    @Override
    public String getId() {
        return "quick_menu";
    }

    @Override
    public String getName() {
        return "快捷菜单";
    }

    @Override
    public Dialog createDialog(Player player, @Nullable Menu parentMenu) {
        Component description = Component.text("选择功能分类.", NamedTextColor.GRAY);
        if (ZthMyMenu.econ != null) {
            String balance = ZthMyMenu.econ.format(ZthMyMenu.econ.getBalance(player));
            description = Component.text("你的余额: ", NamedTextColor.GRAY)
                    .append(Component.text(balance, NamedTextColor.GREEN))
                    .appendNewline()
                    .append(description);
        }

        List<ActionButton> actions = List.of(
                category("传送与移动", "传送、返回、回家与坐下.", "quick_travel"),
                category("查询与地图", "方块记录查询、Wiki 与卫星地图.", "quick_tools"),
                category("账号与偏好", "登录模式、自动返回与个人偏好.", "quick_preferences"),
                category("社区服务", "驿站、每日共鸣、版本与故事箱.", "quick_services")
        );

        return MenuHelper.menuDialog(
                getName(), Material.NETHER_STAR, description, actions, 2, parentMenu);
    }

    private ActionButton category(String label, String tooltip, String menuId) {
        return MenuHelper.navigationButton(
                Component.text(label, NamedTextColor.AQUA),
                Component.text(tooltip, NamedTextColor.GRAY),
                menuId
        );
    }
}
