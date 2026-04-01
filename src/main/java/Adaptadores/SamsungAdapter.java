
package Adaptadores;

import APIsDispositivos.TvSamsungApi;
import ControleUniversal.ControleUniversal;

/**
 *
 * @author gleisy
 */
public class SamsungAdapter implements ControleUniversal {
    
    private final TvSamsungApi tvsam;

    public SamsungAdapter(TvSamsungApi tvsam) {
        this.tvsam = tvsam;
    }
    

    @Override
    public void ligar() {
        tvsam.powerOn();
    }

    @Override
    public void desligar() {
        tvsam.powerOff();
    }

    @Override
    public void aumentarVolume() {
        tvsam.volumeUp();
    }

    @Override
    public void diminuirVolume() {
        tvsam.volumeDown();
    }
    
}
