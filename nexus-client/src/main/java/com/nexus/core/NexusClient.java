package com.nexus.core;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Entry point. Client-side only: accepts any server version. */
@Mod(modid = NexusClient.MODID,
     name = NexusClient.NAME,
     version = NexusClient.VERSION,
     acceptedMinecraftVersions = "[1.8.9]",
     acceptableRemoteVersions = "*")
public class NexusClient {
    public static final String MODID = "nexus";
    public static final String NAME = "NEXUS CLIENT";
    public static final String VERSION = "0.1.0";

    public static final Logger LOG = LogManager.getLogger(NAME);

    @Mod.Instance(MODID)
    public static NexusClient instance;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        LOG.info("{} {} pre-init", NAME, VERSION);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent e) {
        LOG.info("{} {} init", NAME, VERSION);
    }
}
