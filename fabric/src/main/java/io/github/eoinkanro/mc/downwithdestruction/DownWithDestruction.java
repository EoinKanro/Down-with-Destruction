package io.github.eoinkanro.mc.downwithdestruction;

import static io.github.eoinkanro.mc.downwithdestruction.conf.Constants.LOG;

import io.github.eoinkanro.mc.downwithdestruction.conf.Config;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;

public class DownWithDestruction implements ModInitializer {

    public static Config CONFIG;
    
    @Override
    public void onInitialize() {
        CONFIG = new Config(FabricLoader.getInstance().getConfigDir());

        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            ClientLifecycleEvents.CLIENT_STARTED.register(client -> loadConfig());
        }

        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            loadConfig();
        });
    }

    private void loadConfig() {
        LOG.info("Down with Destruction loading...");
        CONFIG.reload();
        CONFIG.save();
    }
}
