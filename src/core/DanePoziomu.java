package core;

import istoty.Przeciwnik;

import java.io.Serial;
import java.io.Serializable;

//kazdy poziom bedzie jakos zdefiniowany, na razie tylko ma pzecinika innego
public class DanePoziomu implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Przeciwnik[] przeciwnicy;
    //mapa
    //przeszkody
    //ustawienia gracza

    public DanePoziomu(Przeciwnik[] przeciwnicy) {
        this.przeciwnicy = przeciwnicy;
    }

    //ta metoda przyda się do wyciągania z poziomu informacji o hp przeciwnika
    //lub sumy hp wielu przeciwnikow
    public int getPrzeciwnicyHP() {
        if (przeciwnicy == null || przeciwnicy.length == 0) {
            return 0;
        }int sumaHP = 0;
        if (przeciwnicy.length > 0) {
            for (int i = 0; i < przeciwnicy.length; i++)
                sumaHP += przeciwnicy[i].getHP();
        }return sumaHP;
    }

    public Przeciwnik[] getPrzeciwnicy(){
        return this.przeciwnicy;
    }
}
