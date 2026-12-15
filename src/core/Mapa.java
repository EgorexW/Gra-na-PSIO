package core;

import java.awt.*;
import javax.swing.*;

import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pistolet;
import obiekty.bronie.Pocisk;

import java.util.ArrayList;

public class Mapa extends JPanel{
    protected Gracz gracz;//mozna się zastanowic czy po tej mapie faktycznie jest sens dziedziczyc i czy nie zmienic jej pol na private. Faktycznie sensowniej jest mieć zawieranie.
    private ArrayList<Pocisk> pociski = new ArrayList<>();
    private ArrayList<Przeciwnik> przeciwnicy = new ArrayList<>();
    
    public Mapa(){
        //rozmiar i kolor tła mapy:
        this.setPreferredSize(new Dimension(Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC));
        this.setBackground(Color.LIGHT_GRAY);

        gracz = new Gracz(200, 200, Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR, Settings.Gracz.PREDKOSC, Settings.Gracz.MAX_HP, new Pistolet());

        //Na potrzeby pierwszych implementacji -> przeciwnik stojący w miejscu: (moc=10, broń=Pistolet)
        przeciwnicy.add(new Przeciwnik(
                500,
                200,
                Settings.Gracz.ROZMIAR,
                Settings.Gracz.ROZMIAR,
                10,
                new Pistolet(),//Wypróbujcie oba warianty - Pistolet i Snajperkę. W przyszłości dla bossa będzie można użyć tej strategii, żeby np. dynamicznie przełączać się między atakami
                10
        ));

        //mapa (i gracz!) odbiera zdarzenia z klawiatury i myszy
        this.setFocusable(true);
        this.addKeyListener(gracz);
        this.addMouseListener(gracz);

        //Ok. 60FPS (16ms)
        Timer timer = new Timer(16, e -> {
            update();
            repaint();
        });
        timer.start();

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

    public void update(){

        //korekta gracza
        double ruchgracza[] = gracz.truch();
        if(gracz.getgy()  <= 0 && ruchgracza[1] <0){
            ruchgracza[1] = 0;
        }
        if(gracz.getgy()  >= Settings.Mapa.WYSOKOSC - Settings.Gracz.ROZMIAR && ruchgracza[1] >0){
            ruchgracza[1] = 0;
        }
        if(gracz.getgx() >= Settings.Mapa.SZEROKOSC - Settings.Gracz.ROZMIAR&& ruchgracza[0] >0){
            ruchgracza[0] = 0;
        }
        if(gracz.getgx() <= 0&& ruchgracza[0] <0){
            ruchgracza[0] = 0;
        }
        gracz.update(ruchgracza);
        double ruchprzeciwnika[] = przeciwnicy.get(0).truch();
        if(przeciwnicy.get(0).getgy()  <= 0 && ruchprzeciwnika[1] <0){
            ruchprzeciwnika[1] = 0;
        }
        if(przeciwnicy.get(0).getgy()  >= Settings.Mapa.WYSOKOSC - Settings.Gracz.ROZMIAR && ruchprzeciwnika[1] >0){
            ruchprzeciwnika[1] = 0;
        }
        if(przeciwnicy.get(0).getgx() >= Settings.Mapa.SZEROKOSC - Settings.Gracz.ROZMIAR&& ruchprzeciwnika[0] >0){
            ruchprzeciwnika[0] = 0;
        }
        if(przeciwnicy.get(0).getgx() <= 0&& ruchprzeciwnika[0] <0){
            ruchprzeciwnika[0] = 0;
        }
        przeciwnicy.get(0).update(ruchprzeciwnika);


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

    private void sprawdzKolizjePociskow() {
        for (Pocisk pocisk : this.pociski) {
            // kolizja z przeciwnikiem
            for (Przeciwnik przeciwnik : this.przeciwnicy) {
                if (przeciwnik.czyWewnatrzHitboxu(pocisk) && pocisk.czyWystrzelonyPrzezGracza()) {
                    przeciwnik.zadajObrazenia(5);// obrazenia do zmiany w zaleznosci od broni ofc
                    pocisk.setCzyAktywny(false);
                    break; // jeden pocisk i tak moze kolidowac z tylko jednym przeciwnikiem, wiec zaoszczedzimy na czasie przerywajac petle
                }
            }

            // kolizja z graczem
            if (gracz.czyWewnatrzHitboxu(pocisk) && !pocisk.czyWystrzelonyPrzezGracza()) {
                gracz.zadajObrazenia(5); // obrazenia do zmiany w zaleznosci od broni ofc
                pocisk.setCzyAktywny(false);
            }
        }
    }
}
