package ru.massonnn.noheadhypixel.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;

public class NoheadhypixelClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if (world.isClient()) {
                ItemStack itemStack = player.getStackInHand(hand);
                if (isHeadItem(itemStack)) {
                    return ActionResult.CONSUME;
                }
            }
            return ActionResult.PASS;
        });
    }

    private boolean isHeadItem(ItemStack itemStack) {
        return itemStack.getItem() == Items.PLAYER_HEAD ||
                itemStack.getItem() == Items.CREEPER_HEAD ||
                itemStack.getItem() == Items.DRAGON_HEAD ||
                itemStack.getItem() == Items.ZOMBIE_HEAD ||
                itemStack.getItem() == Items.SKELETON_SKULL ||
                itemStack.getItem() == Items.WITHER_SKELETON_SKULL;
    }
}
