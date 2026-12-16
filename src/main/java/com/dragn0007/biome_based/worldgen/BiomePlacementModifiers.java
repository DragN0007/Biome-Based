package com.dragn0007.biome_based.worldgen;

import com.dragn0007.biome_based.BiomeBased;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class BiomePlacementModifiers {

    public static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIERS =
            DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, BiomeBased.MODID);

    public static final RegistryObject<PlacementModifierType<SurfaceBiomeFilter>> SURFACE_BIOME =
            PLACEMENT_MODIFIERS.register("surface_biome", () -> () -> SurfaceBiomeFilter.CODEC);
}
