package com.serilum.hidehands.events;

import com.mojang.blaze3d.vertex.PoseStack;
import com.serilum.collective.functions.ConfigFunctions;
import com.serilum.collective.functions.ItemFunctions;
import com.serilum.hidehands.config.ConfigHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class HandEvent {
	private static final Minecraft mc = Minecraft.getInstance();
	private static int hideDelay = 0;

	public static boolean onHandRender(InteractionHand hand, PoseStack poseStack, ItemStack itemstack) {
		if (hand.equals(InteractionHand.MAIN_HAND)) {
			if (!itemstack.isEmpty()) {
				if (ConfigHandler.alwaysHideMainHand) {
					return false;
				}

				if (!ConfigFunctions.isInIdList(ConfigHandler.hideMainHandWithItems, ItemFunctions.getItemId(mc.level, itemstack.getItem()))) {
					hideDelay = 10;
					return true;
				}
			}
			else if (!ConfigHandler.alwaysHideMainHand && !ConfigHandler.alwaysHideEmptyMainHand) {
				if (hideDelay > 0) {
					hideDelay -= 1;
				}
				return true;
			}
			else if (ConfigHandler.hideEmptyMainHandWhenSwinging) {
				return false;
			}
			else if (mc.player.isSwinging()) {
				hideDelay = 30;
			}

			if (hideDelay > 0) {
				hideDelay -= 1;
				return true;
			}
		}
		else if (hand.equals(InteractionHand.OFF_HAND)) {
			if (!ConfigHandler.alwaysHideOffhand) {
				return !ConfigFunctions.isInIdList(ConfigHandler.hideOffhandWithItems, ItemFunctions.getItemId(mc.level, itemstack.getItem()));
			}
		}

		return false;
	}
}