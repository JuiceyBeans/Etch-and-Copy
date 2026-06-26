package com.juiceybeans.etch_and_copy.compat;

import dev.emi.emi.api.recipe.EmiPatternCraftingRecipe;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.GeneratedSlotWidget;
import dev.emi.emi.api.widget.SlotWidget;
import gg.moonflower.etched.api.record.TrackData;
import gg.moonflower.etched.common.component.MusicTrackComponent;
import gg.moonflower.etched.core.registry.EtchedComponents;
import gg.moonflower.etched.core.registry.EtchedItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.Arrays;
import java.util.List;

public class MusicDiscCloningRecipe extends EmiPatternCraftingRecipe {
    private static final EmiStack ETCHED_MUSIC_DISC = EmiStack.of(EtchedItems.ETCHED_MUSIC_DISC);
    private static final EmiStack BLANK_MUSIC_DISC = EmiStack.of(EtchedItems.BLANK_MUSIC_DISC);

    public MusicDiscCloningRecipe(ResourceLocation id) {
        super(List.of(ETCHED_MUSIC_DISC, BLANK_MUSIC_DISC), ETCHED_MUSIC_DISC.copy().setAmount(2), id);
    }

    @Override
    public SlotWidget getInputWidget(int slot, int x, int y) {
        if (slot == 0) {
            return new GeneratedSlotWidget(r -> getMusicDisc(), unique, x, y);
        } else if (slot == 1) {
            return new SlotWidget(BLANK_MUSIC_DISC, x, y);
        }
        return new SlotWidget(EmiStack.EMPTY, x, y);
    }

    @Override
    public SlotWidget getOutputWidget(int x, int y) {
        return new GeneratedSlotWidget(r -> getMusicDisc(), unique, x, y);
    }

    private EmiStack getMusicDisc() {
        ItemStack stack = new ItemStack(EtchedItems.ETCHED_MUSIC_DISC.get());
        stack.set(DataComponents.CUSTOM_NAME, Component.translatable("item.etch_and_copy.any_music_disc"));
        TrackData data = new TrackData(
                "https://soundcloud.com/xfree99x/evaporate?in=xfree99x/sets/out-for-blood",
                "ＦＲＥＥ.９９ \uD83E\uDE78",
                Component.literal("EVAPORATE"));
        stack.set(EtchedComponents.MUSIC, new MusicTrackComponent(Arrays.asList(data)));
        return EmiStack.of(stack);
    }
}
