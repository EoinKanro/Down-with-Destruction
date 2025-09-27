package io.github.eoinkanro.mc.downwithdestruction.handler;

import io.github.eoinkanro.mc.downwithdestruction.conf.Config;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;

public class NeoExplosionEventHandler {

  private final ExplosionEventHandler eventHandler;

  public NeoExplosionEventHandler(Config config) {
    this.eventHandler = new ExplosionEventHandler(config);
  }

  @SubscribeEvent
  public void handle(ExplosionEvent.Detonate event) {
    eventHandler.handle(event.getExplosion());
  }

}
