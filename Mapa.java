package bomberman;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Mapa {
    public static final int TAMANHO = 20;
    private static final int PERCENTUAL_DESTRUTIVEIS = 40; // % das células livres que viram caixotes
    private static final int DISTANCIA_MINIMA_INIMIGO = 6;

    private final Obstaculo[][] obstaculos = new Obstaculo[TAMANHO][TAMANHO];
    private final List<Inimigo> inimigos = new ArrayList<>();
    private final PersonagemPrincipal jogador = new PersonagemPrincipal(1, 1);
    private final Random random = new Random();

    public Mapa() {
        gerarObstaculos();
        gerarInimigos();
    }

    private void gerarObstaculos() {
        for (int i = 0; i < TAMANHO; i++) {
            for (int j = 0; j < TAMANHO; j++) {
                if (ehParedeFixa(i, j)) {
                    obstaculos[i][j] = new BlocoIndestrutivel(i, j);
                } else if (!ehAreaInicial(i, j) && random.nextInt(100) < PERCENTUAL_DESTRUTIVEIS) {
                    obstaculos[i][j] = new BlocoDestrutivel(i, j);
                }
            }
        }
    }

    // Borda externa e pilares nas linhas e colunas pares, como no padrão clássico
    private boolean ehParedeFixa(int i, int j) {
        boolean borda = i == 0 || j == 0 || i == TAMANHO - 1 || j == TAMANHO - 1;
        boolean pilar = i % 2 == 0 && j % 2 == 0;
        return borda || pilar;
    }

    // Área onde o jogador nasce fica livre de caixotes
    private boolean ehAreaInicial(int i, int j) {
        return i <= 2 && j <= 2;
    }

    private void gerarInimigos() {
        for (int k = 0; k < 3; k++) {
            int[] p = posicaoLivreParaInimigo();
            inimigos.add(k == 2 ? new InimigoRastreador(p[0], p[1]) : new InimigoComum(p[0], p[1]));
        }
    }

    private int[] posicaoLivreParaInimigo() {
        while (true) {
            int i = random.nextInt(TAMANHO);
            int j = random.nextInt(TAMANHO);
            int distancia = Math.abs(i - jogador.getPosicaoI()) + Math.abs(j - jogador.getPosicaoJ());
            if (distancia >= DISTANCIA_MINIMA_INIMIGO && podeAndar(i, j) && !ocupadaPorInimigo(i, j)) {
                return new int[]{i, j};
            }
        }
    }

    private boolean ocupadaPorInimigo(int i, int j) {
        for (Inimigo in : inimigos) {
            if (in.getPosicaoI() == i && in.getPosicaoJ() == j) return true;
        }
        return false;
    }

    public boolean estaDentro(int i, int j) {
        return i >= 0 && j >= 0 && i < TAMANHO && j < TAMANHO;
    }

    public boolean podeAndar(int i, int j) {
        return estaDentro(i, j) && obstaculos[i][j] == null;
    }

    public Obstaculo getObstaculo(int i, int j) {
        return obstaculos[i][j];
    }

    public PersonagemPrincipal getJogador() {
        return jogador;
    }

    public List<Inimigo> getInimigos() {
        return inimigos;
    }

    // Lança MovimentoInvalidoException quando a célula de destino não pode ser ocupada
    public void moverJogador(int di, int dj) {
        int ni = jogador.getPosicaoI() + di;
        int nj = jogador.getPosicaoJ() + dj;
        if (!podeAndar(ni, nj)) {
            throw new MovimentoInvalidoException("Movimento bloqueado em (" + ni + ", " + nj + ")");
        }
        jogador.alterarPosicao(ni, nj);
    }
}
