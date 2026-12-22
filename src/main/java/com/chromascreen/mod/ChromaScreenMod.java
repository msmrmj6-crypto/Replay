package com.chromascreen.mod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Entry point shared by both the client and the (theoretical) server side.
 * <p>
 * These blocks have no special behaviour: they are plain, fully-lit, solid
 * colour blocks meant to be placed behind a scene so the colour can later be
 * keyed out (chroma-keyed) in a video editor, the same way a real green
 * screen / blue screen studio backdrop works.
 */
public class ChromaScreenMod implements ModInitializer {
	public static final String MOD_ID = "chromascreen";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ChromaScreenBlocks.registerBlocks();

		// Put both blocks into the vanilla "Building Blocks" creative tab,
		// right after the other wool/concrete-style blocks, so they are easy
		// to find without needing a dedicated tab.
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
			entries.add(ChromaScreenBlocks.GREEN_SCREEN_BLOCK_ITEM);
			entries.add(ChromaScreenBlocks.BLUE_SCREEN_BLOCK_ITEM);
		});

		LOGGER.info("[Chroma Screen Blocks] loaded - green & blue screen blocks ready.");
	}
}
