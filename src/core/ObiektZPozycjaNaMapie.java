package core;

public interface ObiektZPozycjaNaMapie {
    public double getsrodekX();
    public double getsrodekY();
    public boolean czyWewnatrzHitboxu(double x, double y);
    public boolean czyWewnatrzHitboxu(ObiektZPozycjaNaMapie o);
}
