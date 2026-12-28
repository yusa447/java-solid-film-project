package ui;
import manager.AdminManager;
import manager.FilmManager;
import manager.KullaniciManager;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AdminGiris {
    private AdminManager adminManager = new AdminManager();
    private Scanner scanner = new Scanner(System.in);

    public void adminGirisYap(KullaniciManager kullaniciManager,FilmManager filmManager){//constructor degil dikkat..

        try {
            System.out.print("Admin ismi giriniz=");//alttakinin tersi durum
            String isimSoyisim = scanner.nextLine();

            System.out.print("numaranizi giriniz=");//harf girirse ex olur inputlu hata ayıklama
            int okulNumarasi = scanner.nextInt();
            scanner.nextLine();//enter temizleme isi....

            boolean adminMi = adminManager.adminSorgulama(isimSoyisim, okulNumarasi);


            if(adminMi){//default true...
                System.out.println("Admin girisi basarili hosgeldin - "+ isimSoyisim );
                AdminMenu adminMenu=new AdminMenu(kullaniciManager,filmManager);
                adminMenu.menuGoster();
            }

            else {
                System.out.println("kullanici adi veya sifre hatali");
            }
        }
        catch (InputMismatchException e) { //InputMismatchException lar runtime ex lerin alt ex leridir
            System.out.println("! HATA: okulNumarasi alanina sadece rakam girmelisiniz !");
            scanner.nextLine();//enter temizleme isi....
        }
        catch (IllegalArgumentException e) { //InputMismatchException lar runtime ex lerin alt ex leridir
            System.out.println("! HATA: isimSoyisim alanina sadece harf girmelisiniz !");

        }
        catch (Exception e) {
            System.out.println("Sistemde beklenmedik bir hata olustu: " + e.getMessage());
        }
    }
}
