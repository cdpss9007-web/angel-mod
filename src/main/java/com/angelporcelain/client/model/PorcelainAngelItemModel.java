package com.angelporcelain.client.model;

import com.angelporcelain.AngelPorcelainMod;
import com.angelporcelain.item.PorcelainAngelStatueItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class PorcelainAngelItemModel extends GeoModel<PorcelainAngelStatueItem> {
    private static final ResourceLocation MODEL =
            ResourceLocation.fromNamespaceAndPath(AngelPorcelainMod.MOD_ID, "geo/entity/angel_porcelain.geo.json");
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(AngelPorcelainMod.MOD_ID, "textures/entity/angel_porcelain.png");
    private static final ResourceLocation ANIMATION =
            ResourceLocation.fromNamespaceAndPath(AngelPorcelainMod.MOD_ID, "animations/entity/angel_porcelain.animation.json");

    @Override
    public ResourceLocation getModelResource(PorcelainAngelStatueItem animatable) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(PorcelainAngelStatueItem animatable) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(PorcelainAngelStatueItem animatable) {
        return ANIMATION;
    }
}
