package com.nyfaria.nyfsmultiloader.datagen;

import com.nyfaria.nyfsmultiloader.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider.SubProviderEntry;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = Constants.MODID)
public class DataGenEntrypoint {
    @SubscribeEvent
    public static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.DAMAGE_TYPE, ModDamageTypeProvider::bootstrap)
                .lootTable(
                        new SubProviderEntry(ModBlockLootTables::new, LootContextParamSets.BLOCK),
                        new SubProviderEntry(ModEntityLootTables::new, LootContextParamSets.ENTITY))
                .recipe(ModRecipeProvider::new);
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent.Client event) {
        event.addProvider(ModTagProvider.ModBlockTags::new);
        event.addProvider(ModTagProvider.ModItemTags::new);
        event.addProvider(ModSoundProvider::new);
        event.addProvider(ModModelProvider::new);
        event.addProvider(ModLangProvider::new);
    }
}
