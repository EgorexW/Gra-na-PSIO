package core;

import java.awt.*;
import javax.swing.*;
import java.awt.Rectangle;
import javax.swing.JOptionPane;

import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pistolet;
import obiekty.bronie.Pocisk;

import java.util.ArrayList;

public class Mapa extends JPanel {
    protected Gracz gracz;//mozna się zastanowic czy po tej mapie faktycznie jest sens dziedziczyc i czy nie zmienic jej pol na private. Faktycznie sensowniej jest mieć zawieranie.
    private ArrayList<Pocisk> pociski = new ArrayList<>();
    private ArrayList<Przeciwnik> przeciwnicy = new ArrayList<>();
    private Timer timer;
    private UIGracza UI;
    public Mapa() {
        //rozmiar i kolor tła mapy:
        this.setPreferredSize(new Dimension(Settings.Mapa.SZEROKOSC, Settings.Mapa.WYSOKOSC));
        this.setBackground(Color.LIGHT_GRAY);
        this.setLayout(new BorderLayout()); // potrzebne by UI domyślnie nie lądowało w swoim minimalnym rozmiarze na górnym srodku ekranu

        gracz = new Gracz(200, 200, Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR, Settings.Gracz.PREDKOSC, Settings.Gracz.MAX_HP, new Pistolet());

        UI = new UIGracza(gracz.GetHP());
        this.add(UI, BorderLayout.CENTER); // dzięki takiemu zadeklarowaniu UI dostosowuje się domyślnie do rozmiaru okna/mapy


        //Na potrzeby pierwszych implementacji -> przeciwnik stojący w miejscu: (moc=10, broń=Pistolet)
        for(int i = 0; i < 2; i++){
        przeciwnicy.add(new Przeciwnik(
                400+i*50,
                200,
                Settings.Gunner.ROZMIAR,
                Settings.Gunner.ROZMIAR,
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

        if(gracz.CzyZyje && przeciwnicy.size() > 0) {//pętla korekt ruchu przeciwnika
            for (int i = 0; i < przeciwnicy.size(); i++) {
                int ruchprzeciwnika[] = KolizjezMapa(przeciwnicy.get(i).truch(),przeciwnicy.get(i).getpx(), przeciwnicy.get(i).getpy(), Settings.Gunner.ROZMIAR, Settings.Gunner.ROZMIAR );

                //pętla sprawdzająca czy przeciwnik nie wejdzie w swoim ruchu w żadnego innego przeciwnika (z użyciem biblioteki rectangle co ułatwia sprawdzanie kolizji do jednej metody)
                for (int j = 0; j < przeciwnicy.size(); j++) {
                    if (i != j) {
                        ruchprzeciwnika = KolizjeObiektow(przeciwnicy.get(i).getHitbox(), przeciwnicy.get(j).getHitbox(), przeciwnicy.get(i).getpx(),przeciwnicy.get(i).getpy(), ruchprzeciwnika );
                    }
                }
                //sprawdzanie czy przeciwnik nie wejdzie w swoim ruchu w gracza (może warto to wywalić do osobnej metody, bo często się to powtarza)
                ruchprzeciwnika = KolizjeObiektow(przeciwnicy.get(i).getHitbox(), gracz.getHitbox(), przeciwnicy.get(i).getpx(),przeciwnicy.get(i).getpy(), ruchprzeciwnika );
                przeciwnicy.get(i).update(ruchprzeciwnika);
            }
            //korekty ruchu gracza
            //sprawdzanie czy gracz nie zamierza wyjść poza mapę
            int ruchgracza[] = KolizjezMapa(gracz.truch(),gracz.getgx(), gracz.getgy(), Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR);

            //pętla sprawdzający czy gracz nie wejdzie w swoim ruchu w żadnego przeciwnika

            for (int j = 0; j < przeciwnicy.size(); j++) {
                ruchgracza = KolizjeObiektow(gracz.getHitbox(), przeciwnicy.get(j).getHitbox(),gracz.getgx(),gracz.getgy(), ruchgracza  );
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
    private int[] KolizjezMapa(int[] truch,int pozycjax,int pozycjay, int wymiaryx, int wymiaryy ){
        int korektaruchu[] = truch;

        if (pozycjay <= 0 && korektaruchu[1] < 0) {
            korektaruchu[1] = 0;
        }
        if (pozycjay >= Settings.Mapa.WYSOKOSC - wymiaryy && korektaruchu[1] > 0) {
            korektaruchu[1] = 0;
        }
        if (pozycjax >= Settings.Mapa.SZEROKOSC - wymiaryx && korektaruchu[0] > 0) {
            korektaruchu[0] = 0;
        }
        if (pozycjax <= 0 && korektaruchu[0] < 0) {
            korektaruchu[0] = 0;
        }
        return korektaruchu;
    }
    private int[] KolizjeObiektow(Rectangle Kolizjant, Rectangle Kolizjowany,int pozycjax, int pozycjay,int truch[] ){
        int korektaruchu[] = truch;
        Kolizjant.setLocation( pozycjax + korektaruchu[0], pozycjay);
        if (Kolizjant.intersects(Kolizjowany)) {
            korektaruchu[0] = 0;
        }
        Kolizjant.setLocation( pozycjax, pozycjay);
        Kolizjant.setLocation(pozycjax,pozycjay + korektaruchu[1]);
        if (Kolizjant.intersects(Kolizjowany)) {
            korektaruchu[1] = 0;
        }
        Kolizjant.setLocation(pozycjax, pozycjay);
        return korektaruchu;
    }
}
