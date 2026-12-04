package com.realisticdisasters;

import com.mojang.logging.LogUtils;
import com.realisticdisasters.command.DisasterCommand;
import com.realisticdisasters.config.DisasterConfig;
import com.realisticdisasters.disaster.DisasterManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(RealisticDisastersMod.MOD_ID)
public class RealisticDisastersMod {
    public static final String MOD_ID = "realisticdisasters";
    public static final Logger LOGGER = LogUtils.getLogger();

    public RealisticDisastersMod() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, DisasterConfig.SPEC);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new DisasterManager());
        LOGGER.info("Realistic Natural Disasters modu yuklendi!");
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        DisasterCommand.register(event.getDispatcher());
    }

    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            DisasterManager.tickAll(event.getServer());
        }
    }
}
