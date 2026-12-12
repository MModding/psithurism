package com.mmodding.psithurism.init;

import com.mmodding.library.core.api.AdvancedContainer;
import com.mmodding.psithurism.fluid.OnsenWaterFluid;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;

public class PsithurismFluids {

	public static final OnsenWaterFluid ONSEN_WATER = new OnsenWaterFluid(Fluid.Properties.of().dripParticle(ParticleTypes.DRIPPING_WATER));

	public static void register(AdvancedContainer mod) {
		mod.register(BuiltInRegistries.FLUID, factory -> {
			factory.register("onsen_water", ONSEN_WATER);
		});
	}
}
