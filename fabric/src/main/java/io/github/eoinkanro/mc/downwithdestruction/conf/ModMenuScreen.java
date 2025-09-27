package io.github.eoinkanro.mc.downwithdestruction.conf;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import io.github.eoinkanro.mc.downwithdestruction.DownWithDestruction;

public class ModMenuScreen implements ModMenuApi {

  private final ConfigClothScreen clothScreen;

  public ModMenuScreen() {
    this.clothScreen = new ConfigClothScreen(DownWithDestruction.CONFIG);
  }

  @Override
  public ConfigScreenFactory<?> getModConfigScreenFactory() {
    return clothScreen::createScreen;
  }

}
