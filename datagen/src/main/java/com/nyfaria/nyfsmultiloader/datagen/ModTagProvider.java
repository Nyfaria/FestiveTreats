package com.nyfaria.nyfsmultiloader.datagen;

import com.nyfaria.nyfsmultiloader.Constants;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class ModTagProvider {

    public static class ModItemTags extends TagsProvider<Item> {

        public ModItemTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, Registries.ITEM, lookupProvider, Constants.MODID);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {

        }

        @SafeVarargs
        public final void populateTag(TagKey<Item> tag, Supplier<? extends Item>... items) {
            for (Supplier<? extends Item> item : items) {
                tag(tag).add(BuiltInRegistries.ITEM.getResourceKey(item.get()).orElseThrow());
            }
        }
    }

    public static class ModBlockTags extends TagsProvider<Block> {

        public ModBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, Registries.BLOCK, lookupProvider, Constants.MODID);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {

        }

        @SafeVarargs
        public final void populateTag(TagKey<Block> tag, Supplier<? extends Block>... blocks) {
            for (Supplier<? extends Block> block : blocks) {
                tag(tag).add(BuiltInRegistries.BLOCK.getResourceKey(block.get()).orElseThrow());
            }
        }
    }
}
