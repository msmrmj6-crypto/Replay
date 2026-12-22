package com.chromascreen.mod;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

/**
 * Registration point for the two chroma-key blocks.
 * <p>
 * Both blocks use {@code luminance(state -> 15)} so that they always render
 * at full brightness, regardless of the time of day, weather or whether the
 * area is shaded. A real green-screen/blue-screen backdrop must stay a flat,
 * even colour for the chroma key to work reliably - if the block got darker
 * at night or in shadow like a normal wool block, the footage would key out
 * unevenly (holes/fringing around the subject).
 */
public final class ChromaScreenBlocks {
    private ChromaScreenBlocks() {
    }

    public static final Block GREEN_SCREEN_BLOCK = register(
            "green_screen_block",
            settings -> settings
                    .mapColor(MapColor.GREEN)
                    .strength(0.8f)
                    .sounds(BlockSoundGroup.WOOL)
                    .luminance(state -> 15)
    );

    public static final Block BLUE_SCREEN_BLOCK = register(
            "blue_screen_block",
            settings -> settings
                    .mapColor(MapColor.BLUE)
                    .strength(0.8f)
                    .sounds(BlockSoundGroup.WOOL)
                    .luminance(state -> 15)
    );

    public static final Item GREEN_SCREEN_BLOCK_ITEM = registerBlockItem("green_screen_block", GREEN_SCREEN_BLOCK);
    public static final Item BLUE_SCREEN_BLOCK_ITEM = registerBlockItem("blue_screen_block", BLUE_SCREEN_BLOCK);

    /** Called once from {@link ChromaScreenMod#onInitialize()} to force class loading / static init order. */
    public static void registerBlocks() {
        // no-op: registration already happened in the static initializers above,
        // this method only exists to give callers an explicit hook to trigger
        // class-loading at a predictable point during mod init.
    }

    private static Block register(String path, java.util.function.UnaryOperator<AbstractBlock.Settings> settingsFn) {
        RegistryKey<Block> key = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(ChromaScreenMod.MOD_ID, path));
        AbstractBlock.Settings settings = settingsFn.apply(AbstractBlock.Settings.create().registryKey(key));
        Block block = new Block(settings);
        return Registry.register(Registries.BLOCK, key, block);
    }

    private static Item registerBlockItem(String path, Block block) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(ChromaScreenMod.MOD_ID, path));
        Item.Settings settings = new Item.Settings().registryKey(key).useBlockPrefixedTranslationKey();
        BlockItem item = new BlockItem(block, settings);
        return Registry.register(Registries.ITEM, key, item);
    }
}
