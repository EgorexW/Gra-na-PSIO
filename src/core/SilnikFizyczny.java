package core;

import java.awt.Rectangle;
import java.util.ArrayList;

import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pocisk;

public class SilnikFizyczny {

    public void update(Gracz gracz, ArrayList<Przeciwnik> przeciwnicy) {

        iterateEnemies(gracz, przeciwnicy);
        //korekty ruchu gracza
        //sprawdzanie czy gracz nie zamierza wyjść poza mapę
        int ruchgracza[] = KolizjezMapa(gracz.truch(), gracz.getgx(), gracz.getgy(), Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR);

        //pętla sprawdzający czy gracz nie wejdzie w swoim ruchu w żadnego przeciwnika

        for (int j = 0; j < przeciwnicy.size(); j++) {
            ruchgracza = KolizjeObiektow(gracz.getHitbox(), przeciwnicy.get(j).getHitbox(), gracz.getgx(), gracz.getgy(), ruchgracza);
        }

        gracz.update(ruchgracza);

    }

    private void iterateEnemies(Gracz gracz, ArrayList<Przeciwnik> przeciwnicy) {
        for (int i = 0; i < przeciwnicy.size(); i++) {
            int ruchprzeciwnika[] = KolizjezMapa(przeciwnicy.get(i).truch(), przeciwnicy.get(i).getpx(), przeciwnicy.get(i).getpy(), Settings.Gunner.ROZMIAR, Settings.Gunner.ROZMIAR);

            //pętla sprawdzająca czy przeciwnik nie wejdzie w swoim ruchu w żadnego innego przeciwnika (z użyciem biblioteki rectangle co ułatwia sprawdzanie kolizji do jednej metody)
            for (int j = 0; j < przeciwnicy.size(); j++) {
                if (i != j) {
                    ruchprzeciwnika = KolizjeObiektow(przeciwnicy.get(i).getHitbox(), przeciwnicy.get(j).getHitbox(), przeciwnicy.get(i).getpx(), przeciwnicy.get(i).getpy(), ruchprzeciwnika);
                }
            }
            //sprawdzanie czy przeciwnik nie wejdzie w swoim ruchu w gracza (może warto to wywalić do osobnej metody, bo często się to powtarza)
            ruchprzeciwnika = KolizjeObiektow(przeciwnicy.get(i).getHitbox(), gracz.getHitbox(), przeciwnicy.get(i).getpx(), przeciwnicy.get(i).getpy(), ruchprzeciwnika);
            przeciwnicy.get(i).update(ruchprzeciwnika);
        }
    }


    public void updatePociski(ArrayList<Pocisk> pociski, Gracz gracz, ArrayList<Przeciwnik> przeciwnicy) {

        for (Pocisk pocisk : pociski) {
            pocisk.update();

            // oznaczenie pocisku jako do usunięcia przy wyjsciu poza mape (lepiej tu niz wewnatrz pocisku bo bedzie latwiej potem)
            if (pocisk.getsrodekX() < 0 || pocisk.getsrodekX() > Settings.Mapa.SZEROKOSC || pocisk.getsrodekY() < 0 || pocisk.getsrodekY() > Settings.Mapa.WYSOKOSC) {
                pocisk.setCzyAktywny(false);
            }
        }

        sprawdzKolizjePociskow(pociski, gracz, przeciwnicy);
        pociski.removeIf(pocisk -> !pocisk.getczyAktywny());//za pomocą lambdy

    }


    private void sprawdzKolizjePociskow(ArrayList<Pocisk> pociski, Gracz gracz, ArrayList<Przeciwnik> przeciwnicy) {
        for (Pocisk pocisk : pociski) {
            // kolizja z przeciwnikiem
            for (Przeciwnik przeciwnik : przeciwnicy) {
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

    private int[] KolizjezMapa(int[] truch, int pozycjax, int pozycjay, int wymiaryx, int wymiaryy) {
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

    private int[] KolizjeObiektow(Rectangle Kolizjant, Rectangle Kolizjowany, int pozycjax, int pozycjay, int truch[]) {
        int korektaruchu[] = truch;
        Kolizjant.setLocation(pozycjax + korektaruchu[0], pozycjay);
        if (Kolizjant.intersects(Kolizjowany)) {
            korektaruchu[0] = 0;
        }
        Kolizjant.setLocation(pozycjax, pozycjay);
        Kolizjant.setLocation(pozycjax, pozycjay + korektaruchu[1]);
        if (Kolizjant.intersects(Kolizjowany)) {
            korektaruchu[1] = 0;
        }
        Kolizjant.setLocation(pozycjax, pozycjay);
        return korektaruchu;
    }
}
