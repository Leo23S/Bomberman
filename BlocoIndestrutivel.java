package bomberman;

public class BlocoIndestrutivel extends Obstaculo{

    public BlocoIndestrutivel(int I, int J){
        super(I, J);
        setDestrutivel(0);
    }

}
