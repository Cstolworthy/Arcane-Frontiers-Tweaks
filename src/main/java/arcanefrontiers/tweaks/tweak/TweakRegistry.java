package arcanefrontiers.tweaks.tweak;

import arcanefrontiers.tweaks.ArcaneFrontierTweaksMod;
import arcanefrontiers.tweaks.tweak.modules.NoCropTrampleTweak;
import java.util.List;
import net.neoforged.bus.api.IEventBus;

public final class TweakRegistry {
    private static final List<TweakModule> MODULES = List.of(
            new NoCropTrampleTweak()
    );

    private TweakRegistry() {
    }

    public static void registerAll(IEventBus modEventBus) {
        for (TweakModule module : MODULES) {
            if (!module.enabled()) {
                ArcaneFrontierTweaksMod.LOGGER.info("Tweak disabled: {}", module.key());
                continue;
            }

            module.register(modEventBus);
            ArcaneFrontierTweaksMod.LOGGER.info("Tweak enabled: {}", module.key());
        }
    }
}
