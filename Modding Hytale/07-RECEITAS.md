# 🛠️ Sistema de Receitas

Este guia explica como criar receitas de crafting para seus itens no Hytale.

---

## Estrutura de uma Receita

Receitas ficam em `Server/Item/Recipes/` e definem como itens são criados.

```
MeuPack/
└── Server/
    └── Item/
        └── Recipes/
            └── Minha_Receita.json
```

---

## Receita Básica

### Server/Item/Recipes/Cristal_Refinado.json

```json
{
    "Input": [
        {
            "ItemId": "Cristal_Bruto",
            "Quantity": 4
        }
    ],
    "PrimaryOutput": {
        "ItemId": "Cristal_Refinado",
        "Quantity": 1
    },
    "BenchRequirement": [
        {
            "Id": "Fieldcraft",
            "Type": "Crafting",
            "Categories": ["Materials"]
        }
    ],
    "Seconds": 2
}
```

---

## Campos da Receita

### Input (Entrada)

Define os materiais necessários:

```json
"Input": [
    {
        "ItemId": "Material1",
        "Quantity": 2
    },
    {
        "ItemId": "Material2",
        "Quantity": 3
    }
]
```

| Campo | Descrição | Obrigatório |
|-------|-----------|-------------|
| `ItemId` | ID do item necessário | ✅ Sim |
| `Quantity` | Quantidade necessária | ✅ Sim |

### PrimaryOutput (Saída Principal)

O item resultante da receita:

```json
"PrimaryOutput": {
    "ItemId": "Item_Resultado",
    "Quantity": 1
}
```

### BenchRequirement (Estação de Crafting)

Define onde a receita pode ser feita:

```json
"BenchRequirement": [
    {
        "Id": "Fieldcraft",
        "Type": "Crafting",
        "Categories": ["Tools"]
    }
]
```

| Campo | Descrição |
|-------|-----------|
| `Id` | Identificador da estação |
| `Type` | Tipo de estação |
| `Categories` | Categorias onde aparece |

### Seconds (Tempo)

Tempo em segundos para completar a receita:

```json
"Seconds": 5
```

---

## Estações de Crafting

### Estações Disponíveis

| ID | Nome | Uso |
|----|------|-----|
| `Fieldcraft` | Crafting de Campo | Receitas básicas |
| `Anvil` | Bigorna | Ferramentas e armas |
| `Furnace` | Fornalha | Fundição de metais |
| `Loom` | Tear | Roupas e tecidos |
| `Alchemy` | Alquimia | Poções |
| `Cooking` | Culinária | Comidas |
| `Enchanting` | Encantamento | Encantamentos |

### Categorias Comuns

| Categoria | Tipos de Itens |
|-----------|----------------|
| `Tools` | Picaretas, machados, etc. |
| `Weapons` | Espadas, arcos, etc. |
| `Armor` | Elmos, peitorais, etc. |
| `Materials` | Materiais processados |
| `Consumables` | Poções, comidas |
| `Building` | Blocos e construção |

---

## Exemplos de Receitas

### Receita Simples (Materiais)

```json
{
    "Input": [
        {
            "ItemId": "Soil_Dirt",
            "Quantity": 10
        }
    ],
    "PrimaryOutput": {
        "ItemId": "Brick_Dirt",
        "Quantity": 5
    },
    "BenchRequirement": [
        {
            "Id": "Fieldcraft",
            "Type": "Crafting",
            "Categories": ["Building"]
        }
    ],
    "Seconds": 1
}
```

### Receita com Múltiplos Ingredientes

```json
{
    "Input": [
        {
            "ItemId": "Barra_Ferro",
            "Quantity": 3
        },
        {
            "ItemId": "Madeira_Carvalho",
            "Quantity": 2
        }
    ],
    "PrimaryOutput": {
        "ItemId": "Picareta_Ferro",
        "Quantity": 1
    },
    "BenchRequirement": [
        {
            "Id": "Anvil",
            "Type": "Crafting",
            "Categories": ["Tools"]
        }
    ],
    "Seconds": 10
}
```

### Receita de Fundição

```json
{
    "Input": [
        {
            "ItemId": "Minerio_Ferro",
            "Quantity": 2
        }
    ],
    "PrimaryOutput": {
        "ItemId": "Barra_Ferro",
        "Quantity": 1
    },
    "BenchRequirement": [
        {
            "Id": "Furnace",
            "Type": "Smelting",
            "Categories": ["Materials"]
        }
    ],
    "Seconds": 15,
    "Fuel": {
        "Required": true,
        "Efficiency": 1.0
    }
}
```

### Receita com Requisito de Combustível

```json
"Fuel": {
    "Required": true,
    "Efficiency": 1.0
}
```

| Campo | Descrição |
|-------|-----------|
| `Required` | Se precisa de combustível |
| `Efficiency` | Eficiência do combustível (1.0 = normal) |

---

## Saídas Secundárias

Receitas podem ter produtos secundários:

```json
{
    "Input": [
        {
            "ItemId": "Madeira_Bruta",
            "Quantity": 4
        }
    ],
    "PrimaryOutput": {
        "ItemId": "Tabua_Madeira",
        "Quantity": 4
    },
    "SecondaryOutputs": [
        {
            "ItemId": "Serragem",
            "Quantity": 2,
            "Chance": 0.5
        }
    ],
    "BenchRequirement": [
        {
            "Id": "Fieldcraft",
            "Type": "Crafting",
            "Categories": ["Materials"]
        }
    ],
    "Seconds": 3
}
```

