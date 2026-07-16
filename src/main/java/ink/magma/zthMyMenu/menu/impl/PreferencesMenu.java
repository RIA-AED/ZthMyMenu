package ink.magma.zthMyMenu.menu.impl;

import io.papermc.paper.registry.data.dialog.ActionButton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;

import java.util.List;

public final class PreferencesMenu extends QuickCategoryMenu {
    @Override
    public String getId() {
        return "quick_preferences";
    }

    @Override
    public String getName() {
        return "账号与偏好";
    }

    @Override
    protected Material icon() {
        return Material.COMPARATOR;
    }

    @Override
    protected Component description() {
        return Component.text("调整登录方式、返回行为和个人游戏偏好.", NamedTextColor.GRAY);
    }

    @Override
    protected List<ActionButton> actions() {
        return List.of(
                command("启用正版验证", "/fastlogin", "下次登录时验证正版身份, 可免密码登录."),
                command("使用离线登录", "/cracked", "下次登录时以离线模式进入."),
                command("自动返回上次世界", "/togglelastserver", "切换登录后是否返回上次退出的世界."),
                menu("辅助功能", "accessibility", "调整聊天消息的可见范围."),
                menu("我的主城", "my_spawn", "设置 /spawn 的默认目的地.")
        );
    }
}
