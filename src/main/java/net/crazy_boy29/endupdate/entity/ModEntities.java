package net.crazy_boy29.endupdate.entity;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.entity.custom.EndButeEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {

    public static final EntityType<EndButeEntity> END_BRUTE = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(EndUpdate.MOD_ID, "end_brute"),
            EntityType.Builder.create(EndButeEntity::new, SpawnGroup.MONSTER)
                    .dimensions(1.5f, 3.0f).build());

    public static void registerModEntities() {
        EndUpdate.LOGGER.info("Registering Mod Entities for " + EndUpdate.MOD_ID);
    }

}
