package modeller;

public class BilimKurguFilmi extends Film{
    public BilimKurguFilmi(String ad,int yil,double imbd) {
        super(ad, yil, imbd, FilmTuru.BILIM_KURGU);
    }

    @Override
    public void filmBilgisi() {
        System.out.println("[BİLİM KURGU]"+getAd()+"("+getYil() +")-IMBD:"+getImbd());
    }


}
