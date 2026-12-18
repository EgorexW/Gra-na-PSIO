package core;

import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;

import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pistolet;
import obiekty.bronie.Pocisk;

public class Mapa extends JPanel {
    protected Gracz gracz;
    private ArrayList<Pocisk> pociski = new ArrayList<>();
    private ArrayList<Przeciwnik> przeciwnicy = new ArrayList<>();
    private SilnikFizyczny silnikfizyczny = new SilnikFizyczny();
    private SilnikGraficzny silnikgraficzny = new SilnikGraficzny();
    private Timer timer;
    private UIGracza UI;

    public Mapa() {
        this.setPreferredSize(new Dimension(Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC));
        this.setBackground(Color.LIGHT_GRAY);
        this.setLayout(new BorderLayout());

        gracz = new Gracz(200, 200, Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR, Settings.Gracz.PREDKOSC, Settings.Gracz.MAX_HP, new Pistolet());

        UI = new UIGracza(gracz.GetHP());
        this.add(UI, BorderLayout.CENTER);

        for (int i = 0; i < 2; i++) {
            przeciwnicy.add(new Przeciwnik(
                    400 + i * 50,
                    200,
                    Settings.Gunner.ROZMIAR,
                    Settings.Gunner.ROZMIAR,
                    10,
                    new Pistolet(),
                    10
            ));
        }

        this.setFocusable(true);
        this.addKeyListener(gracz);
        this.addMouseListener(gracz);

        timer = new Timer(16, e -> {
            update();
            repaint();
        });
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        silnikgraficzny.rysuj(g, gracz, przeciwnicy, pociski);
    }

    public void update() {
        if(gracz.CzyZyje && przeciwnicy.size() > 0) {//pętla korekt ruchu przeciwnika
            silnikfizyczny.update(gracz, przeciwnicy);
            Pocisk p = gracz.pobierzPociskDoWystrzelenia();
            if (p != null) { // jakiś pocisk został wystrzelony
                pociski.add(p);
            }

            for (Przeciwnik przeciwnik : przeciwnicy) {
                przeciwnik.update(gracz);

                Pocisk p2 = przeciwnik.pobierzPociskDoWystrzelenia();
                if (p2 != null) { // jakiś pocisk został wystrzelony
                    pociski.add(p2);
                }
            }



            silnikfizyczny.updatePociski(pociski, gracz, przeciwnicy);
            if (gracz.GetHP() <= 0) {
                gracz.CzyZyje = false;
            }
            UI.aktualizuj(gracz.GetHP());

        }
        else if(!gracz.CzyZyje){

            timer.stop();
            JOptionPane.showMessageDialog(null , "Game Over, you died");
        }
        else {
            timer.stop();
            JOptionPane.showMessageDialog(null , "You won");
        }
    }
}