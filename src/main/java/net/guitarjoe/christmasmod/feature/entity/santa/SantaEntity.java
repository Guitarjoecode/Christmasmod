package net.guitarjoe.christmasmod.feature.entity.santa;

import net.guitarjoe.christmasmod.Christmasmod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class SantaEntity extends PathfinderMob {
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    private int giftCooldown = 0;
    private static final ResourceKey<LootTable> GIFT_LOOT_TABLE = ResourceKey.create(
            Registries.LOOT_TABLE,
            Identifier.fromNamespaceAndPath(Christmasmod.MOD_ID, "santa_gifts")
    );


    public SantaEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 2d));

        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1f));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 6f));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 60;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }
    }

    public static AttributeSupplier.Builder createSantaAttributes() {
        return LivingEntity.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 20d)
                .add(Attributes.MOVEMENT_SPEED, 0.2d)
                .add(Attributes.FOLLOW_RANGE, 24d);
    }

    @Override
    public void aiStep() {
        super.aiStep();

        if (!this.level().isClientSide() && this.level() instanceof ServerLevel level) {
            if (this.giftCooldown > 0) {
                this.giftCooldown--;
                return;
            }

            Player nearestPlayer = level.getNearestPlayer(this, 6.0D);
            if (nearestPlayer != null && !nearestPlayer.isSpectator()) {
                this.dropGiftFromLootTable(level, nearestPlayer);
                this.giftCooldown = 1200;
            }
        }
    }

    private void dropGiftFromLootTable(ServerLevel level, Player targetPlayer) {
        LootTable lootTable = level.getServer().reloadableRegistries().getLootTable(GIFT_LOOT_TABLE);

        LootParams lootParams = new LootParams.Builder(level)
                .withParameter(LootContextParams.THIS_ENTITY, this)
                .withParameter(LootContextParams.ORIGIN, this.position())
                .create(LootContextParamSets.GIFT);

        List<ItemStack> items = lootTable.getRandomItems(lootParams);

        for (ItemStack stack : items) {
            ItemEntity itemEntity = this.spawnAtLocation(level, stack, 1.0F);
            if (itemEntity != null) {
                Vec3 direction = targetPlayer.position().subtract(this.position()).normalize().scale(0.25D);
                itemEntity.setDeltaMovement(direction.x, 0.25D, direction.z);
            }
        }
    }
}
