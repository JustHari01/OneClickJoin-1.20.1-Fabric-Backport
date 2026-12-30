package dev.caoimhe.oneclickjoin;

// @formatter:off
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.widget.ClickableWidget;

import com.mojang.logging.LogUtils;
import dev.caoimhe.oneclickjoin.config.OneClickJoinConfig;
import dev.caoimhe.oneclickjoin.event.ScreenEventListener;
import dev.caoimhe.oneclickjoin.event.ServerEventListener;
import org.slf4j.Logger;
import java.util.function.Consumer;

public class OneClickJoin implements ClientModInitializer {
    public static final Logger LOGGER = LogUtils.getLogger();

    private final ScreenEventListener screenEventListener = new ScreenEventListener();
    private final ServerEventListener serverEventListener = new ServerEventListener();

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register(((client, screen, scaledWidth, scaledHeight) -> {
            final Consumer<ClickableWidget> addClickableWidget = Screens.getButtons(screen)::add;

            this.screenEventListener.afterScreenInitialized(screen, addClickableWidget);
        }));

        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            this.serverEventListener.onServerJoin();
        });

        OneClickJoinConfig.INSTANCE.load();
    }
}
