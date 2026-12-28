package manager;

import modeller.Film;

public class IzlemeManager {
    public void filmIzle(Film film){
        film.izlendi();
        System.out.println("film izlendi! toplam izlenme sayisi="+film.getIzlenmeSayisi());

    }
}
