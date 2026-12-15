package istoty;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import core.Settings;

public class Gracz extends Istota implements KeyListener {
    private boolean wGore, wDol, wLewo, wPrawo;

    public Gracz(double x, double y, int szerokosc, int dlugosc, double predkosc, int HP){
        super(x, y, szerokosc, dlugosc,predkosc, HP);
    }

    @Override
    public void rysuj(Graphics g){
        g.setColor(Color.CYAN);
        g.fillRect((int) this.x, (int) this.y, this.szerokosc, this.dlugosc);
        // tymczasowe wyswietlanie HP przeciwnika dla zobrazowania
        g.setColor(Color.BLACK);
        g.drawString("" + this.HP, (int) (this.x + this.getsrodekX()) / 2, (int) this.getsrodekY());
    }

    @Override
    public void update(){//sprawdzanie wciśnięcia klawisza i czy gracz nie wychodzi poza mapę
        if(wGore && this.y > 0){
            this.y -= this.predkosc;
        }
        if(wDol && this.y < Settings.Mapa.WYSOKOSC - this.dlugosc){
            this.y += this.predkosc;
        }
        if(wPrawo && this.x < Settings.Mapa.SZEROKOSC - this.szerokosc){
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
}
