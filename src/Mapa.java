import java.awt.*;
import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class Mapa extends JPanel{
    protected Gracz gracz;//mozna się zastanowic czy po tej mapie faktycznie jest sens dziedziczyc i czy nie zmienic jej pol na private. Faktycznie sensowniej jest mieć zawieranie.
    private ArrayList<Pocisk> pociski = new ArrayList<>();
    public Mapa(){
        //rozmiar i kolor tła mapy:
        this.setPreferredSize(new Dimension(Settings.getSzerokoscMapy(), Settings.getWysokoscMapy()));
        this.setBackground(Color.LIGHT_GRAY);

        gracz = new Gracz(200, 200, Settings.getRozmiarGracza(), Settings.getRozmiarGracza(), Settings.getPredkoscGracza(), Settings.getGraczMaxHP());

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
                            Settings.getPociskSzerokosc(),
                            Settings.getPociskDlugosc(),
                            e.getX(),
                            e.getY()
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
        for(Pocisk pocisk: pociski){
            pocisk.update();
        }
        pociski.removeIf(pocisk -> !pocisk.getczyAktywny());//za pomocą lambdy
        gracz.update();

    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);//Żeby najpierw JPanel wykonało swoje akcje np. zamalowanie tła i dopiero potem nasze akcje się wywołają
        gracz.rysuj(g);

        for (Pocisk p : pociski) {
            p.rysuj(g);
        }

    }
}
