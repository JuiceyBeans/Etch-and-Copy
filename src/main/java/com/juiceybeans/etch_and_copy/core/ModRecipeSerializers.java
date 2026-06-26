package com.juiceybeans.etch_and_copy.core;

import com.juiceybeans.etch_and_copy.Main;
import com.juiceybeans.etch_and_copy.recipe.CopyDiscRecipeSerializer;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, Main.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, CopyDiscRecipeSerializer> COPY_DISC_SERIALIZER =
            SERIALIZERS.register("copy_disc", CopyDiscRecipeSerializer::new);
}