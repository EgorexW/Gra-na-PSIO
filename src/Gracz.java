import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Gracz extends Istota implements KeyListener {
    private boolean wGore, wDol, wLewo, wPrawo;
    public Gracz(double x, double y, int szerokosc, int dlugosc, double predkosc, int HP){
        super(x, y, szerokosc, dlugosc,predkosc, HP);
    }
    @Override
    public void rysuj(Graphics g){
        g.setColor(Color.CYAN);
        g.fillRect((int) this.x, (int) this.y, this.szerokosc, this.dlugosc);
    }

    @Override
    public void update(){//sprawdzanie wciśnięcia klawisza i czy gracz nie wychodzi poza mapę
        if(wGore && this.y > 0){
            this.y -= this.predkosc;
        }
        if(wDol && this.y < Settings.getWysokoscMapy() - this.dlugosc){
            this.y += this.predkosc;
        }
        if(wPrawo && this.x < Settings.getSzerokoscMapy() - this.szerokosc){
            this.x += this.predkosc;
        }
        if(wLewo && this.x > 0){
            this.x -= this.predkosc;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}//Niepotrzebne nam, ale wymagane przez implementację interfejsu

    @Override
    public void keyPressed(KeyEvent e) {
        int kod = e.getKeyCode();
        if(kod == KeyEvent.VK_W) this.wGore = true;
        if(kod == KeyEvent.VK_S) this.wDol = true;
        if(kod == KeyEvent.VK_D) this.wPrawo = true;
        if(kod == KeyEvent.VK_A) this.wLewo = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int kod = e.getKeyCode();
        if(kod == KeyEvent.VK_W) this.wGore = false;
        if(kod == KeyEvent.VK_S) this.wDol = false;
        if(kod == KeyEvent.VK_D) this.wPrawo = false;
        if(kod == KeyEvent.VK_A) this.wLewo = false;
    }

//    @Override
//    public double getcenterX() {
//        return super.getcenterX();
//    }
//
//    @Override
//    public double getcenterY() {
//        return super.getcenterY();
//    }
    //Według mnie (Kamil) do usunięcia bo nic nie zmieniają a i tak mamy dziedziczenie, więc gettery zadziałają
}
