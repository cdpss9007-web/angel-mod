package com.angelporcelain.client;

import com.angelporcelain.AngelPorcelainMod;
import com.angelporcelain.client.renderer.PorcelainAngelRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = AngelPorcelainMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class AngelPorcelainClient {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(AngelPorcelainMod.PORCELAIN_ANGEL.get(), PorcelainAngelRenderer::new);
    }
}
