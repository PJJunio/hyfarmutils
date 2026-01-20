# 🎨 Texturas e Modelo 3D do Hopper

Este documento detalha as texturas e modelo 3D necessários para o bloco Hopper (Funil).

---

## Anatomia do Hopper

O hopper é composto por **2 partes principais**:

```
        ┌─────────────────┐  ← Abertura (entrada de itens)
        │     TOPO        │
        ├─────────────────┤
        │ \             / │
        │   \  CORPO  /   │  ← Formato de funil (afunila para baixo)
        │     \     /     │
        │       \_/       │
        └────────┬────────┘
                 │
            ┌────┴────┐
            │  PERNA  │      ← Direcional (aponta para o container de saída)
            │  (BICO) │
            └─────────┘
```

---

## Visualização 3D por Direção

```
HOPPER APONTANDO PARA BAIXO:        HOPPER APONTANDO PARA O LADO:

        ↓ entrada                           ↓ entrada
    ┌─────────┐                         ┌─────────┐
    │ \     / │                         │ \     / │
    │   \_/   │                         │   \_/   │
    └────┬────┘                         └────┬────┘
         │                                   └──┐
         │                                      │→ saída
         ↓ saída                                │
```

---

## Texturas Necessárias (5 texturas)

| # | Arquivo | Descrição | Uso | Tamanho |
|---|---------|-----------|-----|---------|
| 1 | `Hopper_Top.png` | Topo do funil - abertura onde itens entram | Face superior do corpo | 16x16 |
| 2 | `Hopper_Inside.png` | Interior escuro visível pela abertura | Parte interna do funil | 16x16 |
| 3 | `Hopper_Side.png` | Laterais externas do corpo do funil | 4 faces laterais do corpo | 16x16 |
| 4 | `Hopper_Bottom.png` | Base do corpo (antes da perna) | Face inferior do corpo principal | 16x16 |
| 5 | `Hopper_Spout.png` | Textura da perna/bico de saída | Todas as faces da perna | 16x16 |

---

## Detalhamento de Cada Textura

### 1. Hopper_Top.png (Topo/Entrada)

```
┌────────────────┐
│ ██████████████ │  ← Borda metálica
│ █            █ │
│ █   BURACO   █ │  ← Centro escuro (abertura)
│ █            █ │
│ ██████████████ │
└────────────────┘
```

**Descrição**: Borda metálica com centro escuro representando a abertura.

**Cores sugeridas**:
- Borda: `#6B6B6B` (cinza metálico)
- Centro: `#1A1A1A` (escuro)

---

### 2. Hopper_Inside.png (Interior)

```
┌────────────────┐
│ ░░░░░░░░░░░░░░ │
│ ░░░░░░░░░░░░░░ │  ← Textura escura uniforme
│ ░░░░░░░░░░░░░░ │
│ ░░░░░░░░░░░░░░ │
└────────────────┘
```

**Descrição**: Textura escura uniforme representando o interior do funil.

**Cores sugeridas**:
- Principal: `#1A1A1A` (cinza escuro/preto)
- Variação: `#252525` (para dar textura)

---

### 3. Hopper_Side.png (Laterais)

```
┌────────────────┐
│ ████████████ │ │
│ ██  ████  ██ │ │  ← Padrão metálico com rebites
│ ████████████ │ │
│  ██████████  │ │  ← Afunila visualmente
│    ██████    │ │
└────────────────┘
```

**Descrição**: Laterais metálicas com visual que sugere o formato afunilado.

**Cores sugeridas**:
- Base: `#6B6B6B` (cinza metálico)
- Highlights: `#8C8C8C` (cinza claro)
- Sombras: `#4A4A4A` (cinza escuro)
- Rebites: `#3D3D3D`

---

### 4. Hopper_Bottom.png (Base)

```
┌────────────────┐
│ ██████████████ │
│ ██          ██ │
│ ██   FURO   ██ │  ← Buraco central onde conecta a perna
│ ██          ██ │
│ ██████████████ │
└────────────────┘
```

**Descrição**: Base metálica com buraco central onde a perna se conecta.

**Cores sugeridas**:
- Borda: `#6B6B6B` (cinza metálico)
- Buraco: `#1A1A1A` (escuro)

---

### 5. Hopper_Spout.png (Perna/Bico)

