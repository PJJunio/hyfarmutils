# 🗡️ Criando Itens

Este guia mostra como criar itens personalizados no Hytale, desde itens simples até ferramentas e armas.

---

## Estrutura de um Item

Para criar um item você precisa de:

1. **Arquivo JSON** do item (`Server/Item/`)
2. **Textura** do item (`Common/Texture/Item/`)
3. **Ícone** para inventário (`Common/Texture/Icons/`)
4. **Tradução** (`Server/Translation/`)

---

## Item Simples

### Estrutura de Arquivos

```
MeuPack/
├── Common/
│   └── Texture/
│       ├── Item/
│       │   └── Cristal_Azul.png
│       └── Icons/
│           └── ItemsGenerated/
│               └── Cristal_Azul.png
└── Server/
    ├── Item/
    │   └── Cristal_Azul.json
    └── Translation/
        └── pt-BR.json
```

### Server/Item/Cristal_Azul.json

```json
{
    "TranslationProperties": {
        "Name": "server.Cristal_Azul.name",
        "Description": "server.Cristal_Azul.desc"
    },
    "MaxStack": 64,
    "Icon": "Icons/ItemsGenerated/Cristal_Azul.png",
    "Categories": ["Items.Materials"],
    "Rarity": "Uncommon"
}
```

### Tradução (pt-BR.json)

```json
{
    "server.Cristal_Azul.name": "Cristal Azul",
    "server.Cristal_Azul.desc": "Um cristal mágico com brilho azulado"
}
```

---

## Propriedades de Itens

### Propriedades Básicas

| Propriedade | Descrição | Exemplo |
|-------------|-----------|---------|
| `TranslationProperties.Name` | Chave do nome | `"server.Item.name"` |
| `TranslationProperties.Description` | Chave da descrição | `"server.Item.desc"` |
| `MaxStack` | Máximo por stack | `64` |
| `Icon` | Caminho do ícone | `"Icons/ItemsGenerated/Item.png"` |
| `Categories` | Categorias no menu criativo | `["Items.Materials"]` |
| `Rarity` | Raridade do item | `"Common"`, `"Uncommon"`, etc. |

### Níveis de Raridade

| Raridade | Cor | Descrição |
|----------|-----|-----------|
| `Common` | Branco | Itens comuns |
| `Uncommon` | Verde | Itens incomuns |
| `Rare` | Azul | Itens raros |
| `Epic` | Roxo | Itens épicos |
| `Legendary` | Dourado | Itens lendários |

---

## Categorias de Itens

| Categoria | Descrição |
|-----------|-----------|
| `Items.Materials` | Materiais de crafting |
| `Items.Consumables` | Comidas e poções |
| `Items.Tools` | Ferramentas |
| `Items.Weapons` | Armas |
| `Items.Armor` | Armaduras |
| `Items.Accessories` | Acessórios |
| `Items.Miscellaneous` | Diversos |

---

## Item Consumível

Item que pode ser consumido (comida, poção):

```json
{
    "TranslationProperties": {
        "Name": "server.Pocao_Vida.name",
        "Description": "server.Pocao_Vida.desc"
    },
    "MaxStack": 16,
    "Icon": "Icons/ItemsGenerated/Pocao_Vida.png",
    "Categories": ["Items.Consumables"],
    "Rarity": "Uncommon",
    "Consumable": {
        "Type": "Potion",
        "Uses": 1,
        "Effects": [
            {
                "Type": "Heal",
                "Amount": 50
            }
        ],
        "Animation": "Drink",
        "Sound": "Drink_Potion"
    }
}
```

### Tipos de Efeito

| Efeito | Descrição | Parâmetros |
|--------|-----------|------------|
| `Heal` | Cura vida | `Amount` |
| `Damage` | Causa dano | `Amount` |
| `Speed` | Aumenta velocidade | `Multiplier`, `Duration` |
| `Strength` | Aumenta dano | `Multiplier`, `Duration` |
| `Resistance` | Reduz dano | `Multiplier`, `Duration` |

---

## Ferramenta

Item usado para coleta de recursos:

```json
{
    "TranslationProperties": {
        "Name": "server.Picareta_Cristal.name"
    },
    "MaxStack": 1,
    "Icon": "Icons/ItemsGenerated/Picareta_Cristal.png",
    "Categories": ["Items.Tools"],
    "Rarity": "Rare",
    "Tool": {
        "Type": "Pickaxe",
        "Tier": 3,
        "Durability": 500,
        "MiningSpeed": 1.5,
        "Material": "Crystal"
    },
    "Model": "Model/Item/Crystal_Pickaxe"
}
```

### Tipos de Ferramenta

| Tipo | Uso Principal |
|------|---------------|
| `Pickaxe` | Pedras e minérios |
| `Axe` | Madeira e plantas |
| `Shovel` | Terra e areia |
| `Hoe` | Agricultura |
| `Hammer` | Construção |

### Propriedades de Ferramenta

| Campo | Descrição |
|-------|-----------|
| `Type` | Tipo de ferramenta |
| `Tier` | Nível (qual material pode minerar) |
| `Durability` | Durabilidade máxima |
| `MiningSpeed` | Multiplicador de velocidade |
| `Material` | Material visual da ferramenta |

---

## Arma de Combate

```json
{
    "TranslationProperties": {
        "Name": "server.Espada_Fogo.name",
        "Description": "server.Espada_Fogo.desc"
    },
    "MaxStack": 1,
    "Icon": "Icons/ItemsGenerated/Espada_Fogo.png",
    "Categories": ["Items.Weapons"],
    "Rarity": "Epic",
    "Weapon": {
        "Type": "Sword",
        "Damage": 35,
        "AttackSpeed": 1.2,
        "Knockback": 1.5,
        "Durability": 750,
        "Range": 3.5,
        "Effects": [
            {
                "Type": "Fire",
                "Duration": 3.0,
                "DamagePerSecond": 5
            }
        ]
    },
    "Model": "Model/Item/Fire_Sword",
    "Animations": "Sword"
}
```

### Tipos de Arma

| Tipo | Características |
|------|-----------------|
| `Sword` | Equilíbrio dano/velocidade |
| `Axe` | Alto dano, baixa velocidade |
| `Spear` | Longo alcance |
| `Dagger` | Alta velocidade, baixo dano |
| `Hammer` | Dano em área |
| `Bow` | Arma à distância |
| `Staff` | Arma mágica |

### Propriedades de Arma

| Campo | Descrição |
|-------|-----------|
| `Damage` | Dano base por ataque |
| `AttackSpeed` | Ataques por segundo |
| `Knockback` | Força de recuo |
| `Durability` | Durabilidade |
| `Range` | Alcance em blocos |
| `CritChance` | Chance de crítico (0.0 - 1.0) |
| `CritMultiplier` | Multiplicador de crítico |

---

## Armadura

```json
{
    "TranslationProperties": {
        "Name": "server.Elmo_Cristal.name"
    },
    "MaxStack": 1,
    "Icon": "Icons/ItemsGenerated/Elmo_Cristal.png",
    "Categories": ["Items.Armor"],
    "Rarity": "Rare",
    "Armor": {
        "Slot": "Head",
        "Defense": 15,
        "Durability": 400,
        "Set": "Crystal_Armor"
    },
    "Model": "Model/Item/Crystal_Helmet"
}
```

### Slots de Armadura

| Slot | Parte do Corpo |
|------|----------------|
| `Head` | Cabeça (elmo) |
| `Chest` | Torso (peitoral) |
| `Legs` | Pernas (calças) |
| `Feet` | Pés (botas) |

### Bônus de Set

```json
"ArmorSet": {
    "Id": "Crystal_Armor",
    "Pieces": 4,
    "Bonuses": {
        "2": {
            "Type": "Speed",
            "Multiplier": 1.1
        },
        "4": {
            "Type": "MagicResistance",
            "Amount": 25
        }
    }
}
```

---

## Item com Modelo 3D

Para itens que aparecem nas mãos do jogador:

```json
{
    "TranslationProperties": {
        "Name": "server.Cajado_Arcano.name"
    },
    "MaxStack": 1,
    "Icon": "Icons/ItemsGenerated/Cajado_Arcano.png",
    "Categories": ["Items.Weapons"],
    "Rarity": "Legendary",
    "Model": "Model/Item/Arcane_Staff",
    "Animations": "Staff",
    "Weapon": {
        "Type": "Staff",
        "Damage": 25,
        "AttackSpeed": 0.8,
        "Range": 15,
        "ProjectileId": "Magic_Bolt"
    }
}
```

> 💡 Modelos de itens são criados no Blockbench e exportados para `Common/Model/Item/`

---

## Item Colocável (Bloco)

Item que coloca um bloco no mundo:

```json
{
    "TranslationProperties": {
        "Name": "server.Tocha_Magica.name"
    },
    "MaxStack": 64,
    "Icon": "Icons/ItemsGenerated/Tocha_Magica.png",
    "Categories": ["Items.Lighting"],
    "Placeable": {
        "BlockId": "Tocha_Magica_Block"
    }
}
```

---

## Item Container (Abre Inventário)

```json
{
    "TranslationProperties": {
        "Name": "server.Mochila.name"
    },
    "MaxStack": 1,
    "Icon": "Icons/ItemsGenerated/Mochila.png",
    "Categories": ["Items.Storage"],
    "Container": {
        "Slots": 27,
        "Type": "Bag"
    }
}
```

---

## Requisitos de Textura

### Textura do Item
- **Formato**: PNG
- **Tamanho**: 32x32 pixels (recomendado)
- **Localização**: `Common/Texture/Item/`

### Ícone de Inventário
- **Formato**: PNG
- **Tamanho**: 64x64 pixels
- **Localização**: `Common/Texture/Icons/ItemsGenerated/`

---

## Exemplo Completo: Kit de Ferramentas

### Picareta

```json
{
    "TranslationProperties": {
        "Name": "server.Picareta_Obsidiana.name"
    },
    "MaxStack": 1,
    "Icon": "Icons/ItemsGenerated/Obsidian_Pickaxe.png",
    "Categories": ["Items.Tools"],
    "Rarity": "Epic",
    "Tool": {
        "Type": "Pickaxe",
        "Tier": 4,
        "Durability": 1000,
        "MiningSpeed": 2.0
    },
    "Model": "Model/Item/Obsidian_Pickaxe",
    "Animations": "Pickaxe"
}
```

### Machado

```json
{
    "TranslationProperties": {
        "Name": "server.Machado_Obsidiana.name"
    },
    "MaxStack": 1,
    "Icon": "Icons/ItemsGenerated/Obsidian_Axe.png",
    "Categories": ["Items.Tools", "Items.Weapons"],
    "Rarity": "Epic",
    "Tool": {
        "Type": "Axe",
        "Tier": 4,
        "Durability": 1000,
        "MiningSpeed": 2.0
    },
    "Weapon": {
        "Type": "Axe",
        "Damage": 40,
        "AttackSpeed": 0.9,
        "Knockback": 2.0
    },
    "Model": "Model/Item/Obsidian_Axe",
    "Animations": "Axe"
}
```

---

## Testando seus Itens

1. Inicie o servidor com seu Pack carregado
2. Conecte-se ao servidor
3. Use o comando:
   ```
   /give Cristal_Azul 64
   ```
4. Verifique o item no inventário

---

## Resolução de Problemas

### Item não aparece
- Verifique o JSON por erros de sintaxe
- Confirme que o Pack está carregado
- Verifique a categoria

### Textura/Ícone ausente
- Confirme os caminhos dos arquivos
- Verifique se os PNGs existem
- Não inclua a extensão `.png` nos caminhos

### Item não pode ser equipado
- Verifique se `Weapon`, `Tool` ou `Armor` está definido
- Confirme os slots corretos

---

## Próximos Passos

- **Criar Receitas** → [07-RECEITAS.md](./07-RECEITAS.md)
- **Comportamentos Avançados** → [11-EXEMPLOS-AVANCADOS.md](./11-EXEMPLOS-AVANCADOS.md)
