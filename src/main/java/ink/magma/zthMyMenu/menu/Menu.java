package ink.magma.zthMyMenu.menu;

import io.papermc.paper.dialog.Dialog;
import org.bukkit.entity.Player;

import javax.annotation.Nullable;

@SuppressWarnings("UnstableApiUsage")
public interface Menu {
    /**
     * 获取此菜单的唯一ID
     * @return 菜单ID
     */
    String getId();

    /**
     * 获取此菜单的显示名称
     * @return 菜单名称
     */
    String getName();

    /**
     * 获取此菜单的固定父级菜单 ID
     * @return 父级菜单 ID, 根菜单返回 null
     */
    default @Nullable String getParentId() {
        return null;
    }

    /**
     * 为特定玩家构建并返回此菜单的对话框
     * @param player 目标玩家
     * @param parentMenu 此菜单的父级菜单, 根菜单为 null
     * @return 构建好的对话框
     */
    Dialog createDialog(Player player, @Nullable Menu parentMenu);
}
