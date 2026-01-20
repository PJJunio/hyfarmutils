# 💬 Sistema de Comandos

Este guia ensina como criar comandos personalizados para seu servidor Hytale.

---

## Estrutura de um Comando

Todo comando estende `CommandBase`:

```java
package com.seunome.plugin;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;

import javax.annotation.Nonnull;

public class MeuComando extends CommandBase {

    public MeuComando() {
        super("meucomando", "Descrição do meu comando");
        
        // Define quem pode usar (opcional)
        this.setPermissionGroup(GameMode.Adventure);
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        ctx.sendMessage(Message.raw("Comando executado!"));
    }
}
```

---

## Registrando Comandos

No método `setup()` do seu plugin:

```java
@Override
protected void setup() {
    // Registrar um único comando
    this.getCommandRegistry().registerCommand(new MeuComando());
    
    // Registrar múltiplos comandos
    this.getCommandRegistry().registerCommand(new ComandoA());
    this.getCommandRegistry().registerCommand(new ComandoB());
    this.getCommandRegistry().registerCommand(new ComandoC());
}
```

---

## Níveis de Permissão

```java
import com.hypixel.hytale.protocol.GameMode;

// Qualquer jogador pode usar
this.setPermissionGroup(GameMode.Adventure);

// Apenas operadores
this.setPermissionGroup(GameMode.Creative);
```

| GameMode | Quem pode usar |
|----------|----------------|
| `Adventure` | Todos os jogadores |
| `Creative` | Apenas operadores (OP) |

---

## CommandContext

O `CommandContext` fornece informações sobre quem executou o comando:

```java
@Override
protected void executeSync(@Nonnull CommandContext ctx) {
    // Obter o executor
    var sender = ctx.getSender();
    
    // Verificar se é um jogador
    if (sender instanceof Player player) {
        // É um jogador
        String nome = player.getName();
        ctx.sendMessage(Message.raw("Olá, " + nome + "!"));
    } else {
        // É o console
        ctx.sendMessage(Message.raw("Executado pelo console"));
    }
}
```

### Métodos Úteis do Context

| Método | Descrição |
|--------|-----------|
| `getSender()` | Quem executou o comando |
| `sendMessage(msg)` | Envia mensagem ao executor |
| `getArguments()` | Argumentos do comando |
| `getServer()` | Referência ao servidor |

---

## Argumentos do Comando

### Argumentos Simples

```java
public class ComandoSaudar extends CommandBase {

    public ComandoSaudar() {
        super("saudar", "Saúda outro jogador");
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        var args = ctx.getArguments();
        
        if (args.length < 1) {
            ctx.sendMessage(Message.raw("Uso: /saudar <jogador>"));
            return;
        }
        
        String nomeAlvo = args[0];
        ctx.sendMessage(Message.raw("Olá, " + nomeAlvo + "!"));
    }
}
```

### Múltiplos Argumentos

```java
public class ComandoDar extends CommandBase {

    public ComandoDar() {
        super("dar", "Dá itens a um jogador");
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        var args = ctx.getArguments();
        
        // /dar <jogador> <item> <quantidade>
        if (args.length < 3) {
            ctx.sendMessage(Message.raw("Uso: /dar <jogador> <item> <quantidade>"));
            return;
        }
        
        String jogador = args[0];
        String item = args[1];
        
        try {
            int quantidade = Integer.parseInt(args[2]);
            
            // Lógica para dar o item...
            ctx.sendMessage(Message.raw(
                "Dando " + quantidade + "x " + item + " para " + jogador
            ));
            
        } catch (NumberFormatException e) {
            ctx.sendMessage(Message.raw("Quantidade inválida!"));
        }
    }
}
```

---

## Exemplos Práticos

### Comando /info

Mostra informações do servidor:

```java
public class ComandoInfo extends CommandBase {

    private final MeuPlugin plugin;

    public ComandoInfo(MeuPlugin plugin) {
        super("info", "Mostra informações do servidor");
        this.setPermissionGroup(GameMode.Adventure);
        this.plugin = plugin;
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        var server = plugin.getServer();
        int online = server.getPlayers().size();
        
        ctx.sendMessage(Message.raw("=== Servidor ==="));
        ctx.sendMessage(Message.raw("Plugin: " + plugin.getName()));
        ctx.sendMessage(Message.raw("Versão: " + plugin.getManifest().getVersion()));
        ctx.sendMessage(Message.raw("Jogadores Online: " + online));
    }
}
```

### Comando /tp (Teleporte)

Teleporta para outro jogador:

```java
public class ComandoTp extends CommandBase {

    private final JavaPlugin plugin;

    public ComandoTp(JavaPlugin plugin) {
        super("tp", "Teleporta para outro jogador");
        this.setPermissionGroup(GameMode.Creative); // Apenas OPs
        this.plugin = plugin;
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        var sender = ctx.getSender();
        
        if (!(sender instanceof Player player)) {
            ctx.sendMessage(Message.raw("Apenas jogadores podem usar este comando!"));
            return;
        }
        
        var args = ctx.getArguments();
        if (args.length < 1) {
            ctx.sendMessage(Message.raw("Uso: /tp <jogador>"));
            return;
        }
        
        String nomeAlvo = args[0];
        var alvo = plugin.getServer().getPlayer(nomeAlvo);
        
        if (alvo == null) {
            ctx.sendMessage(Message.raw("Jogador '" + nomeAlvo + "' não encontrado!"));
            return;
        }
        
        var pos = alvo.getPosition();
        player.teleport(pos.getX(), pos.getY(), pos.getZ());
        ctx.sendMessage(Message.raw("Teleportado para " + nomeAlvo + "!"));
    }
}
```

