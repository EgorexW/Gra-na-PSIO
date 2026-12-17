import javax.swing.*;

import core.Mapa;
import core.UIGracza;

public class Main{
    public void main(){
        JFrame window = new JFrame("Mateusz");//Tworzenie okna gry
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//Konieczna linia, żeby po zamknięciu okna program na pewno się skończył
        
        Mapa mapa = new Mapa();

        window.add(mapa);//Wstawianie panelu do
        window.pack();//Dopasowanie wymiarów
        window.setLocationRelativeTo(null);//Wyśrodkowanie okna na środku ekranu
        window.setVisible(true);//Okno widoczne dla użytkownika (domyślnie jest ukryte)
        window.setResizable(false);//Blokada przeciw zmianie rozmiaru okna myszą


    }
}