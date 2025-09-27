package io.github.eoinkanro.mc.downwithdestruction.conf;

import static io.github.eoinkanro.mc.kanrommon.utils.ResourceUtils.NAMESPACE_SEPARATOR;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.components.toasts.ToastComponent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/**
 * In-game config screen of mod for client
 */
public class ConfigClothScreen {

  private final Config backup;
  private final Config mainConfig;

  public ConfigClothScreen(Config mainConfig) {
    this.mainConfig = mainConfig;
    this.backup = new Config(mainConfig.getConfigFolderPath());
    this.backup.reload();
  }

  public Screen createScreen(Screen parent) {
    ConfigBuilder builder = ConfigBuilder.create()
        .setParentScreen(parent)
        .setTitle(Component.literal("Lucky Excavation Config"))
        .setSavingRunnable(() -> {
          try {
            validateConfig();
            backup.save();
            mainConfig.reload();
          } catch (Exception e) {
            Minecraft.getInstance().execute(() -> {
              ToastComponent toast = Minecraft.getInstance().getToasts();
              SystemToast.add(
                  toast,
                  SystemToast.SystemToastId.PACK_LOAD_FAILURE,
                  Component.literal("Config Error"),
                  Component.literal(e.getMessage())
              );
            });
          }
        });

    ConfigEntryBuilder entryBuilder = builder.entryBuilder();
    ConfigCategory general = builder.getOrCreateCategory(Component.literal("General"));

    general.addEntry(entryBuilder.startBooleanToggle(
            Component.literal(backup.getDisableMobExplosionDestruction().getName()),
            backup.getDisableMobExplosionDestruction().getCurrentValue()
        ).setDefaultValue(backup.getDisableMobExplosionDestruction().getDefaultValue())
        .setTooltip(Component.literal(backup.getDisableMobExplosionDestruction().getDescription()))
        .setSaveConsumer(backup.getDisableMobExplosionDestruction()::setCurrentValue)
        .build());

    general.addEntry(entryBuilder.startStrList(
            Component.literal(backup.getExcludeMobs().getName()),
            backup.getExcludeMobs().getCurrentValue()
        ).setDefaultValue(backup.getExcludeMobs().getDefaultValue())
        .setTooltip(Component.literal(backup.getExcludeMobs().getDescription()))
        .setSaveConsumer(backup.getExcludeMobs()::setCurrentValue)
        .setInsertButtonEnabled(true)
        .build());

    general.addEntry(entryBuilder.startBooleanToggle(
            Component.literal(backup.getDisableTntExplosionDestruction().getName()),
            backup.getDisableTntExplosionDestruction().getCurrentValue()
        ).setDefaultValue(backup.getDisableTntExplosionDestruction().getDefaultValue())
        .setTooltip(Component.literal(backup.getDisableTntExplosionDestruction().getDescription()))
        .setSaveConsumer(backup.getDisableTntExplosionDestruction()::setCurrentValue)
        .build());

    general.addEntry(entryBuilder.startBooleanToggle(
            Component.literal(backup.getDisableProjectilesExplosionDestruction().getName()),
            backup.getDisableProjectilesExplosionDestruction().getCurrentValue()
        ).setDefaultValue(backup.getDisableProjectilesExplosionDestruction().getDefaultValue())
        .setTooltip(Component.literal(backup.getDisableProjectilesExplosionDestruction().getDescription()))
        .setSaveConsumer(backup.getDisableProjectilesExplosionDestruction()::setCurrentValue)
        .build());

    general.addEntry(entryBuilder.startStrList(
            Component.literal(backup.getExcludeProjectiles().getName()),
            backup.getExcludeProjectiles().getCurrentValue()
        ).setDefaultValue(backup.getExcludeProjectiles().getDefaultValue())
        .setTooltip(Component.literal(backup.getExcludeProjectiles().getDescription()))
        .setSaveConsumer(backup.getExcludeProjectiles()::setCurrentValue)
        .setInsertButtonEnabled(true)
        .build());

    general.addEntry(entryBuilder.startBooleanToggle(
            Component.literal(backup.getDisableEntitiesExplosionDestruction().getName()),
            backup.getDisableEntitiesExplosionDestruction().getCurrentValue()
        ).setDefaultValue(backup.getDisableEntitiesExplosionDestruction().getDefaultValue())
        .setTooltip(Component.literal(backup.getDisableEntitiesExplosionDestruction().getDescription()))
        .setSaveConsumer(backup.getDisableEntitiesExplosionDestruction()::setCurrentValue)
        .build());

    general.addEntry(entryBuilder.startStrList(
            Component.literal(backup.getExcludeEntities().getName()),
            backup.getExcludeEntities().getCurrentValue()
        ).setDefaultValue(backup.getExcludeEntities().getDefaultValue())
        .setTooltip(Component.literal(backup.getExcludeEntities().getDescription()))
        .setSaveConsumer(backup.getExcludeEntities()::setCurrentValue)
        .setInsertButtonEnabled(true)
        .build());

    return builder.build();
  }

  private void validateConfig() {
    //TODO check somehow
    parseLocations(backup.getExcludeMobs().getCurrentValue());
  }

  private List<ResourceLocation> parseLocations(List<String> locations) {
    return Optional.ofNullable(locations)
        .orElse(Collections.emptyList())
        .stream()
        .map(it -> {
          String[] namespace = it.split(NAMESPACE_SEPARATOR);
          if (namespace.length != 2) {
            throw new IllegalArgumentException("Wrong namespace " + it);
          }
          return ResourceLocation.fromNamespaceAndPath(namespace[0], namespace[1]);
        })
        .toList();
  }

}
