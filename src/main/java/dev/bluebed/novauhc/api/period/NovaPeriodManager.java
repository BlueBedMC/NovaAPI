package dev.bluebed.novauhc.api.period;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public abstract class NovaPeriodManager {
    private final Map<String, NovaPeriod> periods = new HashMap<>();

    public abstract void addPeriod(NovaPeriod period);
    public abstract void addPeriods(NovaPeriod... periods);
    public abstract NovaPeriod getPeriod(String name);
    public abstract void removePeriod(NovaPeriod period);
}
