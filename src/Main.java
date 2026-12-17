import javax.swing.*;

import core.Mapa;
import core.Poziomy;

import java.io.IOException;
import core.UIGracza;

public class Main{
    public void main() throws IOException, ClassNotFoundException {
        JFrame window = new JFrame("Mateusz");//Tworzenie okna gry
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//Konieczna linia, żeby po zamknięciu okna program na pewno się skończył
        Poziomy poziomy = new Poziomy();//Dodanie poziomow gry
        Mapa mapa = new Mapa(poziomy.SerializacjaPoziomów());//odpalenie mapy z danymi poziomami
        window.add(mapa);//Wstawianie panelu do okna

        Mapa mapa = new Mapa();

        window.add(mapa);//Wstawianie panelu do
        window.pack();//Dopasowanie wymiarów
        window.setLocationRelativeTo(null);//Wyśrodkowanie okna na środku ekranu
        window.setVisible(true);//Okno widoczne dla użytkownika (domyślnie jest ukryte)
        window.setResizable(false);//Blokada przeciw zmianie rozmiaru okna myszą


    }
}