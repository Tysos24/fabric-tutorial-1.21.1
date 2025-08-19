package name.tutorialmod.item;

import name.tutorialmod.TutorialMod;
import name.tutorialmod.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup PINK_GARNET_ITEMS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(TutorialMod.MOD_ID, "pink_garnet_items"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.PINK_GARNET))
                    .displayName(Text.translatable("itemgroup.tutorialmod.pink_garnet_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.CHISEL);
                        entries.add(ModItems.PINK_GARNET);
                        entries.add(ModItems.RAW_PINK_GARNET);
                        entries.add(ModBlocks.PINK_GARNET_BLOCK);
                        entries.add(ModBlocks.RAW_PINK_GARNET_BLOCK);
                        entries.add(ModBlocks.PINK_GARNET_ORE);
                        entries.add(ModBlocks.PINK_GARNET_DEEPSLATE_ORE);
                        entries.add(ModBlocks.MAGIC_BLOCK);
                    }).build());

    public static final ItemGroup STONECUT_PALETTE = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(TutorialMod.MOD_ID, "stonecut_palette"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModBlocks.GRANITE_BRICKS))
                    .displayName(Text.translatable("itemgroup.tutorialmod.stonecut_palette"))
                    .entries((displayContext, entries) -> {
                        // -STONE- //
                        entries.add(Blocks.STONE);
                        entries.add(Blocks.STONE_BRICKS);
                        entries.add(ModBlocks.POLISHED_STONE);
                        entries.add(Blocks.SMOOTH_STONE);

                        // -GRANITE- //
                        entries.add(Blocks.GRANITE);
                        entries.add(ModBlocks.GRANITE_BRICKS);
                        entries.add(Blocks.POLISHED_GRANITE);
                        entries.add(ModBlocks.SMOOTH_GRANITE);

                        // -DIORITE- //
                        entries.add(Blocks.DIORITE);
                        entries.add(ModBlocks.DIORITE_BRICKS);
                        entries.add(Blocks.POLISHED_DIORITE);
                        entries.add(ModBlocks.SMOOTH_DIORITE);
                    }).build());

    public static void registerItemGroups() {
        TutorialMod.LOGGER.info("Registering Item Groups For " + TutorialMod.MOD_ID);
    }
}
