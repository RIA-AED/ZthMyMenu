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
public final class MySpawnMenu implements Menu {
    @Override
    public String getId() {
        return "my_spawn";
    }

    @Override
    public String getName() {
        return "我的主城";
    }

    @Override
    public String getParentId() {
        return "quick_preferences";
    }

    @Override
    public Dialog createDialog(Player player, @Nullable Menu parentMenu) {
        List<ActionButton> actions = List.of(
                spawn("还原默认", "default", "在零洲返回初生水殿, 在奈落返回奈落洲主城."),
                spawn("水殿", "spawn", "来自海洋更新的默认出生点, 最令人安心的地方."),
                spawn("图书馆", "tsg", "莉亚主岛图书馆, 建于 2021 年夏天."),
                spawn("主岛码头", "zdmt", "清脆的共鸣之音响彻你的耳畔."),
                spawn("海风湾", "hfw", "信任与自由之城."),
                spawn("鱼子小雕", "yzxd", "海风湾共鸣长廊的起点."),
                spawn("奈落洲主城", "naraku", "未来的新大陆."),
                spawn("新洲海角", "xzhj", "出航奈落洲时探险者最早驻扎的地方.")
        );

        Component description = Component.text()
                .append(Component.text("选择偏好主城", NamedTextColor.WHITE))
                .appendNewline()
                .append(Component.text(
                        "这会影响 /spawn 的默认目的地. 仍可使用 /spawn <主城代号> 临时前往指定主城.",
                        NamedTextColor.GRAY
                ))
                .build();

        return MenuHelper.menuDialog(
                getName(), Material.LODESTONE, description, actions, 2, parentMenu);
    }

    private ActionButton spawn(String name, String id, String description) {
        Component tooltip = Component.text()
                .append(Component.text(description, NamedTextColor.GRAY))
                .appendNewline()
                .append(Component.text("主城代号: " + id, NamedTextColor.DARK_GRAY))
                .appendNewline()
                .append(Component.text("点击设置为我的主城", NamedTextColor.WHITE))
                .build();
        return MenuHelper.commandButton(
                Component.text(name, NamedTextColor.DARK_AQUA),
                tooltip,
                "/setmyspawn " + id
        );
    }
}
