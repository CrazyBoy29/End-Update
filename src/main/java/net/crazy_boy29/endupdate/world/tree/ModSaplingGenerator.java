package net.crazy_boy29.endupdate.world.tree;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.world.ModConfiguredFeatures;
import net.minecraft.block.SaplingGenerator;

import java.util.Optional;


public class ModSaplingGenerator {
    public static final SaplingGenerator CHORUS = new SaplingGenerator(EndUpdate.MOD_ID + ":chorus",
            Optional.empty(), Optional.of(ModConfiguredFeatures.CHORUS_KEY), Optional.empty());
}
