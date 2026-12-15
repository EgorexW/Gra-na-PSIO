package istoty;

import java.awt.*;
import java.io.Serializable;

import core.ObiektZPozycjaNaMapie;

public abstract class Istota implements Serializable, ObiektZPozycjaNaMapie {
    protected double x;
    protected double y;
    protected int szerokosc;
    protected int dlugosc;
    protected int HP;
    protected double predkosc;

    public Istota(double x, double y, int szerokosc, int dlugosc, double predkosc, int HP){
        this.x = x;
        this.y = y;
        this.szerokosc = szerokosc;
        this.dlugosc = dlugosc;
        this.predkosc = predkosc;
        this.HP = HP;
    }

    public abstract void update();
    // metody rysujące przyjmują tylko int, więc trzeba odpowiednio rzutować double na int w klasach dziedziczących
    public abstract void rysuj(Graphics g);

    public double getsrodekX(){
        return this.x + this.szerokosc / 2;
    }

    public double getsrodekY(){
        return this.y + this.dlugosc / 2;
    }


    // sprawdzenie czy podany obiekt znajduje się wewnątrz hitboxu (czy występuje kolizja)
    public boolean czyWewnatrzHitboxu(ObiektZPozycjaNaMapie o) {
        return czyWewnatrzHitboxu(o.getsrodekX(), o.getsrodekY());
    }

    // wersja z samymi wspolrzednymi tez moze byc przydatna
    public boolean czyWewnatrzHitboxu(double pozycjaX, double pozycjaY) {
        return (pozycjaX >= this.x && pozycjaX <= this.x + this.szerokosc &&
                pozycjaY >= this.y && pozycjaY <= this.y + this.dlugosc);
    }

    public void zadajObrazenia(int obrazenia) {
        this.HP -= obrazenia;
    }
}
