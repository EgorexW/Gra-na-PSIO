package obiekty.bronie;

import istoty.Istota;

public class Snajperka extends Bron implements StrategiaAtaku {
    public Snajperka() {
        // Atak co 150 klatek to ok. co 2,5s
        super(150, 11.0);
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
