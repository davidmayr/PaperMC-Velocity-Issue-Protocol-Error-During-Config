package at.davidmayr.velocity.test;

import io.papermc.paper.event.connection.configuration.AsyncPlayerConnectionConfigureEvent;
import net.kyori.adventure.text.Component;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class VelocityKickDuringConfigPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onConfig(AsyncPlayerConnectionConfigureEvent event) {
        event.getConnection().disconnect(Component.text("Shit happens"));
    }
}
