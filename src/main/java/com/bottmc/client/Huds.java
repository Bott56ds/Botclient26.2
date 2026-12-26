package com.bottmc.client;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public final class Huds {
    // wraps a vanilla element; the consumer passed to draw renders the original
    public static HudElement wrap(HudElement vanilla, BiConsumer<GuiGraphicsExtractor, Consumer<GuiGraphicsExtractor>> draw) {
        return (g, delta) -> draw.accept(g, target -> vanilla.extractRenderState(target, delta));
    }
}
