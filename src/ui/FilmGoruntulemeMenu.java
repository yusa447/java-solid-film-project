package ui;

import manager.FilmIstatistikService;
import manager.IzlemeManager;
import modeller.BaseMenu;
import modeller.Film;
import modeller.FilmIslemTuru;

public class FilmGoruntulemeMenu extends BaseMenu {
    private Film film;
    private IzlemeManager izlemeManager = new IzlemeManager();
    private FilmIstatistikService istatistikService = new FilmIstatistikService();

    public FilmGoruntulemeMenu(Film film) {
        this.film = film;
    }

    @Override
    public void menuGoster() {
            calisiyor = true;
             while (calisiyor) {
                try {
                    System.out.println("\n=== " + film.getAd() + " ===");
                    System.out.println("1 - Filmi izle");
                    System.out.println("2 - Izlenme istatistigi");
                    System.out.println("0 - Geri");
                    System.out.print("seciminiz=");

                    int secim = scanner.nextInt();
                    scanner.nextLine();

                    FilmIslemTuru filmIslemTuru= switch (secim) {
                        case 1 -> FilmIslemTuru.IZLE;
                        case 2 ->FilmIslemTuru.ISTATISTIK;
                        case 0 -> FilmIslemTuru.GERI;
                        default -> null;
                    };
                    if(filmIslemTuru==null){
                        System.out.println("gecersiz secim");

                    }
                    switch (filmIslemTuru){
                        case IZLE -> {

                            izlemeManager.filmIzle(film);
                        }
                        case ISTATISTIK -> istatistikService.izlenmeBilgisiYaz(film);
                        case GERI -> calisiyor=false;
                    }
                } catch (Exception e) {
                    System.out.println("Hata: lutfen secenekleri disinda bir rakam girmeyiniz!!!");
                    if (scanner.hasNextLine()) {
                            scanner.nextLine();
                    }
                }
             }
        }
    }


