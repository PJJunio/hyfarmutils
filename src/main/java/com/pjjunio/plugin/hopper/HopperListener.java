package com.pjjunio.plugin.hopper;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.player.Player;
import com.hypixel.hytale.server.core.event.EventHandler;
import com.hypixel.hytale.server.core.event.Listener;
import com.hypixel.hytale.server.core.event.block.BlockBreakEvent;
import com.hypixel.hytale.server.core.event.block.BlockPlaceEvent;
import com.hypixel.hytale.server.core.event.player.PlayerInteractEvent;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.world.World;

/**
 * Listener para eventos relacionados ao Hopper.
 * Gerencia colocação, quebra e interação com hoppers.
 */
public class HopperListener implements Listener {

    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    private final HopperManager manager;

    public HopperListener(HopperManager manager) {
        this.manager = manager;
    }

    /**
     * Evento disparado quando um bloco é colocado.
     */
    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        String blockId = event.getBlock().getId();

        if (!blockId.equals(HopperManager.HOPPER_BLOCK_ID)) {
            return;
        }

        Player player = event.getPlayer();
        int x = (int) event.getBlockPosition().getX();
        int y = (int) event.getBlockPosition().getY();
        int z = (int) event.getBlockPosition().getZ();

        // Determinar direção baseada no comportamento do jogador
        Direction outputDirection = determineOutputDirection(event, player);

        // Registrar o hopper
        manager.registerHopper(x, y, z, outputDirection);

        // Notificar o jogador
        player.sendMessage(Message.raw(
                "§aHopper colocado! Saída: " + outputDirection.getStateName()));
    }

    /**
     * Evento disparado quando um bloco é quebrado.
     */
    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        String blockId = event.getBlock().getId();

        if (!blockId.equals(HopperManager.HOPPER_BLOCK_ID)) {
            return;
        }

        int x = (int) event.getBlockPosition().getX();
        int y = (int) event.getBlockPosition().getY();
        int z = (int) event.getBlockPosition().getZ();

        // Remover hopper e dropar itens do inventário
        HopperData hopper = manager.unregisterHopper(x, y, z);

        if (hopper != null) {
            dropHopperInventory(hopper);
        }
    }

    /**
     * Evento disparado quando o jogador interage com um bloco.
     */
    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        // Verificar se é clique direito em um bloco
        if (event.getAction() != PlayerInteractEvent.Action.RIGHT_CLICK_BLOCK) {
            return;
        }

        if (event.getClickedBlock() == null) {
            return;
        }

        String blockId = event.getClickedBlock().getId();

        if (!blockId.equals(HopperManager.HOPPER_BLOCK_ID)) {
            return;
        }

        int x = (int) event.getBlockPosition().getX();
        int y = (int) event.getBlockPosition().getY();
        int z = (int) event.getBlockPosition().getZ();

        HopperData hopper = manager.getHopper(x, y, z);

        if (hopper == null) {
            return;
        }

        Player player = event.getPlayer();

        // Se o jogador está agachado, toggle o estado do hopper
        if (player.isSneaking()) {
            hopper.toggle();
            String status = hopper.isEnabled() ? "§aAtivado" : "§cDesativado";
            player.sendMessage(Message.raw("Hopper " + status));
            event.setCancelled(true);
            return;
        }

        // Abrir interface do hopper (mostra o inventário via chat por enquanto)
        showHopperInventory(player, hopper);
        event.setCancelled(true);
    }

    /**
     * Determina a direção de saída do hopper baseado na colocação.
     */
    private Direction determineOutputDirection(BlockPlaceEvent event, Player player) {
        // Se o jogador está agachado, a saída aponta para a direção do bloco clicado
        if (player.isSneaking()) {
            String faceName = event.getPlacedAgainst().name();

            return switch (faceName.toUpperCase()) {
                case "NORTH" -> Direction.NORTH;
                case "SOUTH" -> Direction.SOUTH;
                case "EAST" -> Direction.EAST;
                case "WEST" -> Direction.WEST;
                case "UP", "DOWN" -> Direction.DOWN;
                default -> Direction.DOWN;
            };
        }

        // Por padrão, a saída é para baixo
        return Direction.DOWN;
    }

    /**
     * Dropa todos os itens do inventário do hopper no mundo.
     */
    private void dropHopperInventory(HopperData hopper) {
        World world = manager.getPlugin().getServer().getWorld();
        if (world == null)
            return;

        double dropX = hopper.getPosX() + 0.5;
        double dropY = hopper.getPosY() + 0.5;
        double dropZ = hopper.getPosZ() + 0.5;

        for (int i = 0; i < HopperData.INVENTORY_SIZE; i++) {
            ItemStack item = hopper.getItem(i);
            if (item != null && !item.isEmpty()) {
                // Dropar item no mundo
                world.dropItem(item, dropX, dropY, dropZ);
            }
        }
    }

    /**
     * Mostra o inventário do hopper via mensagem de chat.
     * TODO: Implementar interface gráfica quando a API permitir.
     */
    private void showHopperInventory(Player player, HopperData hopper) {
        player.sendMessage(Message.raw("§6═══ Hopper Inventário ═══"));
        player.sendMessage(Message.raw("§7Saída: §f" + hopper.getOutputDirection().getStateName()));
        player.sendMessage(Message.raw("§7Status: " + (hopper.isEnabled() ? "§aAtivo" : "§cInativo")));
        player.sendMessage(Message.raw("§6───────────────────────"));

        boolean hasItems = false;
        for (int i = 0; i < HopperData.INVENTORY_SIZE; i++) {
            ItemStack item = hopper.getItem(i);
            if (item != null && !item.isEmpty()) {
                player.sendMessage(Message.raw(
                        String.format("§7Slot %d: §f%s §7x%d",
                                i + 1,
                                item.getItemId(),
                                item.getAmount())));
                hasItems = true;
            }
        }

        if (!hasItems) {
            player.sendMessage(Message.raw("§7(Vazio)"));
        }

        player.sendMessage(Message.raw("§6═══════════════════════"));
        player.sendMessage(Message.raw("§7Agache + clique direito para ativar/desativar"));
    }
}
