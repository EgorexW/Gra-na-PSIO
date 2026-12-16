package istoty;
import java.awt.*;
import istoty.Przeciwnik;

import java.util.ArrayList;
import java.util.Random;
public class AIPrzeciwnika {
    //AI działa na zasadzie generowania losowej listy poleceń ruchu (ścieżki) dla przeciwnika przez nastepne 5 sekund
    private static int dlugoscwykonywaniadrogi = 300;
    private static int mnoznikwykonywaniaczynnosci = 30;
    ArrayList<ArrayList<Integer>> listakrokow;
    public static Random random = new Random();
    public AIPrzeciwnika(){
        listakrokow = new ArrayList<ArrayList<Integer>>();
    }
    public  void generujtrase(){
        listakrokow.clear();
        int limitlosowania = 0;
        while(limitlosowania <10){
            //każdy krok zawiera czas wykonywania w klatkach, kierunek ruchu po osi x oraz kierunek ruchu po osi y
            // na razie zrobilem by lista czynnosci nie wykraczala czasem poza dziesieciokrotnosc minimalnego czasu wykonywania czynnosci, potem moze dodam zmienne by mozna bylo to bardziej modyfikowac
            ArrayList krok = new ArrayList<Integer>();
            int dlugwykczynnosci = random.nextInt(1, 11-limitlosowania);
            limitlosowania+=dlugwykczynnosci;
            krok.add(dlugwykczynnosci*mnoznikwykonywaniaczynnosci);
            krok.add(random.nextInt(-1,2));
            krok.add(random.nextInt(-1,2));
            listakrokow.add(krok);
        }

    }
    public int getDlugoscwykonywaniadrogi() { return dlugoscwykonywaniadrogi;}
}
