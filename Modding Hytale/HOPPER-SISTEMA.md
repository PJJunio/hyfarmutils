# 🔽 Sistema de Hopper - Documentação

Este documento descreve a implementação do sistema de Hopper (Funil) para o plugin HyFarmUtils do Hytale.

---

## Resumo

O Hopper é um bloco funcional similar ao do Minecraft que:
- **Coleta itens** que caem em cima dele
- **Puxa itens** de containers conectados acima
- **Transfere itens** para containers conectados (baixo/lados)
- Possui **interface de 5 slots** para armazenamento temporário
- Transfere itens **1 por 1** em intervalos regulares

---

## Arquivos Criados

### Código Java

```
src/main/java/com/pjjunio/plugin/hopper/
├── Direction.java       # Enum de direções com offsets
├── HopperData.java      # Dados de cada hopper (inventário, direção, estado)
├── HopperManager.java   # Gerenciador central com loop de tick
├── HopperListener.java  # Eventos de colocação, quebra e interação
└── HopperCommand.java   # Comando /hopper para debug
```

### Recursos

```
src/main/resources/
├── Server/Item/Items/
│   └── Hopper.json      # Definição do bloco com 5 estados
└── Server/Languages/en-US/
    └── server.lang      # Tradução do nome
```

### Arquivo Modificado

- `HyFarmUtils.java` - Adicionada inicialização do sistema de Hopper

---

## Arquitetura

### Diagrama de Componentes

```
┌─────────────────────────────────────────────────────────────┐
│                        HyFarmUtils                          │
│                                                             │
│  ┌─────────────────┐  ┌─────────────────┐  ┌─────────────┐ │
│  │  HopperManager  │  │  HopperListener │  │HopperCommand│ │
│  │                 │  │                 │  │             │ │
│  │ - hoppers Map   │  │ - onBlockPlace  │  │ - /hopper   │ │
│  │ - tick()        │◄─┤ - onBlockBreak  │  │   info      │ │
│  │ - register()    │  │ - onInteract    │  │   list      │ │
│  │ - unregister()  │  │                 │  │   stats     │ │
│  └────────┬────────┘  └─────────────────┘  └─────────────┘ │
│           │                                                 │
│           ▼                                                 │
│  ┌─────────────────┐  ┌─────────────────┐                  │
│  │   HopperData    │  │    Direction    │                  │
│  │                 │  │                 │                  │
│  │ - inventory[5]  │  │ - DOWN          │                  │
│  │ - direction     │──│ - NORTH/SOUTH   │                  │
│  │ - enabled       │  │ - EAST/WEST     │                  │
│  │ - lastTick      │  │                 │                  │
│  └─────────────────┘  └─────────────────┘                  │
└─────────────────────────────────────────────────────────────┘
```

---

## Funcionalidades Implementadas

### ✅ Transferência de Itens

| Função | Descrição |
|--------|-----------|
| Puxar de cima | Hopper puxa 1 item de container acima |
| Coletar do chão | Hopper absorve itens jogados em cima (raio de 1 bloco) |
| Empurrar para saída | Hopper transfere 1 item para container na direção de saída |

### ✅ Direção de Saída

- **5 direções**: DOWN (padrão), NORTH, SOUTH, EAST, WEST
- **Determinação**: Colocação normal = DOWN; Agachar + clicar em bloco = direção desse bloco

### ✅ Inventário

- 5 slots de armazenamento
- Suporte a empilhamento de itens iguais
- Verificação de inventário cheio/vazio

### ✅ Cooldown

- 8 ticks (~0.4 segundos) entre transferências
- Tick distribuído a cada 4 ticks para performance

### ✅ Comandos

| Comando | Descrição |
|---------|-----------|
| `/hopper info` | Mostra informações do hopper olhado |
| `/hopper list` | Lista todos os hoppers registrados |
| `/hopper give` | Instrução para dar hopper ao jogador |
| `/hopper stats` | Estatísticas do sistema |

---

## Fluxo de Transferência

