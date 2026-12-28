package manager;
import modeller.Admin;
import java.util.ArrayList;
public class AdminManager {
    private ArrayList<Admin> adminliste=new ArrayList<>();


    public AdminManager(){
        adminliste.add(new Admin("demo-admin-1",1001));
        adminliste.add(new Admin("demo-admin-2",1002));
        adminliste.add(new Admin("demo-admin-3",1003));
        adminliste.add(new Admin("demo-admin-4",1004));
    }
    public boolean adminSorgulama(String isimSoyisim ,int okulNumarasi){
        for(Admin admin:adminliste){
            if(admin.getAdSoyad().equalsIgnoreCase(isimSoyisim) && admin.getNumara()==okulNumarasi){
                return true;//isim ve okul numarasi karsilastirdim (oldum)....



            }

        }
        return false;



    }




}
