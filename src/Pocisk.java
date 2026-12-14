import java.awt.*;

public class Pocisk extends Obiekt {//Na diagramie tak nie jest, ale jest to przydatne
    protected double pociskPredkosc;
    protected boolean czyAktywny;//czy pocisk jest aktywny (na mapie) i nadal ma być rysowany
    protected double kursorX;
    protected double kursorY;
    protected double pociskPredkoscX;//składowe prędkości
    protected double pociskPredkoscY;

    public Pocisk(double x, double y, int szerokosc, int dlugosc, double kursorX, double kursorY){
        super(x, y, szerokosc, dlugosc);
        this.pociskPredkosc = Settings.getPociskPredkosc();
        this.czyAktywny = true;
        this.kursorY = kursorY;
        this.kursorX = kursorX;
        //c to odległość między punktem startowym a miejscem kliknięcia (euklidesowa)
        double c = getdlugosc(this.x, this.y, this.kursorX, this.kursorY);
        if(c != 0){//Wyznaczenie składowych kierunku
            double sinx = (this.kursorY - this.y)/c;
            double cosx = (this.kursorX - this.x)/c;
            this.pociskPredkoscX = pociskPredkosc * cosx;
            this.pociskPredkoscY = pociskPredkosc * sinx;
        }//Dzięki temu pocisk leci w wycelowanym kierunku ze stałą prędkością
    }


    @Override
    public void update() {
        if(this.x < 0 || this.x > Settings.getSzerokoscMapy() - this.szerokosc || this.y < 0 || this.y > Settings.getWysokoscMapy() - this.dlugosc) {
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


    public double getdlugosc(double x1, double y1, double x2, double y2){
        return Math.sqrt((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1));

    }

    public boolean getczyAktywny() {
        return czyAktywny;
    }
}
