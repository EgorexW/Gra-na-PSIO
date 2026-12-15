package core;

import java.awt.*;
import javax.swing.*;

import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pistolet;
import obiekty.bronie.Pocisk;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class Mapa extends JPanel{
    protected Gracz gracz;//mozna się zastanowic czy po tej mapie faktycznie jest sens dziedziczyc i czy nie zmienic jej pol na private. Faktycznie sensowniej jest mieć zawieranie.
    private ArrayList<Pocisk> pociski = new ArrayList<>();
    private ArrayList<Przeciwnik> przeciwnicy = new ArrayList<>();
    
    public Mapa(){
        //rozmiar i kolor tła mapy:
        this.setPreferredSize(new Dimension(Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC));
        this.setBackground(Color.LIGHT_GRAY);

        gracz = new Gracz(200, 200, Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR, Settings.Gracz.PREDKOSC, Settings.Gracz.MAX_HP);

        //Na potrzeby pierwszych implementacji -> przeciwnik stojący w miejscu: (moc=10, broń=Pistolet)
        przeciwnicy.add(new Przeciwnik(
                500,
                200,
                Settings.Gracz.ROZMIAR,
                Settings.Gracz.ROZMIAR,
                100,
                10,
                new Pistolet()//Wypróbujcie oba warianty - Pistolet i Snajperkę. W przyszłości dla bossa będzie można użyć tej strategii, żeby np. dynamicznie przełączać się między atakami
        ));

        //mapa odbiera zdarzenia z klawiatury
        this.setFocusable(true);
        this.addKeyListener(gracz);

        //tworzenie pocisków
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {//Utworzenie klasy anonimowej (pomocniczej z Javy z pustymi metodami) i nadpisanie tylko metody mousePressed
                if (e.getButton() == MouseEvent.BUTTON1) {//Button 1 - lewy przycisk myszy
                    Pocisk nowyPocisk = new Pocisk(
                            gracz.getsrodekX(),
                            gracz.getsrodekY(),
                            Settings.Pocisk.SZEROKOSC,
                            Settings.Pocisk.DLUGOSC,
                            e.getX(),
                            e.getY(),
                            true
                    );
                    pociski.add(nowyPocisk);
                }
            }
        });
        //Ok. 60FPS (16ms)
        Timer timer = new Timer(16, e -> {
            update();
            repaint();
        });
        timer.start();

    }

    public void update(){
        gracz.update();

        for (Przeciwnik przeciwnik : przeciwnicy) {
            Pocisk p = przeciwnik.update(gracz);
            if (p != null) { // jakiś pocisk został wystrzelony
                pociski.add(p);
            }
        }

        for(Pocisk pocisk: pociski){
            pocisk.update();
            
            // oznaczenie pocisku jako do usunięcia przy wyjsciu poza mape (lepiej tu niz wewnatrz pocisku bo bedzie latwiej potem)
            if (pocisk.getsrodekX() < 0 || pocisk.getsrodekX() > Settings.Mapa.SZEROKOSC || pocisk.getsrodekY() < 0 || pocisk.getsrodekY() > Settings.Mapa.WYSOKOSC) {
                pocisk.setCzyAktywny(false); 
            }
        }

        sprawdzKolizjePociskow();
        pociski.removeIf(pocisk -> !pocisk.getczyAktywny());//za pomocą lambdy

    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);//Żeby najpierw JPanel wykonało swoje akcje np. zamalowanie tła i dopiero potem nasze akcje się wywołają
        gracz.rysuj(g);

        for (Przeciwnik przeciwnik : przeciwnicy) {
            przeciwnik.rysuj(g);
        }

        for (Pocisk p : pociski) {
            p.rysuj(g);
        }

    }

    private void sprawdzKolizjePociskow() {
        for (Pocisk pocisk : this.pociski) {
            // kolizja z przeciwnikiem
            for (Przeciwnik przeciwnik : this.przeciwnicy) {
                if (przeciwnik.czyWewnatrzHitboxu(pocisk) && pocisk.czyWystrzelonyPrzezGracza()) {
                    przeciwnik.zadajObrazenia(5);
                    pocisk.setCzyAktywny(false);
                    break; // jeden pocisk i tak moze kolidowac z tylko jednym przeciwnikiem, wiec zaoszczedzimy na czasie przerywajac petle
                }
            }

            // kolizja z graczem
            if (gracz.czyWewnatrzHitboxu(pocisk) && !pocisk.czyWystrzelonyPrzezGracza()) {
                gracz.zadajObrazenia(5);
                pocisk.setCzyAktywny(false);
            }
        }
    }
}
