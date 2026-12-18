package core;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;

import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pocisk;

public class SilnikGraficzny {

    public void rysuj(Graphics g, Gracz gracz, ArrayList<Przeciwnik> przeciwnicy, ArrayList<Pocisk> pociski) {
        Graphics2D g2d = (Graphics2D) g.create();
        // Miejsce na kamerę: g2d.translate(-camX, -camY);

        rysujTlo(g2d);
        gracz.rysuj(g2d);

        for (Przeciwnik przeciwnik : przeciwnicy) {
            przeciwnik.rysuj(g2d);
        }

        for (Pocisk p : pociski) {
            p.rysuj(g2d);
        }

        g2d.dispose();
    }

    private void rysujTlo(Graphics2D g2d) {
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(0, 0, Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC);
    }
}
