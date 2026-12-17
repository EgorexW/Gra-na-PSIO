package core;

// Myśle ze dawanie public final jest czytelniejsze niz osobno prywatne pola i osobno gettery,
// skoro te wartosci i tak sie nie beda zmieniac a w razie czego mozna to zawsze zmieniac dla poszczegolnych pol.
// Dodatkowo zeby latwiej bylo sie polapac ktora wartosc dotyczy czego mamy pomocnicze klasy ktore grupuja wartosci. 
// Nazwy wielkimi literami bo to stałe wiec beda sie wyrozniac i tak ajest konwencja.
// ~ Piotr (jakby cos to mozna zawsze wrocic do poprzedniej wersji, ten komentarz jest potem do wywalenia TODO)
public final class Settings {
    private Settings() {} // zablokowanie możliwości tworzenia instancji klasy

    public static final class Mapa {
        public static final int SZEROKOSC = 1000;
        public static final int WYSOKOSC = 600;
    }

    public static final class Gracz {
        public static final int MAX_HP = 100;
        public static final int ROZMIAR = 30;
        public static final int PREDKOSC = 5;
    }

    public static final class Pocisk {
        public static final double PREDKOSC = 5;
        public static final int SZEROKOSC = 5;
        public static final int DLUGOSC = 5;
    }
    public static final class Gunner{
        public static final int MAX_HP = 10;
        public static final int ROZMIAR = 30;
        public static final int PREDKOSC = 3;
    }
}
