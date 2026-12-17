package istoty;

import java.awt.*;
import java.awt.Rectangle;

import core.Settings;
import obiekty.bronie.StrategiaAtaku;

public class Przeciwnik extends Istota implements Comparable<Przeciwnik> {
    private int licznikKlatekDoStrzalu;
    private int moc;
    private AIPrzeciwnika AI;
    private int licznikdokoncakroku;
    private int licznikdokoncadrogi;
    private int nrkroku;
    public Przeciwnik(
            double x,
            double y,
            int szerokosc,
            int dlugosc,
            int HP,
            StrategiaAtaku strategiaAtaku,
            int moc

    ) {

        super(x, y, szerokosc, dlugosc, Settings.Gracz.PREDKOSC-2, HP, strategiaAtaku);
        this.moc = moc;
        this.licznikKlatekDoStrzalu = 0;
        this.AI = new AIPrzeciwnika();
        this.AI.generujtrase();
        this.licznikdokoncakroku = 0;
        this.licznikdokoncadrogi = 0;
        this.nrkroku = 0;
    }

    //Metoda pozwala ustawić lub podmienić strategię ataku w trakcie gry
    public void ustawStrategieAtaku(StrategiaAtaku nowaStrategia) {
        this.strategiaAtaku = nowaStrategia;
        this.licznikKlatekDoStrzalu = 0;
    }

    public int getMoc() {
        return moc;
    }

    //potrzebne do sortowania poziomów
    public int getHP(){
        return HP;
    }

    @Override
    public double[] JakiRuch(){
        double[] truch = {0,0};
        truch[0] = AI.listakrokow.get(nrkroku).get(1) * predkosc;
        truch[1] = AI.listakrokow.get(nrkroku).get(2) * predkosc;

        licznikdokoncakroku ++;
        licznikdokoncadrogi ++;
        if(licznikdokoncakroku == AI.listakrokow.get(nrkroku).get(0)){
            nrkroku++;
            licznikdokoncakroku = 0;
        }
        if(licznikdokoncadrogi == AI.getDlugoscwykonywaniadrogi()){
            AI.generujtrase();
            licznikdokoncadrogi = 0;
            nrkroku = 0;
        }
        return truch;
    }
    @Override
    public  void update(double ruch[]) {
        this.y += ruch[1];
        this.x += ruch[0];
        this.hitbox.setLocation((int) this.x, (int) this.y);
    }//Przeciwnik stoi w miejscu — narazie nie trzeba mu zmieniać współrzędnych
    
    // Update dla logiki strzelania — jeśli jest pocisk do wystrzelenia to go dodaje do kolejki
    public void update(Istota cel) {
        if (strategiaAtaku == null || cel == null) {
            return;
        }//Sprawdzenie czy na pewno strategia ataku oraz cel istnieją (jeśli nie, to dla tej klatki przerywa się wykonywanie metody i wraca do Mapa.update())

        if (++licznikKlatekDoStrzalu < strategiaAtaku.getCzasOdnowienia()) {
            return;
        }
        
        licznikKlatekDoStrzalu = 0;
        this.pociskiDoWystrzelenia.add(strategiaAtaku.atakuj(this, cel.getsrodekX(), cel.getsrodekY()));
    }

    @Override
    public void rysuj(Graphics g) {
        //Tymczasowy prostokąt dla przeciwnika przed wstawieniem pixel arta
        g.setColor(Color.RED);
        g.fillRect((int) this.x, (int) this.y, this.szerokosc, this.dlugosc);
        // tymczasowe wyswietlanie HP przeciwnika dla zobrazowania
        g.setColor(Color.BLACK);
        g.drawString(""+this.HP, (int) (this.x + this.getsrodekX())/2, (int) this.getsrodekY());
    }

    @Override
    public int compareTo(Przeciwnik p) {
        return this.moc - p.moc;
    }
    public double getpx(){
        return this.x;
    }
    public double getpy(){
        return this.y;
    }
    public double getpredkosc(){
        return this.predkosc;
    }
    public Rectangle getHitbox(){
        return this.hitbox;
    }
} 
