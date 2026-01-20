package com.pjjunio.plugin.hopper;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.entity.player.Player;

import javax.annotation.Nonnull;

/**
 * Comando para gerenciar e debugar hoppers.
 * Uso: /hopper [info|list|give]
 */
public class HopperCommand extends CommandBase {

    private final HopperManager manager;

    public HopperCommand(HopperManager manager) {
        super("hopper", "Gerencia o sistema de hoppers.");
        this.setPermissionGroup(GameMode.Adventure);
        this.manager = manager;
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        Player player = ctx.getPlayer();
        if (player == null) {
            ctx.sendMessage(Message.raw("Este comando só pode ser usado por jogadores."));
            return;
        }

        String[] args = ctx.getArgs();

        if (args.length == 0) {
            showHelp(ctx);
            return;
        }

        String subCommand = args[0].toLowerCase();

        switch (subCommand) {
            case "info" -> showInfo(ctx, player);
            case "list" -> listHoppers(ctx);
            case "give" -> giveHopper(ctx, player);
            case "stats" -> showStats(ctx);
            default -> showHelp(ctx);
        }
    }

    private void showHelp(CommandContext ctx) {
        ctx.sendMessage(Message.raw("§6═══ Hopper Commands ═══"));
        ctx.sendMessage(Message.raw("§e/hopper info §7- Mostra info do hopper olhado"));
        ctx.sendMessage(Message.raw("§e/hopper list §7- Lista todos os hoppers"));
        ctx.sendMessage(Message.raw("§e/hopper give §7- Dá um hopper ao jogador"));
        ctx.sendMessage(Message.raw("§e/hopper stats §7- Estatísticas do sistema"));
    }

    private void showInfo(CommandContext ctx, Player player) {
        // Pegar posição do bloco que o jogador está olhando
        var targetBlock = player.getTargetBlock(5);

        if (targetBlock == null) {
            ctx.sendMessage(Message.raw("§cVocê não está olhando para nenhum bloco."));
            return;
        }

        int x = (int) targetBlock.getPosition().getX();
        int y = (int) targetBlock.getPosition().getY();
        int z = (int) targetBlock.getPosition().getZ();

        HopperData hopper = manager.getHopper(x, y, z);

        if (hopper == null) {
            ctx.sendMessage(Message.raw("§cNão há hopper nesta posição."));
            return;
        }

        ctx.sendMessage(Message.raw("§6═══ Hopper Info ═══"));
        ctx.sendMessage(Message.raw(String.format("§7Posição: §f(%d, %d, %d)", x, y, z)));
        ctx.sendMessage(Message.raw("§7Saída: §f" + hopper.getOutputDirection().getStateName()));
        ctx.sendMessage(Message.raw("§7Status: " + (hopper.isEnabled() ? "§aAtivo" : "§cInativo")));
        ctx.sendMessage(Message.raw("§7Vazio: " + (hopper.isEmpty() ? "§aSim" : "§cNão")));
        ctx.sendMessage(Message.raw("§7Cheio: " + (hopper.isFull() ? "§cSim" : "§aNão")));

        // Contar itens
        int itemCount = 0;
        for (int i = 0; i < HopperData.INVENTORY_SIZE; i++) {
            var item = hopper.getItem(i);
            if (item != null && !item.isEmpty()) {
                itemCount += item.getAmount();
            }
        }
        ctx.sendMessage(Message.raw("§7Total de itens: §f" + itemCount));
    }

    private void listHoppers(CommandContext ctx) {
        var hoppers = manager.getAllHoppers();

        if (hoppers.isEmpty()) {
            ctx.sendMessage(Message.raw("§7Nenhum hopper registrado."));
            return;
        }

        ctx.sendMessage(Message.raw("§6═══ Hoppers Registrados (" + hoppers.size() + ") ═══"));

        int count = 0;
        for (HopperData hopper : hoppers) {
            if (count >= 10) {
                ctx.sendMessage(Message.raw("§7... e mais " + (hoppers.size() - 10)));
                break;
            }

            String status = hopper.isEnabled() ? "§a●" : "§c●";
            ctx.sendMessage(Message.raw(String.format(
                    "%s §f(%d, %d, %d) §7→ %s",
                    status,
                    hopper.getPosX(),
                    hopper.getPosY(),
                    hopper.getPosZ(),
                    hopper.getOutputDirection().getStateName())));
            count++;
        }
    }

    private void giveHopper(CommandContext ctx, Player player) {
        // Dar um hopper ao jogador
        // TODO: Implementar quando a API de inventário permitir
        ctx.sendMessage(Message.raw("§aUse §e/give " + player.getName() + " Hopper 1"));
    }

    private void showStats(CommandContext ctx) {
        ctx.sendMessage(Message.raw("§6═══ Hopper Stats ═══"));
        ctx.sendMessage(Message.raw("§7Hoppers ativos: §f" + manager.getHopperCount()));
        ctx.sendMessage(Message.raw("§7Cooldown: §f" + HopperManager.TRANSFER_COOLDOWN_TICKS + " ticks"));
        ctx.sendMessage(Message.raw("§7Raio de coleta: §f" + HopperManager.PICKUP_RADIUS + " blocos"));
    }
}
