package Tela_de_jogo;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.security.CodeSource;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Tela_Menu extends JFrame {

    private JPanel menu;
    private JLabel label_logo;
    private JButton btn_jogar;
    private JButton btn_creditos;

    public Tela_Menu(Tela_Jogo jogo) {
        super("Menu");

        //Define o painel da tela menu e adiciona ele a tela
        menu = new JPanel();
        this.add(menu);
        menu.setLayout(null);
        this.setSize(400, 300);
        this.setLocationRelativeTo(null);
        menu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(Color.BLACK, 1),
                        new LineBorder(Color.GRAY, 8)
                ),
                new LineBorder(Color.BLACK, 1)
        ));
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Textos da pagina de menu
        label_logo = new JLabel("Jogo da Velha");
        label_logo.setBounds(100, 20, 200, 50);
        label_logo.setFont(new Font("verdana", Font.BOLD, 20));
        label_logo.setForeground(Color.BLACK);
        label_logo.setHorizontalAlignment(SwingConstants.CENTER);
        menu.add(label_logo);

        // Carrega a imagem do classpath
        ImageIcon newLogoIcon = carregarImagem("/Imagens/Logo_java.png", 100, 56);

        // JLabel da imagem
        JLabel imagelabel = new JLabel();
        imagelabel.setIcon(newLogoIcon);
        imagelabel.setBounds(140, 30, 150, 150); // Define a posição e tamanho do JLabel
        menu.add(imagelabel);

        // Botões da página
        btn_jogar = new JButton("Jogar");
        btn_jogar.setBounds(140, 150, 100, 40);
        btn_jogar.setFont(new Font("verdana", Font.BOLD, 14));
        btn_jogar.setForeground(Color.BLACK);
        menu.add(btn_jogar);

        // ActionListener jogar
        btn_jogar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ImageIcon customIcon = carregarImagem("/Imagens/Logo_java.png", 48, 24);

                // Primeiro escolhe o tipo de jogo
                Object[] options = {"Jogar com a IA", "Jogar com amigo"};

                int choice = JOptionPane.showOptionDialog(
                    null,
                    "Escolha o tipo de jogo:",
                    "Tipo de Jogo",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    customIcon,
                    options,
                    options[0]
                );

                if (choice == JOptionPane.YES_OPTION) {
                    // Escolhe a dificuldade da IA
                    Object[] diffOptions = {"Fácil", "Médio", "Difícil"};
                    int diffChoice = JOptionPane.showOptionDialog(
                        null,
                        "Escolha a dificuldade da IA:",
                        "Dificuldade",
                        JOptionPane.YES_NO_CANCEL_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        customIcon,
                        diffOptions,
                        diffOptions[2] // Default: Difícil
                    );

                    String dificuldade = "DIFICIL";
                    if (diffChoice == 0) dificuldade = "FACIL";
                    else if (diffChoice == 1) dificuldade = "MEDIO";
                    else if (diffChoice == 2) dificuldade = "DIFICIL";
                    else return; // Cancelado

                    // Escolhe o tipo de partida
                    int tipoPartida = mostrarSelecaoTipoPartida(customIcon);
                    if (tipoPartida <= 0) return; // Cancelado

                    setVisible(false);
                    Tela_Contra_IA telaContraIA = new Tela_Contra_IA(dificuldade, tipoPartida);
                    telaContraIA.setVisible(true);

                } else if (choice == JOptionPane.NO_OPTION) {
                    // Escolhe o tipo de partida para jogar com amigo
                    int tipoPartida = mostrarSelecaoTipoPartida(customIcon);
                    if (tipoPartida <= 0) return; // Cancelado

                   setVisible(false);
                   Tela_Jogo telaJogo = new Tela_Jogo(tipoPartida);
                   telaJogo.setVisible(true);
                }
            }
        });


        btn_creditos = new JButton("Créditos");
        btn_creditos.setBounds(140, 200, 100, 40);
        btn_creditos.setFont(new Font("verdana", Font.BOLD, 12));
        btn_creditos.setForeground(Color.BLACK);
        menu.add( btn_creditos);

         // ActionListener créditos
        btn_creditos.addActionListener(new ActionListener() {
            @Override
                public void actionPerformed(ActionEvent e) {
                 JPanel panel = new JPanel();
                 panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

                JLabel namegit = new JLabel("CC-UNIPE-MARLONRN");
                namegit.setAlignmentX(Component.CENTER_ALIGNMENT);
                namegit.setHorizontalAlignment(SwingConstants.CENTER);
                namegit.setFont(new Font("Arial", Font.ITALIC, 20));
                namegit.setForeground(Color.BLACK);
                namegit.setCursor(new Cursor(Cursor.HAND_CURSOR));

                // Adiciona uma ação ao clicar no nome do git para ser enviado a minha página
                namegit.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        if (Desktop.isDesktopSupported()) {
                            try {
                                Desktop.getDesktop().browse(new java.net.URI("https://github.com/CC-UNIPE-MARLONRN"));
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }
                        }
                    }
                });

                panel.add(namegit);

                 ImageIcon githubImage = carregarImagem("/Imagens/github.png", 200, 200);
                 JLabel githubLabel = new JLabel(githubImage);
                 githubLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                 panel.add(githubLabel);

                 // JOptionPane créditos
                 JOptionPane.showMessageDialog(
                     null,
                     panel,
                     "Créditos",
                     JOptionPane.PLAIN_MESSAGE
                 );
             }
         });

        this.setVisible(true);
    }

    /**
     * Mostra a tela de seleção do tipo de partida (melhor de 3, 5, 7 ou personalizado)
     * @return o número de jogos da partida (3, 5, 7, ou valor personalizado), ou -1 se cancelado
     */
    private int mostrarSelecaoTipoPartida(ImageIcon customIcon) {
        Object[] options = {"Melhor de 3", "Melhor de 5", "Melhor de 7", "Personalizado..."};

        int choice = JOptionPane.showOptionDialog(
            null,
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
            null,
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
                    JOptionPane.showMessageDialog(null, "O número deve ser ímpar e maior que 0!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return mostrarPartidaPersonalizada(customIcon); // Tenta novamente
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Digite um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return mostrarPartidaPersonalizada(customIcon); // Tenta novamente
            }
        }
        return -1; // Cancelado
    }

    /**
     * Carrega uma imagem funcionando tanto com Maven quanto com javac/java direto.
     * Estratégias: 1) Classpath 2) CodeSource (diretório das .class) 3) Diretório de trabalho 4) Pasta src/main/resources
     */
    private ImageIcon carregarImagem(String caminho, int largura, int altura) {
        String nomeArquivo = new File(caminho).getName();

        // 1. Classpath (Maven/JAR)
        try {
            URL url = getClass().getResource(caminho);
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception ignored) {}

        // 2. CodeSource - diretório onde estão as .class compiladas
        try {
            CodeSource codeSource = getClass().getProtectionDomain().getCodeSource();
            if (codeSource != null) {
                File classDir = new File(codeSource.getLocation().toURI()).getParentFile();
                File imgFile = new File(classDir, "Imagens/" + nomeArquivo);
                if (imgFile.exists()) {
                    ImageIcon icon = new ImageIcon(imgFile.getAbsolutePath());
                    Image img = icon.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
                    return new ImageIcon(img);
                }
                // Tenta também na pasta resources (para javac direto na pasta src)
                File srcResources = new File(classDir, "../../resources/Imagens/" + nomeArquivo);
                if (srcResources.exists()) {
                    ImageIcon icon = new ImageIcon(srcResources.getAbsolutePath());
                    Image img = icon.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
                    return new ImageIcon(img);
                }
            }
        } catch (Exception ignored) {}

        // 3. Diretório de trabalho atual (out/Imagens/)
        try {
            File file = new File("out/Imagens/" + nomeArquivo);
            if (file.exists()) {
                ImageIcon icon = new ImageIcon(file.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            }
        } catch (Exception ignored) {}

        // 4. Pasta src/main/resources (desenvolvimento)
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
}