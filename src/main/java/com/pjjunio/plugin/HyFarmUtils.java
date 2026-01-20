package com.pjjunio.plugin;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.pjjunio.plugin.hopper.HopperCommand;
import com.pjjunio.plugin.hopper.HopperListener;
import com.pjjunio.plugin.hopper.HopperManager;

public class HyFarmUtils extends JavaPlugin {
    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    private HopperManager hopperManager;

    public HyFarmUtils(JavaPluginInit init) {
        super(init);
        LOGGER.atInfo().log("Hello from %s version %s", this.getName(), this.getManifest().getVersion().toString());
    }

    @Override
    protected void setup() {
        // Registrar comandos
        this.getCommandRegistry()
                .registerCommand(new ExampleCommand(this.getName(), this.getManifest().getVersion().toString()));

        // Inicializar sistema de Hopper
        initHopperSystem();

        LOGGER.atInfo().log("HyFarmUtils inicializado com sucesso!");
    }

    /**
     * Inicializa o sistema de Hopper (Funil).
     */
    private void initHopperSystem() {
        hopperManager = new HopperManager(this);
        this.getEventBus().register(new HopperListener(hopperManager));
        this.getCommandRegistry().registerCommand(new HopperCommand(hopperManager));
        LOGGER.atInfo().log("Sistema de Hopper inicializado!");
    }

    /**
     * Retorna o gerenciador de Hoppers.
     */
    public HopperManager getHopperManager() {
        return hopperManager;
    }
}
