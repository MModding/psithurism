package com.mmodding.psithurism.init;

import com.mmodding.library.core.api.AdvancedContainer;
import com.mmodding.psithurism.fluid.OnsenWaterFluid;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FogType;

public class PsithurismFluids {

	public static final OnsenWaterFluid ONSEN_WATER = new OnsenWaterFluid(
		Fluid.Properties.of()
			.soundEvent(SoundEvents.BUCKET_FILL)
			.dripParticle(ParticleTypes.DRIPPING_WATER)
			.explosionResistance(100.0f)
			.drag(0.8f)
			.fogType(FogType.WATER)
			.useCameraPositionForFogDetection()
			.fallDistanceMultiplier(0.0f)
			.dripstoneTransferProbability(0.17578125)
			.pathfindable()
			.supportsBoats()
			.allowSprintingIn()
			.canDrownIn()
			.allowMovingDown()
			.itemEntityMovementMultiplier(0.99)
	);

	public static void register(AdvancedContainer mod) {
		mod.register(BuiltInRegistries.FLUID, factory -> {
			factory.register("onsen_water", ONSEN_WATER);
		});
	}
}
