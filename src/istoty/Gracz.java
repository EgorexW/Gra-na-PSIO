package istoty;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.awt.Rectangle;

import core.Settings;
import obiekty.bronie.Pocisk;
import obiekty.bronie.StrategiaAtaku;

public class Gracz extends Istota implements KeyListener, MouseListener {
    private boolean wGore, wDol, wLewo, wPrawo;
    public boolean CzyZyje;
    public Gracz(double x, double y, int szerokosc, int dlugosc, double predkosc, int HP, StrategiaAtaku strategiaAtaku){
        super(x, y, szerokosc, dlugosc, predkosc, HP, strategiaAtaku);
        this.strategiaAtaku = strategiaAtaku;
        this.CzyZyje = true;
    }

    @Override
    public void rysuj(Graphics g){
        g.setColor(Color.CYAN);
        g.fillRect((int) this.x, (int) this.y, this.szerokosc, this.dlugosc);
        // tymczasowe wyswietlanie HP przeciwnika dla zobrazowania
        g.setColor(Color.BLACK);
        g.drawString("" + this.HP, (int) (this.x + this.getsrodekX()) / 2, (int) this.getsrodekY());
    }
    public void ukryj(Graphics g){
        g.setColor(Color.LIGHT_GRAY);
        g.fillRect((int) this.x, (int) this.y, this.szerokosc, this.dlugosc);

    }
    //metoda zwracająca ruch jaki gracz chce wykonać
    @Override
    public  double[] truch(){
        double[] truch = {0,0};
        if(wGore){
            truch[1] -= this.predkosc;
        }
        if(wDol){
            truch[1] += this.predkosc;
        }
        if(wPrawo){
            truch[0] += this.predkosc;
        }
        if(wLewo ){
            truch[0] -= this.predkosc;
        }
        return truch;
    }
    //metoda wykonująca ruch po korekcie przez klasę mapa
    @Override
    public void update( double []ruch){//sprawdzanie wciśnięcia klawisza i czy gracz nie wychodzi poza mapę
        this.y += ruch[1];
        this.x += ruch[0];
        this.hitbox.setLocation((int) this.x, (int) this.y);
        licznikKlatekDoStrzalu++;
    }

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

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {// Button 1 - lewy przycisk myszy
            if (licznikKlatekDoStrzalu < strategiaAtaku.getCzasOdnowienia()) {
                return;
            }

            licznikKlatekDoStrzalu = 0;
            this.pociskiDoWystrzelenia.add(this.strzelaj(e.getX(), e.getY()));
        }
    };

    public Pocisk strzelaj(double celX, double celY) {
        return this.strategiaAtaku.atakuj(this, celX, celY);
    }

    // Niepotrzebne nam, ale wymagane przez implementację interfejsu
    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) { }

    @Override
    public void mouseExited(MouseEvent e) { }

    @Override
    public void mouseClicked(MouseEvent e) { }

    @Override
    public void mouseReleased(MouseEvent e) { }
    public double getgx(){
        return this.x;
    }
    public double getgy(){
        return this.y;
    }
    public double getgpredkosc(){
        return this.predkosc;
    }
    public Rectangle getHitbox(){
        return this.hitbox;
    }
}
