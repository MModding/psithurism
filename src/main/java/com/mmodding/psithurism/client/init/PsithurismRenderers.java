package com.mmodding.psithurism.client.init;

import com.mmodding.library.core.api.AdvancedContainer;
import com.mmodding.library.resource.api.client.cosmetic.renderer.CosmeticRendererRegistry;
import com.mmodding.library.resource.api.client.cosmetic.renderer.HeadAnchor;
import com.mmodding.psithurism.client.renderer.KoiRenderer;
import com.mmodding.psithurism.init.PsithurismEntityTypes;
import com.mmodding.psithurism.init.PsithurismItems;
import com.mmodding.psithurism.init.PsithurismWoodSets;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class PsithurismRenderers {

	public static void register(AdvancedContainer mod) {
		CosmeticRendererRegistry.registerCapRenderer(PsithurismCosmetics.KITSUNE_MASK, HeadAnchor.HEAD_CENTER, PsithurismItems.KITSUNE_MASK);
		CosmeticRendererRegistry.registerCapRenderer(PsithurismCosmetics.ONI_MASK, HeadAnchor.HEAD_CENTER, PsithurismItems.ONI_MASK);
		CosmeticRendererRegistry.registerCapRenderer(PsithurismCosmetics.FOX_EARS, HeadAnchor.HEAD_CENTER, PsithurismItems.FOX_EARS);
		CosmeticRendererRegistry.registerCapRenderer(PsithurismCosmetics.STRAW_HAT, HeadAnchor.HEAD_CENTER, PsithurismItems.STRAW_HAT);
		CosmeticRendererRegistry.registerPantsRenderer(PsithurismCosmetics.KITSUNE_TAIL, PsithurismItems.KITSUNE_TAIL);
		CosmeticRendererRegistry.registerPantsRenderer(PsithurismCosmetics.FOX_TAIL, PsithurismItems.FOX_TAIL);
		CosmeticRendererRegistry.registerSuitRenderer(PsithurismCosmetics.WINTER_SCHOOL_BAG, PsithurismItems.WINTER_SCHOOL_BAG);
		CosmeticRendererRegistry.registerSuitRenderer(PsithurismCosmetics.SUMMER_SCHOOL_BAG, PsithurismItems.SUMMER_SCHOOL_BAG);
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, PsithurismEntityTypes.KOI, KoiRenderer::new);
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, PsithurismWoodSets.DARK_CHERRY.getBoatEntityType(), context -> new BoatRenderer(context, PsithurismModelReferences.DARK_CHERRY_BOAT));
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, PsithurismWoodSets.DARK_CHERRY.getChestBoatEntityType(), context -> new BoatRenderer(context, PsithurismModelReferences.DARK_CHERRY_CHEST_BOAT));
	}
}
