package com.angelporcelain.client.renderer;

import com.angelporcelain.client.model.PorcelainAngelItemModel;
import com.angelporcelain.item.PorcelainAngelStatueItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class PorcelainAngelItemRenderer extends GeoItemRenderer<PorcelainAngelStatueItem> {
    public PorcelainAngelItemRenderer() {
        super(new PorcelainAngelItemModel());
    }
}
