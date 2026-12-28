package ui;
import manager.FilmManager;
import modeller.BaseMenu;
import modeller.Film;
import modeller.FilmSecim;
import modeller.FilmTuru;

import java.util.ArrayList;
import java.util.List;

public class FilmMenu extends BaseMenu {
    private FilmManager filmManager;
    public FilmMenu(FilmManager filmManager){//parametreliiii
        this.filmManager=filmManager;

    }
    public void menuGoster(){
        calisiyor=true;
        while(calisiyor){
            try {
                System.out.println("=== FİLM MENUSU ===");
                System.out.println("1 - Aksiyon");
                System.out.println("2 - Korku");
                System.out.println("3 - Komedi");
                System.out.println("4 - Dram");
                System.out.println("5 - Macera");
                System.out.println("6 - Gizem");
                System.out.println("7 - Belgesel");
                System.out.println("8 - Animasyon");
                System.out.println("9 - Romantik");
                System.out.println("10 - BilimKurgu");
                System.out.println("0 - geri gitmek icin");
                System.out.print("seciminiz=");

                int secim= scanner.nextInt();
                FilmTuru secilenTur=null;
                switch(secim) {
                    case 1 ->
                            secilenTur = FilmTuru.AKSIYON;
                    case 2 ->
                            secilenTur = FilmTuru.KORKU;
                    case 3 ->
                            secilenTur = FilmTuru.KOMEDI;
                    case 4 ->
                            secilenTur = FilmTuru.DRAM;
                    case 5 ->
                            secilenTur = FilmTuru.MACERA;
                    case 6 ->
                            secilenTur = FilmTuru.GIZEM;
                    case 7 ->
                            secilenTur = FilmTuru.BELGESEL;
                    case 8 ->
                            secilenTur = FilmTuru.ANIMASYON;
                    case 9 ->
                            secilenTur = FilmTuru.ROMANTIK;
                    case 10 ->
                            secilenTur = FilmTuru.BILIM_KURGU;
                    case 0 ->
                            cikis();

                }
                if(secilenTur!=null){
                    filmManager.filmleriListele(secilenTur);
                }
                List<Film > secilenFilmler = new ArrayList<>();
                for (Film film : filmManager.getTumFilmler()) { // getFilmler() metodu FilmManager'da olmalı
                    if (film.getTur() == secilenTur) {
                        secilenFilmler.add(film);
                    }
                }

                if (secilenFilmler.isEmpty()) {
                    System.out.println("Bu kategoride film yok.");
                    continue;
                }


                for (int i = 0; i < secilenFilmler.size(); i++) {
                    System.out.println((i + 1) + " - " + secilenFilmler.get(i).getAd());
                }
                System.out.print("Islem yapmak istediginiz filmi secin\n0 geri demek...  ");
                System.out.print("seciminiz=");
                int secenek = scanner.nextInt();
                scanner.nextLine();

                if (secenek == 0) continue;
                Film secilenFilm= FilmSecim.filmSec(secilenFilmler,secenek);
                if(secilenFilm==null){
                    System.out.println("gecersiz secim");
                }
                FilmGoruntulemeMenu filmIslemMenu = new FilmGoruntulemeMenu(secilenFilm);
                filmIslemMenu.menuGoster();

                }catch (Exception e) {
                System.out.println("Hata: Lütfen sadece rakam girişi yapınız!");


            }

        }

    }
}
