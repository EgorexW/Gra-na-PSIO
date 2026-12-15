package obiekty.bronie;

import java.io.Serializable;

import istoty.Istota;

//Główny interfejs wzorca Strategia:
public interface StrategiaAtaku extends Serializable {
    // Ta metoda będzie tworzyć pocisk i zwracać go
    Pocisk atakuj(Istota strzelajacy, double celX, double celY);

    // Potrzebujemy znać liczbę klatek timera, po których oddany zostanie kolejny strzał
    int getCzasOdnowienia();
}