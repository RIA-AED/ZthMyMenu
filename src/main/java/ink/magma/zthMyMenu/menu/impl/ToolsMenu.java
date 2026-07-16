package ink.magma.zthMyMenu.menu.impl;

import io.papermc.paper.registry.data.dialog.ActionButton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;

import java.util.List;

public final class ToolsMenu extends QuickCategoryMenu {
    @Override
    public String getId() {
        return "quick_tools";
    }

    @Override
    public String getName() {
        return "查询与地图";
    }

    @Override
    protected Material icon() {
        return Material.SPYGLASS;
    }

    @Override
    protected Component description() {
        return Component.text("查询方块变化记录, 或打开服务器资料与地图.", NamedTextColor.GRAY);
    }

    @Override
    protected List<ActionButton> actions() {
        return List.of(
                command("查询周围", "/co near", "快速查询周围的变化痕迹."),
                command("查询模式", "/co i", "查看触摸过的方块曾经被谁操作."),
                link("RIA | Zth Wiki", "https://wiki.ria.red", "打开莉亚在线百科全书."),
                link("莉亚红一号卫星", "https://satellite.ria.red/", "打开网页卫星地图.")
        );
    }
}
