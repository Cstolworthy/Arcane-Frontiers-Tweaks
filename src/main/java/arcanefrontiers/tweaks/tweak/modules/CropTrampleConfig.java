package arcanefrontiers.tweaks.tweak.modules;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

public final class CropTrampleConfig {
    private static final Set<String> WHITELIST = new HashSet<>();
    private static final Set<String> BLACKLIST = new HashSet<>();

    static {
        initializeDefaults();
    }

    private CropTrampleConfig() {
    }

    private static void initializeDefaults() {
        BLACKLIST.add("minecraft:wheat");
        BLACKLIST.add("minecraft:carrots");
        BLACKLIST.add("minecraft:potatoes");
        BLACKLIST.add("minecraft:beetroots");
        BLACKLIST.add("minecraft:torchflower_crop");
        BLACKLIST.add("minecraft:pitcher_crop");
    }

    public static boolean shouldBlockTrample(Block block) {
        if (block == null) {
            return false;
        }

        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        if (blockId == null) {
            return false;
        }

        String blockIdentifier = blockId.toString();

        if (!WHITELIST.isEmpty()) {
            return WHITELIST.contains(blockIdentifier);
        }

        return !BLACKLIST.contains(blockIdentifier);
    }

    public static void addToWhitelist(String resourceLocation) {
        WHITELIST.add(resourceLocation.toLowerCase());
    }

    public static void removeFromWhitelist(String resourceLocation) {
        WHITELIST.remove(resourceLocation.toLowerCase());
    }

    public static void clearWhitelist() {
        WHITELIST.clear();
    }

    public static void addToBlacklist(String resourceLocation) {
        BLACKLIST.add(resourceLocation.toLowerCase());
    }

    public static void removeFromBlacklist(String resourceLocation) {
        BLACKLIST.remove(resourceLocation.toLowerCase());
    }

    public static void clearBlacklist() {
        BLACKLIST.clear();
        initializeDefaults();
    }

    public static Set<String> getWhitelist() {
        return new HashSet<>(WHITELIST);
    }

    public static Set<String> getBlacklist() {
        return new HashSet<>(BLACKLIST);
    }
}
