
package com.aimvortex.pvp;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class DeadBotEntity extends PathfinderMob {

    public DeadBotEntity(
        EntityType<? extends DeadBotEntity> entityType,
        Level level
    ) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();

        goalSelector.addGoal(
            1,
            new RandomStrollGoal(this, 0.8)
        );

        goalSelector.addGoal(
            2,
            new LookAtPlayerGoal(this, Player.class, 8.0F)
        );

        goalSelector.addGoal(
            3,
            new RandomLookAroundGoal(this)
        );
    }
}
t
