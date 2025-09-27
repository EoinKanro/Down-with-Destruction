package io.github.eoinkanro.mc.downwithdestruction.conf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Config {

  public static final String NAMESPACE_SEPARATOR = ":";

  private static final Logger LOGGER = LogManager.getLogger();
  private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

  static final ModConfigSpec.BooleanValue DISABLE_MOB_EXPLOSION_DESTRUCTION = BUILDER
      .comment("Will the mod prevent the destructive explosions of mobs. They will still damage though")
      .translation("Disable destructive explosions of mobs")
      .define("disableMobExplosionDestruction", true);

  static final ModConfigSpec.ConfigValue<List<? extends String>> EXCLUDE_MOBS = BUILDER
      .comment("Mobs to exclude from disabling")
      .translation("Exclude mobs")
      .defineListAllowEmpty("excludeMobs",
          Collections.emptyList(),
          __ -> true);

  static final ModConfigSpec.BooleanValue DISABLE_TNT_EXPLOSION_DESTRUCTION = BUILDER
      .comment("Will the mod prevent the destructive explosions of TNT. It will still damage though")
      .translation("Disable destructive explosions of TNT")
      .define("disableTNTExplosionDestruction", false);

  static final ModConfigSpec.BooleanValue DISABLE_PROJECTILES_EXPLOSION_DESTRUCTION = BUILDER
      .comment("Will the mod prevent the destructive explosions of projectiles. They will still damage though")
      .translation("Disable destructive explosions of projectiles")
      .define("disableProjectilesExplosionDestruction", false);

  static final ModConfigSpec.ConfigValue<List<? extends String>> EXCLUDE_PROJECTILES = BUILDER
      .comment("Projectiles to exclude from disabling")
      .translation("Exclude projectiles")
      .defineListAllowEmpty("excludeProjectiles",
          Collections.emptyList(),
          __ -> true);

  static final ModConfigSpec.BooleanValue DISABLE_ENTITIES_EXPLOSION_DESTRUCTION = BUILDER
      .comment("Will the mod prevent the destructive explosions of entities. They will still damage though. Be careful, it can disable almost everything")
      .translation("Disable destructive explosions of entities")
      .define("disableEntitiesExplosionDestruction", false);

  static final ModConfigSpec.ConfigValue<List<? extends String>> EXCLUDE_ENTITIES = BUILDER
      .comment("Entities to exclude from disabling")
      .translation("Exclude entities")
      .defineListAllowEmpty("excludeEntities",
          Collections.emptyList(),
          __ -> true);

  public static final ModConfigSpec SPEC = BUILDER.build();

  public static boolean disableMobExplosionDestruction;
  public static boolean disableTntExplosionDestruction;
  public static boolean disableProjectilesExplosionDestruction;
  public static boolean disableEntitiesExplosionDestruction;
  public static Set<ResourceLocation> excludeMobs;
  public static Set<ResourceLocation> excludeProjectiles;
  public static Set<ResourceLocation> excludeEntities;

  public static void loadConfig() {
    LOGGER.info("Configuring Dawn with Destruction...");

    disableMobExplosionDestruction = DISABLE_MOB_EXPLOSION_DESTRUCTION.get();
    disableTntExplosionDestruction = DISABLE_TNT_EXPLOSION_DESTRUCTION.get();
    disableProjectilesExplosionDestruction = DISABLE_PROJECTILES_EXPLOSION_DESTRUCTION.get();
    disableEntitiesExplosionDestruction = DISABLE_ENTITIES_EXPLOSION_DESTRUCTION.get();

    excludeMobs = new HashSet<>(parseLocations(EXCLUDE_MOBS.get()));
    excludeProjectiles = new HashSet<>(parseLocations(EXCLUDE_PROJECTILES.get()));
    excludeEntities = new HashSet<>(parseLocations(EXCLUDE_ENTITIES.get()));

    LOGGER.info("Configuring Dawn with Destruction completed");
  }

  private static List<ResourceLocation> parseLocations(List<? extends String> strings) {
    if (strings == null || strings.isEmpty()) {
      return Collections.emptyList();
    }

    List<ResourceLocation> result = new ArrayList<>();
    for (String string : strings) {
      if (!string.contains(NAMESPACE_SEPARATOR)) {
        LOGGER.warn("Wrong namespace: {}, skipping", string);
        continue;
      }
      result.add(ResourceLocation.tryParse(string));
    }
    return result;
  }

}
