# 📦 Estrutura de Packs

Packs são a forma mais simples de adicionar conteúdo ao Hytale sem escrever código Java. Este guia explica como organizar e criar seu primeiro Pack.

---

## O Que é um Pack?

Um **Pack** é uma coleção de arquivos que define:
- Blocos, itens e entidades
- Texturas e modelos 3D
- Sons e animações
- Receitas e traduções

> 💡 Packs podem ser usados sozinhos ou combinados com Plugins Java para funcionalidades avançadas.

---

## Criando um Pack

### Passo 1: Criar a Pasta

Crie uma pasta para seu Pack em:
```
%APPDATA%/Hytale/UserData/Packs/MeuPack/
```

### Passo 2: Criar o manifest.json

Na raiz da pasta, crie `manifest.json`:

```json
{
    "Group": "MeuNome",
    "Name": "MeuPack",
    "Version": "1.0.0",
    "Description": "Meu primeiro pack para Hytale!",
    "Authors": [
        {
            "Name": "Seu Nome Aqui"
        }
    ],
    "Website": "www.seusite.com",
    "ServerVersion": "*",
    "Dependencies": {},
    "OptionalDependencies": {},
    "DisabledByDefault": false
}
```

### Campos do Manifest Explicados

| Campo | Descrição | Obrigatório |
|-------|-----------|-------------|
| `Group` | Nome da sua organização/grupo | ✅ Sim |
| `Name` | Nome do Pack | ✅ Sim |
| `Version` | Versão semântica (1.0.0) | ✅ Sim |
| `Description` | Descrição breve do Pack | ✅ Sim |
| `Authors` | Array de informações dos autores | ✅ Sim |
| `Website` | URL do projeto/site | ❌ Opcional |
| `ServerVersion` | Versão do servidor compatível (`*` = todas) | ✅ Sim |
| `Dependencies` | Packs necessários para funcionar | ❌ Opcional |
| `OptionalDependencies` | Packs que melhoram mas não são obrigatórios | ❌ Opcional |
| `DisabledByDefault` | Se o Pack deve carregar automaticamente | ❌ Opcional |

---

## Estrutura de Pastas

```
MeuPack/
├── manifest.json           # Metadados do Pack
├── Common/                 # Assets compartilhados (cliente + servidor)
│   ├── Model/              # Modelos 3D (.bbmodel)
│   │   └── Block/
│   ├── Texture/            # Texturas (.png)
│   │   ├── Block/
│   │   ├── Item/
│   │   └── Icons/
│   ├── Sound/              # Efeitos sonoros (.ogg)
│   └── Animation/          # Animações (.blockyanim)
└── Server/                 # Assets apenas do servidor
    ├── Block/              # Definições de blocos (.json)
    ├── Item/               # Definições de itens (.json)
    │   └── Recipes/        # Receitas de crafting
    ├── Entity/             # Definições de entidades
    ├── Particle/           # Sistemas de partículas
    └── Translation/        # Arquivos de tradução
        └── en-US.json
```

---

## Pasta Common

A pasta `Common/` contém assets que são carregados tanto pelo **cliente** quanto pelo **servidor**.

### Conteúdo Típico

| Pasta | Conteúdo | Extensões |
|-------|----------|-----------|
| `Model/` | Modelos 3D criados no Blockbench | `.bbmodel`, `.json` |
| `Texture/` | Imagens de textura | `.png` |
| `Sound/` | Efeitos sonoros | `.ogg`, `.wav` |
| `Animation/` | Animações de bloco | `.blockyanim` |

### Exemplo: Estrutura de Texturas

```
Common/
└── Texture/
    ├── Block/
    │   ├── MeuBloco_Top.png       # Textura do topo
    │   ├── MeuBloco_Bottom.png    # Textura de baixo
    │   └── MeuBloco_Side.png      # Textura das laterais
    ├── Item/
    │   └── MeuItem.png            # Textura do item
    └── Icons/
        └── ItemsGenerated/
            └── MeuBloco.png       # Ícone no inventário
```

