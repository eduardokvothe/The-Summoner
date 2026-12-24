package com.thesummoner;

import com.thesummoner.registry.ModEntities;
import net.fabricmc.api.ModInitializer;

public class TheSummonerMod implements ModInitializer {
    public static final String MOD_ID = "the_summoner";

    @Override
    public void onInitialize() {
        ModEntities.registerEntities();
    }
}
