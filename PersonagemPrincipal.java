package bomberman;

public class PersonagemPrincipal extends Posicao{
    private int vidas;
    private int qtdBombasSimultaneas;
    private int raioExplosao;

    
    public PersonagemPrincipal(int I, int J) {
        super(I, J);
        this.vidas = 3;
        this.qtdBombasSimultaneas = 1;
        this.raioExplosao = 1;
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        if(vidas < 0){
           throw new ValorInvalidoException("Vidas não pode ser negativa: " + vidas);       
        }else{
            this.vidas = vidas;
        }
    }

     public void perderVida() {
        if (vidas > 0) {
            vidas--;
        }
    }

     public boolean estaMorto() {
        return vidas == 0;
    }

    public int getQtdBombasSimultaneas() {
        return qtdBombasSimultaneas;
    }

    public void setQtdBombasSimultaneas(int qtdBombasSimultaneas) {
        if(qtdBombasSimultaneas < 1){  
            throw new ValorInvalidoException("Quantidade de bombas deve ser pelo menos 1: " + qtdBombasSimultaneas);  //Quantidade de bombas simultâneas não pode ser < 1
        }else{
            this.qtdBombasSimultaneas = qtdBombasSimultaneas;
        }
    }

    public void ganharBomba() {
        qtdBombasSimultaneas++;
    }

    public int getRaioExplosao() {
        return raioExplosao;
    }

    public void setRaioExplosao(int raioExplosao) {
        if(raioExplosao < 1){
            throw new ValorInvalidoException("Raio de explosão deve ser pelo menos 1: " + raioExplosao);   //Raio não pode ser < 1
        }
        else{
            this.raioExplosao = raioExplosao;
        }
    }

    public void ganharRaio() {
        raioExplosao++;
    }
}
