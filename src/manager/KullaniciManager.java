package manager;
import modeller.Kullanici;
import java.util.ArrayList;



public class KullaniciManager {
    private ArrayList<Kullanici>kullanicilar=new ArrayList<>();
    public KullaniciManager(){
    }
    public void kullaniciEkle(Kullanici k){
        kullanicilar.add(k);
        System.out.println("kullanici listeye eklendi!");
    }
    public void listeleme(){
        if (kullanicilar.isEmpty()){
            System.out.println("listede kullanici yok.");
        }
        else {
            for(Kullanici k:kullanicilar){
                System.out.println("kullanici ismi "+k.getAdSoyad() + " - numarasi:"+k.getNumara());
            }
        }
    }
    public void kullaniciSilme(int silinecekNumara){
        boolean silindiMi=kullanicilar.removeIf(k->k.getNumara()==silinecekNumara);
        if (silindiMi)System.out.println("kullanici silindi ");
        else System.out.println("bu numaraya ait bir kullanici bulunamadi");
    }
    public Kullanici kullaniciBul(String kullaniciAdi, int sifre) {
        for (Kullanici k : kullanicilar) {  // kullanicilar = ArrayList<Kullanici> arama isi...
            if (k.getAdSoyad().equals(kullaniciAdi) &&
                    k.getNumara()==sifre) {
                return k; // kullanıcı bulundu
            }
        }
        return null; // yoksa null döndür
    }






}
