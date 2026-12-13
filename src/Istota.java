import javax.swing.*;
import java.awt.*;

public abstract class Istota extends JPanel {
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
    public abstract void rysuj(Graphics g);

    public double getcenterX(){
        return this.x + this.szerokosc / 2;
    }

    public double getcenterY(){
        return this.y + this.dlugosc / 2;
    }

}