```
┌──────────────────────────────────────────────────────────┐
│                    CICLO DE TICK                         │
│                                                          │
│  A cada 4 ticks:                                         │
│  ┌────────────────────────────────────────────────────┐  │
│  │  Para cada Hopper ativo:                           │  │
│  │                                                    │  │
│  │  1. canTransfer? (cooldown de 8 ticks)             │  │
│  │     │                                              │  │
│  │     ├─► Sim:                                       │  │
│  │     │   │                                          │  │
│  │     │   ├─► tryPullFromAbove()                     │  │
│  │     │   │   └─► Container acima tem item?          │  │
│  │     │   │       └─► Transferir 1 item              │  │
│  │     │   │                                          │  │
│  │     │   ├─► tryPickupItems() (se não puxou)        │  │
│  │     │   │   └─► Item no chão acima?                │  │
│  │     │   │       └─► Absorver 1 item                │  │
│  │     │   │                                          │  │
│  │     │   └─► tryPushToOutput() (se não coletou)     │  │
│  │     │       └─► Container na saída tem espaço?     │  │
│  │     │           └─► Transferir 1 item              │  │
│  │     │                                              │  │
│  │     └─► Não: Aguardar próximo ciclo                │  │
│  └────────────────────────────────────────────────────┘  │
└──────────────────────────────────────────────────────────┘
```

---

## Como Usar

### Colocação

1. **Saída para baixo**: Coloque o hopper normalmente
2. **Saída lateral**: Agache (Shift) + clique no bloco onde quer que a saída aponte

### Interação

- **Clique direito**: Mostra o inventário atual (via chat)
- **Agache + clique direito**: Ativa/desativa o hopper

### Debug

```
/hopper info   - Enquanto olha para um hopper
/hopper list   - Ver todos os hoppers
/hopper stats  - Ver estatísticas
```

---

## Configurações

| Constante | Valor | Descrição |
|-----------|-------|-----------|
| `TRANSFER_COOLDOWN_TICKS` | 8 | Ticks entre transferências (~0.4s) |
| `PICKUP_RADIUS` | 1.0 | Raio para coletar itens do chão |
| `INVENTORY_SIZE` | 5 | Número de slots do inventário |

---

## Containers Suportados

| Container | Puxar (entrada) | Empurrar (saída) |
|-----------|-----------------|------------------|
| Hopper    | ✅              | ✅               |
| Chest     | ⏳ (TODO)       | ⏳ (TODO)        |
| Furnace   | ⏳ (TODO)       | ⏳ (TODO)        |
| Barrel    | ⏳ (TODO)       | ⏳ (TODO)        |

> **Nota**: A integração com outros containers depende da API de containers do Hytale.

---

## Próximos Passos

### Texturas (Pendente)
- [ ] `Hopper_Top.png` - Topo com abertura
- [ ] `Hopper_Inside.png` - Interior escuro
- [ ] `Hopper_Side.png` - Laterais do corpo
- [ ] `Hopper_Bottom.png` - Base com buraco
- [ ] `Hopper_Spout.png` - Perna/bico

### Modelo 3D (Pendente)
- [ ] Criar modelo com perna direcional para cada estado

### Integração (Pendente)
- [ ] Implementar interface gráfica (quando API disponível)
- [ ] Integrar com API de containers do Hytale

### Testes (Pendente)
- [ ] Testar colocação em todas as direções
- [ ] Testar transferência entre hoppers
- [ ] Testar coleta de itens do chão
- [ ] Testar performance com muitos hoppers

---

## Notas de Compilação

O projeto requer o ambiente Hytale configurado corretamente:

1. Jogo Hytale instalado
2. Executar `.\gradlew.bat decompileServer` (primeira vez)
3. Executar `.\gradlew.bat build` para compilar

Os erros de lint no IDE são esperados pois as dependências do Hytale (`com.hypixel.*`) são injetadas durante o build pelo plugin Gradle `hytale-mod`.

---

## Referências

- [HOPPER-TEXTURAS-MODELO.md](./HOPPER-TEXTURAS-MODELO.md) - Especificação de texturas
- [10-EVENTOS.md](./10-EVENTOS.md) - Sistema de eventos do Hytale
- [11-EXEMPLOS-AVANCADOS.md](./11-EXEMPLOS-AVANCADOS.md) - Exemplos de blocos avançados
