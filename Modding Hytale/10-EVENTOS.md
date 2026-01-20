# 📡 Sistema de Eventos

Este guia explica como usar o sistema de eventos para reagir a ações no jogo.

---

## O Que São Eventos?

**Eventos** são notificações que o servidor envia quando algo acontece:
- Jogador entra/sai
- Jogador envia mensagem
- Bloco é quebrado/colocado
- Entidade morre
- etc.

Você pode criar **listeners** (ouvintes) para reagir a esses eventos.

---

## Estrutura de um Listener

```java
package com.seunome.plugin;

import com.hypixel.hytale.server.core.event.EventHandler;
import com.hypixel.hytale.server.core.event.Listener;
import com.hypixel.hytale.server.core.event.player.PlayerJoinEvent;
import com.hypixel.hytale.server.core.Message;

public class MeuListener implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        var player = event.getPlayer();
        player.sendMessage(Message.raw("Bem-vindo ao servidor!"));
    }
}
```

---

## Registrando Listeners

No método `setup()` do plugin:

```java
@Override
protected void setup() {
    // Registrar listener
    this.getEventBus().register(new MeuListener());
    
    // Múltiplos listeners
    this.getEventBus().register(new JogadorListener());
    this.getEventBus().register(new ChatListener());
    this.getEventBus().register(new BlocoListener());
}
```

---

## Tipos de Eventos

### Eventos de Jogador

| Evento | Quando Ocorre |
|--------|--------------|
| `PlayerJoinEvent` | Jogador entra no servidor |
| `PlayerQuitEvent` | Jogador sai do servidor |
| `PlayerMoveEvent` | Jogador se move |
| `PlayerChatEvent` | Jogador envia mensagem |
| `PlayerDeathEvent` | Jogador morre |
| `PlayerRespawnEvent` | Jogador respawna |
| `PlayerInteractEvent` | Jogador interage com algo |

### Eventos de Bloco

| Evento | Quando Ocorre |
|--------|--------------|
| `BlockBreakEvent` | Bloco é quebrado |
| `BlockPlaceEvent` | Bloco é colocado |

### Eventos de Entidade

| Evento | Quando Ocorre |
|--------|--------------|
| `EntitySpawnEvent` | Entidade é spawnada |
| `EntityDeathEvent` | Entidade morre |
| `EntityDamageEvent` | Entidade leva dano |

---

## Exemplos de Listeners

### Boas-vindas Personalizada

```java
public class BoasVindasListener implements Listener {

    private final JavaPlugin plugin;

    public BoasVindasListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        var player = event.getPlayer();
        var name = player.getName();
        
        // Mensagem para o jogador que entrou
        player.sendMessage(Message.raw("Bem-vindo, " + name + "!"));
        
        // Mensagem para todos os outros
        for (var p : plugin.getServer().getPlayers()) {
            if (!p.equals(player)) {
                p.sendMessage(Message.raw(name + " entrou no servidor!"));
            }
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        var name = event.getPlayer().getName();
        
        for (var p : plugin.getServer().getPlayers()) {
            p.sendMessage(Message.raw(name + " saiu do servidor."));
        }
    }
}
```

### Filtro de Chat

```java
public class ChatListener implements Listener {

    private final List<String> palavrasProibidas = Arrays.asList(
        "palavra1", "palavra2", "palavra3"
    );

    @EventHandler
    public void onChat(PlayerChatEvent event) {
        String mensagem = event.getMessage().toLowerCase();
        
        for (String palavra : palavrasProibidas) {
            if (mensagem.contains(palavra)) {
                event.setCancelled(true);
                event.getPlayer().sendMessage(
                    Message.raw("Essa palavra não é permitida!")
                );
                return;
            }
        }
    }
}
```

### Proteção de Área

```java
public class ProtecaoListener implements Listener {

    private final double protectedX = 0;
    private final double protectedZ = 0;
    private final double radius = 50;

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        var pos = event.getBlockPosition();
        double x = pos.getX();
        double z = pos.getZ();
        
        double distance = Math.sqrt(
            Math.pow(x - protectedX, 2) + Math.pow(z - protectedZ, 2)
        );
        
        if (distance < radius) {
            var player = event.getPlayer();
            
            if (!player.isOp()) {
                event.setCancelled(true);
                player.sendMessage(Message.raw(
                    "Você não pode quebrar blocos nesta área protegida!"
                ));
            }
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        var pos = event.getBlockPosition();
        double x = pos.getX();
        double z = pos.getZ();
        
        double distance = Math.sqrt(
            Math.pow(x - protectedX, 2) + Math.pow(z - protectedZ, 2)
        );
        
        if (distance < radius && !event.getPlayer().isOp()) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(Message.raw(
                "Você não pode colocar blocos nesta área protegida!"
            ));
        }
    }
}
```

### Contador de Mortes

