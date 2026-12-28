package ui;
import modeller.Kullanici;
import java.util.InputMismatchException;
import java.util.Scanner;

public class KullaniciOlustur{
    public Kullanici yeniKullaniciOlustur() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("isim giriniz=");
        String isimSoyisim = scanner.nextLine();
        int numara;
        while (true) {
            try {
                System.out.print("Numara giriniz=");
                numara = scanner.nextInt();
                scanner.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Hata: Lutfen sadece sayisal bir deger giriniz!");
                scanner.nextLine();
            }
        }
        Kullanici kullanici = new Kullanici(isimSoyisim, numara);
        System.out.println("kullanici basariyla olusturuldu");
        return kullanici;
    }
}