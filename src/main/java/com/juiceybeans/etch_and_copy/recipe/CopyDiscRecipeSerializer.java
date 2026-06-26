package com.juiceybeans.etch_and_copy.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class CopyDiscRecipeSerializer implements RecipeSerializer<CopyDiscRecipe> {
    public static final MapCodec<CopyDiscRecipe> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                    Codec.STRING.optionalFieldOf("group", "").forGetter(CopyDiscRecipe::getGroup),
                    CraftingBookCategory.CODEC.optionalFieldOf("category", CraftingBookCategory.MISC).forGetter(CopyDiscRecipe::category)
            ).apply(instance, CopyDiscRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, CopyDiscRecipe> STREAM_CODEC =
            new StreamCodec<>() {
                @Override
                public void encode(RegistryFriendlyByteBuf buffer, CopyDiscRecipe recipe) {
                    buffer.writeUtf(recipe.getGroup());
                    buffer.writeEnum(recipe.category());
                }

                @Override
                public CopyDiscRecipe decode(RegistryFriendlyByteBuf buffer) {
                    String group = buffer.readUtf();
                    CraftingBookCategory category = buffer.readEnum(CraftingBookCategory.class);
                    return new CopyDiscRecipe(group, category);
                }
            };

    @Override
    public MapCodec<CopyDiscRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, CopyDiscRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}