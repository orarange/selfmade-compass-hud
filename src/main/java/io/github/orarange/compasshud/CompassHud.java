package io.github.orarange.compasshud;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

/** 向いている方角と、ゲームの中の時刻を、画面の左上に出す。 */
@Mod(value = CompassHud.MOD_ID, dist = Dist.CLIENT)
public final class CompassHud {
    public static final String MOD_ID = "compasshud";

    /** 南（0°）から時計回りに 45° ずつ。Minecraft の向き（yaw）は南が 0° */
    private static final String[] DIRECTIONS = {"南", "南西", "西", "北西", "北", "北東", "東", "南東"};

    public CompassHud(IEventBus modBus) {
        modBus.addListener(RegisterGuiLayersEvent.class, event -> event.registerAboveAll(
                ResourceLocation.fromNamespaceAndPath(MOD_ID, "compass"), CompassHud::draw));
    }

    private static void draw(GuiGraphics graphics, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.options.hideGui) {
            return;
        }
        // 向き：-180〜180 を 0〜360 にしてから 8 方向に分ける
        float yaw = Mth.wrapDegrees(mc.player.getYRot());
        float deg = yaw < 0 ? yaw + 360 : yaw;
        String dir = DIRECTIONS[Math.round(deg / 45f) % 8];
        // 北を 0° にした角度（地図と同じ向き）
        int bearing = Math.round((deg + 180) % 360);

        // 時刻：0 tick が 6:00、1000 tick が 1 時間
        long ticks = mc.level.getDayTime() % 24000L;
        int hour = (int) ((ticks / 1000 + 6) % 24);
        int minute = (int) (ticks % 1000 * 60 / 1000);

        graphics.drawString(mc.font, String.format("%s（%d°）", dir, bearing), 4, 4, 0xFFFFFF, true);
        graphics.drawString(mc.font, String.format("%02d:%02d", hour, minute), 4, 14, 0xFFE080, true);
    }
}
