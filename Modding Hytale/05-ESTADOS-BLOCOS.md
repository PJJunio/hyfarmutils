# 🔄 Estados de Blocos e Interações

Este guia explica como criar blocos com múltiplos estados (ligado/desligado, aberto/fechado) e comportamentos interativos.

---

## O Que São Estados de Blocos?

**Estados** permitem que um bloco tenha múltiplas variações que podem mudar durante o jogo. Exemplos:

- 💡 Lâmpada: Ligada/Desligada
- 🚪 Porta: Aberta/Fechada
- 🔴 Botão: Pressionado/Normal
- 📊 Medidor: Vazio/Parcial/Cheio

---

## Estrutura Básica

```json
{
    "TranslationProperties": {
        "Name": "server.Lampada.name"
    },
    "MaxStack": 64,
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Cube",
        "Group": "Light"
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
            "Texture": {
                "FaceTextures": {
                    "All": "Block/Lampada_Off"
                }
            }
        },
        "On": {
            "Texture": {
                "FaceTextures": {
                    "All": "Block/Lampada_On"
                }
            },
            "Flags": {
                "EmitsLight": true,
                "LightLevel": 15
            }
        }
    },
    "DefaultState": "Off"
}
```

---

## Interações (Interactions)

### Tipos de Interação

| Tipo | Descrição | Gatilho |
|------|-----------|---------|
| `Use` | Jogador usa/clica no bloco | Clique direito |
| `Hit` | Jogador ataca o bloco | Clique esquerdo |
| `StepOn` | Jogador pisa no bloco | Movimento |
| `StepOff` | Jogador sai do bloco | Movimento |

### Estrutura de Interação

```json
"Interactions": {
    "Use": {
        "Type": "ChangeState",
        "Changes": {
            "EstadoAtual": "ProximoEstado"
        }
    }
}
```

### Tipos de Ação (Type)

| Tipo | Descrição |
|------|-----------|
| `ChangeState` | Muda o estado do bloco |
| `OpenInventory` | Abre um inventário (baú) |
| `Teleport` | Teleporta o jogador |
| `SpawnEntity` | Spawna uma entidade |
| `PlaySound` | Toca um som |
| `SpawnParticles` | Gera partículas |

---

## Definindo Estados (States)

Cada estado pode ter suas próprias propriedades:

```json
"States": {
    "NomeDoEstado": {
        "Texture": { ... },
        "Model": "...",
        "Flags": { ... },
        "Sounds": { ... },
        "Particles": { ... }
    }
}
```

### Propriedades por Estado

| Propriedade | Descrição |
|-------------|-----------|
| `Texture` | Textura diferente para cada estado |
| `Model` | Modelo 3D diferente |
| `Flags` | Comportamentos específicos (luz, etc.) |
| `Sounds` | Sons ao entrar/sair do estado |
| `Particles` | Partículas específicas do estado |

---

## Exemplo: Lâmpada Ligando/Desligando

### Server/Block/Lampada_Magica.json

```json
{
    "TranslationProperties": {
        "Name": "server.Lampada_Magica.name"
    },
    "MaxStack": 64,
    "Icon": "Icons/ItemsGenerated/Lampada_Magica.png",
    "Categories": ["Blocks.Light Sources"],
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Cube",
        "Group": "Glass",
        "BlockSoundSetId": "Glass"
    },
    "Interactions": {
        "Use": {
            "Type": "ChangeState",
            "Changes": {
                "Off": "On",
                "On": "Off"
            },
            "Hint": "server.Lampada.toggle"
        }
    },
    "States": {
        "Off": {
            "Texture": {
                "FaceTextures": {
                    "All": "Block/Lampada_Off"
                }
            },
            "Sounds": {
                "OnEnter": "Lamp_Off"
            }
        },
        "On": {
            "Texture": {
                "FaceTextures": {
                    "All": "Block/Lampada_On"
                }
            },
            "Flags": {
                "EmitsLight": true,
                "LightLevel": 14
            },
            "Sounds": {
                "OnEnter": "Lamp_On"
            },
            "Particles": {
                "Type": "Glow",
                "Color": "#FFFF00"
            }
        }
    },
    "DefaultState": "Off"
}
```

### Tradução (pt-BR.json)

```json
{
    "server.Lampada_Magica.name": "Lâmpada Mágica",
    "server.Lampada.toggle": "Clique para alternar"
}
```

---

## Exemplo: Múltiplos Estados (Medidor)

Bloco com 4 estados:

