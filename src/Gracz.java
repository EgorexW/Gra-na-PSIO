import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Gracz extends Istota implements KeyListener {
    private boolean isUp, isDown, isLeft, isRight;
    public Gracz(double x, double y, int szerokosc, int dlugosc, double predkosc, int HP){
        super(x, y, szerokosc, dlugosc, predkosc, HP);
    }
    @Override
    public void rysuj(Graphics g){
        g.setColor(Color.CYAN);
        g.fillRect((int) this.x, (int) this.y, this.szerokosc, this.dlugosc);
    }

    @Override
    public void update(){
        if(isUp && this.y > 0){
            this.y -= Settings.getPredkoscGracza();
        }
        if(isDown && this.y < Settings.getScreenHeight() - this.dlugosc){
            this.y += Settings.getPredkoscGracza();
        }
        if(isRight && this.x < Settings.getScreenWidth() - this.szerokosc){
            this.x += Settings.getPredkoscGracza();
        }
        if(isLeft && this.x > 0){
            this.x -= Settings.getPredkoscGracza();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int kod = e.getKeyCode();
        if(kod == KeyEvent.VK_W) this.isUp = true;
        if(kod == KeyEvent.VK_S) this.isDown = true;
        if(kod == KeyEvent.VK_D) this.isRight = true;
        if(kod == KeyEvent.VK_A) this.isLeft = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int kod = e.getKeyCode();
        if(kod == KeyEvent.VK_W) this.isUp = false;
        if(kod == KeyEvent.VK_S) this.isDown = false;
        if(kod == KeyEvent.VK_D) this.isRight = false;
        if(kod == KeyEvent.VK_A) this.isLeft = false;
    }

    @Override
    public double getcenterX() {
        return super.getcenterX();
    }

    @Override
    public double getcenterY() {
        return super.getcenterY();
    }
}
