package com.angelporcelain;

import com.angelporcelain.entity.PorcelainAngelEntity;
import com.angelporcelain.item.PorcelainAngelStatueItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(AngelPorcelainMod.MOD_ID)
public class AngelPorcelainMod {
    public static final String MOD_ID = "angelporcelain";

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, MOD_ID);


    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(MOD_ID);

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<PorcelainAngelEntity>> PORCELAIN_ANGEL =
            ENTITY_TYPES.register("porcelain_angel", () ->
                    EntityType.Builder.of(PorcelainAngelEntity::new, MobCategory.CREATURE)
                            .sized(0.75f, 1.55f)
                            .clientTrackingRange(10)
                            .build("porcelain_angel"));

    public static final DeferredItem<Item> PORCELAIN_ANGEL_STATUE =
            ITEMS.register("porcelain_angel_statue", () ->
                    new PorcelainAngelStatueItem(new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> PORCELAIN_ANGEL_SPAWN_EGG =
            ITEMS.register("porcelain_angel_spawn_egg", () ->
                    new DeferredSpawnEggItem(PORCELAIN_ANGEL, 0xF7F5F0, 0xDAAE34, new Item.Properties()));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ANGEL_TAB =
            CREATIVE_TABS.register("main", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.angelporcelain.main"))
                    .icon(() -> new ItemStack(PORCELAIN_ANGEL_STATUE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(PORCELAIN_ANGEL_STATUE.get());
                        output.accept(PORCELAIN_ANGEL_SPAWN_EGG.get());
                    })
                    .build());

    public AngelPorcelainMod(IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);

        modEventBus.addListener(this::registerEntityAttributes);
    }

    private void registerEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(PORCELAIN_ANGEL.get(), PorcelainAngelEntity.createAttributes().build());
    }
}
