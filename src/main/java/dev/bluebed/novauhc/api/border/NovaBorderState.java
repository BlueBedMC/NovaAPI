package dev.bluebed.novauhc.api.border;

import lombok.*;
import lombok.Builder.Default;
import org.bukkit.Location;

@Getter
@Builder(toBuilder = true)
public class NovaBorderState {
    @NonNull
    private final String name;
    private final double size;

    @Default
    private Location center = null;

    @Default
    private long time = 0;

    @Default
    private long shrinkTime = 0;
}
