package dev.bluebed.novauhc.api;

import lombok.Getter;
import org.jetbrains.annotations.ApiStatus;

public final class NovaUHCAPI {
    @Getter
    private static NovaAPI api;

    @ApiStatus.Internal
    public static void setApi(NovaAPI internalApi) {
        api = internalApi;
    }
}
