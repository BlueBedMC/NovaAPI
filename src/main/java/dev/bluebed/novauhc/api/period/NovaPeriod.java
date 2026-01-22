package dev.bluebed.novauhc.api.period;

import dev.bluebed.novauhc.api.NovaUHCAPI;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
@RequiredArgsConstructor
public class NovaPeriod {
    private final String display;
    private final List<NovaFlag> flags = new ArrayList<>();
    @Setter
    private long time;

    public NovaPeriod addFlag(String flagName) {
        // double check this is ok
        NovaFlag flag = NovaUHCAPI.getApi().getFlagManager().getFlag(flagName);
        if (flag == null) return this;
        this.flags.add(flag);
        return this;
    }

    public NovaPeriod addFlag(NovaFlag flag) {
        this.flags.add(flag);
        return this;
    }

    public NovaPeriod addFlags(NovaFlag... flags) {
        this.flags.addAll(Arrays.asList(flags));
        return this;
    }
}
