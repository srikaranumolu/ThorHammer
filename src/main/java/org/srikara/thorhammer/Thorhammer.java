package org.srikara.thorhammer;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemGroups;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import org.srikara.thorhammer.blocks.ModBlocks;
import org.srikara.thorhammer.items.ModItems;

public class Thorhammer implements ModInitializer {

    @Override
    public void onInitialize() {
        ModItems.registerModItems();
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT)
                .register(entries -> entries.add(ModItems.MJOLNIR));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL)
                .register(entries -> entries.add(ModItems.URU));
        ModBlocks.registerModBlocks();

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("rage").executes(context -> {
                ServerPlayerEntity player = context.getSource().getPlayerOrThrow();

                //better stats
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 200, 5, false, true));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST, 200, 5, false, true));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 200, 5, false, true));
                int[] ticksRemaining = {200};

                ServerTickEvents.END_SERVER_TICK.register(tickServer -> {
                    if (ticksRemaining[0] <= 0) return;
                    ticksRemaining[0]--;

                    if (ticksRemaining[0] == 0) {
                        player.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 100, 1));
                        player.removeStatusEffect(StatusEffects.SPEED);
                        player.removeStatusEffect(StatusEffects.JUMP_BOOST);
                        player.removeStatusEffect(StatusEffects.JUMP_BOOST);
                        player.sendMessage(Text.literal("The rage is fading out..."), true);
                    }
                });

                context.getSource().sendFeedback(() -> Text.literal("RAGE ACTIVATED!"), false);
                return 1;
            }));
        });
    }
}
