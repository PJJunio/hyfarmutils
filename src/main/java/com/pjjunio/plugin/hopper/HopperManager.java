package com.pjjunio.plugin.hopper;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.Server;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.world.World;
import com.hypixel.hytale.server.core.world.block.Block;
import com.hypixel.hytale.server.core.entity.Entity;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Gerenciador central do sistema de Hoppers.
 * Responsável por registrar, remover e processar todos os hoppers ativos.
 */
public class HopperManager {

    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    // Configurações
    public static final int TRANSFER_COOLDOWN_TICKS = 8; // ~0.4 segundos (20 ticks = 1 segundo)
    public static final double PICKUP_RADIUS = 1.0; // Raio para coletar itens do chão
    public static final String HOPPER_BLOCK_ID = "Hopper";

    // Blocos que são considerados containers
    private static final String[] CONTAINER_BLOCKS = {
            "Chest", "Barrel", "Furnace", "Hopper"
    };

    private final JavaPlugin plugin;
    private final Map<String, HopperData> hoppers;
    private long currentTick;

    public HopperManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.hoppers = new HashMap<>();
        this.currentTick = 0;

        // Iniciar loop de tick
        startTickLoop();

        LOGGER.atInfo().log("HopperManager inicializado!");
    }

    /**
     * Inicia o loop de processamento dos hoppers.
     */
    private void startTickLoop() {
        // Executar a cada 4 ticks para melhor performance
        plugin.getScheduler().runRepeating(this::tick, 4, 4);
    }

    /**
     * Processa todos os hoppers ativos.
     */
    private void tick() {
        currentTick += 4; // Incrementar pelo intervalo

        for (HopperData hopper : hoppers.values()) {
            if (!hopper.canTransfer(currentTick, TRANSFER_COOLDOWN_TICKS)) {
                continue;
            }

            processHopper(hopper);
        }
    }

    /**
     * Processa um hopper individual.
     * Ordem: 1) Puxar de cima, 2) Coletar do chão, 3) Empurrar para saída
     */
    private void processHopper(HopperData hopper) {
        // Se o hopper está cheio, só tentar empurrar
        if (hopper.isFull()) {
            if (tryPushToOutput(hopper)) {
                hopper.setLastTransferTick(currentTick);
            }
            return;
        }

        // 1. Tentar puxar de container acima
        if (tryPullFromAbove(hopper)) {
            hopper.setLastTransferTick(currentTick);
            return;
        }

        // 2. Tentar coletar itens do chão acima
        if (tryPickupItems(hopper)) {
            hopper.setLastTransferTick(currentTick);
            return;
        }

        // 3. Tentar empurrar para container de saída
        if (!hopper.isEmpty() && tryPushToOutput(hopper)) {
            hopper.setLastTransferTick(currentTick);
        }
    }

    /**
     * Tenta puxar um item de um container acima do hopper.
     */
    private boolean tryPullFromAbove(HopperData hopper) {
        World world = getWorld();
        if (world == null)
            return false;

        int inputX = hopper.getInputX();
        int inputY = hopper.getInputY();
        int inputZ = hopper.getInputZ();

        Block blockAbove = world.getBlockAt(inputX, inputY, inputZ);
        if (blockAbove == null)
            return false;

        String blockId = blockAbove.getId();

        // Verificar se é um container
        if (!isContainer(blockId)) {
            return false;
        }

        // Se for outro hopper, pegar do inventário dele
        if (blockId.equals(HOPPER_BLOCK_ID)) {
            HopperData hopperAbove = getHopper(inputX, inputY, inputZ);
            if (hopperAbove != null && !hopperAbove.isEmpty()) {
                ItemStack item = hopperAbove.tryRemoveItem();
                if (item != null) {
                    return hopper.tryAddItem(item);
                }
            }
            return false;
        }

        // Para outros containers, usar a API de container do Hytale
        // TODO: Implementar quando a API de containers estiver disponível
        // Container container = world.getContainerAt(inputX, inputY, inputZ);
        // if (container != null) {
        // ItemStack item = container.tryRemoveItem();
        // if (item != null) {
        // return hopper.tryAddItem(item);
        // }
        // }

        return false;
    }

    /**
     * Tenta coletar itens do chão acima do hopper.
     */
    private boolean tryPickupItems(HopperData hopper) {
        World world = getWorld();
        if (world == null)
            return false;

        double centerX = hopper.getPosX() + 0.5;
        double centerY = hopper.getPosY() + 1.0; // Acima do hopper
        double centerZ = hopper.getPosZ() + 0.5;

        // Buscar entidades de item próximas
        Collection<Entity> nearbyEntities = world.getEntitiesInRadius(
                centerX, centerY, centerZ, PICKUP_RADIUS);

        for (Entity entity : nearbyEntities) {
            // Verificar se é um item dropado
            if (!entity.getType().equals("Item")) {
                continue;
            }

            ItemStack itemStack = entity.getItemStack();
            if (itemStack == null || itemStack.isEmpty()) {
                continue;
            }

            // Tentar adicionar ao hopper
            if (hopper.tryAddItem(itemStack)) {
                // Remover 1 do item no chão
                int remaining = itemStack.getAmount() - 1;
                if (remaining <= 0) {
                    entity.remove(); // Remove a entidade se não sobrou nada
                } else {
                    itemStack.setAmount(remaining);
                }
                return true;
            }
        }

        return false;
    }

    /**
     * Tenta empurrar um item para o container na direção de saída.
     */
    private boolean tryPushToOutput(HopperData hopper) {
        World world = getWorld();
        if (world == null)
            return false;

        int outputX = hopper.getOutputX();
        int outputY = hopper.getOutputY();
        int outputZ = hopper.getOutputZ();

        Block outputBlock = world.getBlockAt(outputX, outputY, outputZ);
        if (outputBlock == null)
            return false;

        String blockId = outputBlock.getId();

        // Verificar se é um container
        if (!isContainer(blockId)) {
            return false;
        }

        // Se for outro hopper, adicionar ao inventário dele
        if (blockId.equals(HOPPER_BLOCK_ID)) {
            HopperData outputHopper = getHopper(outputX, outputY, outputZ);
            if (outputHopper != null && !outputHopper.isFull()) {
                ItemStack item = hopper.tryRemoveItem();
                if (item != null) {
                    if (outputHopper.tryAddItem(item)) {
                        return true;
                    } else {
                        // Devolver item se não conseguiu adicionar
                        hopper.tryAddItem(item);
                    }
                }
            }
            return false;
        }

        // Para outros containers, usar a API de container do Hytale
        // TODO: Implementar quando a API de containers estiver disponível
        // Container container = world.getContainerAt(outputX, outputY, outputZ);
        // if (container != null && !container.isFull()) {
        // ItemStack item = hopper.tryRemoveItem();
        // if (item != null) {
        // if (container.tryAddItem(item)) {
        // return true;
        // } else {
        // hopper.tryAddItem(item);
        // }
        // }
        // }

        return false;
    }

    /**
     * Verifica se um bloco é um container.
     */
    private boolean isContainer(String blockId) {
        for (String container : CONTAINER_BLOCKS) {
            if (container.equals(blockId)) {
                return true;
            }
        }
        return false;
    }

    // ========== Registro de Hoppers ==========

    /**
     * Registra um novo hopper.
     */
    public void registerHopper(int x, int y, int z, Direction outputDirection) {
        String key = HopperData.createPositionKey(x, y, z);
        HopperData hopper = new HopperData(x, y, z, outputDirection);
        hoppers.put(key, hopper);
        LOGGER.atInfo().log("Hopper registrado em (%d, %d, %d) -> %s", x, y, z, outputDirection.getStateName());
    }

    /**
     * Remove um hopper registrado.
     */
    public HopperData unregisterHopper(int x, int y, int z) {
        String key = HopperData.createPositionKey(x, y, z);
        HopperData removed = hoppers.remove(key);
        if (removed != null) {
            LOGGER.atInfo().log("Hopper removido de (%d, %d, %d)", x, y, z);
        }
        return removed;
    }

    /**
     * Obtém um hopper por posição.
     */
    public HopperData getHopper(int x, int y, int z) {
        String key = HopperData.createPositionKey(x, y, z);
        return hoppers.get(key);
    }

    /**
     * Verifica se existe um hopper em uma posição.
     */
    public boolean hasHopper(int x, int y, int z) {
        String key = HopperData.createPositionKey(x, y, z);
        return hoppers.containsKey(key);
    }

    /**
     * Retorna todos os hoppers registrados.
     */
    public Collection<HopperData> getAllHoppers() {
        return hoppers.values();
    }

    /**
     * Retorna o número de hoppers registrados.
     */
    public int getHopperCount() {
        return hoppers.size();
    }

    // ========== Utilitários ==========

    private World getWorld() {
        Server server = plugin.getServer();
        if (server == null)
            return null;
        return server.getWorld();
    }

    public JavaPlugin getPlugin() {
        return plugin;
    }
}
