
package Adaptadores;

import APIsDispositivos.ArCondicionadoApi;
import ControleUniversal.ControleUniversal;

/**
 *
 * @author gleisy
 */
public class ArCondicionadoAdapter implements ControleUniversal {
    
    private final ArCondicionadoApi arCond;

    public ArCondicionadoAdapter(ArCondicionadoApi arCond) {
        this.arCond = arCond;
    }
    
    


    @Override
    public void ligar() {
        arCond.ligar();
    }

    @Override
    public void desligar() {
        arCond.desligar();
    }

    @Override
    public void aumentarVolume() {
        arCond.aumentarTemperaturaMais();
    }

    @Override
    public void diminuirVolume() {
        arCond.reduzirTemperaturaMenos();
    }
    
}
