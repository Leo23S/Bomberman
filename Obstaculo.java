package bomberman;

public abstract class Obstaculo extends Posicao{
    private int destrutivel;
    
    public Obstaculo(int I, int J){
        super(I, J);
    }

    public int getDestrutivel() {
        return destrutivel;
    }

    public void setDestrutivel(int destrutivel) {
        this.destrutivel = destrutivel;
    }
    
    
}
