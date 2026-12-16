package istoty;
import java.awt.*;
import istoty.Przeciwnik;

import java.util.ArrayList;
import java.util.Random;
public class AIPrzeciwnika {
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
            ArrayList krok = new ArrayList<Integer>();
            int dlugwykczynnosci = random.nextInt(1, 11-limitlosowania);
            limitlosowania+=dlugwykczynnosci;
            krok.add(dlugwykczynnosci*mnoznikwykonywaniaczynnosci);
            krok.add(random.nextInt(-1,2));
            krok.add(random.nextInt(-1,2));
            listakrokow.add(krok);
        }

    }
}
