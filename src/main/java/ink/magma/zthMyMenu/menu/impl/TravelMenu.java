package ink.magma.zthMyMenu.menu.impl;

import io.papermc.paper.registry.data.dialog.ActionButton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;

import java.util.List;

public final class TravelMenu extends QuickCategoryMenu {
    @Override
    public String getId() {
        return "quick_travel";
    }

    @Override
    public String getName() {
        return "传送与移动";
    }

    @Override
    protected Material icon() {
        return Material.COMPASS;
    }

    @Override
    protected Component description() {
        return Component.text("快速移动到常用地点, 或在当前位置坐下.", NamedTextColor.GRAY);
    }

    @Override
    protected List<ActionButton> actions() {
        return List.of(
                command("返回偏好主城", "/spawn", "在零洲使用时, 每隔五分钟才能再次传送."),
                command("返回上一地点", "/back", "传送到上一次的传送点."),
                command("回家", "/home", "返回默认家."),
                command("当场坐下", "/sit", "直接坐在现在的位置.")
        );
    }
}