---

## Pasta Server

A pasta `Server/` contém definições de gameplay que só rodam no servidor.

### Estrutura

```
Server/
├── Block/
│   └── MeuBloco.json          # Definição do bloco
├── Item/
│   ├── MeuItem.json           # Definição do item
│   └── Recipes/
│       └── Minha_Receita.json # Receita de crafting
├── Entity/
│   └── MinhaEntidade.json     # Definição de entidade
└── Translation/
    ├── en-US.json             # Inglês
    └── pt-BR.json             # Português
```

---

## Arquivos de Tradução

Crie traduções para seu conteúdo em `Server/Translation/`:

### pt-BR.json
```json
{
    "server.MeuBloco.name": "Meu Bloco Personalizado",
    "server.MeuItem.name": "Meu Item Incrível",
    "server.MeuBloco.description": "Um bloco feito por mim!"
}
```

### en-US.json
```json
{
    "server.MeuBloco.name": "My Custom Block",
    "server.MeuItem.name": "My Amazing Item",
    "server.MeuBloco.description": "A block made by me!"
}
```

### Padrão de Chaves

```
server.<ID_DO_ASSET>.name         # Nome exibido
server.<ID_DO_ASSET>.description  # Descrição
```

---

## Usando o Asset Editor

O Hytale inclui um **Asset Editor** in-game para editar Packs em tempo real.

### Como Acessar

1. Inicie o servidor com seu Pack carregado
2. Conecte-se ao servidor
3. Pressione `F7` para abrir o Asset Editor
4. Navegue até seu Pack na lista

### O Que Você Pode Editar

- ✅ Propriedades de blocos
- ✅ Propriedades de itens
- ✅ Comportamentos
- ✅ Receitas
- ✅ Estados de blocos
- ✅ Interações

> 💡 Mudanças feitas no Asset Editor são salvas automaticamente nos arquivos JSON do seu Pack!

---

## Ativando seu Pack

### Método 1: Pasta de Mods
Copie a pasta do Pack para:
```
%APPDATA%/Hytale/UserData/Mods/
```

### Método 2: Via Plugin
Se estiver desenvolvendo um plugin, coloque assets em:
```
src/main/resources/
├── Common/
└── Server/
```

E configure `gradle.properties`:
```properties
includes_pack=true
```

---

## Exemplo Completo

Aqui está um Pack mínimo funcional:

```
MeuPrimeiroPack/
├── manifest.json
├── Common/
│   └── Texture/
│       └── Block/
│           └── Bloco_Teste.png
└── Server/
    ├── Block/
    │   └── Bloco_Teste.json
    └── Translation/
        └── pt-BR.json
```

### manifest.json
```json
{
    "Group": "Exemplo",
    "Name": "MeuPrimeiroPack",
    "Version": "1.0.0",
    "Description": "Meu primeiro pack de teste!",
    "Authors": [{ "Name": "Eu" }],
    "ServerVersion": "*"
}
```

### Server/Block/Bloco_Teste.json
```json
{
    "TranslationProperties": {
        "Name": "server.Bloco_Teste.name"
    },
    "MaxStack": 100,
    "Categories": ["Blocks.Rocks"],
    "BlockType": {
        "Material": "Solid",
        "DrawType": "Cube",
        "Group": "Stone"
    }
}
```

### Server/Translation/pt-BR.json
```json
{
    "server.Bloco_Teste.name": "Bloco de Teste"
}
```

---

## Próximos Passos

Agora que você entende a estrutura de Packs:

- **Criar Blocos** → [04-CRIANDO-BLOCOS.md](./04-CRIANDO-BLOCOS.md)
- **Criar Itens** → [06-CRIANDO-ITENS.md](./06-CRIANDO-ITENS.md)
- **Adicionar Receitas** → [07-RECEITAS.md](./07-RECEITAS.md)

---

> ⭐ **Dica Pro**: Use o Asset Editor para experimentar e depois copie as mudanças para seus arquivos JSON!
