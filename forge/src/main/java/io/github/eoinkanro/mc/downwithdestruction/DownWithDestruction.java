package io.github.eoinkanro.mc.downwithdestruction;

import io.github.eoinkanro.mc.downwithdestruction.conf.Config;
import io.github.eoinkanro.mc.downwithdestruction.conf.ConfigClothScreen;
import io.github.eoinkanro.mc.downwithdestruction.conf.Constants;
import io.github.eoinkanro.mc.downwithdestruction.handler.ForgeExplosionEventHandler;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;

@Mod(Constants.MOD_ID)
public class DownWithDestruction {

    private final Config config;
    private ConfigClothScreen clothScreen;

    public DownWithDestruction() {
        config = new Config(FMLPaths.CONFIGDIR.get());

        // Register the onLoadComplete method for modloading
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::onLoadComplete);

        //Config Menu
        if (FMLEnvironment.dist == Dist.CLIENT) {
            clothScreen = new ConfigClothScreen(config);

            ModLoadingContext.get().registerExtensionPoint(
                net.minecraftforge.client.ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new net.minecraftforge.client.ConfigScreenHandler.ConfigScreenFactory(
                    (mc, parent) -> clothScreen.createScreen(parent)
                )
            );
        }
    }

    private void onLoadComplete(final FMLLoadCompleteEvent event) {
        Constants.LOG.info("Down with Destruction loading...");
        config.reload();
        config.save();

        // Register gameplay-related handlers
        MinecraftForge.EVENT_BUS.register(new ForgeExplosionEventHandler(config));
    }
}