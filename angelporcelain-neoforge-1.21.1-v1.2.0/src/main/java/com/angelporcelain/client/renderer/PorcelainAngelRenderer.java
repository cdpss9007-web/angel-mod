package com.angelporcelain.client.renderer;

import com.angelporcelain.client.model.PorcelainAngelModel;
import com.angelporcelain.entity.PorcelainAngelEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class PorcelainAngelRenderer extends GeoEntityRenderer<PorcelainAngelEntity> {
    public PorcelainAngelRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new PorcelainAngelModel());
        this.shadowRadius = 0.42F;
    }
}
