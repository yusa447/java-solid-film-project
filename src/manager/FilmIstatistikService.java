package manager;

import modeller.Film;

public class FilmIstatistikService {
    public void izlenmeBilgisiYaz(Film film){
        System.out.println(film.getAd()+" -> "+film.getIzlenmeSayisi()+" kez izlendi ");
    }
    public void izlenmeBilgisiYaz(Film film, boolean detay) {
        System.out.println("==========================================");
        System.out.println("Film: " + film.getAd());
        System.out.println("Tür: " + film.getTur());
        System.out.println("Yıl: " + film.getYil());
        System.out.println("IMDB: " + film.getImbd());
        System.out.println("İzlenme Sayısı: " + film.getIzlenmeSayisi());
        System.out.println("==========================================");
    }
}
