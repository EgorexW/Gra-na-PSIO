package obiekty.bronie;

import istoty.Istota;

public class Pistolet extends Bron implements StrategiaAtaku {
    public Pistolet() {
        // Przy takich ustawieniach pistolet będzie strzelał co 10 klatek, czyli ok. 1/6 sekundy
        super(10, 5);
    }

    @Override
    public Pocisk atakuj(Istota strzelajacy, double celX, double celY) {
        return super.strzelaj(strzelajacy, celX, celY, this.predkoscPocisku);
    }

    @Override
    public int getCzasOdnowienia() {
        return this.czasOdnowienia;
    }
}
