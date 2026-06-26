package com.juiceybeans.etch_and_copy.compat;

import com.juiceybeans.etch_and_copy.Main;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import net.minecraft.resources.ResourceLocation;

@EmiEntrypoint
public class EtchAndCopyEMIPlugin implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        registry.addRecipe(new MusicDiscCloningRecipe(ResourceLocation.fromNamespaceAndPath(Main.MOD_ID, "/music_disc_cloning")));
    }
}
