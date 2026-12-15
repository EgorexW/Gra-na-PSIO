package obiekty.bronie;

import istoty.Istota;

public class Pistolet extends Bron implements StrategiaAtaku {
    public Pistolet() {
        // Przy takich ustawieniach pistolet będzie strzelał co 60 klatek, czyli ok. 1 sekundy
        super(60, 5);
    }

    @Override
    public Pocisk atakuj(Istota strzelajacy, Istota cel) {
        return strzelaj(strzelajacy, cel, this.predkoscPocisku);
    }

    @Override
    public int getCzasOdnowienia() {
        return this.czasOdnowienia;
    }
}
