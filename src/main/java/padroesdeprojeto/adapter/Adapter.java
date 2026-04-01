
package padroesdeprojeto.adapter;

import APIsDispositivos.ArCondicionadoApi;
import APIsDispositivos.TvLgApi;
import APIsDispositivos.TvSamsungApi;
import Adaptadores.ArCondicionadoAdapter;
import Adaptadores.LgAdapter;
import Adaptadores.SamsungAdapter;
import ControleUniversal.ControleUniversal;

/**
 *
 * @author gleisy
 */
public class Adapter {

    public static void main(String[] args) {
        //controlando uma samsung
        ControleUniversal samsung = new SamsungAdapter(new TvSamsungApi());
        MiRemoteApp app1 = new MiRemoteApp(samsung);
        app1.utilizar();
        app1.encerrar();
        
        System.out.println("-----------------------------------------");
        //controlando uma lg
        ControleUniversal lg = new LgAdapter(new TvLgApi());
        MiRemoteApp app2 = new MiRemoteApp(lg);
        app2.utilizar();
        app2.encerrar();
        
        
        
        System.out.println("------------------------------------------");
        //controlando uma samsung
        ControleUniversal arCondi = new ArCondicionadoAdapter(new ArCondicionadoApi());
        MiRemoteApp app3 = new MiRemoteApp(arCondi);
        app3.utilizar();
        app3.encerrar();
        
        
    }
}
