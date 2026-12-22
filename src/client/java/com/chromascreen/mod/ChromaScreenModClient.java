package com.chromascreen.mod;

import net.fabricmc.api.ClientModInitializer;

/**
 * Client-side entry point. Both blocks are plain opaque cubes using the
 * default "solid" render layer, so no custom render-layer registration or
 * block entity renderer is needed here. This class exists so the mod has a
 * clear place to add that later (e.g. an emissive/glowing variant) without
 * having to restructure the project.
 */
public class ChromaScreenModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Nothing to do yet - reserved for future client-only additions.
    }
}
