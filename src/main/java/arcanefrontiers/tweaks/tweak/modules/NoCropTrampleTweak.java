package arcanefrontiers.tweaks.tweak.modules;

import arcanefrontiers.tweaks.tweak.TweakModule;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.BlockEvent;

public final class NoCropTrampleTweak implements TweakModule {
    @Override
    public String key() {
        return "no_crop_trample";
    }

    @Override
    public void register(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::onFarmlandTrample);
    }

    private void onFarmlandTrample(BlockEvent.FarmlandTrampleEvent event) {
        if (event.getState() != null) {
            boolean shouldBlock = CropTrampleConfig.shouldBlockTrample(event.getState().getBlock());
            if (shouldBlock) {
                event.setCanceled(true);
            }
        }
    }
}
