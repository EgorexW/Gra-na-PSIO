package obiekty.bronie;

import java.util.List;

import istoty.Istota;

public class Snajperka extends Bron implements StrategiaAtaku {
    public Snajperka() {
        // Atak co 150 klatek to ok. co 2,5s
        super(150, 11.0);
    }

    @Override
    public void atakuj(Istota strzelajacy, Istota cel, List<Pocisk> pociski) {
        strzelaj(strzelajacy, cel, pociski, this.predkoscPocisku);
    }

    @Override
    public int getCzasOdnowienia() {
        return this.czasOdnowienia;
    }
}
