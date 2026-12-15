package obiekty.bronie;

import java.io.Serializable;

import core.Settings;
import istoty.Gracz;
import istoty.Istota;

public abstract class Bron implements Serializable{//Narazie łatwiej będzie jeśli jeszcze nie będzie dziedziczyć po Obiekcie
    protected int czasOdnowienia;
    protected double predkoscPocisku;

    protected Bron(int czasOdnowienia, double predkoscPocisku){
        this.czasOdnowienia=czasOdnowienia;
        this.predkoscPocisku=predkoscPocisku;
    }
    
    //Tworzenie i zwracanie pocisku
    protected Pocisk strzelaj(Istota strzelajacy, Istota cel, double predkosc){
        Pocisk pocisk=new Pocisk(
                strzelajacy.getsrodekX(),
                strzelajacy.getsrodekY(),
                Settings.Pocisk.SZEROKOSC,
                Settings.Pocisk.DLUGOSC,
                cel.getsrodekX(),
                cel.getsrodekY(),
                strzelajacy instanceof Gracz
        );
        pocisk.ustawPredkosc(predkosc);
        return pocisk;
    }

    public int getCzasOdnowieniaBazowy() {
        return czasOdnowienia;
    }
}
