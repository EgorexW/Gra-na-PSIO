import java.util.List;
public class Pistolet extends Bron implements StrategiaAtaku {
    public Pistolet() {
        //Przy takich ustawieniach pistolet będzie strzelał co 60 klatek, czyli ok. 1 sekundy
        super(60, 5);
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
