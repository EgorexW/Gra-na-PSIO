package obiekty.bronie;

import java.io.Serializable;
import java.util.List;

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
    
    //Tworzenie i dodawanie do listy pocisku
    protected void strzelaj(Istota strzelajacy, Istota cel, List<Pocisk> pociski, double predkosc){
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
        pociski.add(pocisk);
    }

    public int getCzasOdnowieniaBazowy() {
        return czasOdnowienia;
    }
}
