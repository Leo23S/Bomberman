package bomberman;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JanelaJogo extends JFrame {
    private static final int TAM = 48;
    private static final int LARGURA = Mapa.TAMANHO * TAM;

    private final Mapa mapa = new Mapa();
    private final JLabel[][] celulas = new JLabel[Mapa.TAMANHO][Mapa.TAMANHO];
    private final JLabel status = new JLabel(" ");

    private final ImageIcon iconeJogador = new ImageIcon("imagens/jogador.png");
    private final ImageIcon iconeComum = new ImageIcon("imagens/inimigo_comum.png");
    private final ImageIcon iconeRastreador = new ImageIcon("imagens/inimigo_rastreador.png");
    private final ImageIcon iconeSabotador = new ImageIcon("imagens/inimigo_sabotador.png");
    private final ImageIcon iconeDestrutivel = new ImageIcon("imagens/bloco_destrutivel.png");
    private final ImageIcon iconeIndestrutivel = new ImageIcon("imagens/bloco_indestrutivel.png");

    public JanelaJogo() {
        super("Bomberman");
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        for (int i = 0; i < Mapa.TAMANHO; i++) {
            for (int j = 0; j < Mapa.TAMANHO; j++) {
                JLabel c = new JLabel();
                c.setOpaque(true);
                c.setBackground(new Color(90, 150, 90));
                c.setBounds(j * TAM, i * TAM, TAM, TAM);
                celulas[i][j] = c;
                add(c);
            }
        }

        status.setBounds(10, LARGURA + 5, LARGURA, 30);
        status.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(status);

        criarBotao("Cima", 10, LARGURA + 40, -1, 0);
        criarBotao("Baixo", 110, LARGURA + 40, 1, 0);
        criarBotao("Esquerda", 210, LARGURA + 40, 0, -1);
        criarBotao("Direita", 310, LARGURA + 40, 0, 1);

        setSize(LARGURA + 16, LARGURA + 120);
        setLocationRelativeTo(null);
        setVisible(true);
        atualizarTela();
    }

    private void criarBotao(String texto, int x, int y, final int di, final int dj) {
        JButton botao = new JButton(texto);
        botao.setBounds(x, y, 90, 30);
        botao.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    mapa.moverJogador(di, dj);
                    atualizarTela();
                } catch (MovimentoInvalidoException ex) {
                    status.setText("Movimento bloqueado!");
                }
            }
        });
        add(botao);
    }

    private void atualizarTela() {
        for (int i = 0; i < Mapa.TAMANHO; i++) {
            for (int j = 0; j < Mapa.TAMANHO; j++) {
                Obstaculo o = mapa.getObstaculo(i, j);
                if (o instanceof BlocoIndestrutivel) {
                    celulas[i][j].setIcon(iconeIndestrutivel);
                } else if (o instanceof BlocoDestrutivel) {
                    celulas[i][j].setIcon(iconeDestrutivel);
                } else {
                    celulas[i][j].setIcon(null);
                }
            }
        }

        for (Inimigo in : mapa.getInimigos()) {
            celulas[in.getPosicaoI()][in.getPosicaoJ()].setIcon(iconeDo(in));
        }

        PersonagemPrincipal p = mapa.getJogador();
        celulas[p.getPosicaoI()][p.getPosicaoJ()].setIcon(iconeJogador);

        status.setText("Vidas: " + p.getVidas()
                + "   Bombas: " + p.getQtdBombasSimultaneas()
                + "   Raio: " + p.getRaioExplosao());
    }

    private ImageIcon iconeDo(Inimigo in) {
        if (in instanceof InimigoRastreador) return iconeRastreador;
        if (in instanceof InimigoSabotador) return iconeSabotador;
        return iconeComum;
    }
}
