package com.dragn0007.biome_based.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public class SurfaceBiomeFilter extends PlacementFilter {

    private static final SurfaceBiomeFilter INSTANCE = new SurfaceBiomeFilter();
    public static final Codec<SurfaceBiomeFilter> CODEC = Codec.unit(() -> INSTANCE);

    private SurfaceBiomeFilter() {}

    @SuppressWarnings("deprecation") // this hides the "getBiomeGenerationSettings is depreciated" warning. vanilla uses it so god dammit I'm using it too
    @Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {

        PlacedFeature feature = context.topFeature().orElseThrow(
                () -> new IllegalStateException("Attempted to use surface_biome on a feature not placed through a biome; check JSONs"));

        int surfaceY = context.getHeight(Heightmap.Types.WORLD_SURFACE_WG, pos.getX(), pos.getZ());
        BlockPos surfacePos = new BlockPos(pos.getX(), surfaceY - 1, pos.getZ());

        Holder<Biome> surfaceBiome = context.getLevel().getBiome(surfacePos);

        return context.generator().getBiomeGenerationSettings(surfaceBiome).hasFeature(feature);
    }

    @Override
    public PlacementModifierType<?> type() {
        return BiomePlacementModifiers.SURFACE_BIOME.get();
    }
}
