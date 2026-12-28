package ui;
import manager.FilmManager;
import manager.KullaniciManager;
import modeller.BaseMenu;
import modeller.Kullanici;
public class KullaniciMenu extends BaseMenu {
    private Kullanici kullanici;
    private FilmMenu filmMenu;
    private KullaniciManager kullaniciManager;
    private FilmManager filmManager;

    public KullaniciMenu(Kullanici kullanici, KullaniciManager kullaniciManager, FilmManager filmManager) {
        this.kullanici = kullanici;
        this.filmManager = filmManager;
        this.kullaniciManager = kullaniciManager;
        this.filmMenu = new FilmMenu(filmManager);
    }

    @Override
    public void menuGoster() {
        calisiyor = true;
        while (calisiyor) {
            try {
                System.out.println("\n=== KULLANİCİ MENUSU ===");
                System.out.println("1 - film menusune gecmek icin");
                System.out.println("2 - profil bilgilerini goruntulemek icin");
                System.out.println("0 - geri gitmek icin");
                System.out.print("seciminiz=");

                int secim = scanner.nextInt();
                scanner.nextLine();
                switch (secim) {
                    case 1 -> filmMenu.menuGoster();
                    case 2 -> {
                        System.out.print("kullanici adiniz=" + kullanici.getAdSoyad());
                        System.out.println("\tnumaraiz=" + kullanici.getNumara());
                    }
                    case 0 -> {
                        System.out.println("ana menuye donuluyor.");
                        cikis();
                    }
                    default -> System.out.println("hatali secim.");
                }
            } catch (Exception e) {
                System.out.println("beklenmedik hata olustu !"+e.getMessage());
                scanner.nextLine();//hatalı giris temizleme isi....
            }
        }
    }
}






