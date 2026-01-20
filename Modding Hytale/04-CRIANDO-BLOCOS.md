# 🧱 Criando Blocos

Este guia mostra como criar blocos personalizados no Hytale, desde blocos simples até blocos com modelos 3D e comportamentos especiais.

---

## Visão Geral

Para criar um bloco você precisa de:

1. **Arquivo JSON** do bloco (`Server/Block/`)
2. **Textura(s)** PNG (`Common/Texture/Block/`)
3. **Ícone** para inventário (`Common/Texture/Icons/`)
4. **Tradução** (`Server/Translation/`)
5. *(Opcional)* Modelo 3D para blocos não-cúbicos

---

## Bloco Simples (Cubo)

### Estrutura de Arquivos

```
MeuPack/
├── Common/
│   └── Texture/
│       ├── Block/
│       │   └── Pedra_Magica.png         # Textura 16x16
│       └── Icons/
│           └── ItemsGenerated/
│               └── Pedra_Magica.png     # Ícone 64x64
└── Server/
    ├── Block/
    │   └── Pedra_Magica.json            # Definição
    └── Translation/
        └── pt-BR.json
```

### Server/Block/Pedra_Magica.json

```json
{
    "TranslationProperties": {
        "Name": "server.Pedra_Magica.name"
    },
    "MaxStack": 100,
    "Icon": "Icons/ItemsGenerated/Pedra_Magica.png",
    "Categories": ["Blocks.Rocks"],
    "PlayerAnimationsId": "Block",
    "Set": "Rock_Stone",
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Cube",
        "Group": "Stone",
        "Flags": {},
        "ParticleColor": "#7B68EE",
        "BlockSoundSetId": "Stone",
        "BlockBreakingDecalId": "Breaking_Decals_Rock",
        "Texture": {
            "FaceTextures": {
                "All": "Block/Pedra_Magica"
            }
        }
    }
}
```

---

## Propriedades do Bloco

### Propriedades de Nível Superior

| Propriedade | Descrição | Exemplo |
|-------------|-----------|---------|
| `TranslationProperties.Name` | Chave de tradução do nome | `"server.MeuBloco.name"` |
| `MaxStack` | Máximo por stack no inventário | `100` |
| `Icon` | Caminho do ícone | `"Icons/ItemsGenerated/MeuBloco.png"` |
| `Categories` | Categorias no menu criativo | `["Blocks.Rocks"]` |
| `PlayerAnimationsId` | Animação ao colocar | `"Block"` |
| `Set` | Conjunto de blocos relacionados | `"Rock_Stone"` |

### Propriedades do BlockType

| Propriedade | Descrição | Valores |
|-------------|-----------|---------|
| `Material` | Tipo de material | `"Solid"`, `"Liquid"`, `"Gas"` |
| `DrawType` | Método de renderização | `"Cube"`, `"Cross"`, `"Model"` |
| `Group` | Grupo de comportamento | `"Stone"`, `"Wood"`, `"Dirt"`, `"Metal"` |
| `ParticleColor` | Cor das partículas | Hex color `"#FFFFFF"` |
| `BlockSoundSetId` | Sons de interação | `"Stone"`, `"Wood"`, `"Grass"` |
| `BlockBreakingDecalId` | Animação de quebra | `"Breaking_Decals_Rock"` |

---

## Tipos de DrawType

### Cube (Cubo Padrão)
Bloco sólido como pedra ou terra:
```json
"DrawType": "Cube"
```

### Cross (Plantas)
Duas faces cruzadas como grama ou flores:
```json
"DrawType": "Cross"
```

### Model (Modelo 3D)
Forma customizada criada no Blockbench:
```json
"DrawType": "Model",
"Model": "Model/Block/MeuModelo"
```

---

## Texturas por Face

### Textura Única (Todas as Faces)

```json
"Texture": {
    "FaceTextures": {
        "All": "Block/Pedra_Magica"
    }
}
```

### Texturas Diferentes por Face

```json
"Texture": {
    "FaceTextures": {
        "Top": "Block/MeuBloco_Top",
        "Bottom": "Block/MeuBloco_Bottom",
        "Front": "Block/MeuBloco_Front",
        "Back": "Block/MeuBloco_Back",
        "Left": "Block/MeuBloco_Left",
        "Right": "Block/MeuBloco_Right"
    }
}
```

### Texturas de Topo/Baixo/Lados

```json
"Texture": {
    "FaceTextures": {
        "Top": "Block/Tronco_Top",
        "Bottom": "Block/Tronco_Top",
        "Sides": "Block/Tronco_Side"
    }
}
```

---

## Propriedades de Coleta (Gathering)

Define como o bloco é coletado:

```json
"Gathering": {
    "PreferredTool": "Pickaxe",
    "Tier": 1,
    "BaseTime": 2.0,
    "Drops": [
        {
            "ItemId": "Pedra_Magica",
            "Quantity": 1,
            "Chance": 1.0
        }
    ]
}
```

### Campos de Gathering

| Campo | Descrição | Exemplo |
|-------|-----------|---------|
| `PreferredTool` | Ferramenta ideal | `"Pickaxe"`, `"Axe"`, `"Shovel"` |
| `Tier` | Nível mínimo da ferramenta | `1`, `2`, `3` |
| `BaseTime` | Tempo base de mineração (segundos) | `2.0` |
| `Drops` | Lista de itens dropados | Array |
| `Drops[].ItemId` | ID do item dropado | `"Pedra_Magica"` |
| `Drops[].Quantity` | Quantidade dropada | `1` |
| `Drops[].Chance` | Chance de drop (0.0 a 1.0) | `1.0` = 100% |

