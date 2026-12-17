package core;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import istoty.Przeciwnik;
import obiekty.bronie.Pistolet;
import obiekty.bronie.Snajperka;

public class Poziomy implements Serializable {
    private static final long serialVersionUID = 1L;//wersja serializacji, musi byc zapisana

    public final static byte[] SerializacjaPoziomów() throws IOException {

        //lista poziomow
        List<DanePoziomu> listaPoziomow = new ArrayList<>();

        listaPoziomow.add(new DanePoziomu(
                new Przeciwnik[]{new Przeciwnik(450, 200,
                        Settings.Gracz.ROZMIAR,
                        Settings.Gracz.ROZMIAR,
                        20, new Pistolet(), 10)}));

        listaPoziomow.add(new DanePoziomu(new Przeciwnik[]{new Przeciwnik(450, 200,
                Settings.Gracz.ROZMIAR,
                Settings.Gracz.ROZMIAR,
                30, new Snajperka(), 10)}));


        Przeciwnik[] PrzeciwnicyPoziom3 = new Przeciwnik[2];
        for (int i = 0; i < PrzeciwnicyPoziom3.length; i++) {
            PrzeciwnicyPoziom3[i] = new Przeciwnik(
                    400 + i * 50,
                    200,
                    Settings.Gracz.ROZMIAR,
                    Settings.Gracz.ROZMIAR,
                    20,
                    new Snajperka(),
                    10
            );
        }
        listaPoziomow.add(new DanePoziomu(PrzeciwnicyPoziom3));

        listaPoziomow.sort(Comparator.comparingInt(DanePoziomu::getPrzeciwnicyHP));
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(listaPoziomow);
        }
        return baos.toByteArray();
    }
}

