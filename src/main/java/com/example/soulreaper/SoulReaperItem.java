package com.example.soulreaper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class SoulReaperItem extends SwordItem {
    private static final int DASH_COOLDOWN_TICKS = 20;
    private static final double DASH_DISTANCE = 8.0D;

    public SoulReaperItem(Tier tier, int attackDamage, float attackSpeed, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(stack);
        }

        if (!level.isClientSide) {
            Vec3 look = player.getLookAngle().normalize();
            Vec3 start = player.position().add(0, player.getEyeHeight() * 0.5D, 0);
            Vec3 desired = player.position().add(look.scale(DASH_DISTANCE));

            // Stop the dash before solid blocks instead of teleporting through walls.
            BlockHitResult hit = level.clip(new ClipContext(
                    start, desired.add(0, player.getEyeHeight() * 0.5D, 0),
                    ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));

            Vec3 destination = desired;
            if (hit.getType() == HitResult.Type.BLOCK) {
                Vec3 safe = hit.getLocation().subtract(look.scale(0.8D));
                destination = new Vec3(safe.x, player.getY(), safe.z);
            }

            // Keep the player's current vertical position; the dash follows their aim horizontally.
            Vec3 horizontal = new Vec3(look.x, 0, look.z);
            if (horizontal.lengthSqr() < 0.0001D) horizontal = new Vec3(0, 0, 1);
            horizontal = horizontal.normalize();

            Vec3 target = player.position().add(horizontal.scale(DASH_DISTANCE));
            if (hit.getType() == HitResult.Type.BLOCK) {
                Vec3 safe = hit.getLocation().subtract(horizontal.scale(0.8D));
                target = new Vec3(safe.x, player.getY(), safe.z);
            }

            player.teleportTo(target.x, target.y, target.z);
            player.resetFallDistance();
            player.getCooldowns().addCooldown(this, DASH_COOLDOWN_TICKS);

            for (int i = 0; i < 24; i++) {
                double t = i / 24.0D;
                Vec3 p = player.position().subtract(horizontal.scale(t * DASH_DISTANCE));
                level.addParticle(ParticleTypes.SOUL, p.x, p.y + 0.8D, p.z, 0, 0.02D, 0);
                level.addParticle(ParticleTypes.PORTAL, p.x, p.y + 0.5D, p.z, 0, 0.01D, 0);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