### Comando /spawn

Define e teleporta ao spawn:

```java
public class ComandoSpawn extends CommandBase {

    private final MeuPlugin plugin;
    private double spawnX = 0, spawnY = 64, spawnZ = 0;

    public ComandoSpawn(MeuPlugin plugin) {
        super("spawn", "Teleporta ao spawn ou define um novo");
        this.setPermissionGroup(GameMode.Adventure);
        this.plugin = plugin;
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        var sender = ctx.getSender();
        var args = ctx.getArguments();
        
        if (!(sender instanceof Player player)) {
            ctx.sendMessage(Message.raw("Apenas jogadores!"));
            return;
        }
        
        // /spawn set - Define novo spawn
        if (args.length > 0 && args[0].equals("set")) {
            if (!player.isOp()) {
                ctx.sendMessage(Message.raw("Sem permissão!"));
                return;
            }
            
            var pos = player.getPosition();
            this.spawnX = pos.getX();
            this.spawnY = pos.getY();
            this.spawnZ = pos.getZ();
            
            ctx.sendMessage(Message.raw("Spawn definido em " + 
                (int)spawnX + ", " + (int)spawnY + ", " + (int)spawnZ));
            return;
        }
        
        // /spawn - Teleporta ao spawn
        player.teleport(spawnX, spawnY, spawnZ);
        ctx.sendMessage(Message.raw("Teleportado ao spawn!"));
    }
}
```

### Comando /broadcast

Envia mensagem a todos:

```java
public class ComandoBroadcast extends CommandBase {

    private final JavaPlugin plugin;

    public ComandoBroadcast(JavaPlugin plugin) {
        super("broadcast", "Envia mensagem a todos os jogadores");
        this.setPermissionGroup(GameMode.Creative);
        this.plugin = plugin;
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        var args = ctx.getArguments();
        
        if (args.length < 1) {
            ctx.sendMessage(Message.raw("Uso: /broadcast <mensagem>"));
            return;
        }
        
        // Juntar todos os argumentos em uma mensagem
        String mensagem = String.join(" ", args);
        
        // Enviar para todos os jogadores
        for (Player player : plugin.getServer().getPlayers()) {
            player.sendMessage(Message.raw("[SERVIDOR] " + mensagem));
        }
        
        ctx.sendMessage(Message.raw("Mensagem enviada!"));
    }
}
```

---

## Subcomandos

Crie comandos com subcomandos:

```java
public class ComandoTime extends CommandBase {

    public ComandoTime() {
        super("time", "Gerencia o tempo do mundo");
        this.setPermissionGroup(GameMode.Creative);
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        var args = ctx.getArguments();
        
        if (args.length < 1) {
            ctx.sendMessage(Message.raw("Uso: /time <day|night|set> [valor]"));
            return;
        }
        
        String subcomando = args[0].toLowerCase();
        
        switch (subcomando) {
            case "day" -> {
                // Definir dia
                ctx.sendMessage(Message.raw("Tempo definido para dia!"));
            }
            case "night" -> {
                // Definir noite
                ctx.sendMessage(Message.raw("Tempo definido para noite!"));
            }
            case "set" -> {
                if (args.length < 2) {
                    ctx.sendMessage(Message.raw("Uso: /time set <valor>"));
                    return;
                }
                try {
                    int tempo = Integer.parseInt(args[1]);
                    ctx.sendMessage(Message.raw("Tempo definido para: " + tempo));
                } catch (NumberFormatException e) {
                    ctx.sendMessage(Message.raw("Valor inválido!"));
                }
            }
            default -> {
                ctx.sendMessage(Message.raw("Subcomando desconhecido: " + subcomando));
            }
        }
    }
}
```

---

## Exemplo do Template

O template inclui este comando de exemplo:

```java
package org.example.plugin;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;

import javax.annotation.Nonnull;

public class ExampleCommand extends CommandBase {

    private final String pluginName;
    private final String pluginVersion;

    public ExampleCommand(String pluginName, String pluginVersion) {
        super("test", "Prints a test message from the " + pluginName + " plugin.");
        this.setPermissionGroup(GameMode.Adventure);
        this.pluginName = pluginName;
        this.pluginVersion = pluginVersion;
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        ctx.sendMessage(Message.raw(
            "Hello from the " + pluginName + " v" + pluginVersion + " plugin!"
        ));
    }
}
```

---

## Dicas de Boas Práticas

### ✅ Faça

- Valide argumentos antes de usar
- Forneça mensagens de uso claras
- Verifique permissões apropriadas
- Trate exceções (NumberFormatException, etc.)
- Use cores e formatação para melhor legibilidade

### ❌ Evite

- Comandos muito longos ou complexos
- Nomes de comando genéricos
- Ignorar erros de input do usuário
- Operações pesadas na thread principal

---

## Próximos Passos

- **Sistema de Eventos** → [10-EVENTOS.md](./10-EVENTOS.md)
- **Exemplos Avançados** → [11-EXEMPLOS-AVANCADOS.md](./11-EXEMPLOS-AVANCADOS.md)
