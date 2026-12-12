package com.kollekki.darkcaveskybox;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = Darkcaveskybox.MODID, dist = Dist.CLIENT)
public class Darkcaveskybox {

    public static final String MODID = "darkcaveskybox";

    public Darkcaveskybox() {
        NeoForge.EVENT_BUS.addListener(
                DarkFog::DarkFog
        );
    }
}