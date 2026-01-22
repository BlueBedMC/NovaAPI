package dev.bluebed.novauhc.api.border;

import dev.bluebed.novauhc.api.exception.WorldException;
import lombok.Getter;
import org.bukkit.Location;

import java.util.HashMap;
import java.util.Map;

@Getter
public abstract class NovaBorder {
    private final Map<String, NovaBorderState> borders = new HashMap<>();

    public abstract void set(NovaBorderState state) throws WorldException;
    public abstract void set(Location center, double size, long duration, long shrinkTime) throws WorldException ;

    public abstract void addBorder(NovaBorderState state);
    public abstract NovaBorderState getBorder(String name);
    public abstract void removeBorder(NovaBorderState state);
}
