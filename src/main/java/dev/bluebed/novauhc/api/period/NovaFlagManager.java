package dev.bluebed.novauhc.api.period;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public abstract class NovaFlagManager {
    private final Map<String, NovaFlag> flags = new HashMap<>();

    public abstract void addFlag(NovaFlag flag);
    public abstract void addFlags(NovaFlag... flags);
    public abstract NovaFlag getFlag(String name);
    public abstract void removeFlag(NovaFlag flag);
}
