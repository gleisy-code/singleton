
package padroesprojeto.singleton;

/**
 *
 * @author gleisy
 */
public class ControleVolume {
    private static final ControleVolume INSTANCE = new ControleVolume();
    private int volume;

    private ControleVolume() {
        volume=50;
    }
    public static ControleVolume getInstance(){
        return INSTANCE;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int novoVolume) {
        if (novoVolume>100){
            this.volume=100;
        }else if(novoVolume<0){
            this.volume=0;
        }else{
            this.volume = novoVolume;
        }
    }
    public void aumentar(int passo){
        if(passo < 0){//errei aqui fiz volume+=passo>100 isso ia dar excessão e nãoia parar no maximo sendo que a regra só dizia que o passo só não podia ser negativo pra lançar excessão
            throw new IllegalArgumentException("invalido: passo menor que zero não aceito");//tirei a excessão personalizada e botei a do padrão java
        }
        if (this.volume + passo > 100) {
            this.volume = 100; // Aqui ele vai fazer o que eu queria(que a soma não passasse de 100) e travar no 100  sem travar o programa  pela excessão
        } else {
            this.volume+=passo;
        }
    }
    
    public void diminuir(int passo){//mesma coisa com diminuir 
        if(passo < 0){
            throw new IllegalArgumentException("invalido: passo menor que zero não aceito");
        }
        if (this.volume - passo < 0) {
            this.volume = 0; 
        } else {
            this.volume-=passo;
        }
    }
    
    public void mutar(){
        this.volume=0;
    }
    
}
