package net.junedev.viridium;

import net.junedev.viridium.items.ScientificNameRegistry;
import net.junedev.viridium.worldgen.treegen.TreeRegistry;
import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.common.MinecraftForge;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLLoadCompleteEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;

@Mod(
    modid = Viridium.MOD_ID,
    version = Tags.VERSION,
    name = "Viridium",
    acceptedMinecraftVersions = "[1.7.10]",
    dependencies = "required-after:angelica;" + "after:postea;")
public class Viridium {

    public static final String MOD_ID = "viridium";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);
    public static final ViriTab VTab = new ViriTab("VTab");

    public static final boolean IS_DEV_ENV;

    static {
        // from net.coderbot.iris.Iris in the Angelica repository
        Object deobfEnv = Launch.blackboard != null ? Launch.blackboard.get("fml.deobfuscatedEnvironment") : null;
        IS_DEV_ENV = deobfEnv != null && (boolean) deobfEnv;
    }

    @SidedProxy(clientSide = "net.junedev.viridium.ClientProxy", serverSide = "net.junedev.viridium.CommonProxy")
    public static CommonProxy proxy;
    ViriBlocks blocks;
    ViriItems items;

    @Mod.EventHandler
    // preInit "Run before anything else. Read your config, create blocks, items, etc, and register them with the
    // GameRegistry." (Remove if not needed)
    public void preInit(FMLPreInitializationEvent event) {

        MinecraftForge.EVENT_BUS.register(this);

        blocks = new ViriBlocks();
        blocks.preInit();

        items = new ViriItems();
        items.preInit();

        TreeRegistry.preInit();
        ScientificNameRegistry.preInit();

        proxy.preInit(event);
    }

    @Mod.EventHandler
    // load "Do your mod setup. Build whatever data structures you care about. Register recipes." (Remove if not needed)
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    @Mod.EventHandler
    // postInit "Handle interaction with other mods, complete your setup based on this." (Remove if not needed)
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }

    @Mod.EventHandler
    // register server commands in this event handler (Remove if not needed)
    public void serverStarting(FMLServerStartingEvent event) {
        proxy.serverStarting(event);
    }

    @Mod.EventHandler
    // loadComplete "All mods are loaded, all registries are final." Used to check things that depend on other mods'
    // content.
    public void loadComplete(FMLLoadCompleteEvent event) {
        proxy.loadComplete(event);
    }

}
