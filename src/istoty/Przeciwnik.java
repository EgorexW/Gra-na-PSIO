package istoty;

import java.awt.*;
import java.util.List;

import obiekty.bronie.Pocisk;
import obiekty.bronie.StrategiaAtaku;

public class Przeciwnik extends Istota {
    private StrategiaAtaku strategiaAtaku;
    private int licznikKlatekDoStrzalu;
    private int moc; //Na przyszłe implementacje takie jak sortowanie (usuńcie ten komentarz po implementacji sortowania)
    public Przeciwnik(
            double x,
            double y,
            int szerokosc,
            int dlugosc,
            int HP,
            int moc,
            StrategiaAtaku strategiaAtaku
    ) {
        //Brak ruchu przeciwnika na tym etapie -> prędkość=0
        super(x, y, szerokosc, dlugosc, 0.0, HP);
        this.moc = moc;
        this.strategiaAtaku = strategiaAtaku;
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
    
    //Update, ale dla innych parametrów
    public void update(Istota cel, List<Pocisk> pociski) {
        update();

        if (strategiaAtaku == null || cel == null) {
            return;
        }//Sprawdzenie czy na pewno strategia ataku oraz cel istnieją (jeśli nie, to dla tej klatki przerywa się wykonywanie metody i wraca do Mapa.update())

        licznikKlatekDoStrzalu++;
        if (licznikKlatekDoStrzalu >= strategiaAtaku.getCzasOdnowienia()) {
            strategiaAtaku.atakuj(this, cel, pociski);
            licznikKlatekDoStrzalu = 0;
        }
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
} 
