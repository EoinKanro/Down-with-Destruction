package io.github.eoinkanro.mc.downwithdestruction;

import io.github.eoinkanro.mc.downwithdestruction.conf.Config;
import io.github.eoinkanro.mc.downwithdestruction.conf.ConfigClothScreen;
import io.github.eoinkanro.mc.downwithdestruction.handler.ExplosionEventHandler;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(DownWithDestruction.MODID)
public class DownWithDestruction {

  public static final String MODID = "downwithdestruction";
  private static final Logger LOGGER = LogUtils.getLogger();

  public DownWithDestruction(IEventBus modEventBus, ModContainer modContainer) {
    modEventBus.addListener(this::onLoadComplete);

    modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    if (FMLEnvironment.dist.isClient()) {
      modContainer.registerExtensionPoint(
          IConfigScreenFactory.class,
          (minecraft, parent) -> ConfigClothScreen.createScreen(parent)
      );
    }
  }

  private void onLoadComplete(FMLCommonSetupEvent event) {
    LOGGER.info("Down with Destruction loading...");
    Config.loadConfig();

    NeoForge.EVENT_BUS.register(ExplosionEventHandler.class);
  }

}
