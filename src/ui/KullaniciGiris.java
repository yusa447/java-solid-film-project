package ui;

import manager.KullaniciManager;
import modeller.Kullanici;

import java.util.Scanner;

public class KullaniciGiris {
    private KullaniciManager kullaniciManager;
    private Scanner scanner = new Scanner(System.in);

    public KullaniciGiris(KullaniciManager kullaniciManager) {
        this.kullaniciManager = kullaniciManager;
    }

    public Kullanici girisYap() {
        System.out.print("İsim Soyisim: ");
        String ad = scanner.nextLine();
        System.out.print("Numaranız: ");
        int numara = scanner.nextInt();
        scanner.nextLine();

        Kullanici kullanici = kullaniciManager.kullaniciBul(ad, numara);
        if (kullanici != null) {
            System.out.println("Giriş başarılı, hoşgeldiniz: " + kullanici.getAdSoyad());
        } else {
            System.out.println("Hatalı isim veya numara!");
        }
        return kullanici;
    }
}



