package com.avn;

import net.fabricmc.api.ModInitializer;

public class ChunkReloadFixfabric implements ModInitializer {

    public static float SCALE = 1.0f;
    public static final float STEP = 0.1f;

    @Override
    public void onInitialize() {
    }

    public static void increase() {
        SCALE += STEP;
    }

    public static void decrease() {
        SCALE = Math.max(0.1f, SCALE - STEP);
    }
}