### Múltiplos Drops

```json
"Gathering": {
    "PreferredTool": "Pickaxe",
    "Tier": 2,
    "BaseTime": 3.0,
    "Drops": [
        {
            "ItemId": "Pedra_Magica",
            "Quantity": 1,
            "Chance": 1.0
        },
        {
            "ItemId": "Fragmento_Magico",
            "Quantity": 2,
            "Chance": 0.3
        }
    ]
}
```

---

## Flags Especiais

Adicione comportamentos especiais ao bloco:

```json
"Flags": {
    "IsTransparent": true,
    "EmitsLight": true,
    "LightLevel": 15,
    "IsClimbable": true,
    "Hardness": 5.0
}
```

| Flag | Descrição | Tipo |
|------|-----------|------|
| `IsTransparent` | Deixa luz passar | `boolean` |
| `EmitsLight` | Emite luz | `boolean` |
| `LightLevel` | Intensidade da luz (0-15) | `integer` |
| `IsClimbable` | Pode escalar como escada | `boolean` |
| `Hardness` | Resistência a quebra | `float` |
| `IsFlammable` | Pode pegar fogo | `boolean` |
| `IsExplosionResistant` | Resiste explosões | `boolean` |

---

## Exemplo: Bloco Luminoso

```json
{
    "TranslationProperties": {
        "Name": "server.Cristal_Brilhante.name"
    },
    "MaxStack": 64,
    "Icon": "Icons/ItemsGenerated/Cristal_Brilhante.png",
    "Categories": ["Blocks.Light Sources"],
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Cube",
        "Group": "Crystal",
        "Flags": {
            "IsTransparent": true,
            "EmitsLight": true,
            "LightLevel": 12
        },
        "ParticleColor": "#00FFFF",
        "BlockSoundSetId": "Glass",
        "Texture": {
            "FaceTextures": {
                "All": "Block/Cristal_Brilhante"
            }
        }
    },
    "Gathering": {
        "PreferredTool": "Pickaxe",
        "Tier": 1,
        "BaseTime": 1.5,
        "Drops": [
            {
                "ItemId": "Cristal_Brilhante",
                "Quantity": 1,
                "Chance": 1.0
            }
        ]
    }
}
```

---

## Exemplo: Bloco com Modelo 3D

Para blocos com formas diferentes de cubo:

### Server/Block/Mesa_Magica.json

```json
{
    "TranslationProperties": {
        "Name": "server.Mesa_Magica.name"
    },
    "MaxStack": 16,
    "Icon": "Icons/ItemsGenerated/Mesa_Magica.png",
    "Categories": ["Blocks.Furniture"],
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Model",
        "Model": "Model/Block/Mesa_Magica",
        "Group": "Wood",
        "Flags": {
            "IsTransparent": true
        },
        "ParticleColor": "#8B4513",
        "BlockSoundSetId": "Wood"
    }
}
```

> 💡 O modelo deve ser criado no Blockbench e exportado para `Common/Model/Block/`

---

## Categorias Disponíveis

Use estas categorias para organizar no menu criativo:

| Categoria | Descrição |
|-----------|-----------|
| `Blocks.Rocks` | Pedras e minerais |
| `Blocks.Soil` | Terra e areia |
| `Blocks.Wood` | Madeiras e troncos |
| `Blocks.Plants` | Plantas e vegetação |
| `Blocks.Furniture` | Móveis e decoração |
| `Blocks.Light Sources` | Blocos luminosos |
| `Blocks.Building` | Blocos de construção |
| `Blocks.Technical` | Blocos técnicos |

---

## Requisitos de Textura

### Texturas de Bloco
- **Formato**: PNG
- **Tamanho**: 16x16 pixels (padrão) ou múltiplos (32x32, 64x64)
- **Localização**: `Common/Texture/Block/`

### Ícones de Inventário
- **Formato**: PNG
- **Tamanho**: 64x64 pixels
- **Localização**: `Common/Texture/Icons/ItemsGenerated/`

---

## Testando seu Bloco

1. Inicie o servidor com seu Pack carregado
2. Conecte-se ao servidor
3. Abra o chat e digite:
   ```
   /give MeuBloco 64
   ```
4. Verifique se o bloco aparece no inventário e pode ser colocado

---

## Resolução de Problemas

### Bloco não aparece no jogo
- Verifique erros de sintaxe no JSON
- Confirme que o Pack está carregado
- Verifique se `Categories` está correto

### Textura rosa/ausente
- Confirme caminho da textura
- Verifique se o arquivo PNG existe
- Remova a extensão `.png` do caminho no JSON

### Tradução mostra a chave
- Verifique se o arquivo de tradução existe
- Confirme que a chave de tradução corresponde

---

## Próximos Passos

- **Adicionar Estados** → [05-ESTADOS-BLOCOS.md](./05-ESTADOS-BLOCOS.md)
- **Criar Itens** → [06-CRIANDO-ITENS.md](./06-CRIANDO-ITENS.md)
- **Adicionar Receitas** → [07-RECEITAS.md](./07-RECEITAS.md)
