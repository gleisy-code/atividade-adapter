
package padroesdeprojeto.adapter;

import ControleUniversal.ControleUniversal;

/**
 *
 * @author gleisy
 */
public class MiRemoteApp {
    private final ControleUniversal dispositivo;

    public MiRemoteApp(ControleUniversal dispositivo) {
        this.dispositivo = dispositivo;
    }
    public void utilizar(){
        dispositivo.ligar();
        dispositivo.aumentarVolume();
        System.out.println("mi remote - utilizando dispositivo");
    }
    public void encerrar(){
        dispositivo.diminuirVolume();
        dispositivo.desligar();
        System.out.println("mi remote - encerrado.");
    }
    
}