```
┌────────────────┐
│ ██████████████ │
│ ██████████████ │  ← Textura metálica simples
│ ██████████████ │
│ ██████████████ │
└────────────────┘
```

**Descrição**: Textura metálica simples para a perna direcional.

**Cores sugeridas**:
- Base: `#5A5A5A` (cinza metálico um pouco mais escuro)
- Detalhes: `#6B6B6B`

---

## Estados do Bloco (Rotação da Perna)

O hopper precisa de **5 estados** diferentes para a direção da perna:

```
Estado: DOWN (padrão)         Estado: NORTH
      ┌───┐                        ┌───┐
      │   │                        │   │
      │   │                        │   ├────
      └─┬─┘                        └───┘
        │                              ↑
        ↓                         perna aponta Norte

Estado: SOUTH                  Estado: EAST
      ┌───┐                        ┌───┐
      │   │                        │   │
  ────┤   │                        │   ├────
      └───┘                        └───┘
          ↓                              ↑
      perna Sul                    perna Leste

Estado: WEST
      ┌───┐
      │   │
  ────┤   │
      └───┘
          ↓
      perna Oeste
```

### Definição JSON dos Estados

```json
{
    "States": {
        "Down": {
            "Model": "Hopper_Down",
            "Default": true
        },
        "North": {
            "Model": "Hopper_North"
        },
        "South": {
            "Model": "Hopper_South"
        },
        "East": {
            "Model": "Hopper_East"
        },
        "West": {
            "Model": "Hopper_West"
        }
    }
}
```

---

## Dimensões do Modelo

### Corpo do Funil

```
┌─────────────────────────┐
│ Largura Topo: 16 pixels │  (bloco completo)
│ Largura Base: 8 pixels  │  (afunilado)
│ Altura: 10 pixels       │
└─────────────────────────┘

Vista lateral:
    16px
  ┌──────┐
  │      │ 
  │      │  6px (parte superior reta)
  │      │
   \    /
    \  /    4px (parte afunilada)
     \/
    8px
```

### Perna (Bico)

```
┌─────────────────────────┐
│ Largura: 4 pixels       │
│ Altura: 6 pixels        │
│ Comprimento: 4-8 pixels │  (dependendo da direção)
└─────────────────────────┘

Vista:
  ┌──┐
  │  │  4x4 pixels (seção)
  │  │  6 pixels de comprimento
  └──┘
```

---

## Localização dos Arquivos

```
src/main/resources/
├── Common/
│   ├── BlockTextures/
│   │   ├── Hopper_Top.png       # 16x16
│   │   ├── Hopper_Inside.png    # 16x16
│   │   ├── Hopper_Side.png      # 16x16
│   │   ├── Hopper_Bottom.png    # 16x16
│   │   └── Hopper_Spout.png     # 16x16
│   │
│   └── Icons/ItemsGenerated/
│       └── Hopper.png           # 32x32 (ícone do item)
```

---

## Placeholder Temporário

Para desenvolvimento inicial, estamos usando a textura do bloco de exemplo:

```
Textura Base: Example_Block.png (16x16, cor #2882E8)

O Hopper.json atual usa:
"Textures": [
    {
        "All": "BlockTextures/Example_Block.png",
        "Weight": 1
    }
]
```

Quando as texturas finais forem criadas, atualize o arquivo `Hopper.json`.

---

## Comportamento de Colocação

### Lógica de Direção da Perna

Quando o jogador coloca o hopper:

1. **Normal (sem agachar)**: Perna aponta para **BAIXO** (DOWN)
2. **Agachado + clica em bloco lateral**: Perna aponta para a **direção do bloco clicado**

A lógica está implementada em `HopperListener.java`:

```java
Direction determinarDirecao(BlockPlaceEvent event, Player player) {
    if (!player.isSneaking()) {
        return Direction.DOWN; // Padrão
    }
    
    // Determinar baseado na face do bloco clicado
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
```

---

## Arquivos Criados

| Arquivo | Descrição |
|---------|-----------|
| `hopper/Direction.java` | Enum de direções com offsets |
| `hopper/HopperData.java` | Dados de cada hopper (inventário, direção, estado) |
| `hopper/HopperManager.java` | Gerenciador central com loop de tick |
| `hopper/HopperListener.java` | Eventos de colocação, quebra e interação |
| `hopper/HopperCommand.java` | Comando /hopper para debug |
| `Items/Hopper.json` | Definição do bloco |
