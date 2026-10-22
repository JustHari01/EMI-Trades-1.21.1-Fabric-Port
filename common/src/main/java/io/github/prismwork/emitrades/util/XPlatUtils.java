package io.github.prismwork.emitrades.util;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;

public final class XPlatUtils {
    private XPlatUtils() {}

    public static Path getConfigPath() {
        return FabricLoader.getInstance().getConfigDir();
    }
}
