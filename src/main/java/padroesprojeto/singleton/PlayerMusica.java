
package padroesprojeto.singleton;

/**
 *
 * @author gleisy
 */
public class PlayerMusica {
    public void aumentarVolume(){
        ControleVolume.getInstance().aumentar(10);
    }
    public void diminuirVolume(){
        ControleVolume.getInstance().diminuir(10);
    }
    public void mostrarVolume(){
        int var = ControleVolume.getInstance().getVolume();
        System.out.println(var);
    }
}
