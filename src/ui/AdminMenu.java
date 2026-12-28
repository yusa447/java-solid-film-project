package ui;
import manager.FilmManager;
import manager.KullaniciManager;
import modeller.BaseMenu;
import java.util.InputMismatchException;
public class AdminMenu extends BaseMenu {
        private KullaniciManager kullaniciManager;
        private FilmManager filmManager;
        private FilmMenu filmMenu;
        public AdminMenu(KullaniciManager kullaniciManager, FilmManager filmManager) {
            this.kullaniciManager = kullaniciManager;
            this.filmManager = filmManager;
            this.filmMenu = new FilmMenu(filmManager);
        }
        public void menuGoster() {
           calisiyor=true;

            while (calisiyor) {
                try {
                    System.out.println("\n=== ADMIN MENÜSÜ ===");
                    System.out.println("1 - Kullanıcıları Listele");
                    System.out.println("2 - Film Ekle");
                    System.out.println("3 - Film Sil");
                    System.out.println("4 - Film Menüsüne Git");
                    System.out.println("5 - Film izleme istatistikleri");
                    System.out.println("0 - Çıkış");

                    int secim = scanner.nextInt();

                    switch (secim) {
                        case 1 ->kullaniciManager.listeleme();
                        case 2 -> filmManager.filmEkle();
                        case 3 -> filmManager.filmCikar();
                        case 4 -> filmMenu.menuGoster();
                        case 5->{
                            FilmIstatistikMenu istatistikMenu=new FilmIstatistikMenu(filmManager);
                            istatistikMenu.menuGoster();
                        }

                        case 0 -> {
                            System.out.println("Ana menüye dönülüyor...");
                            return;
                        }
                        default -> System.out.println("Hatalı seçim!");

                    }
                }catch (InputMismatchException e) {
                    System.out.println("HATA: Lütfen sadece rakam girişi yapınız!");
                    scanner.nextLine();

                } catch (Exception e) {
                    System.out.println("Beklenmedik bir hata oluştu: " + e.getMessage());
                    scanner.nextLine();
                }
            }
        }
}


