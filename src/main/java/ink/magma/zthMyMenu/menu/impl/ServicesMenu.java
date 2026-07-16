package ink.magma.zthMyMenu.menu.impl;

import io.papermc.paper.registry.data.dialog.ActionButton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;

import java.util.List;

public final class ServicesMenu extends QuickCategoryMenu {
    @Override
    public String getId() {
        return "quick_services";
    }

    @Override
    public String getName() {
        return "社区服务";
    }

    @Override
    protected Material icon() {
        return Material.CHEST;
    }

    @Override
    protected Component description() {
        return Component.text("使用服务器服务, 查看版本或阅读故事.", NamedTextColor.GRAY);
    }

    @Override
    protected List<ActionButton> actions() {
        return List.of(
                command("菜鱼驿站", "/zth-poststations confirm", "跨大洲传递物品, 每次打开消耗 〇1."),
                command("每日共鸣", "/litesignin gui", "祝您拥有美好的一天."),
                command("玩家客户端版本", "/viaversion list", "查看在线玩家使用的客户端版本."),
                command("故事箱教程", "/openspecificstorybook 1", "查看故事箱 · 漂流瓶的使用教程."),
                command("随机故事", "/randomstorybook", "随机阅读一本故事书.")
        );
    }
}
