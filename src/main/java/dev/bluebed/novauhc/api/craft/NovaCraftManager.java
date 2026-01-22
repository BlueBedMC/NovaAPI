package dev.bluebed.novauhc.api.craft;

public class NovaCraftManager {
    public void register(NovaCraft... novaCrafts) {
        for (NovaCraft craft : novaCrafts) {
            craft.register();
        }
    }

    public void unregister(NovaCraft... novaCrafts) {
        for (NovaCraft craft : novaCrafts) {
            craft.unregister();
        }
    }
}
