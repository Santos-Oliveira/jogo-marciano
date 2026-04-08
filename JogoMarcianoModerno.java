import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Random;

public class JogoMarcianoModerno {

    private JFrame frame;
    private CardLayout layout;
    private JPanel telas;

    private int numeroSecreto;
    private int tentativas;
    private int recorde = Integer.MAX_VALUE;
    private final int LIMITE = 10;

    private JLabel lblTentativas;
    private JLabel lblMensagem;
    private JLabel lblRecorde;
    private JTextField campoEntrada;

    public JogoMarcianoModerno() {
        frame = new JFrame("👽 Marciano");
        frame.setSize(520, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        layout = new CardLayout();
        telas = new JPanel(layout);

        telas.add(telaInicial(), "inicio");
        telas.add(telaJogo(), "jogo");

        frame.add(telas);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // 🎨 CORES MODERNAS
    Color fundo = new Color(18, 18, 18);
    Color card = new Color(28, 28, 28);
    Color destaque = new Color(0, 200, 150);
    Color texto = new Color(230, 230, 230);

    // 🔵 Tela inicial
    private JPanel telaInicial() {
        JPanel panel = new JPanel();
        panel.setBackground(fundo);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(40, 20, 40, 20));

        JLabel titulo = new JLabel("👽 MARCIANO");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titulo.setForeground(texto);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel desc = new JLabel("Descubra o número secreto (1-100)");
        desc.setForeground(Color.GRAY);
        desc.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton jogar = criarBotao("JOGAR");

        jogar.addActionListener(e -> {
            iniciarJogo();
            layout.show(telas, "jogo");
        });

        panel.add(Box.createVerticalGlue());
        panel.add(titulo);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(desc);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        panel.add(jogar);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    // 🧩 Tela do jogo
    private JPanel telaJogo() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(fundo);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // 🧾 CARD PRINCIPAL
        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(card);
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        lblRecorde = new JLabel("Recorde: -");
        lblTentativas = new JLabel("Tentativas: 0");

        lblRecorde.setForeground(Color.GRAY);
        lblTentativas.setForeground(Color.GRAY);

        JPanel topo = new JPanel();
        topo.setBackground(card);
        topo.add(lblRecorde);
        topo.add(Box.createHorizontalStrut(20));
        topo.add(lblTentativas);

        lblMensagem = new JLabel("Digite um número");
        lblMensagem.setForeground(texto);
        lblMensagem.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblMensagem.setAlignmentX(Component.CENTER_ALIGNMENT);

        campoEntrada = new JTextField();
        campoEntrada.setMaximumSize(new Dimension(200, 45));
        campoEntrada.setFont(new Font("Segoe UI", Font.BOLD, 20));
        campoEntrada.setHorizontalAlignment(JTextField.CENTER);
        campoEntrada.setBackground(new Color(50, 50, 50));
        campoEntrada.setForeground(Color.WHITE);
        campoEntrada.setCaretColor(Color.WHITE);
        campoEntrada.setBorder(BorderFactory.createLineBorder(destaque, 2));

        JButton tentar = criarBotao("TENTAR");
        tentar.addActionListener(e -> verificar());

        JPanel botoes = new JPanel();
        botoes.setBackground(card);

        JButton reset = criarBotaoPequeno("Reiniciar");
        JButton voltar = criarBotaoPequeno("Voltar");

        reset.addActionListener(e -> iniciarJogo());
        voltar.addActionListener(e -> layout.show(telas, "inicio"));

        botoes.add(reset);
        botoes.add(voltar);

        cardPanel.add(topo);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        cardPanel.add(lblMensagem);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        cardPanel.add(campoEntrada);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        cardPanel.add(tentar);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        cardPanel.add(botoes);

        panel.add(cardPanel, BorderLayout.CENTER);

        return panel;
    }

    // 🔘 BOTÃO PRINCIPAL
    private JButton criarBotao(String textoBtn) {
        JButton btn = new JButton(textoBtn);
        btn.setBackground(destaque);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(200, 45));
        return btn;
    }

    // 🔘 BOTÃO PEQUENO
    private JButton criarBotaoPequeno(String txt) {
        JButton btn = new JButton(txt);
        btn.setBackground(new Color(60, 60, 60));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        return btn;
    }

    private void iniciarJogo() {
        Random rand = new Random();
        numeroSecreto = rand.nextInt(100) + 1;
        tentativas = 0;

        lblTentativas.setText("Tentativas: 0");
        lblMensagem.setText("Novo jogo iniciado!");
        campoEntrada.setText("");

        if (recorde == Integer.MAX_VALUE) {
            lblRecorde.setText("Recorde: -");
        } else {
            lblRecorde.setText("🏆 " + recorde);
        }
    }

    private void verificar() {
        try {
            int n = Integer.parseInt(campoEntrada.getText());
            tentativas++;

            lblTentativas.setText("Tentativas: " + tentativas);

            if (n > numeroSecreto) {
                lblMensagem.setText("📉 Menor");
            } else if (n < numeroSecreto) {
                lblMensagem.setText("📈 Maior");
            } else {
                lblMensagem.setText("🎉 Acertou!");

                if (tentativas < recorde) {
                    recorde = tentativas;
                    lblRecorde.setText("🏆 " + recorde);
                }
            }

            if (tentativas >= LIMITE && n != numeroSecreto) {
                lblMensagem.setText("❌ Fim! Era " + numeroSecreto);
            }

        } catch (Exception e) {
            lblMensagem.setText("Digite um número válido");
        }

        campoEntrada.setText("");
    }

    public static void main(String[] args) {
        new JogoMarcianoModerno();
    }
}