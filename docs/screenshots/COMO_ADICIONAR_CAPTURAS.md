# 📸 Como Adicionar Capturas de Tela Reais

Este diretório (`docs/screenshots/`) deve conter as imagens reais do seu jogo rodando. O README.md referencia estes arquivos.

## 📋 Lista de Capturas Necessárias

| Arquivo | Descrição | Sugestão de Nome |
|---------|-----------|------------------|
| `menu_principal.png` | Tela inicial com logo e botões Jogar/Créditos | Menu Principal |
| `selecao_modo.png` | Diálogo "Escolha o tipo de jogo: Jogar com IA / Jogar com amigo" | Seleção de Modo |
| `selecao_dificuldade.png` | Diálogo "Escolha a dificuldade da IA: Fácil / Médio / Difícil" | Seleção Dificuldade |
| `tipo_partida.png` | Diálogo "Escolha o formato da partida: Melhor de 3/5/7/Personalizado" | Tipo de Partida |
| `tela_jogo_pvp.png` | Tabuleiro PvP com placar lateral, indicador de vez, botões | Tela Jogo PvP |
| `tela_jogo_ia.png` | Tabuleiro PvE mostrando dificuldade no placar ("Melhor de 5 | DIFICIL") | Tela Jogo IA |
| `fim_rodada.png` | Dialog "Jogador X venceu a rodada! Placar da série: X 1 x 0 O" | Fim de Rodada |
| `partida_decisiva.png` | Dialog "SÉRIE EMPATADA! Deseja jogar PARTIDA DECISIVA (Sudden Death)?" | Partida Decisiva |
| `fim_serie.png` | Dialog final "SÉRIE FINALIZADA! Jogador X venceu! Motivo: maioria absoluta..." | Fim de Série |
| `creditos.png` | Dialog créditos com nome clicável e imagem GitHub | Créditos |

## 🖥️ Como Capturar (Linux)

```bash
# Opção 1: GNOME Screenshot (padrão Ubuntu/Fedora/GNOME)
gnome-screenshot -a  # Seleciona área
gnome-screenshot -w  # Janela ativa

# Opção 2: Flameshot (recomendado - tem anotações)
flameshot gui

# Opção 3: Spectacle (KDE)
spectacle -r  # Região
spectacle -a  # Janela ativa

# Opção 4: Linha de comando genérica (ImageMagick)
import -window root tela_completa.png
import -frame tela_janela.png
```

## 🪟 Como Capturar (Windows)
- `Win + Shift + S` — Recorte de tela (Snipping Tool)
- `Alt + Print Screen` — Janela ativa para clipboard
- `Win + Print Screen` — Salva em `Imagens/Capturas de tela/`

## 🍎 Como Capturar (macOS)
- `Cmd + Shift + 4` — Seleciona área
- `Cmd + Shift + 4` + `Space` — Janela específica
- `Cmd + Shift + 5` — Barra de ferramentas completa

## 📐 Especificações Recomendadas

| Parâmetro | Valor |
|-----------|-------|
| **Largura** | 800–1200 px (proporção da janela do jogo) |
| **Altura** | Proporcional (janela é 500×330) |
| **Formato** | PNG (sem perdas, transparência se necessário) |
| **DPI** | 72–150 (web) |
| **Nomenclatura** | `snake_case` (ex: `tela_jogo_pvp.png`) |

## ✅ Checklist Pós-Captura

- [ ] Renomeie os arquivos exatamente como na tabela acima
- [ ] Coloque todos em `docs/screenshots/`
- [ ] Verifique se o README.md carrega as imagens (abra no GitHub/GitLab/VS Code preview)
- [ ] Otimize se > 500KB: `pngcrush -brute arquivo.png otimizado.png` ou use TinyPNG online

## 🔗 Referências no README

O README usa caminhos relativos:
```markdown
![Menu Principal](docs/screenshots/menu_principal.png)
```

Isso funciona automaticamente no:
- ✅ GitHub / GitLab / Bitbucket (render nativo)
- ✅ VS Code Markdown Preview
- ✅ MkDocs / GitBook / Docsify
- ⚠️ Pode não funcionar em visualizadores locais simples

---

## 💡 Dica Pro: Capturas Animadas (GIF)

Para mostrar fluxos (ex: jogada → vitória → fim de rodada → nova rodada):

```bash
# Com peek (Linux)
peek --output=demo.gif

# Com gifski (qualidade alta)
gifski --fps 15 --width 800 -o demo.gif frames/*.png
```

Adicione ao README:
```markdown
![Demo do Jogo](docs/screenshots/demo.gif)
```