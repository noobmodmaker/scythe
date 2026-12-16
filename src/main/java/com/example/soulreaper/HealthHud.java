package com.example.soulreaper;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SoulReaperMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class HealthHud {
    private static final IGuiOverlay SOUL_HEALTH = (forge, gui, graphics, partialTick, screenWidth, screenHeight) -> {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null) return;

        int x = screenWidth / 2 - 91;
        int y = screenHeight - 42;
        float hp = Mth.clamp(player.getHealth(), 0.0F, 150.0F);
        float ratio = hp / 150.0F;

        graphics.fill(x, y, x + 182, y + 12, 0xCC160B20);
        graphics.fill(x + 1, y + 1, x + 180, y + 11, 0xFF392044);
        int width = Mth.floor(180 * ratio);
        if (width > 0) graphics.fill(x + 1, y + 1, x + 1 + width, y + 11, 0xFFB52BDE);
        graphics.drawString(mc.font, Component.literal("SOUL " + Mth.ceil(hp) + " / 150"), x + 5, y + 2, 0xFFFFFFFF, false);
    };

    @SubscribeEvent
    public static void registerOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("soul_reaper_health", SOUL_HEALTH);
    }
}
