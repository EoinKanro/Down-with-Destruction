package io.github.eoinkanro.mc.downwithdestruction.conf;

import static io.github.eoinkanro.mc.downwithdestruction.conf.Constants.LOG;
import static io.github.eoinkanro.mc.downwithdestruction.conf.Constants.MOD_ID;
import static io.github.eoinkanro.mc.kanrommon.utils.ResourceUtils.NAMESPACE_SEPARATOR;

import io.github.eoinkanro.mc.kanrommon.conf.ConfigManager;
import io.github.eoinkanro.mc.kanrommon.conf.impl.ConfigBooleanDefinition;
import io.github.eoinkanro.mc.kanrommon.conf.impl.ConfigListDefinition;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import net.minecraft.resources.ResourceLocation;

@Getter
public class Config {

  private final ConfigBooleanDefinition disableMobExplosionDestruction = ConfigBooleanDefinition.builder()
      .name("Disable destructive explosions of mobs")
      .description("Will the mod prevent the destructive explosions of mobs. They will still damage though")
      .parameterName("disableMobExplosionDestruction")
      .defaultValue(true)
      .build();

  private final ConfigListDefinition excludeMobs = ConfigListDefinition.builder()
      .name("Exclude mobs")
      .description("Mobs to exclude from disabling")
      .parameterName("excludeMobs")
      .defaultValue(Collections.emptyList())
      .build();

  private final ConfigBooleanDefinition disableTntExplosionDestruction = ConfigBooleanDefinition.builder()
      .name("Disable destructive explosions of TNT")
      .description("Will the mod prevent the destructive explosions of TNT. It will still damage though")
      .parameterName("disableTNTExplosionDestruction")
      .defaultValue(false)
      .build();

  private final ConfigBooleanDefinition disableProjectilesExplosionDestruction = ConfigBooleanDefinition.builder()
      .name("Disable destructive explosions of projectiles")
      .description("Will the mod prevent the destructive explosions of projectiles. They will still damage though")
      .parameterName("disableProjectilesExplosionDestruction")
      .defaultValue(false)
      .build();

  private final ConfigListDefinition excludeProjectiles = ConfigListDefinition.builder()
      .name("Exclude projectiles")
      .description("Projectiles to exclude from disabling")
      .parameterName("excludeProjectiles")
      .defaultValue(Collections.emptyList())
      .build();

  private final ConfigBooleanDefinition disableEntitiesExplosionDestruction = ConfigBooleanDefinition.builder()
      .name("Disable destructive explosions of entities")
      .description("Will the mod prevent the destructive explosions of entities. They will still damage though. Be careful, it can disable almost everything")
      .parameterName("disableEntitiesExplosionDestruction")
      .defaultValue(false)
      .build();

  private final ConfigListDefinition excludeEntities = ConfigListDefinition.builder()
      .name("Exclude entities")
      .description("Entities to exclude from disabling")
      .parameterName("excludeEntities")
      .defaultValue(Collections.emptyList())
      .build();

  private final String configName = MOD_ID;
  private final Path configFolderPath;

  @Getter(AccessLevel.PRIVATE)
  private final ConfigManager configManager;

  private Set<ResourceLocation> parsedExcludeMobs;
  private Set<ResourceLocation> parsedExcludeProjectiles;
  private Set<ResourceLocation> parsedExcludeEntities;

  public Config(@NonNull Path configFolderPath) {
    this.configFolderPath = configFolderPath;
    this.configManager = new ConfigManager(configFolderPath, configName);
  }

  public void reload() {
    configManager.reload();

    configManager.read(disableMobExplosionDestruction);
    configManager.read(excludeMobs);
    configManager.read(disableTntExplosionDestruction);
    configManager.read(disableProjectilesExplosionDestruction);
    configManager.read(excludeProjectiles);
    configManager.read(disableEntitiesExplosionDestruction);
    configManager.read(excludeEntities);

    parsedExcludeMobs = new HashSet<>(parseLocations(excludeMobs.getCurrentValue()));
    parsedExcludeProjectiles = new HashSet<>(parseLocations(excludeProjectiles.getCurrentValue()));
    parsedExcludeEntities = new HashSet<>(parseLocations(excludeEntities.getCurrentValue()));
  }

  public void save() {
    configManager.write(disableMobExplosionDestruction);
    configManager.write(excludeMobs);
    configManager.write(disableTntExplosionDestruction);
    configManager.write(disableProjectilesExplosionDestruction);
    configManager.write(excludeProjectiles);
    configManager.write(disableEntitiesExplosionDestruction);
    configManager.write(excludeEntities);

    configManager.save();
  }

  private List<ResourceLocation> parseLocations(List<? extends String> strings) {
    if (strings == null || strings.isEmpty()) {
      return Collections.emptyList();
    }

    List<ResourceLocation> result = new ArrayList<>();
    for (String string : strings) {
      if (!string.contains(NAMESPACE_SEPARATOR)) {
        LOG.warn("Wrong namespace: {}, skipping", string);
        continue;
      }
      result.add(ResourceLocation.tryParse(string));
    }
    return result;
  }

}
