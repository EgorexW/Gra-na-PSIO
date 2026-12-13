import java.awt.*;

public class Pocisk extends Obiekt {
    protected double pociskPredkosc;
    protected boolean isLive;
    protected double mouseX;
    protected double mouseY;
    protected double pociskPredkoscX;
    protected double pociskPredkoscY;

    public Pocisk(double x, double y, int szerokosc, int dlugosc, double mouseX, double mouseY){
        super(x, y, szerokosc, dlugosc);
        this.pociskPredkosc = Settings.getPociskPredkosc();
        this.isLive = true;
        this.mouseY = mouseY;
        this.mouseX = mouseX;

        double c = getdlugosc(this.x, this.y, this.mouseX, this.mouseY);
        if(c != 0){
            double sinx = (this.mouseY - this.y)/c;
            double cosx = (this.mouseX - this.x)/c;
            this.pociskPredkoscX = pociskPredkosc * cosx;
            this.pociskPredkoscY = pociskPredkosc * sinx;
        }
    }


    @Override
    public void update() {
        if(this.x < 0 || this.x > Settings.getScreenWidth() - this.szerokosc || this.y < 0 || this.y > Settings.getScreenHeight() - this.dlugosc) {
            this.isLive = false;
        }
        this.x += this.pociskPredkoscX;
        this.y += this.pociskPredkoscY;
    }

    @Override
    public void rysuj(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillOval((int) this.x, (int)this.y, this.szerokosc, this.dlugosc);
    }


    public double getdlugosc(double x1, double y1, double x2, double y2){
        return Math.sqrt(Math.pow((x2-x1), 2) + Math.pow((y2-y1), 2));

    }

    public boolean getIsLive() {
        return isLive;
    }
}
