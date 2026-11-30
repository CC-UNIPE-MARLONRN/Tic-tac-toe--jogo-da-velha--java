#!/bin/bash
# ============================================
# Jogo da Velha - Script de Execução Simples
# Compila e executa o jogo automaticamente
# ============================================

set -e  # Para em caso de erro

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
SRC_DIR="$PROJECT_DIR/src/main/java"
OUT_DIR="$PROJECT_DIR/out"
RES_DIR="$PROJECT_DIR/src/main/resources"
IMAGES_OUT="$OUT_DIR/Imagens"

# Cores para output
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

echo -e "${GREEN}======================================${NC}"
echo -e "${GREEN}  Jogo da Velha - Compilando e Rodando${NC}"
echo -e "${GREEN}======================================${NC}"

# 1. Limpa build anterior
echo -e "${YELLOW}[1/4] Limpando build anterior...${NC}"
rm -rf "$OUT_DIR"

# 2. Cria diretórios
echo -e "${YELLOW}[2/4] Criando diretórios...${NC}"
mkdir -p "$OUT_DIR"
mkdir -p "$IMAGES_OUT"

# 3. Copia imagens
echo -e "${YELLOW}[3/4] Copiando recursos (imagens)...${NC}"
cp "$RES_DIR/Imagens/"* "$IMAGES_OUT/" 2>/dev/null || true

# 4. Compila
echo -e "${YELLOW}[4/4] Compilando código Java...${NC}"
cd "$PROJECT_DIR"
javac -d "$OUT_DIR" -sourcepath "$SRC_DIR" \
    "$SRC_DIR/Executador/Executador.java" \
    "$SRC_DIR/Tela_de_jogo/"*.java \
    "$SRC_DIR/Configuracoes/"*.java

echo -e "${GREEN}======================================${NC}"
echo -e "${GREEN}  Compilação concluída com sucesso!${NC}"
echo -e "${GREEN}  Iniciando jogo...${NC}"
echo -e "${GREEN}======================================${NC}"
echo ""

# 5. Executa
java -cp "$OUT_DIR" Executador.Executador