# 🔧 Solução de Problemas

Guia para resolver problemas comuns no desenvolvimento de mods para Hytale.

---

## Problemas de Configuração

### Gradle Sync Falha

**Sintomas**: IntelliJ mostra erros durante sync, dependências não baixam

**Soluções**:
1. Verifique se Java 25 está instalado: `java --version`
2. Configure o SDK: `File` → `Project Structure` → `Project SDK` → Java 25
3. Invalide caches: `File` → `Invalidate Caches and Restart`
4. Delete a pasta `.gradle` e sincronize novamente

### HytaleServer Run Config Não Aparece

**Soluções**:
1. Abra `Run` → `Edit Configurations...`
2. Procure por **HytaleServer** na lista
3. Se não existir, faça Gradle sync novamente
4. Ou execute via terminal: `./gradlew run`

### Cannot Find HytaleServer.jar

**Causa**: Hytale não está instalado ou caminho incorreto

**Soluções**:
1. Instale/atualize o Hytale via Launcher oficial
2. Verifique o caminho em `gradle.properties`:
   ```properties
   # hytale_home=C:/Users/SeuNome/AppData/Roaming/Hytale
   ```

---

## Problemas de Autenticação

### Cannot Connect to Local Server

**Soluções**:
1. Execute autenticação no console do servidor:
   ```
   auth login device
   ```
2. Siga o URL para autenticar
3. Configure persistência:
   ```
   auth persistence Encrypted
   ```

### Authentication Token Expired

**Solução**: Repita o processo de autenticação

---

## Problemas com Plugins

### Plugin Não Carrega

**Checklist**:
- [ ] `manifest.json` existe e é válido
- [ ] Campo `Main` aponta para classe correta
- [ ] Classe principal estende `JavaPlugin`
- [ ] Construtor recebe `JavaPluginInit`
- [ ] Sem erros de compilação

**Exemplo correto de manifest.json**:
```json
{
    "Main": "com.seunome.plugin.MeuPlugin"
}
```

### Comando Não Funciona

**Checklist**:
- [ ] Registrado em `setup()`: `getCommandRegistry().registerCommand()`
- [ ] Permissão correta: `setPermissionGroup(GameMode.Adventure)`
- [ ] Sintaxe do comando correto: `/nomeComando`

### NullPointerException

**Causas comuns**:
- Acessar jogador que não existe
- Plugin não carregou corretamente
- Objeto não inicializado

**Debug**:
```java
LOGGER.atInfo().log("Player: " + player);
if (player == null) {
    LOGGER.atWarning().log("Player is null!");
    return;
}
```

---

## Problemas com Packs

### Bloco Não Aparece no Jogo

**Checklist**:
- [ ] JSON sem erros de sintaxe
- [ ] Pack está na pasta correta
- [ ] `Categories` existe e é válida
- [ ] ID único (sem conflitos)

**Validar JSON**: Use [jsonlint.com](https://jsonlint.com/)

### Textura Rosa/Ausente

**Causas**:
1. Caminho errado no JSON
2. Arquivo PNG não existe
3. Extensão `.png` incluída no caminho (não deve incluir)

**Correto**:
```json
"Texture": {
    "FaceTextures": {
        "All": "Block/MeuBloco"
    }
}
```

**Errado**:
```json
"Texture": {
    "FaceTextures": {
        "All": "Block/MeuBloco.png"
    }
}
```

### Tradução Mostra a Chave

**Causas**:
1. Arquivo de tradução não existe
2. Chave de tradução não corresponde
3. Idioma incorreto

**Estrutura correta**:
```
Server/Translation/pt-BR.json
Server/Translation/en-US.json
```

---

## Problemas com Estados de Bloco

### Estados Não Mudam

**Checklist**:
- [ ] `Interactions` definido corretamente
- [ ] Nomes dos estados correspondem em `Changes` e `States`
- [ ] `DefaultState` existe

### Modelo/Textura Não Atualiza

**Solução**: Cada estado deve ter sua própria definição
```json
"States": {
    "Off": {
        "Texture": { ... }
    },
    "On": {
        "Texture": { ... }
    }
}
```

---

## Problemas de Performance

### Servidor Lento

**Causas**:
- Muitas tarefas agendadas
- Loops pesados em eventos
- Entidades demais

**Soluções**:
- Use intervalos maiores nas tarefas
- Cache cálculos pesados
- Limite verificações por tick

### Memory Leak

**Prevenção**:
- Limpe listeners ao desativar plugin
- Cancele tarefas agendadas
- Não guarde referências a jogadores offline

---

## Debug Avançado

### Usando Logs

```java
private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

// Níveis de log
LOGGER.atInfo().log("Info normal");
LOGGER.atWarning().log("Aviso");
LOGGER.atSevere().log("Erro crítico");
LOGGER.atFine().log("Debug detalhado");
```

### Breakpoints no IntelliJ

1. Inicie com modo Debug (ícone de bug)
2. Clique na margem para adicionar breakpoint
3. Execute a ação no jogo
4. Inspecione variáveis na IDE

---

## Erros Comuns de JSON

### Vírgula Faltando/Sobrando

**Errado**:
```json
{
    "Nome": "valor"
    "Outro": "valor2"
}
```

**Correto**:
```json
{
    "Nome": "valor",
    "Outro": "valor2"
}
```

### Aspas Erradas

Use apenas aspas duplas `"`, nunca aspas simples `'`.

### Comentários em JSON

JSON **NÃO** suporta comentários. Remova qualquer `//` ou `/* */`.

---

## Onde Buscar Ajuda

1. **Discord**: [Hytale Modding Community](https://discord.gg/gCRv62araB)
2. **Documentação**: [GitBook](https://britakee-studios.gitbook.io/hytale-modding-documentation)
3. **Logs**: Verifique `run/logs/` para erros detalhados

---

## Checklist Geral de Debug

1. [ ] Verificar logs do servidor
2. [ ] Validar sintaxe JSON
3. [ ] Confirmar caminhos de arquivos
4. [ ] Verificar permissões
5. [ ] Reiniciar servidor após mudanças
6. [ ] Testar em ambiente limpo
