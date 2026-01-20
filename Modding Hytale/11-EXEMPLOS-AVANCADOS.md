# ⚡ Exemplos Avançados

Este guia mostra exemplos avançados combinando Packs com Plugins Java.

---

## Bloco que Empurra Mobs

Um bloco que empurra entidades a 6 blocos de distância quando ativado.

### Pack: Bloco Repulsor

**Server/Block/Bloco_Repulsor.json**
```json
{
    "TranslationProperties": {
        "Name": "server.Bloco_Repulsor.name"
    },
    "MaxStack": 64,
    "Categories": ["Blocks.Technical"],
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Cube",
        "Group": "Metal"
    },
    "Interactions": {
        "Use": {
            "Type": "ChangeState",
            "Changes": {
                "Off": "On",
                "On": "Off"
            }
        }
    },
    "States": {
        "Off": {
            "Texture": { "FaceTextures": { "All": "Block/Repulsor_Off" } }
        },
        "On": {
            "Texture": { "FaceTextures": { "All": "Block/Repulsor_On" } },
            "Flags": { "EmitsLight": true, "LightLevel": 8 }
        }
    },
    "DefaultState": "Off"
}
```

### Plugin: Lógica de Empurrar

```java
public class RepulsorListener implements Listener {
    private final JavaPlugin plugin;
    private final double PUSH_DISTANCE = 6.0;

    @EventHandler
    public void onBlockStateChange(BlockStateChangeEvent event) {
        if (!event.getBlock().getId().equals("Bloco_Repulsor")) return;
        
        if (event.getNewState().equals("On")) {
            var pos = event.getBlockPosition();
            empurrarEntidades(pos);
        }
    }

    private void empurrarEntidades(BlockPosition blocoPos) {
        World world = plugin.getServer().getWorld();
        double bx = blocoPos.getX() + 0.5;
        double by = blocoPos.getY() + 0.5;
        double bz = blocoPos.getZ() + 0.5;
        
        for (Entity entity : world.getEntitiesInRadius(bx, by, bz, 5.0)) {
            var entityPos = entity.getPosition();
            
            // Calcular direção
            double dx = entityPos.getX() - bx;
            double dy = entityPos.getY() - by;
            double dz = entityPos.getZ() - bz;
            
            double dist = Math.sqrt(dx*dx + dy*dy + dz*dz);
            if (dist < 0.1) dist = 0.1;
            
            // Normalizar e aplicar força
            entity.setVelocity(
                (dx/dist) * 2.0,
                (dy/dist) * 2.0 + 0.5,
                (dz/dist) * 2.0
            );
        }
    }
}
```

---

## Bloco que Spawna Mobs no Escuro

Spawna 5 mobs quando está escuro e há jogadores por perto.

### Pack: Spawner Sombrio

```json
{
    "TranslationProperties": {
        "Name": "server.Spawner_Sombrio.name"
    },
    "MaxStack": 16,
    "Categories": ["Blocks.Technical"],
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Cube"
    }
}
```

### Plugin: Lógica de Spawn

```java
public class SpawnerManager {
    private final JavaPlugin plugin;
    private final Set<BlockPosition> spawners = new HashSet<>();
    private final int MOB_COUNT = 5;
    private final int LIGHT_THRESHOLD = 7;
    private final double PLAYER_RADIUS = 16.0;

    public SpawnerManager(JavaPlugin plugin) {
        this.plugin = plugin;
        // Verificar a cada 2 segundos
        plugin.getScheduler().runRepeating(this::verificar, 40, 40);
    }

    private void verificar() {
        World world = plugin.getServer().getWorld();
        
        for (BlockPosition pos : spawners) {
            // Verificar luz
            int luz = world.getLightLevel(pos.getX(), pos.getY()+1, pos.getZ());
            if (luz > LIGHT_THRESHOLD) continue;
            
            // Verificar jogador por perto
            boolean jogadorPerto = false;
            for (Player p : plugin.getServer().getPlayers()) {
                double dist = calcularDistancia(pos, p.getPosition());
                if (dist <= PLAYER_RADIUS) {
                    jogadorPerto = true;
                    break;
                }
            }
            
            if (jogadorPerto) {
                spawnarMobs(world, pos);
            }
        }
    }

    private void spawnarMobs(World world, BlockPosition pos) {
        Random rand = new Random();
        for (int i = 0; i < MOB_COUNT; i++) {
            double x = pos.getX() + 0.5 + (rand.nextDouble()-0.5) * 4;
            double z = pos.getZ() + 0.5 + (rand.nextDouble()-0.5) * 4;
            world.spawnEntity("Zombie", x, pos.getY()+1, z);
        }
    }
}
```

---

## Bloco de Teleporte

Teleporta jogadores quando pisado.

```java
public class PortalListener implements Listener {
    private final Map<String, BlockPosition> portais = new HashMap<>();

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        var player = event.getPlayer();
        BlockPosition pos = getBlockPosition(player.getPosition());
        
        String blockId = getBlockAt(pos);
        if (!blockId.equals("Portal_Mistico")) return;
        
        String chave = posToKey(pos);
        BlockPosition destino = portais.get(chave);
        
        if (destino != null) {
            player.teleport(
                destino.getX() + 0.5,
                destino.getY() + 1,
                destino.getZ() + 0.5
            );
            player.sendMessage(Message.raw("Teleportado!"));
        }
    }
    
    public void linkar(BlockPosition a, BlockPosition b) {
        portais.put(posToKey(a), b);
        portais.put(posToKey(b), a);
    }
}
```

---

## Sistema de Economia Simples

```java
public class EconomiaManager {
    private final Map<String, Integer> saldos = new HashMap<>();

    public int getSaldo(String jogador) {
        return saldos.getOrDefault(jogador, 0);
    }

    public void adicionar(String jogador, int valor) {
        saldos.put(jogador, getSaldo(jogador) + valor);
    }

    public boolean remover(String jogador, int valor) {
        int atual = getSaldo(jogador);
        if (atual < valor) return false;
        saldos.put(jogador, atual - valor);
        return true;
    }
}
```

---

## Dicas para Mecânicas Complexas

- Use tarefas agendadas em vez de verificar a cada tick
- Cache cálculos pesados
- Salve dados em arquivos JSON
- Crie comandos de admin para debug
- Teste condições extremas

---

## Próximos Passos

- **Solução de Problemas** → [12-SOLUCAO-PROBLEMAS.md](./12-SOLUCAO-PROBLEMAS.md)
