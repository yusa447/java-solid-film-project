package modeller;
public class KorkuFilmi extends Film{
    public KorkuFilmi(String ad,int yil,double imbd){
        super(ad,yil,imbd,FilmTuru.KORKU);

    }
    @Override
    public void filmBilgisi() {
        System.out.println("[KORKU FİLMİ]"+getAd()+"("+getYil() +")-IMBD:"+getImbd());
    }
}
