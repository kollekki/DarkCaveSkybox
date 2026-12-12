
package com.kollekki.darkcaveskybox;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.client.event.ViewportEvent;

public class DarkFog {

    public static void DarkFog(ViewportEvent.ComputeFogColor event) {
        ClientLevel level = Minecraft.getInstance().level;
        if(level == null) return;

        BlockPos cameraPos = event.getCamera().getBlockPosition();

        int surfaceY = level.getHeight(
                Heightmap.Types.WORLD_SURFACE,
                cameraPos.getX(),
                cameraPos.getZ()
        );

        boolean belowSurface = cameraPos.getY() <= surfaceY - 8;

        if(!belowSurface) return;

        int skyLight = level.getBrightness(
                LightLayer.SKY,
                cameraPos
        );

        float darkness = 1.0F - Math.clamp(skyLight / 5.0F, 0.0F, 1.0F);

        event.setRed(event.getRed() * (1.0F - darkness));
        event.setGreen(event.getGreen() * (1.0F - darkness));
        event.setBlue(event.getBlue() * (1.0F - darkness));
    }
}
