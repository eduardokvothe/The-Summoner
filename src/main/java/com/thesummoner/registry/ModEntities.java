package com.thesummoner.registry;

import com.thesummoner.TheSummonerMod;
import com.thesummoner.entity.ImpDemonEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    private static final Identifier ID = Identifier.fromNamespaceAndPath(TheSummonerMod.MOD_ID, "imp_demon");
    private static final ResourceKey<EntityType<?>> KEY = ResourceKey.create(Registries.ENTITY_TYPE, ID);

    public static final EntityType<ImpDemonEntity> IMP_DEMON = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, ID,
            EntityType.Builder.of(ImpDemonEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.1F)
                    .fireImmune()
                    .build(KEY));

    public static void registerEntities() {
        FabricDefaultAttributeRegistry.register(IMP_DEMON, ImpDemonEntity.createAttributes());
    }
}
