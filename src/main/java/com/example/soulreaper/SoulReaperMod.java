package com.example.soulreaper;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(SoulReaperMod.MODID)
public class SoulReaperMod {
    public static final String MODID = "soulreaper";
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final RegistryObject<Item> SOUL_REAPER = ITEMS.register(
            "soul_reaper",
            () -> new SoulReaperItem(Tiers.NETHERITE, 8, -2.4F,
                    new Item.Properties().stacksTo(1).fireResistant())
    );

    public SoulReaperMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
    }
}
