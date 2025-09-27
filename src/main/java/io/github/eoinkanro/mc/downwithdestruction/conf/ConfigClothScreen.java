package io.github.eoinkanro.mc.downwithdestruction.conf;

import static io.github.eoinkanro.mc.downwithdestruction.conf.Config.DISABLE_ENTITIES_EXPLOSION_DESTRUCTION;
import static io.github.eoinkanro.mc.downwithdestruction.conf.Config.DISABLE_PROJECTILES_EXPLOSION_DESTRUCTION;
import static io.github.eoinkanro.mc.downwithdestruction.conf.Config.DISABLE_TNT_EXPLOSION_DESTRUCTION;
import static io.github.eoinkanro.mc.downwithdestruction.conf.Config.DISABLE_MOB_EXPLOSION_DESTRUCTION;
import static io.github.eoinkanro.mc.downwithdestruction.conf.Config.EXCLUDE_PROJECTILES;
import static io.github.eoinkanro.mc.downwithdestruction.conf.Config.EXCLUDE_ENTITIES;
import static io.github.eoinkanro.mc.downwithdestruction.conf.Config.EXCLUDE_MOBS;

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

public class ConfigClothScreen {

  public static Screen createScreen(Screen parent) {
    ConfigBuilder builder = ConfigBuilder.create()
        .setParentScreen(parent)
        .setTitle(Component.literal("Lucky Excavation Config"))
        .setSavingRunnable(() -> {
          try {
            validateConfig();
            Config.SPEC.save();
            Config.loadConfig();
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
            Component.literal(DISABLE_MOB_EXPLOSION_DESTRUCTION.getSpec().getTranslationKey()),
            DISABLE_MOB_EXPLOSION_DESTRUCTION.get()
        ).setDefaultValue(DISABLE_MOB_EXPLOSION_DESTRUCTION.getDefault())
        .setTooltip(Component.literal(DISABLE_MOB_EXPLOSION_DESTRUCTION.getSpec().getComment()))
        .setSaveConsumer(DISABLE_MOB_EXPLOSION_DESTRUCTION::set)
        .build());

    general.addEntry(entryBuilder.startStrList(
            Component.literal(EXCLUDE_MOBS.getSpec().getTranslationKey()),
            (List<String>) EXCLUDE_MOBS.get()
        ).setDefaultValue((List<String>) EXCLUDE_MOBS.getDefault())
        .setTooltip(Component.literal(EXCLUDE_MOBS.getSpec().getComment()))
        .setSaveConsumer(EXCLUDE_MOBS::set)
        .setInsertButtonEnabled(true)
        .build());

    general.addEntry(entryBuilder.startBooleanToggle(
            Component.literal(DISABLE_TNT_EXPLOSION_DESTRUCTION.getSpec().getTranslationKey()),
            DISABLE_TNT_EXPLOSION_DESTRUCTION.get()
        ).setDefaultValue(DISABLE_TNT_EXPLOSION_DESTRUCTION.getDefault())
        .setTooltip(Component.literal(DISABLE_TNT_EXPLOSION_DESTRUCTION.getSpec().getComment()))
        .setSaveConsumer(DISABLE_TNT_EXPLOSION_DESTRUCTION::set)
        .build());

    general.addEntry(entryBuilder.startBooleanToggle(
            Component.literal(DISABLE_PROJECTILES_EXPLOSION_DESTRUCTION.getSpec().getTranslationKey()),
            DISABLE_PROJECTILES_EXPLOSION_DESTRUCTION.get()
        ).setDefaultValue(DISABLE_PROJECTILES_EXPLOSION_DESTRUCTION.getDefault())
        .setTooltip(Component.literal(DISABLE_PROJECTILES_EXPLOSION_DESTRUCTION.getSpec().getComment()))
        .setSaveConsumer(DISABLE_PROJECTILES_EXPLOSION_DESTRUCTION::set)
        .build());

    general.addEntry(entryBuilder.startStrList(
            Component.literal(EXCLUDE_PROJECTILES.getSpec().getTranslationKey()),
            (List<String>) EXCLUDE_PROJECTILES.get()
        ).setDefaultValue((List<String>) EXCLUDE_PROJECTILES.getDefault())
        .setTooltip(Component.literal(EXCLUDE_PROJECTILES.getSpec().getComment()))
        .setSaveConsumer(EXCLUDE_PROJECTILES::set)
        .setInsertButtonEnabled(true)
        .build());

    general.addEntry(entryBuilder.startBooleanToggle(
            Component.literal(DISABLE_ENTITIES_EXPLOSION_DESTRUCTION.getSpec().getTranslationKey()),
            DISABLE_ENTITIES_EXPLOSION_DESTRUCTION.get()
        ).setDefaultValue(DISABLE_ENTITIES_EXPLOSION_DESTRUCTION.getDefault())
        .setTooltip(Component.literal(DISABLE_ENTITIES_EXPLOSION_DESTRUCTION.getSpec().getComment()))
        .setSaveConsumer(DISABLE_ENTITIES_EXPLOSION_DESTRUCTION::set)
        .build());

    general.addEntry(entryBuilder.startStrList(
            Component.literal(EXCLUDE_ENTITIES.getSpec().getTranslationKey()),
            (List<String>) EXCLUDE_ENTITIES.get()
        ).setDefaultValue((List<String>) EXCLUDE_ENTITIES.getDefault())
        .setTooltip(Component.literal(EXCLUDE_ENTITIES.getSpec().getComment()))
        .setSaveConsumer(EXCLUDE_ENTITIES::set)
        .setInsertButtonEnabled(true)
        .build());

    return builder.build();
  }

  private static void validateConfig() {
    //TODO check somehow
    parseLocations(EXCLUDE_MOBS.get());
  }

  private static List<ResourceLocation> parseLocations(List<? extends String> locations) {
    return Optional.ofNullable(locations)
        .orElse(Collections.emptyList())
        .stream()
        .map(it -> {
          String[] namespace = it.split(Config.NAMESPACE_SEPARATOR);
          if (namespace.length != 2) {
            throw new IllegalArgumentException("Wrong namespace " + it);
          }
          return ResourceLocation.fromNamespaceAndPath(namespace[0], namespace[1]);
        })
        .toList();
  }

}
