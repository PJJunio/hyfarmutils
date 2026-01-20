# ☕ Desenvolvimento de Plugins Java

Este guia ensina como desenvolver plugins em Java para estender as funcionalidades do servidor Hytale.

---

## Visão Geral

**Plugins** são programas Java que rodam no servidor e podem:

- Criar comandos personalizados
- Reagir a eventos do jogo
- Modificar comportamentos de gameplay
- Integrar com sistemas externos
- Criar minigames complexos

---

## Estrutura de um Plugin

```
MeuPlugin/
├── build.gradle
├── gradle.properties
├── settings.gradle
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── seunome/
        │           └── plugin/
        │               ├── MeuPlugin.java     # Classe principal
        │               └── MeuComando.java    # Comandos
        └── resources/
            ├── manifest.json                  # Metadados
            └── Server/                        # Assets (opcional)
```

---

## Classe Principal do Plugin

Todo plugin precisa de uma classe que estende `JavaPlugin`:

### MeuPlugin.java

```java
package com.seunome.plugin;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

import javax.annotation.Nonnull;

public class MeuPlugin extends JavaPlugin {

    // Logger para mensagens no console
    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    // Construtor - chamado quando o plugin é carregado
    public MeuPlugin(@Nonnull JavaPluginInit init) {
        super(init);
        LOGGER.atInfo().log("Plugin " + this.getName() + " carregado!");
    }

    // Setup - registre comandos, eventos e configurações aqui
    @Override
    protected void setup() {
        LOGGER.atInfo().log("Configurando plugin...");
        
        // Registrar comandos
        this.getCommandRegistry().registerCommand(new MeuComando());
        
        // Registrar eventos
        // this.getEventBus().register(new MeuListener());
        
        LOGGER.atInfo().log("Plugin configurado com sucesso!");
    }
}
```

---

## Ciclo de Vida do Plugin

```
┌──────────────────────────────────────────────────────────┐
│                    CICLO DE VIDA                        │
├──────────────────────────────────────────────────────────┤
│                                                          │
│  1. CONSTRUCT (Construtor)                              │
│     └─> Plugin é instanciado                            │
│     └─> NÃO registre nada aqui                          │
│                                                          │
│  2. SETUP (método setup())                              │
│     └─> Registre comandos                               │
│     └─> Registre listeners de eventos                   │
│     └─> Carregue configurações                          │
│                                                          │
│  3. RUNNING                                             │
│     └─> Plugin está ativo                               │
│     └─> Eventos são processados                         │
│                                                          │
│  4. SHUTDOWN                                            │
│     └─> Servidor desliga                                │
│     └─> Salve dados necessários                         │
│                                                          │
└──────────────────────────────────────────────────────────┘
```

---

## Manifest do Plugin

O `manifest.json` é obrigatório:

```json
{
    "Group": "SeuNome",
    "Name": "MeuPlugin",
    "Version": "1.0.0",
    "Description": "Descrição do meu plugin",
    "Authors": [
        {
            "Name": "Seu Nome"
        }
    ],
    "Website": "seusite.com",
    "ServerVersion": "*",
    "Dependencies": {},
    "OptionalDependencies": {},
    "DisabledByDefault": false,
    "Main": "com.seunome.plugin.MeuPlugin",
    "IncludesAssetPack": false
}
```

### Campos Importantes

| Campo | Descrição |
|-------|-----------|
| `Main` | Caminho completo da classe principal |
| `IncludesAssetPack` | Se inclui assets (Common/Server) |
| `Dependencies` | Plugins necessários |
| `OptionalDependencies` | Plugins opcionais |

---

## APIs Principais

### Acessando o Servidor

```java
// Obter referência ao servidor
var server = this.getServer();

// Obter todos os jogadores online
var players = server.getPlayers();

// Obter um jogador específico
var player = server.getPlayer("NomeDoJogador");
```

### Logger

```java
// Níveis de log
LOGGER.atInfo().log("Mensagem informativa");
LOGGER.atWarning().log("Aviso!");
LOGGER.atSevere().log("Erro crítico!");
LOGGER.atFine().log("Debug detalhado");
```

### Registros

```java
// Registro de comandos
this.getCommandRegistry().registerCommand(new MeuComando());

// Registro de eventos
this.getEventBus().register(new MeuEventListener());
```

---

## Trabalhando com Jogadores

```java
import com.hypixel.hytale.server.core.player.Player;
import com.hypixel.hytale.server.core.Message;

public void exemploJogador(Player player) {
    // Enviar mensagem
    player.sendMessage(Message.raw("Olá, jogador!"));
    
    // Obter nome
    String nome = player.getName();
    
    // Obter posição
    var pos = player.getPosition();
    double x = pos.getX();
    double y = pos.getY();
    double z = pos.getZ();
    
    // Teleportar
    player.teleport(x, y + 10, z);
    
    // Verificar se é OP
    boolean isOp = player.isOp();
    
    // Dar item
    // player.getInventory().addItem(itemStack);
}
```

