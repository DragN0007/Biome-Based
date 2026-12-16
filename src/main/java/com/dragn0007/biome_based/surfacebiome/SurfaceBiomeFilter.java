package com.dragn0007.biome_based.surfacebiome;

import com.mojang.serialization.Codec;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;

public class SurfaceBiomeFilter extends PlacementFilter {

    private static final SurfaceBiomeFilter INSTANCE = new SurfaceBiomeFilter();
    public static final Codec<SurfaceBiomeFilter> CODEC = Codec.unit(() -> INSTANCE);

    private SurfaceBiomeFilter() {}

    @Override
    protected boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {

        PlacedFeature feature = context.topFeature().orElseThrow(
                () -> new IllegalStateException("Attempted to use surface_biome on a feature not placed through a biome; check JSONs"));

        int surfaceY = context.getHeight(Heightmap.Types.WORLD_SURFACE_WG, pos.getX(), pos.getZ());
    }
}
