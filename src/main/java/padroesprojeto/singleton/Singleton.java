
package padroesprojeto.singleton;

/**
 *
 * @author gleisy
 */
public class Singleton {

    public static void main(String[] args) {
        //teste
        try{
            ControleVolume a = ControleVolume.getInstance();
            ControleVolume b = ControleVolume.getInstance();
            System.out.println("Mesma instância? " + (a == b));
        
            BotaoFisicoVolume botao = new BotaoFisicoVolume();
            PlayerMusica player = new PlayerMusica();
            Alarme alarme = new Alarme();
        
            player.mostrarVolume();//inicial

            botao.pressionarMais();
            botao.pressionarMais();
            player.mostrarVolume();
        
        
            alarme.tocar();
            player.mostrarVolume();
        
            ControleVolume.getInstance().mutar();//testando ele mutado
            player.mostrarVolume();
        
            //testando a trava
            ControleVolume.getInstance().setVolume(95);
            botao.pressionarMais();
            botao.pressionarMais();
            player.mostrarVolume();//tem que travar em 100
        }catch(IllegalArgumentException e){
            System.out.println("Erro: "+ e.getMessage());
        }
    }
}
