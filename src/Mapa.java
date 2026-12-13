import java.awt.*;
import javax.swing.*;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class Mapa extends JPanel{
    protected Gracz gracz;
    private ArrayList<Pocisk> pociski = new ArrayList<>();
    public Mapa(){

        this.setPreferredSize(new Dimension(Settings.getScreenWidth(), Settings.getScreenHeight()));
        this.setBackground(Color.LIGHT_GRAY);

        gracz = new Gracz(200, 200, Settings.getRozmiarGracza(), Settings.getRozmiarGracza(), Settings.getPredkoscGracza(), Settings.getGraczMaxHP());

        // panel odbiera zdarzenia z klawiatury
        this.setFocusable(true);
        this.addKeyListener(gracz);


        //tworzenie pocisków
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1) {
                    Pocisk nowyPocisk = new Pocisk(
                            gracz.getcenterX(),
                            gracz.getcenterY(),
                            Settings.getPociskSzerokosc(),
                            Settings.getPociskDlugosc(),
                            e.getX(),
                            e.getY()
                    );
                    pociski.add(nowyPocisk);
                }
            }
        });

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
        pociski.removeIf(pocisk -> !pocisk.getIsLive());
        gracz.update();

    }

    @Override
    public void paintComponent(Graphics g){
        gracz.rysuj(g);

        for (Pocisk p : pociski) {
            p.rysuj(g);
        }

    }
}
