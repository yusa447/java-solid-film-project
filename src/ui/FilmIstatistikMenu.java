package ui;
import manager.FilmIstatistikService;
import manager.FilmManager;
import modeller.BaseMenu;
import modeller.Film;

import java.util.InputMismatchException;

public class FilmIstatistikMenu extends BaseMenu {
    FilmManager filmManager;
    public FilmIstatistikMenu(FilmManager filmManager){
        this.filmManager=filmManager;
    }
    @Override
    public void menuGoster(){
        calisiyor = true;
        while (calisiyor) {
            try {
                System.out.println("\n=== FILM ISTATISTIK MENU ===");
                for (int i = 0; i < filmManager.getTumFilmler().size(); i++) {
                    System.out.println((i + 1) + " - " + filmManager.getTumFilmler().get(i).getAd());
                }
                System.out.println("0 - Geri");

                int secim = scanner.nextInt();
                scanner.nextLine();

                if (secim == 0) {
                    calisiyor = false;
                } else if (secim > 0 && secim <= filmManager.getTumFilmler().size()) {
                    Film secilenFilm = filmManager.getTumFilmler().get(secim - 1);
                    System.out.println("\n1 - Basit izlenme sayısı");
                    System.out.println("2 - Detaylı istatistik (Overloading metodu)");
                    System.out.print("Seciminiz = ");
                    int secimTipi = scanner.nextInt();
                    scanner.nextLine();
                    FilmIstatistikService filmIstatistikService=new FilmIstatistikService();
                    if(secimTipi == 1) {
                        filmIstatistikService.izlenmeBilgisiYaz(secilenFilm);
                    }   else if(secimTipi == 2) {
                        filmIstatistikService.izlenmeBilgisiYaz(secilenFilm, true); // Overloading
                    } else {
                        System.out.println("Gecersiz secim!");
                    }

                }
            }catch (InputMismatchException e){
                System.out.println("lutfen sadece sayi giriniz...");
                scanner.nextLine();
            }
        }
    }
}






