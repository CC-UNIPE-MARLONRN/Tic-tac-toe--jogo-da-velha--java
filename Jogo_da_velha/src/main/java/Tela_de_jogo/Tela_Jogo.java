package Tela_de_jogo;

import Configuracoes.Controle_botoes;
import Configuracoes.Estado_btn;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.net.URL;
import java.security.CodeSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Tela_Jogo extends JFrame {
    private JPanel painel;
    private JButton[] botao;
    private JLabel label;
    private JLabel label_texto;
    private JLabel label_x;
    private JLabel label_o;
    private JLabel label_vs;
    private JLabel label_vez;
    private JLabel Lb_Pontuacao_x;
    private JLabel Lb_Pontuacao_o;
    private JLabel LinhaHorizontal1;
    private JLabel LinhaHorizontal2;
    private JLabel LinhaVertical1;
    private JLabel LinhaVertical2;
    private JButton btn_menu;
    private JButton btn_reiniciar;

    private List<Controle_botoes> listaControle;
    private ActionListener acaoBotoes;

    private static char jogadorAtual = 'X';

    // Estado da série (partida completa)
    private int pontuacao_x = 0;
    private int pontuacao_O = 0;
    private int empates = 0;
    private int tipoPartida = 3; // 3, 5, 7, 9, 51, 101, etc.
    private int vitoriasNecessarias = 2;
    private boolean partidaFinalizada = false;
    private boolean jogoAtivo = true;
    private boolean partidaDecisiva = false; // Sudden Death mode
    private final Object lockPartida = new Object();

    public Tela_Jogo() {
        this(3);
    }

    public Tela_Jogo(int tipoPartida) {
        super("Jogo da Velha - JAVA");
        this.tipoPartida = validarTipoPartida(tipoPartida);
        this.vitoriasNecessarias = (this.tipoPartida + 1) / 2;
        inicializar();
    }

    /**
     * Valida e normaliza o tipo de partida (deve ser ímpar e >= 1)
     */
    private int validarTipoPartida(int tipo) {
        if (tipo < 1) return 3;
        if (tipo % 2 == 0) return tipo + 1; // Se par, torna ímpar
        return tipo;
    }

    private void inicializar() {
        listaControle = new ArrayList<>();

        acaoBotoes = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!jogoAtivo || partidaFinalizada) return;

                JButton botaoClicado = (JButton) e.getSource();

                if (botaoClicado.getText().isEmpty()) {
                    botaoClicado.setText(String.valueOf(jogadorAtual));
                    botaoClicado.setFont(new Font("Arial", Font.BOLD, 19));

                    Controle_botoes controle = encontrarControle(botaoClicado);
                    if (controle == null) return;

                    if (jogadorAtual == 'X') {
                        controle.alterarSelecao(botaoClicado, Estado_btn.SELECIONADO_X);
                    } else {
                        controle.alterarSelecao(botaoClicado, Estado_btn.SELECIONADO_BOLA);
                    }

                    verificarEFinalizarRodada();

                    if (!partidaFinalizada && jogoAtivo) {
                        jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
                        label_vez.setText("Vez do jogador: " + jogadorAtual);
                    }
                }
            }
        };

        botao = new JButton[9];
        painel = new JPanel();
        this.add(painel);
        painel.setLayout(null);
        this.setSize(500, 330);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(Color.BLACK, 1),
                        new LineBorder(Color.GRAY, 8)
                ),
                new LineBorder(Color.BLACK, 1)
        ));
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Linhas do tabuleiro
        criarLinhasTabuleiro();

        // Placar
        criarPlacar();

        // 9 Botões do tabuleiro
        criarBotoesTabuleiro();

        // Botões inferiores
        criarBotoesInferiores();

        atualizarPontuacaoNaTela();
    }

    private void criarLinhasTabuleiro() {
        LinhaHorizontal1 = criarLinha(30, 95, 210, 10);
        LinhaHorizontal2 = criarLinha(30, 165, 210, 10);
        LinhaVertical1 = criarLinha(95, 30, 10, 210);
        LinhaVertical2 = criarLinha(165, 30, 10, 210);

        painel.add(LinhaHorizontal1);
        painel.add(LinhaHorizontal2);
        painel.add(LinhaVertical1);
        painel.add(LinhaVertical2);
    }

    private JLabel criarLinha(int x, int y, int w, int h) {
        JLabel linha = new JLabel();
        linha.setOpaque(true);
        linha.setBackground(Color.GRAY);
        linha.setBounds(x, y, w, h);
        return linha;
    }

    private void criarPlacar() {
        label = new JLabel();
label.setBounds(254, 10, 236, 242);
        label.setBackground(Color.lightGray);
        label.setOpaque(true);

        label_texto = new JLabel("PONTUAÇÃO");
        label_texto.setBounds(305, 20, 150, 40);
        label_texto.setFont(new Font("Arial", Font.BOLD, 18));
        label_texto.setForeground(Color.BLACK);
        label_texto.setHorizontalAlignment(SwingConstants.CENTER);

        label_x = criarLabelPlacar("X", 280, 65);
        label_o = criarLabelPlacar("O", 405, 65);

        label_vs = new JLabel("VS");
        label_vs.setBounds(340, 105, 50, 40);
        label_vs.setFont(new Font("Arial", Font.BOLD, 18));
        label_vs.setHorizontalAlignment(SwingConstants.CENTER);
        label_vs.setForeground(Color.BLACK);

        Lb_Pontuacao_x = criarLabelPontuacao("0", 280, 105);
        Lb_Pontuacao_o = criarLabelPontuacao("0", 405, 105);

        label_vez = new JLabel("Vez do jogador: X ");
        label_vez.setBounds(285, 165, 150, 30);
        label_vez.setFont(new Font("Arial", Font.BOLD, 12));
        label_vez.setHorizontalAlignment(SwingConstants.CENTER);
        label_vez.setForeground(Color.BLACK);

        // Label tipo de partida
        JLabel labelTipoPartida = new JLabel();
        labelTipoPartida.setBounds(285, 190, 150, 30);
        labelTipoPartida.setFont(new Font("Arial", Font.BOLD, 11));
        labelTipoPartida.setHorizontalAlignment(SwingConstants.CENTER);
        labelTipoPartida.setText("Melhor de " + tipoPartida);
        labelTipoPartida.setForeground(Color.DARK_GRAY);
        painel.add(labelTipoPartida);

        painel.add(label_texto);
        painel.add(label_x);
        painel.add(label_o);
        painel.add(label_vs);
        painel.add(Lb_Pontuacao_x);
        painel.add(Lb_Pontuacao_o);
        painel.add(label_vez);
        painel.add(label);
    }

    private JLabel criarLabelPlacar(String texto, int x, int y) {
        JLabel l = new JLabel(texto);
        l.setBounds(x, y, 50, 40);
        l.setFont(new Font("Arial", Font.BOLD, 18));
        l.setHorizontalAlignment(SwingConstants.CENTER);
        l.setForeground(Color.BLACK);
        l.setOpaque(false);
        return l;
    }

    private JLabel criarLabelPontuacao(String texto, int x, int y) {
        JLabel l = new JLabel(texto);
        l.setBounds(x, y, 50, 40);
        l.setFont(new Font("Arial", Font.BOLD, 18));
        l.setHorizontalAlignment(SwingConstants.CENTER);
        l.setForeground(Color.BLACK);
        l.setOpaque(true);
        l.setBackground(Color.WHITE);
        return l;
    }

    private void criarBotoesTabuleiro() {
        for (int i = 0; i < 9; i++) {
            botao[i] = new JButton("");
            botao[i].setBounds(40 + (i % 3) * 70, 40 + (i / 3) * 70, 50, 50);
            botao[i].setBackground(Color.WHITE);
            botao[i].setBorderPainted(false);
            botao[i].setContentAreaFilled(false);
            botao[i].setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            painel.add(botao[i]);
            botao[i].addActionListener(acaoBotoes);

            Controle_botoes controle = new Controle_botoes(Integer.toString(i), new HashMap<>());
            controle.alterarSelecao(botao[i], Estado_btn.NORMAL);
            listaControle.add(controle);
        }
    }

    private void criarBotoesInferiores() {
        // Botão "Reiniciar Jogo" - zera tudo (placar + série)
        btn_reiniciar = new JButton(" ↻ Reiniciar");
        btn_reiniciar.setBounds(257, 255, 110, 35);
        btn_reiniciar.setFont(new Font("verdana", Font.BOLD, 11));
        btn_reiniciar.setForeground(Color.BLACK);
        btn_reiniciar.setBackground(Color.LIGHT_GRAY);
        btn_reiniciar.setFocusPainted(false);
        btn_reiniciar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        btn_reiniciar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn_reiniciar.setHorizontalAlignment(SwingConstants.LEFT);
        btn_reiniciar.setIconTextGap(8);
        btn_reiniciar.addActionListener(e -> reiniciarJogoCompleto());
        painel.add(btn_reiniciar);

        // Botão "Menu"
        btn_menu = new JButton(" ☰ Menu");
        btn_menu.setBounds(375, 255, 110, 35);
        btn_menu.setFont(new Font("verdana", Font.BOLD, 11));
        btn_menu.setForeground(Color.BLACK);
        btn_menu.setBackground(Color.LIGHT_GRAY);
        btn_menu.setFocusPainted(false);
        btn_menu.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        btn_menu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn_menu.setHorizontalAlignment(SwingConstants.LEFT);
        btn_menu.setIconTextGap(8);
        btn_menu.addActionListener(e -> {
            setVisible(false);
            new Tela_Menu(this).setVisible(true);
        });
        painel.add(btn_menu);
    }

    private Controle_botoes encontrarControle(JButton botao) {
        for (Controle_botoes c : listaControle) {
            if (c.getReferencia_botoes().containsKey(botao)) {
                return c;
            }
        }
        return null;
    }

    // ==================== LÓGICA DA SÉRIE (PARTIDA COMPLETA) ====================

    /**
     * Verifica vitória da rodada e atualiza estado da série.
     * Chama finalizarSerie() se condições de encerramento atendidas.
     * Em modo Partida Decisiva (Sudden Death), velha apenas reinicia a rodada.
     */
    private void verificarEFinalizarRodada() {
        synchronized (lockPartida) {
            if (partidaFinalizada) return;

            // 1. Verifica vitória na rodada atual
            char vencedorRodada = verificarVitoriaRodada();

            if (vencedorRodada != ' ') {
                if (vencedorRodada == 'X') {
                    pontuacao_x++;
                } else {
                    pontuacao_O++;
                }
                atualizarPontuacaoNaTela();

                // Em Partida Decisiva, qualquer vitória encerra imediatamente
                if (partidaDecisiva) {
                    finalizarSerie(vencedorRodada);
                    return;
                }

                // 2. Verifica encerramento da série normal
                if (verificarEncerramentoSerie()) {
                    finalizarSerie(vencedorRodada);
                    return;
                }

                // 3. Continua série - próxima rodada
                JOptionPane.showMessageDialog(this,
                    "Jogador " + vencedorRodada + " venceu a rodada!\n\nPlacar da série: X " + pontuacao_x + " x " + pontuacao_O + " O",
                    "Fim de Rodada", JOptionPane.INFORMATION_MESSAGE);
                reiniciarRodada();
                return;
            }

            // 4. Verifica velha (empate)
            if (todosBotoesPreenchidos()) {
                if (partidaDecisiva) {
                    // Em Sudden Death, velha não conta - apenas rejoga a rodada
                    JOptionPane.showMessageDialog(this,
                        "Velha na Partida Decisiva!\n\nNinguém pontuou. Jogando novamente...",
                        "Partida Decisiva - Velha", JOptionPane.INFORMATION_MESSAGE);
                    reiniciarRodada(); // Não incrementa empates, não verifica fim de série
                    return;
                }

                // Série normal: conta empate
                empates++;
                atualizarPontuacaoNaTela();

                if (verificarEncerramentoSerie()) {
                    finalizarSerie('E'); // 'E' = Empate/Velha forçou fim
                    return;
                }

                JOptionPane.showMessageDialog(this,
                    "Velha!\n\nPlacar da série: X " + pontuacao_x + " x " + pontuacao_O + " O\nEmpates: " + empates,
                    "Fim de Rodada", JOptionPane.INFORMATION_MESSAGE);
                reiniciarRodada();
            }
        }
    }

    /**
     * Verifica se há vencedor na rodada atual (tabuleiro).
     * @return 'X', 'O' ou ' ' (sem vencedor)
     */
    private char verificarVitoriaRodada() {
        int[][] combinacoes = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };

        for (int[] c : combinacoes) {
            String t1 = botao[c[0]].getText();
            String t2 = botao[c[1]].getText();
            String t3 = botao[c[2]].getText();

            if (!t1.isEmpty() && t1.equals(t2) && t2.equals(t3)) {
                return t1.charAt(0);
            }
        }
        return ' ';
    }

    /**
     * Calcula partidas restantes na série.
     * R = N - (VX + VO + D)
     */
    private int calcularPartidasRestantes() {
        int jogadasRealizadas = pontuacao_x + pontuacao_O + empates;
        int restantes = tipoPartida - jogadasRealizadas;
        return Math.max(0, restantes); // Segurança: nunca negativo
    }

    /**
     * Verifica se a série deve terminar (qualquer condição).
     */
    private boolean verificarEncerramentoSerie() {
        // Condição 1: Maioria absoluta atingida
        if (pontuacao_x >= vitoriasNecessarias || pontuacao_O >= vitoriasNecessarias) {
            return true;
        }

        // Condição 2: Vantagem matemática insuperável |VX - VO| > R
        int diferenca = Math.abs(pontuacao_x - pontuacao_O);
        int restantes = calcularPartidasRestantes();

        if (diferenca > restantes) {
            return true;
        }

        // Condição 3: Impossibilidade de alcançar V (apenas se houver líder claro)
        // (V - trailing) > R  E  pontuacao_x != pontuacao_O
        int trailing = Math.min(pontuacao_x, pontuacao_O);
        if (pontuacao_x != pontuacao_O && (vitoriasNecessarias - trailing) > restantes) {
            return true;
        }

        // Condição 4: Partidas esgotadas (R = 0)
        if (restantes == 0) {
            return true;
        }

        return false;
    }

    /**
     * Determina o vencedor da série e motivo.
     * Retorna "EMPATE" se placares iguais ao fim da série.
     */
    private String determinarVencedorEMotivo() {
        int diferenca = pontuacao_x - pontuacao_O;
        int restantes = calcularPartidasRestantes();
        String vencedor;
        String motivo;

        if (pontuacao_x >= vitoriasNecessarias) {
            vencedor = "X";
            motivo = "atingiu a maioria absoluta (" + vitoriasNecessarias + " vitórias)";
        } else if (pontuacao_O >= vitoriasNecessarias) {
            vencedor = "O";
            motivo = "atingiu a maioria absoluta (" + vitoriasNecessarias + " vitórias)";
        } else if (Math.abs(diferenca) > restantes) {
            vencedor = (diferenca > 0) ? "X" : "O";
            motivo = "vantagem matemática insuperável (diferença de " + Math.abs(diferenca) +
                     " > " + restantes + " partidas restantes)";
        } else if (pontuacao_x != pontuacao_O && (vitoriasNecessarias - Math.min(pontuacao_x, pontuacao_O)) > restantes) {
            vencedor = (pontuacao_x > pontuacao_O) ? "X" : "O";
            motivo = "adversário não consegue alcançar " + vitoriasNecessarias + " vitórias";
        } else if (restantes == 0) {
            if (pontuacao_x > pontuacao_O) {
                vencedor = "X";
                motivo = "partidas esgotadas - maior pontuação";
            } else if (pontuacao_O > pontuacao_x) {
                vencedor = "O";
                motivo = "partidas esgotadas - maior pontuação";
            } else {
                vencedor = "EMPATE";
                motivo = "partidas esgotadas - placar empatado (" + pontuacao_x + " x " + pontuacao_O + ") com " + empates + " velha(s)";
            }
        } else {
            vencedor = "INDEFINIDO";
            motivo = "continuação normal";
        }

        return vencedor + "|" + motivo;
    }

    /**
     * Finaliza a série e mostra dialog com opções.
     * Se empatou, oferece "Partida Decisiva" (Sudden Death).
     */
    private void finalizarSerie(char ultimaRodada) {
        partidaFinalizada = true;
        jogoAtivo = false;

        String[] resultado = determinarVencedorEMotivo().split("\\|");
        String vencedor = resultado[0];
        String motivo = resultado[1];

        // Se empatou, oferece Partida Decisiva (Sudden Death)
        if ("EMPATE".equals(vencedor)) {
            oferecerPartidaDecisiva(motivo);
            return;
        }

        // Vitória normal
        String mensagem = "SÉRIE FINALIZADA!\n\nJogador " + vencedor + " venceu!\n\nPlacar final: X " + pontuacao_x + " x " + pontuacao_O + " O\nEmpates: " + empates + "\n\nMotivo: " + motivo;

        Object[] opcoes = {"🔄 Jogar Novamente (Mesmo Modo)", "🏠 Voltar ao Menu", "⚙️ Alterar Modo de Partida"};
        int escolha = JOptionPane.showOptionDialog(
            this, mensagem, "Fim de Série - Melhor de " + tipoPartida,
            JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE,
            null, opcoes, opcoes[0]
        );

        processarEscolhaFimSerie(escolha);
    }

    /**
     * Oferece Partida Decisiva (Sudden Death) quando série termina empatada.
     * Repete até haver vencedor.
     */
    private void oferecerPartidaDecisiva(String motivoEmpate) {
        String mensagem = "SÉRIE EMPATADA!\n\nPlacar final: X " + pontuacao_x + " x " + pontuacao_O + " O\nEmpates: " + empates + "\n\nMotivo: " + motivoEmpate +
                          "\n\n⚔️ Deseja jogar uma PARTIDA DECISIVA (Sudden Death) para definir o campeão?";

        Object[] opcoes = {"⚔️ Sim, Partida Decisiva", "🔄 Reiniciar Série Completa", "🏠 Voltar ao Menu", "⚙️ Alterar Modo"};
        int escolha = JOptionPane.showOptionDialog(
            this, mensagem, "Empate - Partida Decisiva?",
            JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE,
            null, opcoes, opcoes[0]
        );

        if (escolha == 0) {
            // Partida Decisiva: zera empates, mantém placar, joga 1 partida
            iniciarPartidaDecisiva();
        } else if (escolha == 1) {
            reiniciarJogoCompleto();
        } else if (escolha == 2) {
            setVisible(false);
            new Tela_Menu(this).setVisible(true);
        } else if (escolha == 3) {
            alterarModoPartida();
        }
    }

    /**
     * Inicia uma Partida Decisiva (Sudden Death).
     * Mantém placar atual, zera empates, joga até ter vencedor (sem empate).
     */
    private void iniciarPartidaDecisiva() {
        // Mantém pontuações, zera apenas empates para a decisiva
        empates = 0;
        partidaFinalizada = false;
        partidaDecisiva = true;
        jogoAtivo = true;
        jogadorAtual = 'X';
        label_vez.setText("⚔️ PARTIDA DECISIVA - Vez do jogador: X ");
        atualizarPontuacaoNaTela();

        // Limpa tabuleiro
        for (JButton b : botao) {
            b.setText("");
        }

        JOptionPane.showMessageDialog(this,
            "⚔️ PARTIDA DECISIVA (Sudden Death)!\n\n" +
            "Placar atual mantido: X " + pontuacao_x + " x " + pontuacao_O + " O\n" +
            "Quem vencer esta rodada leva a série!\n" +
            "Se der velha, joga-se outra até haver vencedor.",
            "Partida Decisiva", JOptionPane.INFORMATION_MESSAGE);
    }

    private void processarEscolhaFimSerie(int escolha) {
        if (escolha == 0) {
            reiniciarJogoCompleto();
        } else if (escolha == 1) {
            setVisible(false);
            new Tela_Menu(this).setVisible(true);
        } else if (escolha == 2) {
            alterarModoPartida();
        }
    }

    /**
     * Mostra dialog para alterar o tipo de partida (melhor de 3, 5, 7, personalizado)
     * e reinicia o jogo com o novo modo.
     */
    private void alterarModoPartida() {
        ImageIcon customIcon = carregarImagem("/Imagens/Logo_java.png", 48, 24);
        int novoTipoPartida = mostrarSelecaoTipoPartida(customIcon);

        if (novoTipoPartida > 0) {
            setVisible(false);
            Tela_Jogo novoJogo = new Tela_Jogo(novoTipoPartida);
            novoJogo.setVisible(true);
        } else {
            // Se cancelou, volta ao menu
            setVisible(false);
            new Tela_Menu(this).setVisible(true);
        }
    }

    /**
     * Mostra a tela de seleção do tipo de partida (melhor de 3, 5, 7 ou personalizado)
     * @return o número de jogos da partida (3, 5, 7, ou valor personalizado), ou -1 se cancelado
     */
    private int mostrarSelecaoTipoPartida(ImageIcon customIcon) {
        Object[] options = {"Melhor de 3", "Melhor de 5", "Melhor de 7", "Personalizado..."};

        int choice = JOptionPane.showOptionDialog(
            this,
            "Escolha o formato da partida:",
            "Tipo de Partida",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            customIcon,
            options,
            options[0]
        );

        switch (choice) {
            case 0: return 3;   // Melhor de 3
            case 1: return 5;   // Melhor de 5
            case 2: return 7;   // Melhor de 7
            case 3: return mostrarPartidaPersonalizada(customIcon); // Personalizado
            default: return -1; // Cancelado
        }
    }

    /**
     * Mostra a tela para partida personalizada
     */
    private int mostrarPartidaPersonalizada(ImageIcon customIcon) {
        JTextField campo = new JTextField("9", 5);
        campo.setHorizontalAlignment(SwingConstants.CENTER);
        campo.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JLabel("Digite o número de jogos (ímpar):"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(campo);

        int result = JOptionPane.showConfirmDialog(
            this,
            panel,
            "Partida Personalizada",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            customIcon
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                int valor = Integer.parseInt(campo.getText().trim());
                if (valor > 0 && valor % 2 == 1) {
                    return valor; // Deve ser ímpar
                } else {
                    JOptionPane.showMessageDialog(this, "O número deve ser ímpar e maior que 0!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return mostrarPartidaPersonalizada(customIcon); // Tenta novamente
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Digite um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return mostrarPartidaPersonalizada(customIcon); // Tenta novamente
            }
        }
        return -1; // Cancelado
    }

    // ==================== MÉTODOS DE REINICIALIZAÇÃO ====================

    /** Reinicia apenas a rodada (tabuleiro), mantém placar da série */
    private void reiniciarRodada() {
        for (JButton b : botao) {
            b.setText("");
        }
        jogadorAtual = 'X';
        label_vez.setText("Vez do jogador: X ");
        jogoAtivo = true;
    }

    /** Reinicia a série COMPLETA (zera placar, empates, tudo) */
    private void reiniciarJogoCompleto() {
        synchronized (lockPartida) {
            for (JButton b : botao) {
                b.setText("");
            }
            jogadorAtual = 'X';
            pontuacao_x = 0;
            pontuacao_O = 0;
            empates = 0;
            partidaFinalizada = false;
            partidaDecisiva = false;
            jogoAtivo = true;
            label_vez.setText("Vez do jogador: X ");
            atualizarPontuacaoNaTela();
        }
    }

    private void atualizarPontuacaoNaTela() {
        Lb_Pontuacao_x.setText(String.valueOf(pontuacao_x));
        Lb_Pontuacao_o.setText(String.valueOf(pontuacao_O));
    }

    private boolean todosBotoesPreenchidos() {
        for (JButton b : botao) {
            if (b.getText().isEmpty()) return false;
        }
        return true;
    }

    // ==================== UTILITÁRIOS ====================

    protected static ImageIcon carregarImagem(String caminho, int largura, int altura) {
        String nomeArquivo = new File(caminho).getName();

        // 1. Classpath
        try {
            URL url = Tela_Jogo.class.getResource(caminho);
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception ignored) {}

        // 2. CodeSource
        try {
            CodeSource codeSource = Tela_Jogo.class.getProtectionDomain().getCodeSource();
            if (codeSource != null) {
                File classDir = new File(codeSource.getLocation().toURI()).getParentFile();
                File imgFile = new File(classDir, "Imagens/" + nomeArquivo);
                if (imgFile.exists()) {
                    ImageIcon icon = new ImageIcon(imgFile.getAbsolutePath());
                    Image img = icon.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
                    return new ImageIcon(img);
                }
                File srcResources = new File(classDir, "../../resources/Imagens/" + nomeArquivo);
                if (srcResources.exists()) {
                    ImageIcon icon = new ImageIcon(srcResources.getAbsolutePath());
                    Image img = icon.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
                    return new ImageIcon(img);
                }
            }
        } catch (Exception ignored) {}

        // 3. Diretório trabalho
        try {
            File file = new File("out/Imagens/" + nomeArquivo);
            if (file.exists()) {
                ImageIcon icon = new ImageIcon(file.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception ignored) {}

        // 4. src/main/resources
        try {
            File file = new File("src/main/resources/Imagens/" + nomeArquivo);
            if (file.exists()) {
                ImageIcon icon = new ImageIcon(file.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception ignored) {}

        return new ImageIcon();
    }

    public void Exibir_tela(boolean visivel) {
        setVisible(visivel);
    }
}