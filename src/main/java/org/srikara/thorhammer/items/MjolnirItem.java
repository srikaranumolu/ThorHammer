package org.srikara.thorhammer.items;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class MjolnirItem extends Item {

    public MjolnirItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);

        if (!world.isClient()) {
            HitResult pos = player.raycast(50.0, 0.0f, false);
            Vec3d coords = pos.getPos();

            LightningEntity lightning = new LightningEntity(EntityType.LIGHTNING_BOLT, world);
            lightning.refreshPositionAfterTeleport(coords);
            world.spawnEntity(lightning);
            //wait foty tick
            player.getItemCooldownManager().set(stack, 40);
        }

        return ActionResult.SUCCESS;
    }
}