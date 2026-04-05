package arcanefrontiers.tweaks.tweak;

import net.neoforged.bus.api.IEventBus;

public interface TweakModule {
    String key();

    default boolean enabled() {
        return true;
    }

    void register(IEventBus modEventBus);
}
