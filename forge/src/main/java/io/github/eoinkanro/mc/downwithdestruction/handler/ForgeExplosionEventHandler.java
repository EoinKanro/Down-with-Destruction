package io.github.eoinkanro.mc.downwithdestruction.handler;

import io.github.eoinkanro.mc.downwithdestruction.conf.Config;
import net.minecraftforge.event.level.ExplosionEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ForgeExplosionEventHandler {

  private final ExplosionEventHandler eventHandler;

  public ForgeExplosionEventHandler(Config config) {
    this.eventHandler = new ExplosionEventHandler(config);
  }

  @SubscribeEvent
  public void handle(ExplosionEvent.Detonate event) {
    eventHandler.handle(event.getExplosion());
  }

}
