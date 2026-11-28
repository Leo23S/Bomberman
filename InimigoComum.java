package bomberman;

public class InimigoComum extends Inimigo implements Runnable{
    private static final int DELAY = 2500;
    public InimigoComum(int posicaoI, int posicaoJ) {
        super(1, posicaoI, posicaoJ);  //Inimigo comum tem velocidade 1 pois move-se lentamente
    }
    
    @Override
    public void mover() {
        //A ser implementado
        
    } 
    
    @Override
    public void run() {
        
        try {
            Thread.sleep(DELAY);
        } catch (InterruptedException e) {
            System.out.println("processo foi interrompido!");
        }
        
    }
}
