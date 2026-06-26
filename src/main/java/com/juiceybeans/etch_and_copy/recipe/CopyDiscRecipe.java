package com.juiceybeans.etch_and_copy.recipe;

import com.juiceybeans.etch_and_copy.core.ModRecipeSerializers;
import com.juiceybeans.etch_and_copy.core.ModRecipeTypes;
import gg.moonflower.etched.core.registry.EtchedItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.Tags;

public class CopyDiscRecipe implements CraftingRecipe {
    private final String group;
    private final CraftingBookCategory category;

    public CopyDiscRecipe(String group, CraftingBookCategory category) {
        this.group = group;
        this.category = category;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        int hasEtched = 0;
        int hasBlank = 0;

        for (int i = 0; i < input.size(); i++) {
            var stack = input.getItem(i);

            if (!stack.isEmpty()) {
                if (stack.is(Tags.Items.MUSIC_DISCS)) {
                    hasEtched++;
                }
                if (stack.is(EtchedItems.BLANK_MUSIC_DISC)) {
                    hasBlank++;
                }
            }
        }

        return hasEtched == 1 && hasBlank == 1;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        for (int i = 0; i < input.size(); i++) {
            var stack = input.getItem(i);
            if (!stack.isEmpty() && stack.is(Tags.Items.MUSIC_DISCS)) {
                return stack.copyWithCount(1);
            }
        }

        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return new ItemStack(EtchedItems.ETCHED_MUSIC_DISC.get());
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remainders = NonNullList.withSize(input.size(), ItemStack.EMPTY);

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (!stack.isEmpty() && stack.is(Tags.Items.MUSIC_DISCS)) {
                remainders.set(i, stack.copyWithCount(1));
            }
        }

        return remainders;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public String getGroup() {
        return group;
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipeTypes.COPY_DISC.get();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.COPY_DISC_SERIALIZER.get();
    }

    @Override
    public CraftingBookCategory category() {
        return category;
    }
}
