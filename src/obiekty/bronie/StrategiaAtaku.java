package obiekty.bronie;

import java.io.Serializable;
import java.util.List;

import istoty.Istota;

//Główny interfejs wzorca Strategia:
public interface StrategiaAtaku extends Serializable {
    // Ta metoda będzie tworzyć pocisk i wystrzeliwać nim w cel (dodawać na mapę)
    void atakuj(Istota strzelajacy, Istota cel, List<Pocisk> pociski);

    // Potrzebujemy znać liczbę klatek timera, po których oddany zostanie kolejny strzał
    int getCzasOdnowienia();
}