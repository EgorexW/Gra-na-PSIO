package obiekty.bronie;
import java.awt.*;

import core.Settings;
import obiekty.Obiekt;

public class Pocisk extends Obiekt {//Na diagramie tak nie jest, ale jest to przydatne
    protected double pociskPredkosc;
    protected boolean czyAktywny;//czy pocisk jest aktywny (na mapie) i nadal ma być rysowany
    protected double kursorX;
    protected double kursorY;
    protected double pociskPredkoscX;//składowe prędkości
    protected double pociskPredkoscY;
    private final boolean wystrzelonyPrzezGracza; 

    //Wyznacza składowe prędkości X i Y na podstawie aktualnej prędkości oraz kierunku do celu
    private void przeliczPredkoscSkladowe() {
        //c to odległość (euklidesowa) między punktem startowym a punktem docelowym
        double c = getdlugosc(this.x, this.y, this.kursorX, this.kursorY);
        if (c != 0) {
            double sinx = (this.kursorY - this.y) / c;
            double cosx = (this.kursorX - this.x) / c;
            this.pociskPredkoscX = this.pociskPredkosc * cosx;
            this.pociskPredkoscY = this.pociskPredkosc * sinx;
        }
    }

    public double getdlugosc(double x1, double y1, double x2, double y2){
        return Math.sqrt((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1));

    }

    public Pocisk(double x, double y, int szerokosc, int dlugosc, double kursorX, double kursorY, boolean wystrzelonyPrzezGracza){
        super(x, y, szerokosc, dlugosc);
        this.pociskPredkosc = Settings.Pocisk.PREDKOSC;
        this.czyAktywny = true;
        this.kursorY = kursorY;
        this.kursorX = kursorX;
        this.wystrzelonyPrzezGracza = wystrzelonyPrzezGracza;
        przeliczPredkoscSkladowe();
        //Dzięki temu pocisk leci w wycelowanym kierunku ze stałą prędkością
    }

    //Metoda potrzebna, aby poszczególne bronie mogły ustawić własną prędkość pocisku. Trzeba przeliczyć wszystko od nowa
    public void ustawPredkosc(double nowaPredkosc) {
        this.pociskPredkosc = nowaPredkosc;
        przeliczPredkoscSkladowe();
    }

    @Override
    public void update() {
        if(this.x < 0 || this.x > Settings.Mapa.SZEROKOSC - this.szerokosc || this.y < 0 || this.y > Settings.Mapa.WYSOKOSC - this.dlugosc) {
            this.czyAktywny = false;//usunięcie pocisku po wyjściu poza granice mapy
        }
        //Przesuwanie pocisku:
        this.x += this.pociskPredkoscX;
        this.y += this.pociskPredkoscY;
    }

    @Override
    public void rysuj(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillOval((int) this.x, (int)this.y, this.szerokosc, this.dlugosc);
    }

    public boolean getczyAktywny() {
        return czyAktywny;
    }

    public void setCzyAktywny(boolean czyAktywny) { 
        this.czyAktywny = czyAktywny; 
    }

    public boolean czyWystrzelonyPrzezGracza() {
        return this.wystrzelonyPrzezGracza;
    }
}
