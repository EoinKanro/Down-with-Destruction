package io.github.eoinkanro.mc.downwithdestruction.handler;

import io.github.eoinkanro.mc.downwithdestruction.DownWithDestruction;

public class FabricExplosionHandlerHolder {

  private static ExplosionEventHandler eventHandler;

  public static ExplosionEventHandler getEventHandler() {
    if (eventHandler == null) {
      eventHandler = new ExplosionEventHandler(DownWithDestruction.CONFIG);
    }
    return eventHandler;
  }

}