### Campos de SecondaryOutputs

| Campo | Descrição |
|-------|-----------|
| `ItemId` | ID do item secundário |
| `Quantity` | Quantidade |
| `Chance` | Chance de drop (0.0 - 1.0) |

---

## Requisitos Adicionais

### Nível de Habilidade

```json
{
    "SkillRequirement": {
        "SkillId": "Smithing",
        "Level": 10
    }
}
```

### Experiência Concedida

```json
{
    "Experience": {
        "SkillId": "Smithing",
        "Amount": 50
    }
}
```

### Ferramenta Necessária

```json
{
    "ToolRequirement": {
        "Type": "Hammer",
        "Tier": 2
    }
}
```

---

## Receita de Armadura Completa

```json
{
    "Input": [
        {
            "ItemId": "Barra_Ouro",
            "Quantity": 8
        },
        {
            "ItemId": "Couro",
            "Quantity": 4
        }
    ],
    "PrimaryOutput": {
        "ItemId": "Peitoral_Ouro",
        "Quantity": 1
    },
    "BenchRequirement": [
        {
            "Id": "Anvil",
            "Type": "Crafting",
            "Categories": ["Armor"]
        }
    ],
    "Seconds": 30,
    "ToolRequirement": {
        "Type": "Hammer",
        "Tier": 2
    },
    "SkillRequirement": {
        "SkillId": "Smithing",
        "Level": 20
    },
    "Experience": {
        "SkillId": "Smithing",
        "Amount": 200
    }
}
```

---

## Receita de Poção

```json
{
    "Input": [
        {
            "ItemId": "Frasco_Agua",
            "Quantity": 1
        },
        {
            "ItemId": "Erva_Cura",
            "Quantity": 3
        },
        {
            "ItemId": "Cristal_Vermelho",
            "Quantity": 1
        }
    ],
    "PrimaryOutput": {
        "ItemId": "Pocao_Cura",
        "Quantity": 1
    },
    "BenchRequirement": [
        {
            "Id": "Alchemy",
            "Type": "Brewing",
            "Categories": ["Consumables"]
        }
    ],
    "Seconds": 20
}
```

---

## Receita de Encantamento

```json
{
    "Input": [
        {
            "ItemId": "Espada_Ferro",
            "Quantity": 1
        },
        {
            "ItemId": "Essencia_Fogo",
            "Quantity": 5
        }
    ],
    "PrimaryOutput": {
        "ItemId": "Espada_Ferro_Fogo",
        "Quantity": 1
    },
    "BenchRequirement": [
        {
            "Id": "Enchanting",
            "Type": "Enchanting",
            "Categories": ["Weapons"]
        }
    ],
    "Seconds": 60,
    "ConsumeInput": ["Essencia_Fogo"]
}
```

### ConsumeInput

Lista de itens que são consumidos (o item não consumido é modificado):

```json
"ConsumeInput": ["Material_Consumido"]
```

---

## Exemplo do Projeto Template

O template inclui esta receita de exemplo:

### Server/Item/Recipes/Example_Recipe.json

```json
{
    "Input": [
        {
            "ItemId": "Soil_Dirt",
            "Quantity": 10
        }
    ],
    "PrimaryOutput": {
        "ItemId": "Soil_Dirt",
        "Quantity": 1
    },
    "BenchRequirement": [
        {
            "Id": "Fieldcraft",
            "Type": "Crafting",
            "Categories": ["Tools"]
        }
    ],
    "Seconds": 1
}
```

> 💡 Esta é uma receita de demonstração que converte 10 terra em 1 terra.

---

## Nomeação de Arquivos

### Convenção Recomendada

```
NomeDoItemResultado_Recipe.json
```

Exemplos:
- `Espada_Ferro_Recipe.json`
- `Pocao_Cura_Recipe.json`
- `Barra_Ouro_Recipe.json`

### Múltiplas Receitas para Mesmo Item

```
NomeDoItem_Recipe_Variacao.json
```

Exemplos:
- `Barra_Ferro_Recipe_Minerio.json`
- `Barra_Ferro_Recipe_Sucata.json`

---

## Testando Receitas

1. Inicie o servidor com seu Pack
2. Conecte-se ao servidor
3. Dê os materiais a você:
   ```
   /give Cristal_Bruto 64
   ```
4. Acesse a estação de crafting apropriada
5. Localize a receita na categoria correta
6. Crie o item

---

## Resolução de Problemas

### Receita não aparece
- Verifique o JSON por erros de sintaxe
- Confirme que `BenchRequirement` está correto
- Verifique se a categoria existe

### "Materiais insuficientes"
- Confirme que os `ItemId` estão corretos
- Verifique se tem itens no inventário

### Tempo errado
- Verifique o campo `Seconds`

---

## Próximos Passos

- **Plugins Java** → [08-PLUGINS-JAVA.md](./08-PLUGINS-JAVA.md)
- **Comandos** → [09-COMANDOS.md](./09-COMANDOS.md)
