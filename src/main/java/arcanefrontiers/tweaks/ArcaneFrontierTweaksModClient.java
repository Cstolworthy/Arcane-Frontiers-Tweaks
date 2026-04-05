package arcanefrontiers.tweaks;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(value = ArcaneFrontierTweaksMod.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = ArcaneFrontierTweaksMod.MOD_ID, value = Dist.CLIENT)
public final class ArcaneFrontierTweaksModClient {
    public ArcaneFrontierTweaksModClient() {
        ArcaneFrontierTweaksMod.LOGGER.info("Arcane Frontier Tweaks client bootstrap ready");
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        ArcaneFrontierTweaksMod.LOGGER.info("Arcane Frontier Tweaks client setup for {}", Minecraft.getInstance().getUser().getName());
    }
}
