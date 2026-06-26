package com.juiceybeans.etch_and_copy.core;

import com.juiceybeans.etch_and_copy.Main;
import com.juiceybeans.etch_and_copy.recipe.CopyDiscRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipeTypes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, Main.MOD_ID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<CopyDiscRecipe>> COPY_DISC =
            RECIPE_TYPES.register("copy_disc", () -> new RecipeType<>() {});
}