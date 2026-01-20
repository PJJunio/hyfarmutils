package com.pjjunio.plugin.hopper;

import com.hypixel.hytale.server.core.inventory.ItemStack;

/**
 * Armazena os dados de um Hopper individual.
 * Cada hopper tem um inventário de 5 slots, uma direção de saída e estado
 * ativo/inativo.
 */
public class HopperData {

    public static final int INVENTORY_SIZE = 5;

    private final int posX;
    private final int posY;
    private final int posZ;
    private final ItemStack[] inventory;
    private Direction outputDirection;
    private boolean enabled;
    private long lastTransferTick;

    public HopperData(int posX, int posY, int posZ, Direction outputDirection) {
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
        this.inventory = new ItemStack[INVENTORY_SIZE];
        this.outputDirection = outputDirection;
        this.enabled = true;
        this.lastTransferTick = 0;
    }

    // ========== Posição ==========

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getPosZ() {
        return posZ;
    }

    /**
     * Retorna uma chave única para identificar este hopper.
     */
    public String getPositionKey() {
        return posX + "," + posY + "," + posZ;
    }

    /**
     * Cria uma chave de posição a partir de coordenadas.
     */
    public static String createPositionKey(int x, int y, int z) {
        return x + "," + y + "," + z;
    }

    // ========== Inventário ==========

    public ItemStack[] getInventory() {
        return inventory;
    }

    public ItemStack getItem(int slot) {
        if (slot < 0 || slot >= INVENTORY_SIZE) {
            return null;
        }
        return inventory[slot];
    }

    public void setItem(int slot, ItemStack item) {
        if (slot >= 0 && slot < INVENTORY_SIZE) {
            inventory[slot] = item;
        }
    }

    /**
     * Verifica se o inventário está completamente vazio.
     */
    public boolean isEmpty() {
        for (ItemStack item : inventory) {
            if (item != null && !item.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Verifica se o inventário está completamente cheio.
     */
    public boolean isFull() {
        for (ItemStack item : inventory) {
            if (item == null || item.isEmpty()) {
                return false;
            }
            // Verificar se ainda pode empilhar mais
            if (item.getAmount() < item.getMaxStackSize()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Tenta adicionar um item ao inventário do hopper.
     * 
     * @return true se o item foi adicionado com sucesso
     */
    public boolean tryAddItem(ItemStack itemToAdd) {
        if (itemToAdd == null || itemToAdd.isEmpty()) {
            return false;
        }

        // Primeiro, tentar empilhar em slots existentes com o mesmo item
        for (int i = 0; i < INVENTORY_SIZE; i++) {
            ItemStack slotItem = inventory[i];
            if (slotItem != null && !slotItem.isEmpty()) {
                if (canStack(slotItem, itemToAdd)) {
                    int spaceAvailable = slotItem.getMaxStackSize() - slotItem.getAmount();
                    if (spaceAvailable > 0) {
                        int amountToAdd = Math.min(1, spaceAvailable); // Transferir apenas 1 por vez
                        slotItem.setAmount(slotItem.getAmount() + amountToAdd);
                        return true;
                    }
                }
            }
        }

        // Se não conseguiu empilhar, procurar slot vazio
        for (int i = 0; i < INVENTORY_SIZE; i++) {
            if (inventory[i] == null || inventory[i].isEmpty()) {
                // Criar cópia do item com quantidade 1
                inventory[i] = itemToAdd.copy();
                inventory[i].setAmount(1);
                return true;
            }
        }

        return false; // Inventário cheio
    }

    /**
     * Tenta remover um item do inventário do hopper.
     * 
     * @return O item removido ou null se não houver itens
     */
    public ItemStack tryRemoveItem() {
        for (int i = 0; i < INVENTORY_SIZE; i++) {
            ItemStack slotItem = inventory[i];
            if (slotItem != null && !slotItem.isEmpty()) {
                ItemStack removed = slotItem.copy();
                removed.setAmount(1);

                slotItem.setAmount(slotItem.getAmount() - 1);
                if (slotItem.getAmount() <= 0) {
                    inventory[i] = null;
                }

                return removed;
            }
        }
        return null;
    }

    /**
     * Verifica se dois ItemStacks podem ser empilhados juntos.
     */
    private boolean canStack(ItemStack a, ItemStack b) {
        if (a == null || b == null)
            return false;
        return a.getItemId().equals(b.getItemId());
    }

    // ========== Direção ==========

    public Direction getOutputDirection() {
        return outputDirection;
    }

    public void setOutputDirection(Direction outputDirection) {
        this.outputDirection = outputDirection;
    }

    /**
     * Retorna as coordenadas do bloco de saída.
     */
    public int getOutputX() {
        return posX + outputDirection.getOffsetX();
    }

    public int getOutputY() {
        return posY + outputDirection.getOffsetY();
    }

    public int getOutputZ() {
        return posZ + outputDirection.getOffsetZ();
    }

    /**
     * Retorna as coordenadas do bloco acima (entrada).
     */
    public int getInputX() {
        return posX;
    }

    public int getInputY() {
        return posY + 1;
    }

    public int getInputZ() {
        return posZ;
    }

    // ========== Estado ==========

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void toggle() {
        this.enabled = !this.enabled;
    }

    // ========== Cooldown ==========

    public long getLastTransferTick() {
        return lastTransferTick;
    }

    public void setLastTransferTick(long lastTransferTick) {
        this.lastTransferTick = lastTransferTick;
    }

    /**
     * Verifica se o hopper pode transferir baseado no cooldown.
     */
    public boolean canTransfer(long currentTick, int cooldownTicks) {
        return enabled && (currentTick - lastTransferTick) >= cooldownTicks;
    }
}
