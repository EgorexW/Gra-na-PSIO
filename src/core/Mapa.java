package core;

import java.awt.*;
import javax.swing.*;
import java.awt.Rectangle;
import javax.swing.JOptionPane;

import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pistolet;
import obiekty.bronie.Pocisk;
import java.util.List;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class Mapa extends JPanel {
    protected Gracz gracz;//mozna się zastanowic czy po tej mapie faktycznie jest sens dziedziczyc i czy nie zmienic jej pol na private. Faktycznie sensowniej jest mieć zawieranie.
    private ArrayList<Pocisk> pociski = new ArrayList<>();
    private ArrayList<Przeciwnik> przeciwnicy = new ArrayList<>();

    public Mapa(byte[] POZIOMY) throws IOException, ClassNotFoundException {
    private Timer timer;
    private UIGracza UI;
    public Mapa() {
        //rozmiar i kolor tła mapy:
        this.setPreferredSize(new Dimension(Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC));
        this.setBackground(Color.LIGHT_GRAY);
        this.setLayout(new BorderLayout()); // potrzebne by UI domyślnie nie lądowało w swoim minimalnym rozmiarze na górnym srodku ekranu

        //ten caly blok na razie wczytuje do przeciwnikow tylko przeciwnikow
        //ze zdefiniowanego pierwszego poziomu zeby zoabczyc czy to wgl dziala
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(POZIOMY))) {
            List<DanePoziomu> poziomyGry = (List<DanePoziomu>) ois.readObject();
            if (poziomyGry != null && !poziomyGry.isEmpty()) {
                Przeciwnik[] przeciwnicyPoziomu = poziomyGry.get(0).getPrzeciwnicy();
                if (przeciwnicyPoziomu != null) {
                    for (Przeciwnik przeciwnik : przeciwnicyPoziomu) {
                        this.przeciwnicy.add(przeciwnik);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Błąd deserializacji poziomu: " + e.getMessage());
            e.printStackTrace();
        }

        gracz = new Gracz(200, 200, Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR, Settings.Gracz.PREDKOSC, Settings.Gracz.MAX_HP, new Pistolet());

        UI = new UIGracza(gracz.GetHP());
        this.add(UI, BorderLayout.CENTER); // dzięki takiemu zadeklarowaniu UI dostosowuje się domyślnie do rozmiaru okna/mapy


        //Na potrzeby pierwszych implementacji -> przeciwnik stojący w miejscu: (moc=10, broń=Pistolet)
        for(int i = 0; i < 2; i++){
        przeciwnicy.add(new Przeciwnik(
                400+i*50,
                200,
                Settings.Gracz.ROZMIAR,
                Settings.Gracz.ROZMIAR,
                10,
                new Pistolet(),//Wypróbujcie oba warianty - Pistolet i Snajperkę. W przyszłości dla bossa będzie można użyć tej strategii, żeby np. dynamicznie przełączać się między atakami
                10
        ));
        }

        //mapa (i gracz!) odbiera zdarzenia z klawiatury i myszy
        this.setFocusable(true);
        this.addKeyListener(gracz);
        this.addMouseListener(gracz);

        //Ok. 60FPS (16ms)
        timer = new Timer(16, e -> {
            update();
            repaint();
        });
        timer.start();

    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);//Żeby najpierw JPanel wykonało swoje akcje np. zamalowanie tła i dopiero potem nasze akcje się wywołają
        gracz.rysuj(g);

        for (Przeciwnik przeciwnik : przeciwnicy) {
            przeciwnik.rysuj(g);
        }

        for (Pocisk p : pociski) {
            p.rysuj(g);
        }

    }

    public void update() {

        //pętla korekt ruchu przeciwnika
        for (int i = 0; i < przeciwnicy.size(); i++) {
            double ruchprzeciwnika[] = przeciwnicy.get(i).JakiRuch();
            double pry = przeciwnicy.get(i).getpy();
            double prx = przeciwnicy.get(i).getpx();
            //sprawdzanie czy przeciwnik nie zamierza wyjść poza mapę
            if (pry <= 0 && ruchprzeciwnika[1] < 0) {
                ruchprzeciwnika[1] = 0;
            }
            if (pry >= Settings.Mapa.WYSOKOSC - Settings.Gracz.ROZMIAR && ruchprzeciwnika[1] > 0) {
                ruchprzeciwnika[1] = 0;
            }
            if (prx >= Settings.Mapa.SZEROKOSC - Settings.Gracz.ROZMIAR && ruchprzeciwnika[0] > 0) {
                ruchprzeciwnika[0] = 0;
            }
            if (prx <= 0 && ruchprzeciwnika[0] < 0) {
                ruchprzeciwnika[0] = 0;
            }
            //pętla sprawdzająca czy przeciwnik nie wejdzie w swoim ruchu w żadnego innego przeciwnika (z użyciem biblioteki rectangle co ułatwia sprawdzanie kolizji do jednej metody)
            for (int j = 0; j < przeciwnicy.size(); j++) {
                if (i != j) {
                    przeciwnicy.get(i).getHitbox().setLocation((int) (prx + ruchprzeciwnika[0]), (int) pry);
                    if (przeciwnicy.get(i).getHitbox().intersects(przeciwnicy.get(j).getHitbox())) {
                        ruchprzeciwnika[0] = 0;
                    }
                    przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) pry);
                    przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) (pry + ruchprzeciwnika[1]));
                    if (przeciwnicy.get(i).getHitbox().intersects(przeciwnicy.get(j).getHitbox())) {
                        ruchprzeciwnika[1] = 0;
                    }
                    przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) pry);
                }
            }
            //sprawdzanie czy przeciwnik nie wejdzie w swoim ruchu w gracza (może warto to wywalić do osobnej metody, bo często się to powtarza)
            przeciwnicy.get(i).getHitbox().setLocation((int) (prx + ruchprzeciwnika[0]), (int) pry);
            if (przeciwnicy.get(i).getHitbox().intersects(gracz.getHitbox())) {
                ruchprzeciwnika[0] = 0;
            }
            przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) pry);
            przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) (pry + ruchprzeciwnika[1]));
            if (przeciwnicy.get(i).getHitbox().intersects(gracz.getHitbox())) {
                ruchprzeciwnika[1] = 0;
            }
            przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) pry);
            przeciwnicy.get(i).update(ruchprzeciwnika);
        }
        //korekty ruchu gracza
        //sprawdzanie czy gracz nie zamierza wyjść poza mapę
        double ruchgracza[] = gracz.JakiRuch();
        if (gracz.getgy() <= 0 && ruchgracza[1] < 0) {
            ruchgracza[1] = 0;
        }
        if (gracz.getgy() >= Settings.Mapa.WYSOKOSC - Settings.Gracz.ROZMIAR && ruchgracza[1] > 0) {
            ruchgracza[1] = 0;
        }
        if (gracz.getgx() >= Settings.Mapa.SZEROKOSC - Settings.Gracz.ROZMIAR && ruchgracza[0] > 0) {
            ruchgracza[0] = 0;
        }
        if (gracz.getgx() <= 0 && ruchgracza[0] < 0) {
            ruchgracza[0] = 0;
        }
        //pętla sprawdzający czy gracz nie wejdzie w swoim ruchu w żadnego przeciwnika
        for (int j = 0; j < przeciwnicy.size(); j++) {
            gracz.getHitbox().setLocation((int) (gracz.getgx() + ruchgracza[0]), (int) gracz.getgy());
            if (gracz.getHitbox().intersects(przeciwnicy.get(j).getHitbox())) {
                ruchgracza[0] = 0;
            }
            gracz.getHitbox().setLocation((int) gracz.getgx() , (int) gracz.getgy());
            gracz.getHitbox().setLocation((int) gracz.getgx() , (int) (gracz.getgy()+ ruchgracza[1]));
            if (gracz.getHitbox().intersects(przeciwnicy.get(j).getHitbox())) {
                ruchgracza[1] = 0;
            }
            gracz.getHitbox().setLocation((int) gracz.getgx() , (int) gracz.getgy());
        }
        if(gracz.CzyZyje && przeciwnicy.size() > 0) {//pętla korekt ruchu przeciwnika
            for (int i = 0; i < przeciwnicy.size(); i++) {
                double ruchprzeciwnika[] = przeciwnicy.get(i).truch();
                double pry = przeciwnicy.get(i).getpy();
                double prx = przeciwnicy.get(i).getpx();
                //sprawdzanie czy przeciwnik nie zamierza wyjść poza mapę
                if (pry <= 0 && ruchprzeciwnika[1] < 0) {
                    ruchprzeciwnika[1] = 0;
                }
                if (pry >= Settings.Mapa.WYSOKOSC - Settings.Gracz.ROZMIAR && ruchprzeciwnika[1] > 0) {
                    ruchprzeciwnika[1] = 0;
                }
                if (prx >= Settings.Mapa.SZEROKOSC - Settings.Gracz.ROZMIAR && ruchprzeciwnika[0] > 0) {
                    ruchprzeciwnika[0] = 0;
                }
                if (prx <= 0 && ruchprzeciwnika[0] < 0) {
                    ruchprzeciwnika[0] = 0;
                }
                //pętla sprawdzająca czy przeciwnik nie wejdzie w swoim ruchu w żadnego innego przeciwnika (z użyciem biblioteki rectangle co ułatwia sprawdzanie kolizji do jednej metody)
                for (int j = 0; j < przeciwnicy.size(); j++) {
                    if (i != j) {
                        przeciwnicy.get(i).getHitbox().setLocation((int) (prx + ruchprzeciwnika[0]), (int) pry);
                        if (przeciwnicy.get(i).getHitbox().intersects(przeciwnicy.get(j).getHitbox())) {
                            ruchprzeciwnika[0] = 0;
                        }
                        przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) pry);
                        przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) (pry + ruchprzeciwnika[1]));
                        if (przeciwnicy.get(i).getHitbox().intersects(przeciwnicy.get(j).getHitbox())) {
                            ruchprzeciwnika[1] = 0;
                        }
                        przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) pry);
                    }
                }
                //sprawdzanie czy przeciwnik nie wejdzie w swoim ruchu w gracza (może warto to wywalić do osobnej metody, bo często się to powtarza)
                przeciwnicy.get(i).getHitbox().setLocation((int) (prx + ruchprzeciwnika[0]), (int) pry);
                if (przeciwnicy.get(i).getHitbox().intersects(gracz.getHitbox())) {
                    ruchprzeciwnika[0] = 0;
                }
                przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) pry);
                przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) (pry + ruchprzeciwnika[1]));
                if (przeciwnicy.get(i).getHitbox().intersects(gracz.getHitbox())) {
                    ruchprzeciwnika[1] = 0;
                }
                przeciwnicy.get(i).getHitbox().setLocation((int) prx, (int) pry);
                przeciwnicy.get(i).update(ruchprzeciwnika);
            }
            //korekty ruchu gracza
            //sprawdzanie czy gracz nie zamierza wyjść poza mapę
            double ruchgracza[] = gracz.truch();
            if (gracz.getgy() <= 0 && ruchgracza[1] < 0) {
                ruchgracza[1] = 0;
            }
            if (gracz.getgy() >= Settings.Mapa.WYSOKOSC - Settings.Gracz.ROZMIAR && ruchgracza[1] > 0) {
                ruchgracza[1] = 0;
            }
            if (gracz.getgx() >= Settings.Mapa.SZEROKOSC - Settings.Gracz.ROZMIAR && ruchgracza[0] > 0) {
                ruchgracza[0] = 0;
            }
            if (gracz.getgx() <= 0 && ruchgracza[0] < 0) {
                ruchgracza[0] = 0;
            }
            //pętla sprawdzający czy gracz nie wejdzie w swoim ruchu w żadnego przeciwnika
            for (int j = 0; j < przeciwnicy.size(); j++) {
                gracz.getHitbox().setLocation((int) (gracz.getgx() + ruchgracza[0]), (int) gracz.getgy());
                if (gracz.getHitbox().intersects(przeciwnicy.get(j).getHitbox())) {
                    ruchgracza[0] = 0;
                }
                gracz.getHitbox().setLocation((int) gracz.getgx(), (int) gracz.getgy());
                gracz.getHitbox().setLocation((int) gracz.getgx(), (int) (gracz.getgy() + ruchgracza[1]));
                if (gracz.getHitbox().intersects(przeciwnicy.get(j).getHitbox())) {
                    ruchgracza[1] = 0;
                }
                gracz.getHitbox().setLocation((int) gracz.getgx(), (int) gracz.getgy());
            }

            gracz.update(ruchgracza);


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

            for (Pocisk pocisk : pociski) {
                pocisk.update();

                // oznaczenie pocisku jako do usunięcia przy wyjsciu poza mape (lepiej tu niz wewnatrz pocisku bo bedzie latwiej potem)
                if (pocisk.getsrodekX() < 0 || pocisk.getsrodekX() > Settings.Mapa.SZEROKOSC || pocisk.getsrodekY() < 0 || pocisk.getsrodekY() > Settings.Mapa.WYSOKOSC) {
                    pocisk.setCzyAktywny(false);
                }
            }

            sprawdzKolizjePociskow();
            pociski.removeIf(pocisk -> !pocisk.getczyAktywny());//za pomocą lambdy
            for (int i = 0; i < przeciwnicy.size(); i++) {
                if (przeciwnicy.get(i).GetHP() <= 0) {
                    przeciwnicy.remove(i);
                }
            }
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
