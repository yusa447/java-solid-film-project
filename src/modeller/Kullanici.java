package modeller;

public class Kullanici {
    protected int  numara;
    protected   String adSoyad;
    public Kullanici(String adSoyad, int numara){
        this.adSoyad=adSoyad;
        this.numara=numara;
    }
    public int  getNumara() {
        return numara;
    }
    public String getAdSoyad() {
        return adSoyad;
    }
}
