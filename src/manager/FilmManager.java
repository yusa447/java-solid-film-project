package manager;
import modeller.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FilmManager {
    Scanner scanner = new Scanner(System.in);
    private ArrayList<Film> filmler = new ArrayList<>();

    public FilmManager() {
        filmler.add(new KomediFilmi("GORA", 2004, 8.0));
        filmler.add(new DramFilmi("BABAM VE OĞLUM", 2005, 8.3));
        filmler.add(new BilimKurguFilmi("INTERSTELLAR", 2014, 8.6));
        filmler.add(new MaceraFilmi("Yüzüklerin Efendisi",2001,9.2));
        filmler.add(new GizemFilmi("Harry Potter",2002,8.7));
        filmler.add(new BelgeselFilmi("Kozmos",1980,9.6));
        filmler.add(new AnimasyonFilmi("Ruhların Kaçışı",2001,8.6));
        filmler.add(new RomantikFilm("Titanik",1997,9.1));
        //KORKU FİLMLERİMİZZZ
        filmler.add(new KorkuFilmi("KORKU SEANSİ", 2024, 8.8));
        filmler.add(new KorkuFilmi("KOTU RUH UYANİS", 2011, 6.8));
        filmler.add(new KorkuFilmi("SİCCİN 8", 2023, 8.9));
        //AKSİYON FİLMLERİMİZZZZZ
        filmler.add(new AksiyonFilmi("TRUVA", 2011, 7.6));
        filmler.add(new AksiyonFilmi("OSCAR", 2000, 8.5));
        filmler.add(new AksiyonFilmi("JOHN WİCK 4 ", 2024, 6.8));
    }

    public void filmleriListele(FilmTuru filmTuru) {
        System.out.println("===" + filmTuru.getAd().toUpperCase() + "FİLMLERİ ===");
        for (Film film : filmler) {
            if (film.getTur() == (filmTuru)) {
                film.filmBilgisi();//polymoly
            }
        }
    }

    public void filmEkle() {
        try {
            System.out.println("\nHangi kategoriye film eklemek istersiniz");
            for (FilmTuru filmTuru : FilmTuru.values()) {
                System.out.println(filmTuru.getSecim() + " - " + filmTuru.getAd());
            }
            int secim = scanner.nextInt();
            scanner.nextLine();
            FilmTuru filmTuru = FilmTuru.secimdebull(secim);
            if (filmTuru == null) {
                System.out.println("boyle bir kategori bulunmamaktadir.");
                return;
            }
            System.out.print("eklenmek istenen filmin adi=");
            String ad = scanner.nextLine();
            System.out.print("eklenmek istenen filmin yili=");
            int yili = scanner.nextInt();
            System.out.print("eklenmek istenen filmin puani=");
            double imbd = scanner.nextDouble();
            scanner.nextLine();
            Film film = switch (filmTuru) {
                case KORKU ->
                        new KorkuFilmi(ad, yili, imbd);
                case AKSIYON ->
                        new AksiyonFilmi(ad, yili, imbd);
                case DRAM ->
                        new DramFilmi(ad, yili, imbd);
                case KOMEDI ->
                        new KomediFilmi(ad, yili, imbd);
                case MACERA ->
                        new MaceraFilmi(ad, yili, imbd);
                case GIZEM ->
                        new GizemFilmi(ad, yili, imbd);
                case BELGESEL ->
                        new BelgeselFilmi(ad, yili, imbd);
                case ANIMASYON ->
                        new AnimasyonFilmi(ad, yili, imbd);
                case ROMANTIK ->
                        new RomantikFilm(ad, yili, imbd);
                case BILIM_KURGU ->
                        new BilimKurguFilmi(ad, yili, imbd);
            };
            filmler.add(film);
            System.out.println("film basariyla eklendi");
        }catch (Exception e) {
            System.out.println("Hata: Gecersiz veri tipi girdiniz! (Lutfen yili tam sayi, puani noktali giriniz)");
            scanner.nextLine();
        }
    }


    public void filmCikar() {
        try {
            System.out.println("\n hangi kategoriden cikarmak istersiniz");
            for (FilmTuru filmTuru : FilmTuru.values()) {
                System.out.println(filmTuru.getSecim() + " - " + filmTuru.getAd());
            }
            System.out.print("seciminiz=");
            int secim = scanner.nextInt();
            scanner.nextLine();
            FilmTuru secilenTur = FilmTuru.secimdebull(secim);
            if (secilenTur == null) {
                System.out.println("boyle bir kategori bulunmamaktadir..");


            }
            System.out.print("silinecek filmin adini giriniz=");
            String silinecekAd = scanner.nextLine();
            boolean sil = filmler.removeIf(f -> f.getAd().equalsIgnoreCase(silinecekAd) && f.getTur() == secilenTur);
            if (sil)
                System.out.println("film silindi");
            else
                System.out.println("film bulunamadi");
        }catch (Exception e) {
            System.out.println("Hata: Gecersiz bir giris yapildi!");
            scanner.nextLine();
        }
    }


    public ArrayList<Film> getTumFilmler() {
        return filmler;
    }
}










