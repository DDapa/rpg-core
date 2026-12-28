package dev.ddapa.rpg.core;

import dev.ddapa.rpg.api.RpgServices;
import dev.ddapa.rpg.core.api.CoreCharacterApi;
import dev.ddapa.rpg.core.data.RpgWorldData;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(RpgCoreMod.MOD_ID)
public final class RpgCoreMod {
    public static final String MOD_ID = "rpg_core";
    public static final Logger LOGGER = LogManager.getLogger();

    public RpgCoreMod() {
        RpgServices.registerCharacterApi(new CoreCharacterApi());

        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        modBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("RPG Core initialized. Character classes: {}",
                dev.ddapa.rpg.core.character.CharacterClass.values().length);
    }

    @SubscribeEvent
    public void onServerStarted(ServerStartedEvent event) {
        RpgWorldData.get(event.getServer());
        LOGGER.info("RPG Core world data is ready.");
    }
}
