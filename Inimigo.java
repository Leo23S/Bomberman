
package bomberman;

public abstract class Inimigo extends Posicao{
    private int velocidade;

    public Inimigo(int velocidade, int I, int J) {
        super(I, J);
        this.velocidade = velocidade;
    }
    
    public int getVelocidade() {
        return velocidade;
    }
    
    public abstract void mover();
}