```java
public class MorteListener implements Listener {

    private final Map<String, Integer> mortes = new HashMap<>();
    private final JavaPlugin plugin;

    public MorteListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        var player = event.getPlayer();
        String nome = player.getName();
        
        // Incrementar contador
        int total = mortes.getOrDefault(nome, 0) + 1;
        mortes.put(nome, total);
        
        // Notificar servidor
        for (var p : plugin.getServer().getPlayers()) {
            p.sendMessage(Message.raw(
                nome + " morreu! (Total: " + total + " mortes)"
            ));
        }
    }
    
    public int getMortes(String jogador) {
        return mortes.getOrDefault(jogador, 0);
    }
}
```

---

## Cancelando Eventos

Alguns eventos podem ser cancelados para impedir a ação:

```java
@EventHandler
public void onChat(PlayerChatEvent event) {
    if (algumaCritica) {
        event.setCancelled(true);
    }
}
```

### Eventos Canceláveis

| Evento | Cancelável |
|--------|-----------|
| `PlayerChatEvent` | ✅ Sim |
| `BlockBreakEvent` | ✅ Sim |
| `BlockPlaceEvent` | ✅ Sim |
| `PlayerMoveEvent` | ✅ Sim |
| `PlayerJoinEvent` | ❌ Não |
| `PlayerQuitEvent` | ❌ Não |
| `PlayerDeathEvent` | ❌ Não |

---

## Prioridade de Eventos

Controle a ordem de execução dos handlers:

```java
import com.hypixel.hytale.server.core.event.EventPriority;

@EventHandler(priority = EventPriority.HIGH)
public void onJoinHigh(PlayerJoinEvent event) {
    // Executado primeiro
}

@EventHandler(priority = EventPriority.LOW)
public void onJoinLow(PlayerJoinEvent event) {
    // Executado depois
}
```

### Ordem de Prioridade

1. `LOWEST` - Primeiro a executar
2. `LOW`
3. `NORMAL` - Padrão
4. `HIGH`
5. `HIGHEST` - Último a executar

---

## Eventos Personalizados

Crie seus próprios eventos:

### Definindo o Evento

```java
public class MeuEventoPersonalizado {
    
    private final Player jogador;
    private final String dados;
    
    public MeuEventoPersonalizado(Player jogador, String dados) {
        this.jogador = jogador;
        this.dados = dados;
    }
    
    public Player getJogador() { return jogador; }
    public String getDados() { return dados; }
}
```

### Disparando o Evento

```java
// No seu código
var evento = new MeuEventoPersonalizado(player, "algum dado");
plugin.getEventBus().post(evento);
```

### Ouvindo o Evento

```java
public class MeuEventoListener implements Listener {
    
    @EventHandler
    public void onMeuEvento(MeuEventoPersonalizado event) {
        var jogador = event.getJogador();
        var dados = event.getDados();
        
        // Processar o evento...
    }
}
```

---

## Exemplo: Sistema de Combate

```java
public class CombateListener implements Listener {

    private final Map<String, Long> ultimoAtaque = new HashMap<>();
    private final long cooldownMs = 1000; // 1 segundo

    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        var fonte = event.getDamageSource();
        
        // Verificar se foi dano de jogador
        if (fonte instanceof Player atacante) {
            String nome = atacante.getName();
            long agora = System.currentTimeMillis();
            
            // Verificar cooldown
            Long ultimo = ultimoAtaque.get(nome);
            if (ultimo != null && (agora - ultimo) < cooldownMs) {
                event.setCancelled(true);
                atacante.sendMessage(Message.raw("Espere antes de atacar novamente!"));
                return;
            }
            
            ultimoAtaque.put(nome, agora);
            
            // Modificar dano
            double danoOriginal = event.getDamage();
            event.setDamage(danoOriginal * 1.5); // 50% mais dano
        }
    }
}
```

---

## Exemplo: Recompensas por Matar

```java
public class RecompensaListener implements Listener {

    private final JavaPlugin plugin;

    public RecompensaListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        var killer = event.getKiller();
        
        if (killer instanceof Player player) {
            var entity = event.getEntity();
            String tipoEntidade = entity.getType();
            
            int recompensa = switch (tipoEntidade) {
                case "Zombie" -> 10;
                case "Skeleton" -> 15;
                case "Boss" -> 100;
                default -> 5;
            };
            
            player.sendMessage(Message.raw(
                "Você ganhou " + recompensa + " moedas por matar um " + tipoEntidade + "!"
            ));
            
            // Adicionar moedas ao jogador
            // adicionarMoedas(player, recompensa);
        }
    }
}
```

---

## Boas Práticas

### ✅ Faça

- Mantenha handlers leves e rápidos
- Use prioridade apropriada
- Cancele eventos quando necessário
- Documente efeitos colaterais

### ❌ Evite

- Operações pesadas em handlers
- Muitos listeners para o mesmo evento
- Ignorar eventos cancelados
- Loops infinitos ao disparar eventos

---

## Verificando se Evento foi Cancelado

```java
@EventHandler(ignoreCancelled = true)
public void onChat(PlayerChatEvent event) {
    // Só executa se o evento NÃO foi cancelado
}
```

---

## Próximos Passos

- **Exemplos Avançados** → [11-EXEMPLOS-AVANCADOS.md](./11-EXEMPLOS-AVANCADOS.md)
- **Solução de Problemas** → [12-SOLUCAO-PROBLEMAS.md](./12-SOLUCAO-PROBLEMAS.md)
