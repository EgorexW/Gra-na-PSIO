import java.awt.*;

public abstract class Obiekt {
    protected double x;
    protected double y;
    protected int szerokosc;
    protected int dlugosc;

    public Obiekt(double x, double y, int szerokosc, int dlugosc){
        this.x = x;
        this.y = y;
        this.szerokosc = szerokosc;
        this.dlugosc = dlugosc;
    }

    public abstract void update();

    // rysuj przyjmuje tylko int
    public abstract void rysuj(Graphics g);

    public double getcenterX(){
        return this.x + this.szerokosc / 2;
    }

    public double getcenterY(){
        return this.y + this.dlugosc / 2;
    }
}
