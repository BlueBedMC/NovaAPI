package dev.bluebed.novauhc.api;

import dev.bluebed.novauhc.api.border.NovaBorder;
import dev.bluebed.novauhc.api.period.NovaFlagManager;
import dev.bluebed.novauhc.api.period.NovaPeriodManager;

public interface NovaAPI {
    NovaPeriodManager getPeriodManager();
    NovaFlagManager getFlagManager();
    NovaBorder getBorder();
}
