package istoty;

import java.awt.*;

import obiekty.bronie.StrategiaAtaku;

public class Przeciwnik extends Istota implements Comparable<Przeciwnik> {
    private int licznikKlatekDoStrzalu;
    private int moc; 
    public Przeciwnik(
            double x,
            double y,
            int szerokosc,
            int dlugosc,
            int HP,
            StrategiaAtaku strategiaAtaku,
            int moc
    ) {
        //Brak ruchu przeciwnika na tym etapie -> prędkość=0
        super(x, y, szerokosc, dlugosc, 0.0, HP, strategiaAtaku);
        this.moc = moc;
        this.licznikKlatekDoStrzalu = 0;
    }

    //Metoda pozwala ustawić lub podmienić strategię ataku w trakcie gry
    public void ustawStrategieAtaku(StrategiaAtaku nowaStrategia) {
        this.strategiaAtaku = nowaStrategia;
        this.licznikKlatekDoStrzalu = 0;
    }

    public int getMoc() {
        return moc;
    }

    @Override
    public void update() {} //Przeciwnik stoi w miejscu — narazie nie trzeba mu zmieniać współrzędnych
    
    // Update dla logiki strzelania - jeśli jest pocisk do wystrzelenia do go dodaje do kolejki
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
} 
