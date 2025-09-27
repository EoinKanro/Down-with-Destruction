package io.github.eoinkanro.mc.downwithdestruction.handler;

import io.github.eoinkanro.mc.downwithdestruction.conf.Config;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Explosion;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;

public class ExplosionEventHandler {

  @SubscribeEvent
  public static void handle(ExplosionEvent.Detonate event) {
    Explosion explosion = event.getExplosion();

    if (explosion == null) {
      return;
    }

    Entity source = explosion.getDirectSourceEntity();
    switch (source) {
      case Mob mob -> processMob(event, mob);
      case PrimedTnt item -> processTnt(event, item);
      case Projectile projectile -> processProjectile(event, projectile);
      case Entity item -> processEntity(event, item);

      case null -> {
        return;
      }
    }

  }

  private static void processMob(ExplosionEvent.Detonate event, Mob mob) {
    processEntity(event, mob, Config.disableMobExplosionDestruction, Config.excludeMobs);
  }

  private static void processTnt(ExplosionEvent.Detonate event, PrimedTnt item) {
    processEntity(event, item, Config.disableTntExplosionDestruction, null);
  }

  private static void processProjectile(ExplosionEvent.Detonate event, Projectile item) {
    processEntity(event, item, Config.disableProjectilesExplosionDestruction, Config.excludeProjectiles);
  }

  private static void processEntity(ExplosionEvent.Detonate event, Entity item) {
    processEntity(event, item, Config.disableEntitiesExplosionDestruction, Config.excludeEntities);
  }

  private static void processEntity(ExplosionEvent.Detonate event, Entity entity,
      boolean disableDestruction, Set<ResourceLocation> exclusion) {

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
      event.getAffectedBlocks().clear();
    }
  }

}
