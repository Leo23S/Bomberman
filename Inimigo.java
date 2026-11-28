
package bomberman;

public abstract class Inimigo extends Posicao{
    private int velocidade;

    public Inimigo(int velocidade, int I, int J) {
        this.velocidade = velocidade;
        super(I, J);
    }
    
    public int getVelocidade() {
        return velocidade;
    }
    
    public abstract void mover();
}
