package ink.magma.zthMyMenu.menu;

import io.papermc.paper.dialog.Dialog;
import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.body.DialogBody;
import io.papermc.paper.registry.data.dialog.type.DialogType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import javax.annotation.Nullable;
import java.time.Duration;
import java.util.List;

@SuppressWarnings("UnstableApiUsage")
public final class MenuHelper {
    private static final int BUTTON_WIDTH = 150;
    private static final ClickCallback.Options NAVIGATION_OPTIONS = ClickCallback.Options.builder()
            .uses(1)
            .lifetime(Duration.ofMinutes(5))
            .build();

    private MenuHelper() {
    }

    public static Dialog menuDialog(
            String title,
            Material icon,
            Component description,
            List<ActionButton> actions,
            int columns,
            @Nullable Menu parentMenu
    ) {
        DialogBody itemIcon = DialogBody.item(new ItemStack(icon))
                .showDecorations(false)
                .showTooltip(false)
                .width(32)
                .height(32)
                .build();

        return Dialog.create(builder -> builder.empty()
                .base(DialogBase.builder(Component.text(title, NamedTextColor.WHITE)
                                .decorate(TextDecoration.BOLD))
                        .afterAction(DialogBase.DialogAfterAction.CLOSE)
                        .body(List.of(itemIcon, DialogBody.plainMessage(description, 400)))
                        .build())
                .type(DialogType.multiAction(actions)
                        .columns(columns)
                        .exitAction(parentMenu == null
                                ? closeButton()
                                : backButton(parentMenu))
                        .build()));
    }

    public static ActionButton commandButton(Component label, Component tooltip, String command) {
        return button(label, tooltip, DialogAction.staticAction(ClickEvent.runCommand(command)));
    }

    public static ActionButton linkButton(Component label, Component tooltip, String url) {
        return button(label, tooltip, DialogAction.staticAction(ClickEvent.openUrl(url)));
    }

    public static ActionButton navigationButton(
            Component label,
            Component tooltip,
            String targetMenuId
    ) {
        return button(label, tooltip, DialogAction.customClick((response, audience) -> {
            if (audience instanceof Player player) {
                MenuManager.openMenu(player, targetMenuId);
            }
        }, NAVIGATION_OPTIONS));
    }

    public static ActionButton backButton(Menu parentMenu) {
        return navigationButton(
                Component.text("返回", NamedTextColor.RED),
                Component.text("返回 " + parentMenu.getName(), NamedTextColor.GRAY),
                parentMenu.getId()
        );
    }

    public static ActionButton closeButton() {
        return button(
                Component.text("关闭", NamedTextColor.GRAY),
                Component.text("关闭菜单", NamedTextColor.DARK_GRAY),
                null
        );
    }

    private static ActionButton button(Component label, Component tooltip, DialogAction action) {
        ActionButton.Builder builder = ActionButton.builder(label)
                .tooltip(tooltip)
                .width(BUTTON_WIDTH);
        if (action != null) {
            builder.action(action);
        }
        return builder.build();
    }
}