---

## Trabalhando com o Mundo

```java
import com.hypixel.hytale.server.core.world.World;

public void exemploMundo() {
    World world = this.getServer().getWorld();
    
    // Obter bloco em posição
    var block = world.getBlockAt(x, y, z);
    
    // Definir bloco
    world.setBlockAt(x, y, z, "MeuBloco");
    
    // Spawnar entidade
    world.spawnEntity("MinhaEntidade", x, y, z);
}
```

---

## Arquivos de Configuração

### Registrando Configuração

```java
import com.hypixel.hytale.server.core.config.Config;

public class MeuPlugin extends JavaPlugin {
    
    private MinhaConfig config;
    
    @Override
    protected void setup() {
        // Carregar configuração
        this.config = this.loadConfig("config.json", MinhaConfig.class);
    }
}
```

### Classe de Configuração

```java
public class MinhaConfig {
    public String mensagemBoasVindas = "Bem-vindo ao servidor!";
    public int maxJogadores = 100;
    public boolean pvpAtivo = true;
}
```

### Arquivo config.json

```json
{
    "mensagemBoasVindas": "Bem-vindo!",
    "maxJogadores": 50,
    "pvpAtivo": false
}
```

---

## Tarefas Agendadas

```java
import com.hypixel.hytale.server.core.scheduler.Scheduler;

public class MeuPlugin extends JavaPlugin {
    
    @Override
    protected void setup() {
        Scheduler scheduler = this.getScheduler();
        
        // Executar uma vez após 5 segundos (100 ticks)
        scheduler.runLater(() -> {
            LOGGER.atInfo().log("5 segundos se passaram!");
        }, 100);
        
        // Executar repetidamente a cada 20 ticks (1 segundo)
        scheduler.runRepeating(() -> {
            LOGGER.atInfo().log("Tick!");
        }, 0, 20);
    }
}
```

---

## Incluindo Assets com Plugin

Configure `gradle.properties`:
```properties
includes_pack=true
```

Estrutura:
```
src/main/resources/
├── manifest.json
├── Common/
│   └── Texture/
└── Server/
    └── Block/
```

Os assets serão empacotados no JAR e carregados automaticamente.

---

## Debugging

### Usando Breakpoints

1. Inicie o servidor em modo Debug (ícone de bug)
2. Clique na margem esquerda do código para adicionar breakpoints
3. Quando o código atingir o breakpoint, a execução pausará
4. Inspecione variáveis e pilha de chamadas

### Logs Detalhados

```java
LOGGER.atFine().log("Valor da variável: " + variavel);
LOGGER.atFine().log("Jogador %s entrou na zona %s", nomeJogador, nomeZona);
```

---

## Exemplo: Plugin Completo

```java
package com.seunome.plugin;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.player.Player;
import com.hypixel.hytale.server.core.Message;

import javax.annotation.Nonnull;

public class PluginCompleto extends JavaPlugin {

    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    
    private MinhaConfig config;

    public PluginCompleto(@Nonnull JavaPluginInit init) {
        super(init);
        LOGGER.atInfo().log("Plugin inicializado!");
    }

    @Override
    protected void setup() {
        // Carregar configuração
        this.config = loadConfig("config.json", MinhaConfig.class);
        
        // Registrar comandos
        this.getCommandRegistry().registerCommand(
            new ComandoInfo(this)
        );
        this.getCommandRegistry().registerCommand(
            new ComandoSpawn(this)
        );
        
        // Registrar eventos
        this.getEventBus().register(new JogadorListener(this));
        
        // Tarefa agendada
        this.getScheduler().runRepeating(() -> {
            for (Player p : this.getServer().getPlayers()) {
                p.sendMessage(Message.raw(config.mensagemPeriodica));
            }
        }, 6000, 6000); // A cada 5 minutos
        
        LOGGER.atInfo().log("Plugin configurado!");
    }
    
    public MinhaConfig getPluginConfig() {
        return this.config;
    }
}
```

---

## Boas Práticas

### ✅ Faça

- Use o Logger para mensagens
- Registre tudo no método `setup()`
- Valide inputs dos jogadores
- Trate exceções adequadamente
- Documente seu código

### ❌ Evite

- Registrar coisas no construtor
- Operações bloqueantes na thread principal
- Hardcoding de valores (use configs)
- Ignorar exceções

---

## Próximos Passos

- **Criar Comandos** → [09-COMANDOS.md](./09-COMANDOS.md)
- **Sistema de Eventos** → [10-EVENTOS.md](./10-EVENTOS.md)
- **Exemplos Avançados** → [11-EXEMPLOS-AVANCADOS.md](./11-EXEMPLOS-AVANCADOS.md)
