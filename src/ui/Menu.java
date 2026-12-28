package ui;
import manager.FilmManager;
import modeller.Kullanici;
import manager.KullaniciManager;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    private Scanner scanner=new Scanner(System.in);
    private KullaniciManager kullaniciManager=new KullaniciManager();
    private FilmManager filmManager=new FilmManager();
    Boolean donguCalis=true;
    public void kullaniciAyarlari(){
        while (donguCalis) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - yeni hesap olusturmak icin.");
            System.out.println("2 - admin girisi icin.");
            System.out.println("3 - hesabiniz var ise giris yapmak icin.");
            System.out.println("4 - var olan hesabinizi silmek icin.");
            System.out.println("0 - cikmak icin.");
            int secim;
            try {
                System.out.print("seciminiz=");
                secim = scanner.nextInt();
                scanner.nextLine();//enter bozma isi...
            } catch (InputMismatchException e) {
                System.out.println("!! HATA: Lutfen sadece rakam giriniz.");
                scanner.nextLine();
                continue; // Döngünün başına dön, menüyü tekrar yaz
            }
            switch (secim) {
                case 1-> {
                    KullaniciOlustur kullaniciOlustur = new KullaniciOlustur();
                    Kullanici yeniKullanici = kullaniciOlustur.yeniKullaniciOlustur();
                    kullaniciManager.kullaniciEkle(yeniKullanici);
                }
                case 2->{
                    AdminGiris adminGiris = new AdminGiris();
                    adminGiris.adminGirisYap(kullaniciManager, filmManager);
                }
                case 3-> {
                    KullaniciGiris kullaniciGiris=new KullaniciGiris(kullaniciManager);
                    Kullanici girisYapan=kullaniciGiris.girisYap();
                    if(girisYapan!=null){
                        KullaniciMenu kullaniciMenu=new KullaniciMenu(girisYapan,kullaniciManager,filmManager);
                        kullaniciMenu.menuGoster();
                    }
                    else{
                        System.out.println("hatali veya yanlis numara");
                    }
                }
                case 4-> {
                    // Silme işleminde de sayı kontrolü yapıyoruz
                    try {
                        System.out.print("silinecek hesabin numarasini giriniz=");
                        int numara = scanner.nextInt();
                        kullaniciManager.kullaniciSilme(numara);
                    } catch (InputMismatchException e) {
                        System.out.println("!! HATA: Hesap numarası rakamlardan oluşmalıdır.");
                        scanner.nextLine();
                    }
                }
                case 0->{
                    donguCalis = false;
                    System.out.println("Sistemden cikiliyor...");
                }
                default-> {
                    System.out.println("yanlis secim... Lütfen 0-4 arası bir sayı giriniz.");
                }
            }
        }
    }
}
