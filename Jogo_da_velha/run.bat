@echo off
REM ============================================
REM Jogo da Velha - Script de Execução Windows
REM Compila e executa o jogo automaticamente
REM ============================================

set PROJECT_DIR=%~dp0
set SRC_DIR=%PROJECT_DIR%src\main\java
set OUT_DIR=%PROJECT_DIR%out
set RES_DIR=%PROJECT_DIR%src\main\resources
set IMAGES_OUT=%OUT_DIR%\Imagens

echo ========================================
echo  Jogo da Velha - Compilando e Rodando
echo ========================================

REM 1. Limpa build anterior
echo [1/4] Limpando build anterior...
if exist "%OUT_DIR%" rmdir /s /q "%OUT_DIR%"

REM 2. Cria diretórios
echo [2/4] Criando diretorios...
mkdir "%OUT_DIR%" 2>nul
mkdir "%IMAGES_OUT%" 2>nul

REM 3. Copia imagens
echo [3/4] Copiando recursos (imagens)...
copy "%RES_DIR%\Imagens\*" "%IMAGES_OUT%\" >nul 2>&1

REM 4. Compila
echo [4/4] Compilando codigo Java...
cd /d "%PROJECT_DIR%"
javac -d "%OUT_DIR%" -sourcepath "%SRC_DIR%" ^
    "%SRC_DIR%\Executador\Executador.java" ^
    "%SRC_DIR%\Tela_de_jogo\*.java" ^
    "%SRC_DIR%\Configuracoes\*.java"

if errorlevel 1 (
    echo.
    echo ERRO: Falha na compilacao!
    pause
    exit /b 1
)

echo ========================================
echo  Compilacao concluida com sucesso!
echo  Iniciando jogo...
echo ========================================
echo.

REM 5. Executa
java -cp "%OUT_DIR%" Executador.Executador

pause