# ⚙️ Configuração do Ambiente de Desenvolvimento

Este guia irá ajudá-lo a configurar tudo que precisa para começar a criar mods para Hytale.

---

## Pré-requisitos

### Obrigatórios
- **Hytale Launcher**: Instalado e atualizado
- **Sistema Operacional**: Windows, macOS ou Linux

### Para Packs (Assets/JSON)
- **Editor de Texto**: VS Code, Notepad++ ou similar
- **Blockbench**: Para criar modelos 3D (opcional)

### Para Plugins (Java)
- **Java 25 SDK**: Necessário para desenvolvimento
- **IntelliJ IDEA**: IDE recomendada (Community ou Ultimate)

---

## Instalação do Java 25

### Windows

1. Acesse [Oracle Java Downloads](https://www.oracle.com/java/technologies/downloads/)
2. Baixe o **JDK 25** para Windows
3. Execute o instalador
4. Adicione ao PATH:
   ```
   JAVA_HOME = C:\Program Files\Java\jdk-25
   PATH += %JAVA_HOME%\bin
   ```

### Verificando a Instalação

Abra o terminal e execute:
```powershell
java --version
```

Saída esperada:
```
java 25.0.x 2025-xx-xx
Java(TM) SE Runtime Environment (build 25.0.x+xx)
Java HotSpot(TM) 64-Bit Server VM (build 25.0.x+xx, mixed mode)
```

---

## Instalação do IntelliJ IDEA

1. Baixe em [jetbrains.com/idea](https://www.jetbrains.com/idea/)
2. Escolha **Community Edition** (gratuita) ou **Ultimate**
3. Execute o instalador
4. Na primeira execução, configure:
   - SDK padrão: Java 25
   - Plugins: Gradle, Git

---

## Configurando o Template de Plugin

### 1. Baixando o Template

Clone ou baixe o template:
```powershell
git clone https://github.com/realBritakee/hytale-template-plugin.git MeuPlugin
cd MeuPlugin
```

Ou baixe como ZIP do GitHub e extraia.

### 2. Configuração ANTES de Abrir na IDE

> ⚠️ **IMPORTANTE**: Configure estes arquivos ANTES de abrir o projeto no IntelliJ para evitar problemas de cache!

#### settings.gradle
```gradle
rootProject.name = 'MeuPlugin'
```

#### gradle.properties
```properties
# Versão do seu plugin
version=1.0.0

# Seu grupo/organização (ex: com.seunome)
maven_group=com.seunome

# Versão do Java
java_version=25

# Incluir assets no plugin
includes_pack=true

# Canal de release (release ou pre-release)
patchline=release

# Carregar mods da pasta do usuário
load_user_mods=false
```

#### manifest.json
```json
{
    "Group": "SeuNome",
    "Name": "MeuPlugin",
    "Version": "1.0.0",
    "Description": "Meu primeiro plugin para Hytale!",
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
    "IncludesAssetPack": true
}
```

### 3. Importando no IntelliJ

1. Abra IntelliJ IDEA
2. Clique em **Open**
3. Navegue até a pasta do template
4. Clique **OK**
5. Aguarde o Gradle sync completar

### 4. Verificando a Configuração

Após o sync:
- ✅ Pasta `run/` criada automaticamente
- ✅ Run configuration **HytaleServer** disponível
- ✅ Dependências baixadas

---

## Autenticação do Servidor de Teste

Você **DEVE** autenticar seu servidor local para conectar:

### Primeira Autenticação

1. Execute a configuração **HytaleServer** no IntelliJ (clique no botão Play ▶️).
2. Aguarde o servidor iniciar e os logs pararem de rolar rapidamente.
3. Na aba **Run** do IntelliJ (onde aparecem os logs do servidor), clique na área de texto e digite:
   ```
   auth login device
   ```
   > ⚠️ **Atenção**: Este comando deve ser digitado **dentro da IDE**, na aba de execução do servidor, e **NÃO** no terminal do Windows/PowerShell.

4. Siga o URL exibido para fazer login com sua conta Hytale.
5. Após verificado, execute (novamente na aba Run):
   ```
   auth persistence Encrypted
   ```

### Autenticação por Código (Alternativa)

Adicione ao seu plugin:
```java
@Override
protected void setup() {
    // Autenticação automática
    AuthService auth = getServer().getAuthService();
    auth.loginWithDevice();
}
```

---

## Estrutura do Projeto

```
MeuPlugin/
├── build.gradle              # Configuração de build
├── gradle.properties         # Propriedades do projeto
├── settings.gradle           # Nome do projeto
├── run/                      # Pasta de execução do servidor
│   └── logs/                # Logs do servidor
└── src/
    └── main/
        ├── java/             # Código Java
        │   └── com/
        │       └── seunome/
        │           └── plugin/
        │               ├── MeuPlugin.java
        │               └── MeuComando.java
        └── resources/        # Assets e manifest
            ├── manifest.json
            ├── Common/       # Assets visuais
            └── Server/       # Assets do servidor
                └── Item/
                    └── Recipes/
```

---

## Rodando o Servidor

### Via IntelliJ (Recomendado)

1. Localize **HytaleServer** no dropdown de configurações (canto superior direito)
2. Clique no **botão Play** (▶️) para rodar
3. Ou clique no **ícone de Bug** (🐛) para debug com breakpoints

### Via Terminal

```powershell
./gradlew run
```

---

## Conectando ao Servidor

1. Abra o cliente Hytale
2. Vá em **Multiplayer**
3. Conecte a **Local Server** (`127.0.0.1`)
4. Digite `/test` no chat para verificar se o plugin está funcionando

---

## Compilando o Plugin

### Gerando o JAR

1. No IntelliJ, abra a aba **Gradle** (lado direito)
2. Navegue: `Tasks` → `build` → `build`
3. O JAR será gerado em:
   ```
   build/libs/MeuPlugin-1.0.0.jar
   ```

### Instalando Manualmente

Copie o JAR para:
```
%APPDATA%/Hytale/UserData/Mods/
```

---

## Configuração do VS Code (Alternativa)

Se preferir usar VS Code ao invés do IntelliJ:

1. Instale a extensão **Extension Pack for Java**
2. No projeto, execute:
   ```powershell
   ./gradlew generateVSCodeLaunch
   ```
3. Isso criará `.vscode/launch.json`
4. Use **Run and Debug** (Ctrl+Shift+D) para rodar

---

## Resolução de Problemas

### Gradle Sync Falha
- Verifique se Java 25 está instalado
- Configure o SDK: `File` → `Project Structure` → `Project SDK`

### Run Config Não Aparece
- Abra `Edit Configurations...` e procure **HytaleServer**

### Plugin Não Carrega
- Verifique erros de sintaxe no `manifest.json`
- Confirme que o campo `Main` aponta para a classe correta

### Não Consegue Conectar
- Execute os comandos `auth` no console do servidor
- Verifique se o servidor está rodando (porta 25565)

### Breakpoints Não Funcionam
- Use o modo **Debug** (ícone de bug) ao invés de Run

---

## Próximos Passos

Ambiente configurado! Agora escolha seu caminho:

- **Criar Packs (Assets)** → [03-ESTRUTURA-PACKS.md](./03-ESTRUTURA-PACKS.md)
- **Desenvolver Plugins** → [08-PLUGINS-JAVA.md](./08-PLUGINS-JAVA.md)

---

> 💡 **Dica**: Faça backup do seu projeto regularmente usando Git!
