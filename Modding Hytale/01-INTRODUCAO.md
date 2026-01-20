# 📖 Introdução ao Modding de Hytale

## O Que é Modding?

**Modding** (abreviação de "modification") é o ato de modificar ou adicionar conteúdo a um jogo. Em Hytale, você pode:

- Criar novos blocos, itens e entidades
- Adicionar comportamentos personalizados
- Desenvolver minigames e modos de jogo
- Modificar a geração de mundo
- Criar texturas e modelos 3D

> 💡 **Citação Oficial**: "Estamos construindo Hytale com modding em seu núcleo. A maioria do que você vê no jogo pode ser alterada, estendida ou removida completamente." - Slikey (Diretor Técnico)

---

## Por Que Fazer Mods para Hytale?

### ✅ Vantagens
- **Sistema Nativo**: Modding foi pensado desde o início do desenvolvimento
- **Asset Editor**: Ferramenta integrada para edição em tempo real
- **Java 25**: Linguagem moderna e bem documentada
- **Comunidade Ativa**: Suporte e recursos compartilhados

### ⚠️ Considerações
- Hytale está em Early Access - APIs podem mudar
- Documentação oficial ainda em desenvolvimento
- Sempre faça backups frequentes

---

## Tipos de Mods

### 1. Packs (Sem Programação)

**Packs** são modificações baseadas em **arquivos JSON** e **assets visuais**. Eles permitem:

| Funcionalidade | Descrição |
|----------------|-----------|
| Blocos | Criar blocos com texturas e propriedades personalizadas |
| Itens | Adicionar novos itens ao jogo |
| Receitas | Definir receitas de crafting |
| Texturas | Substituir ou adicionar texturas |
| Modelos | Criar modelos 3D com Blockbench |
| Sons | Adicionar efeitos sonoros |

**Ideal para**: Artistas, designers, criadores de conteúdo

### 2. Plugins (Programação Java)

**Plugins** são modificações escritas em **Java** que rodam no servidor. Eles permitem:

| Funcionalidade | Descrição |
|----------------|-----------|
| Comandos | Criar comandos como `/spawn`, `/tp` |
| Eventos | Reagir a ações do jogador |
| Lógica | Implementar mecânicas complexas |
| APIs | Integrar com sistemas externos |
| Minigames | Criar modos de jogo completos |

**Ideal para**: Desenvolvedores, programadores

---

## Conceitos Básicos

### Manifest (manifest.json)

Todo mod precisa de um arquivo `manifest.json` que define:

```json
{
    "Group": "MeuNome",
    "Name": "MeuMod",
    "Version": "1.0.0",
    "Description": "Uma descrição do meu mod",
    "Authors": [
        {
            "Name": "Seu Nome"
        }
    ],
    "ServerVersion": "*"
}
```

| Campo | Descrição | Obrigatório |
|-------|-----------|-------------|
| `Group` | Seu nome/organização | ✅ Sim |
| `Name` | Nome do mod | ✅ Sim |
| `Version` | Versão semântica (X.Y.Z) | ✅ Sim |
| `Description` | Descrição breve | ✅ Sim |
| `Authors` | Lista de autores | ✅ Sim |
| `ServerVersion` | Versão compatível (`*` = todas) | ✅ Sim |
| `Main` | Classe principal (só para plugins) | Apenas Plugins |

---

### Estrutura de Pastas

```
MeuMod/
├── manifest.json          # Metadados do mod
├── Common/                # Assets compartilhados (client/server)
│   ├── Model/            # Modelos 3D
│   ├── Texture/          # Texturas
│   └── Sound/            # Sons
└── Server/               # Assets apenas do servidor
    ├── Block/            # Definições de blocos
    ├── Item/             # Definições de itens
    └── Translation/      # Arquivos de tradução
```

---

## Ferramentas Necessárias

### Para Packs (Sem Código)
| Ferramenta | Uso | Link |
|------------|-----|------|
| Hytale Launcher | Rodar o jogo | Incluso na compra |
| Blockbench | Criar modelos 3D | [blockbench.net](https://www.blockbench.net/) |
| Editor de Texto | Editar JSON | VS Code, Notepad++ |
| Editor de Imagem | Criar texturas | GIMP, Photoshop |

### Para Plugins (Java)
| Ferramenta | Uso | Link |
|------------|-----|------|
| Java 25 SDK | Compilar código | [Oracle](https://www.oracle.com/java/) |
| IntelliJ IDEA | IDE principal | [jetbrains.com](https://www.jetbrains.com/idea/) |
| Gradle | Build automation | Incluso no template |
| Git | Controle de versão | [git-scm.com](https://git-scm.com/) |

---

## Fluxo de Trabalho Básico

```
┌─────────────────────────────────────────────────────────┐
│                    CRIANDO UM MOD                       │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  1. PLANEJAR                                           │
│     └─> O que você quer criar?                         │
│                                                         │
│  2. CONFIGURAR                                         │
│     └─> Criar pasta e manifest.json                    │
│                                                         │
│  3. DESENVOLVER                                        │
│     └─> Pack: Criar JSONs e assets                     │
│     └─> Plugin: Escrever código Java                   │
│                                                         │
│  4. TESTAR                                             │
│     └─> Rodar servidor local                           │
│     └─> Conectar com cliente                           │
│                                                         │
│  5. DISTRIBUIR                                         │
│     └─> Empacotar e compartilhar                       │
│                                                         │
└─────────────────────────────────────────────────────────┘
```

---

## Próximos Passos

Agora que você entende os conceitos básicos:

1. **Configure seu ambiente** → [02-CONFIGURACAO-AMBIENTE.md](./02-CONFIGURACAO-AMBIENTE.md)
2. **Crie seu primeiro Pack** → [03-ESTRUTURA-PACKS.md](./03-ESTRUTURA-PACKS.md)
3. **Ou comece com Plugins** → [08-PLUGINS-JAVA.md](./08-PLUGINS-JAVA.md)

---

> ⭐ **Dica Pro**: Comece com Packs (JSON) antes de ir para Plugins (Java). Isso ajuda a entender como o jogo funciona internamente!
