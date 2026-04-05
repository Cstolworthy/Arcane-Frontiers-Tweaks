package arcanefrontiers.tweaks;

import arcanefrontiers.tweaks.tweak.TweakRegistry;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ArcaneFrontierTweaksMod.MOD_ID)
public final class ArcaneFrontierTweaksMod {
    public static final String MOD_ID = "arcanefrontiers_tweaks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ArcaneFrontierTweaksMod(IEventBus modEventBus, ModContainer modContainer) {
        TweakRegistry.registerAll(modEventBus);
        LOGGER.info("Arcane Frontier Tweaks initialized for NeoForge {}", modContainer.getModInfo().getVersion());
    }
}
