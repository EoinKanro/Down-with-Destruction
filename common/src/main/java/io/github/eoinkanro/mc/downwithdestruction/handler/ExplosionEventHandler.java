package io.github.eoinkanro.mc.downwithdestruction.handler;

import io.github.eoinkanro.mc.downwithdestruction.conf.Config;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Explosion;

/**
 * Handles break event and calculates item drop
 */
@RequiredArgsConstructor
public class ExplosionEventHandler {

  private final Config config;

  public void handle(Explosion explosion) {
    if (explosion == null) {
      return;
    }

    Entity source = explosion.getDirectSourceEntity();
    switch (source) {
      case Mob mob -> processMob(explosion, mob);
      case PrimedTnt item -> processTnt(explosion, item);
      case Projectile projectile -> processProjectile(explosion, projectile);
      case Entity item -> processEntity(explosion, item);

      case null -> {
        return;
      }
    }

  }

  private void processMob(Explosion explosion, Mob mob) {
    processEntity(explosion, mob, config.getDisableMobExplosionDestruction().getCurrentValue(), config.getParsedExcludeMobs());
  }

  private void processTnt(Explosion explosion, PrimedTnt item) {
    processEntity(explosion, item, config.getDisableTntExplosionDestruction().getCurrentValue(), null);
  }

  private void processProjectile(Explosion explosion, Projectile item) {
    processEntity(explosion, item, config.getDisableProjectilesExplosionDestruction().getCurrentValue(), config.getParsedExcludeProjectiles());
  }

  private void processEntity(Explosion explosion, Entity item) {
    processEntity(explosion, item, config.getDisableEntitiesExplosionDestruction().getCurrentValue(), config.getParsedExcludeEntities());
  }

  private void processEntity(Explosion explosion, Entity entity, boolean disableDestruction,
      Set<ResourceLocation> exclusion) {

    if (!disableDestruction) {
      return;
    }

    ResourceLocation entityId = EntityType.getKey(entity.getType());
    if (entityId == null) {
      return;
    }

    if (Optional.ofNullable(exclusion)
        .orElse(Collections.emptySet())
        .stream()
        .noneMatch(entityId::equals))
    {
      explosion.clearToBlow();
    }
  }

}