```json
{
    "TranslationProperties": {
        "Name": "server.Medidor_Energia.name"
    },
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Cube",
        "Group": "Metal"
    },
    "Interactions": {
        "Use": {
            "Type": "ChangeState",
            "Changes": {
                "Empty": "Low",
                "Low": "Medium",
                "Medium": "Full",
                "Full": "Empty"
            }
        }
    },
    "States": {
        "Empty": {
            "Texture": {
                "FaceTextures": {
                    "All": "Block/Medidor_0"
                }
            }
        },
        "Low": {
            "Texture": {
                "FaceTextures": {
                    "All": "Block/Medidor_25"
                }
            },
            "Flags": {
                "EmitsLight": true,
                "LightLevel": 4
            }
        },
        "Medium": {
            "Texture": {
                "FaceTextures": {
                    "All": "Block/Medidor_50"
                }
            },
            "Flags": {
                "EmitsLight": true,
                "LightLevel": 8
            }
        },
        "Full": {
            "Texture": {
                "FaceTextures": {
                    "All": "Block/Medidor_100"
                }
            },
            "Flags": {
                "EmitsLight": true,
                "LightLevel": 15
            }
        }
    },
    "DefaultState": "Empty"
}
```

---

## Exemplo: Porta com Modelo 3D

Porta que muda de modelo ao abrir:

```json
{
    "TranslationProperties": {
        "Name": "server.Porta_Madeira.name"
    },
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Model",
        "Group": "Wood",
        "BlockSoundSetId": "Wood"
    },
    "Interactions": {
        "Use": {
            "Type": "ChangeState",
            "Changes": {
                "Closed": "Open",
                "Open": "Closed"
            },
            "Hint": "server.Door.open"
        }
    },
    "States": {
        "Closed": {
            "Model": "Model/Block/Door_Closed",
            "Flags": {
                "IsSolid": true
            },
            "Sounds": {
                "OnExit": "Door_Open"
            }
        },
        "Open": {
            "Model": "Model/Block/Door_Open",
            "Flags": {
                "IsSolid": false,
                "IsTransparent": true
            },
            "Sounds": {
                "OnExit": "Door_Close"
            }
        }
    },
    "DefaultState": "Closed"
}
```

---

## Efeitos Avançados

### Partículas por Estado

```json
"States": {
    "Active": {
        "Particles": {
            "Type": "Flame",
            "Count": 5,
            "SpawnRate": 0.5,
            "Color": "#FF4500"
        }
    }
}
```

### Sons ao Entrar/Sair

```json
"States": {
    "Pressurized": {
        "Sounds": {
            "OnEnter": "Pressure_On",
            "OnExit": "Pressure_Off"
        }
    }
}
```

### Animações

```json
"States": {
    "Spinning": {
        "Animation": "Block/Fan_Spin"
    }
}
```

---

## Interações com Itens Específicos

Requer um item específico para interagir:

```json
"Interactions": {
    "Use": {
        "Type": "ChangeState",
        "RequiredItem": "Chave_Mestre",
        "ConsumeItem": true,
        "Changes": {
            "Locked": "Unlocked"
        }
    }
}
```

| Campo | Descrição |
|-------|-----------|
| `RequiredItem` | ID do item necessário |
| `ConsumeItem` | Se deve consumir o item |
| `RequiredItemCount` | Quantidade necessária |

---

## Placas de Pressão (StepOn/StepOff)

Bloco que reage quando pisado:

```json
{
    "TranslationProperties": {
        "Name": "server.Placa_Pressao.name"
    },
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Model",
        "Model": "Model/Block/Pressure_Plate"
    },
    "Interactions": {
        "StepOn": {
            "Type": "ChangeState",
            "Changes": {
                "Up": "Down"
            }
        },
        "StepOff": {
            "Type": "ChangeState",
            "Changes": {
                "Down": "Up"
            }
        }
    },
    "States": {
        "Up": {
            "Model": "Model/Block/Plate_Up",
            "Sounds": {
                "OnExit": "Plate_Press"
            }
        },
        "Down": {
            "Model": "Model/Block/Plate_Down",
            "Sounds": {
                "OnExit": "Plate_Release"
            }
        }
    },
    "DefaultState": "Up"
}
```

---

## Combinando com Eventos (Comportamentos Interativos)

Para comportamentos muito específicos como "um bloco empurra um mob a 6 blocos" ou "spawnar mobs quando escuro", você precisa combinar **Packs** com **Plugins Java**. Veja mais em [11-EXEMPLOS-AVANCADOS.md](./11-EXEMPLOS-AVANCADOS.md).

---

## Dicas Importantes

### Performance
- Limite o número de estados para evitar problemas de performance
- Use partículas com moderação

### Organização
- Nomeie estados de forma clara: `On/Off`, `Open/Closed`, etc.
- Mantenha consistência nos nomes

### Testes
- Teste todos os estados possíveis
- Verifique as transições de ida e volta

---

## Resolução de Problemas

### Estados não mudam
- Verifique se `Interactions` está configurado corretamente
- Confirme que os nomes dos estados correspondem

### Estado inicial errado
- Verifique `DefaultState`

### Texturas/Modelos não atualizam
- Confirme que cada estado tem sua própria definição de textura/modelo
- Reinicie o servidor após mudanças

---

## Próximos Passos

- **Criar Itens** → [06-CRIANDO-ITENS.md](./06-CRIANDO-ITENS.md)
- **Sistema de Eventos** → [10-EVENTOS.md](./10-EVENTOS.md)
- **Exemplos Avançados** → [11-EXEMPLOS-AVANCADOS.md](./11-EXEMPLOS-AVANCADOS.md)
