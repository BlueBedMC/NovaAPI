package dev.bluebed.novauhc.api.world;

import dev.bluebed.novauhc.api.exception.WorldException;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.World;
import lombok.Getter;

import java.io.File;

@Getter
@RequiredArgsConstructor
public abstract class NovaWorld {
    private final String worldName;
    @Setter
    private World world;

    public abstract void initializeWorld() throws WorldException;

    public void deleteWorld() {
        Bukkit.unloadWorld(worldName, false);

        File file = new File("./" + worldName);
        // don't use it lolol
        boolean deleted = file.delete();
    }
}
