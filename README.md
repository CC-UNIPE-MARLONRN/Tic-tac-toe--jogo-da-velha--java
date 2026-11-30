<div align="center">

# 🎮 Jogo da Velha Moderno — Tic-Tac-Toe Java

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9+-C71A36?logo=apache-maven&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green.svg)
![Version](https://img.shields.io/badge/Version-2.0.0-blue.svg)
![Platform](https://img.shields.io/badge/Platform-Desktop-lightgrey.svg)

**Um Jogo da Velha moderno, elegante e completo em Java Swing com IA Minimax, sistema de séries (melhor de N), Partida Decisiva (Sudden Death) e interface polida.**

[🎯 Funcionalidades](#-funcionalidades) • [🕹️ Modos de Jogo](#️-modos-de-jogo) • [🤖 Inteligência Artificial](#-inteligência-artificial) • [📸 Capturas de Tela](#-capturas-de-tela) • [🚀 Como Executar](#-como-executar) • [📖 Regras](#-regras-do-jogo) • [🏗️ Arquitetura](#️-arquitetura) • [🤝 Contribuir](#-contribuir)

---

</div>

---

## ✨ Funcionalidades Principais

| Funcionalidade | Descrição |
|----------------|-----------|
| 🎮 **Dois Modos de Jogo** | Jogador vs Jogador (local) ou Jogador vs IA |
| 🤖 **IA com Minimax** | 3 níveis: Fácil (70% aleatório), Médio (bloqueio + Minimax profundidade 3), Difícil (Minimax completo + alpha-beta) |
| 🏆 **Sistema de Séries** | Melhor de 3, 5, 7 ou **Personalizado** (qualquer número ímpar) |
| ⚔️ **Partida Decisiva (Sudden Death)** | Empate na série? Jogue uma partida final — quem vencer leva! Velha apenas rejoga a rodada |
| 🧠 **Encerramento Inteligente** | Detecção matemática de vitória antecipada (vantagem insuperável, impossibilidade de alcance, partidas esgotadas) |
| 🎨 **UI Moderna Swing** | Interface limpa, responsiva, com placar em tempo real, indicador de vez, bordas estilizadas |
| 🔄 **Controles Completos** | Reiniciar rodada, reiniciar série completa, voltar ao menu, alterar modo/dificuldade mid-game |
| 📦 **Maven + Java 21** | Build profissional, JAR executável, preview features habilitadas |
| 🖼️ **Carregamento Robusto de Imagens** | Classpath → CodeSource → working dir → src/main/resources (funciona no IDE, JAR, linha de comando) |

---

## 🕹️ Modos de Jogo

### 1️⃣ **Jogador vs Jogador (Local)**
- Dois jogadores humanos no mesmo computador
- Alternância automática de turnos (X começa)
- Sistema completo de séries com placar persistente
- Partida Decisiva disponível em caso de empate na série

### 2️⃣ **Jogador vs IA**
- Você joga como **X** (sempre começa)
- IA joga como **O** com 3 níveis de dificuldade:
  - 🟢 **Fácil** — 70% jogadas aleatórias, 30% "inteligentes" (centro → cantos → aleatório)
  - 🟡 **Médio** — Bloqueia vitórias do jogador, tenta vencer, pega centro/cantos, Minimax profundidade 3
  - 🔴 **Difícil** — **Minimax completo com alpha-beta pruning** (profundidade 9 = jogo perfeito), heurística de avaliação de tabuleiro
- Mesmo sistema de séries e Partida Decisiva do modo PvP

---

## 🤖 Inteligência Artificial — Minimax com Alpha-Beta

A IA no modo **Difícil** implementa o algoritmo **Minimax com poda Alpha-Beta**:

```java
// Profundidade máxima = 9 (tabuleiro 3x3 = jogo resolvido completamente)
// Avaliação: +10 - profundidade (vitória IA), -10 + profundidade (vitória jogador), 0 (velha)
// Heurística: quadrado de sequências parciais (ex: 2 em linha = 40 pts)
```

| Nível | Estratégia | Profundidade Minimax | Vencível? |
|-------|------------|----------------------|-----------|
| **Fácil** | 70% aleatório, 30% guloso (centro→cantos) | — | ✅ Sim |
| **Médio** | Vitória imediata → Bloqueio → Centro → Cantos → Minimax(3) | 3 | ⚠️ Difícil |
| **Difícil** | Vitória imediata → Bloqueio → **Minimax(9) + Alpha-Beta** | 9 (completa) | ❌ **Impossível** (melhor = empate) |

> **Curiosidade**: No nível Difícil, a IA joga **perfeitamente**. O melhor resultado possível para o jogador é **empatar** — a menos que a IA cometa um "erro" (o que não acontece com Minimax completo).

---

## 📸 Capturas de Tela

<div align="center">

### 🏠 Tela Inicial — Menu Principal
![Menu Principal](docs/screenshots/menu_principal.png)
*Menu principal com logo, botões "Jogar" e "Créditos" (link para GitHub)*

---

### 🎮 Seleção de Modo de Jogo
![Seleção de Modo](docs/screenshots/selecao_modo.png)
*Escolha entre "Jogar com IA" ou "Jogar com amigo"*

---

### 🤖 Seleção de Dificuldade (Modo IA)
![Seleção Dificuldade](docs/screenshots/selecao_dificuldade.png)
*Três níveis: Fácil, Médio, Difícil (padrão)*

---

### ⚙️ Seleção do Tipo de Partida
![Tipo de Partida](docs/screenshots/tipo_partida.png)
*Melhor de 3, 5, 7 ou Personalizado (número ímpar)*

---

### 🎯 Tela de Jogo — Jogador vs Jogador
![Tela Jogo PvP](docs/screenshots/tela_jogo_pvp.png)
*Tabuleiro 3x3, placar lateral (X vs O), indicador de vez, tipo de partida, botões Reiniciar/Menu*

---

### 🤖 Tela de Jogo — Jogador vs IA
![Tela Jogo IA](docs/screenshots/tela_jogo_pvp.png)
*Interface similar ao PvP — no modo IA o placar exibe a dificuldade (ex: "Melhor de 5 | DIFICIL")*

---

### 🏆 Fim de Rodada
![Fim de Rodada](docs/screenshots/fim_rodada.png)
*Mostra vencedor da rodada + placar acumulado da série*  
⚠️ *Placeholder — capture uma rodada finalizada para substituir*

---

### ⚔️ Partida Decisiva (Sudden Death)
![Partida Decisiva](docs/screenshots/partida_decisiva.png)
*Oferecida quando a série empata — mantém placar, zera empates, joga até haver vencedor*  
⚠️ *Placeholder — capture o dialog de sudden death para substituir*

---

### 🏁 Fim de Série
![Fim de Série](docs/screenshots/fim_serie.png)
*Vencedor final, placar completo, motivo (maioria absoluta, vantagem matemática, partidas esgotadas), opções de continuar*  
⚠️ *Placeholder — capture o dialog de fim de série para substituir*

---

### 👤 Créditos
![Créditos](docs/screenshots/creditos.png)
*Link clicável para o GitHub do autor (CC-UNIPE-MARLONRN)*

</div>

> **Legenda**: ✅ = Captura real adicionada | ⚠️ = Placeholder (ainda não capturado)
> - ✅ **menu_principal.png**, **selecao_modo.png**, **selecao_dificuldade.png**, **tipo_partida.png**, **tela_jogo_pvp.png**, **creditos.png**
> - ⚠️ **fim_rodada.png**, **partida_decisiva.png**, **fim_serie.png** — *adicione futuramente se desejar*

---

## 🚀 Como Executar

### Pré-requisitos
- **Java 21+** (recomendado: Eclipse Temurin, Azul Zulu, ou Oracle JDK)
- **Maven 3.9+** (ou use o wrapper se disponível)

### Opção 1: Maven (Recomendado)
```bash
# Clone o repositório
git clone https://github.com/CC-UNIPE-MARLONRN/Tic-tac-toe--jogo-da-velha--java.git
cd Tic-tac-toe--jogo-da-velha--java/Jogo_da_velha

# Compile e execute
mvn clean compile exec:java
```

### Opção 2: JAR Executável
```bash
# Gera o JAR (em target/)
mvn clean package

# Executa
java -jar target/Jogo_da_velha-2.0.0.jar
```

### Opção 3: IDE (IntelliJ IDEA / Eclipse / VS Code)
1. Abra a pasta `Jogo_da_velha` como projeto Maven
2. Aguarde importação das dependências
3. Execute a classe `Executador.Principal` (ou `Executador.Executador` se for o entry point atual)

> ⚠️ **Nota**: O `pom.xml` define `Executador.Principal` como main class, mas o código atual usa `Executador.Executador` que instancia `Tela_Menu` → `Tela_Jogo`. Verifique qual está correto no seu build.

### Opção 4: Linha de Comando Pura (sem Maven)
```bash
# Compila
javac --enable-preview -d out $(find src/main/java -name "*.java")

# Copia recursos
mkdir -p out/Imagens
cp src/main/resources/Imagens/* out/Imagens/

# Executa
java --enable-preview -cp out Executador.Executador
```

---

## 📖 Regras do Jogo

### Regras Básicas do Jogo da Velha
1. **Tabuleiro**: Grade 3×3 (9 casas)
2. **Jogadores**: **X** (sempre começa) e **O**
3. **Objetivo**: Alinhar 3 símbolos iguais na horizontal, vertical ou diagonal
4. **Velha (Empate)**: Todas as 9 casas preenchidas sem vencedor

### Sistema de Séries (Melhor de N)
| Partidas (N) | Vitórias Necessárias | Exemplo |
|--------------|---------------------|---------|
| 3 (padrão)   | 2                   | 2×0, 2×1 |
| 5            | 3                   | 3×0, 3×1, 3×2 |
| 7            | 4                   | 4×0, 4×1, 4×2, 4×3 |
| Personalizado (ímpar) | (N+1)/2 | Ex: 9 → 5 vitórias |

### Encerramento Antecipado da Série
A série termina **antes** de jogar todas as N partidas se:
1. **Maioria Absoluta**: Um jogador atinge as vitórias necessárias
2. **Vantagem Insuperável**: Diferença de vitórias > partidas restantes
3. **Impossibilidade de Alcançar**: O perdedor não consegue mais atingir o número de vitórias necessário
4. **Partidas Esgotadas**: Todas as N partidas foram jogadas

### Partida Decisiva (Sudden Death) ⚔️
- **Quando**: Série termina empatada (ex: 2×2 em melhor de 5 com 1 velha)
- **Como funciona**:
  - Placar atual **mantido** (ex: X 2 × 2 O)
  - Empates **zerados** para a decisiva
  - Joga-se **uma partida** — quem vencer leva a série
  - Se der **velha**: apenas rejoga a rodada (não conta empate, não acaba a série)
  - Repete até haver vencedor

---

## 🏗️ Arquitetura do Projeto

```
Jogo_da_velha/
├── pom.xml                          # Maven config (Java 21, exec plugin, JAR)
├── src/
│   └── main/
│       ├── java/
│       │   ├── Executador/
│       │   │   └── Executador.java          # Entry point → Tela_Menu
│       │   ├── Configuracoes/
│       │   │   ├── Controle_botoes.java     # Estado visual dos botões (Map<JButton, Estado>)
│       │   │   └── Estado_btn.java          # Enum: NORMAL, SELECIONADO_X, SELECIONADO_BOLA, COLUNA_ENCONTRADA
│       │   └── Tela_de_jogo/
│       │       ├── Tela_Menu.java           # Menu principal + fluxo de seleção (modo → dificuldade → tipo partida)
│       │       ├── Tela_Jogo.java           # PvP: tabuleiro, série, sudden death, IA nenhuma
│       │       ├── Tela_Contra_IA.java      # PvE: herda lógica de série + IA Minimax (3 níveis)
│       │       └── Tela_principal.java      # Legado: versão simples (sem série, sem menu)
│       └── resources/
│           └── Imagens/
│               ├── Logo_java.png            # Logo do menu e diálogos
│               └── github.png               # Imagem dos créditos
└── target/                                # Build output (classes, JAR)
```

### Fluxo Principal
```
Executador.main()
    → new Tela_Jogo()           # Instância base (PvP)
    → new Tela_Menu(jogo)       # Menu visível
        → [Usuário clica "Jogar"]
        → JOptionPane: "Jogar com IA" vs "Jogar com amigo"
            → Se IA: JOptionPane dificuldade (Fácil/Médio/Difícil)
            → JOptionPane tipo partida (3/5/7/Personalizado)
            → Se IA: new Tela_Contra_IA(dificuldade, tipoPartida).setVisible(true)
            → Se PvP: new Tela_Jogo(tipoPartida).setVisible(true)
```

### Classes Principais

| Classe | Responsabilidade |
|--------|------------------|
| `Tela_Menu` | Orquestra seleção de modo/dificuldade/tipo, carrega imagens, link GitHub |
| `Tela_Jogo` | Lógica completa PvP: tabuleiro, série, sudden death, encerramento inteligente |
| `Tela_Contra_IA` | Estende lógica de série + **IA Minimax** (3 níveis), Timer para jogada da IA |
| `Controle_botoes` | Mapeia `JButton → Estado_btn`, controla `enabled/disabled` visual |
| `Estado_btn` | Enum de estados visuais dos botões |

---

## 🎯 Destaques Técnicos

### 1. Encerramento Inteligente da Série
```java
// Condição 2: Vantagem matemática insuperável |VX - VO| > R
int diferenca = Math.abs(pontuacao_x - pontuacao_O);
int restantes = tipoPartida - (pontuacao_x + pontuacao_O + empates);
if (diferenca > restantes) return true;  // Série decidida antecipadamente

// Condição 3: Impossibilidade de alcançar V
int trailing = Math.min(pontuacao_x, pontuacao_O);
if (pontuacao_x != pontuacao_O && (vitoriasNecessarias - trailing) > restantes) return true;
```

### 2. Minimax com Alpha-Beta (IA Difícil)
```java
private MinimaxResultado minimax(int profundidade, boolean isMaximizando, 
                                  int maxProfundidade, int alpha, int beta) {
    // Podas: beta <= alpha → break
    // Avaliação terminal: ±10 ∓ profundidade (vitórias rápidas > lentas)
    // Heurística: soma de (count² × 10) para sequências parciais
}
```

### 3. Carregamento de Imagens Multi-Estratégia
Funciona em **qualquer ambiente**:
1. `Class.getResource()` — JAR/Maven classpath
2. `CodeSource` — pasta das `.class` compiladas
3. `out/Imagens/` — build manual (IntelliJ/Eclipse out)
4. `src/main/resources/Imagens/` — desenvolvimento direto

### 4. Thread-Safe para Série
```java
private final Object lockPartida = new Object();
synchronized (lockPartida) { ... }  // Protege pontuação, estado, verificações
```

---

## 📋 Changelog — Versão 2.0.0

### ✨ Adicionado
- **Sistema de Séries** (Melhor de 3/5/7/Personalizado)
- **Partida Decisiva (Sudden Death)** para desempate
- **IA Minimax completa** com 3 níveis de dificuldade
- **Encerramento antecipado inteligente** (4 condições)
- **Menu interativo** com seleção de modo/dificuldade/tipo
- **Créditos com link clicável** para GitHub
- **Carregamento robusto de imagens** (4 estratégias fallback)
- **Java 21 + Maven** com preview features
- **Thread safety** com locks finos

### 🔧 Melhorado
- UI modernizada: bordas compostas, fontes consistentes, cursor hand
- Placar em tempo real com tipo de partida e dificuldade
- Diálogos informativos com emojis e formatação clara
- Reinicialização granular: rodada vs série completa
- Validação de entrada (personalizado deve ser ímpar > 0)

### 🐛 Corrigido
- Bug de empate não contado corretamente na série
- Race condition em verificação de fim de série
- Carregamento de imagens falhando em JAR
- Main class inconsistente no pom.xml

---

## 🛠️ Desenvolvimento

### Estrutura de Branches
- `main` — Versão estável (releases)
- `develop` — Desenvolvimento contínuo
- `feature/*` — Novas funcionalidades
- `fix/*` — Correções de bugs

### Padrões de Código
- **Java 21** (records, pattern matching, text blocks disponíveis)
- **Naming**: PascalCase classes, camelCase métodos/variáveis, UPPER_SNAKE_CASE constantes
- **Comentários**: Javadoc em públicos, explicação de algoritmos complexos
- **Imports**: Organizados (java.*, javax.*, project.*)

### Build & Test
```bash
# Compilar
mvn clean compile

# Testar (quando houver testes)
mvn test

# Empacotar
mvn package

# Verificar dependências
mvn dependency:analyze
```

---

## 🤝 Contribuir

Contribuições são bem-vindas! Siga estes passos:

1. **Fork** o repositório
2. Crie uma branch: `git checkout -b feature/minha-feature`
3. Commit suas mudanças: `git commit -m 'feat: adiciona minha feature'`
4. Push: `git push origin feature/minha-feature`
5. Abra um **Pull Request**

### Ideias para Contribuição
- [ ] Testes unitários (JUnit 5) para lógica de vitória, Minimax, série
- [ ] Temas visuais (Dark/Light mode)
- [ ] Sons (click, vitória, derrota)
- [ ] Animação de linha vencedora
- [ ] Histórico de partidas (persistência local)
- [ ] Multiplayer online (WebSocket/RMI)
- [ ] IA adaptativa (aprende com erros do jogador)
- [ ] Tabuleiros maiores (4×4, 5×5) com regra de 4 em linha

---

## 📄 Licença

Este projeto está licenciado sob a **Licença MIT** — veja o arquivo [LICENSE](LICENSE) para detalhes.

---

## 👨‍💻 Autor

**Marlon Rodrigues**  
🎓 Estudante — UNIPE  
🔗 [GitHub: @CC-UNIPE-MARLONRN](https://github.com/CC-UNIPE-MARLONRN)  
💼 [LinkedIn: Marlon Rufino do Nascimento](https://www.linkedin.com/in/marlon-rufino-do-nascimento-15908432b/)

---

## ⭐ Apoie o Projeto

Se este projeto te ajudou ou você gostou, **deixe uma ⭐ no GitHub**!

[![GitHub Stars](https://img.shields.io/github/stars/CC-UNIPE-MARLONRN/Tic-tac-toe--jogo-da-velha--java?style=social)](https://github.com/CC-UNIPE-MARLONRN/Tic-tac-toe--jogo-da-velha--java/stargazers)
[![GitHub Forks](https://img.shields.io/github/forks/CC-UNIPE-MARLONRN/Tic-tac-toe--jogo-da-velha--java?style=social)](https://github.com/CC-UNIPE-MARLONRN/Tic-tac-toe--jogo-da-velha--java/network/members)
[![GitHub Issues](https://img.shields.io/github/issues/CC-UNIPE-MARLONRN/Tic-tac-toe--jogo-da-velha--java)](https://github.com/CC-UNIPE-MARLONRN/Tic-tac-toe--jogo-da-velha--java/issues)

---

<div align="center">

**Feito com ☕ e 💻 por Marlon Rodrigues**

*Jogo da Velha Moderno — Porque o clássico merece uma versão 2.0*

</div>