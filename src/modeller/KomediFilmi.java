package modeller;

public class KomediFilmi extends Film {
    public KomediFilmi(String ad,int yil,double imbd){
        super(ad,yil,imbd,FilmTuru.KOMEDI);

    }

    @Override
    public void filmBilgisi() {
        System.out.println("[KOMEDİ FİLMİ]"+getAd()+"("+getYil() +")-IMBD:"+getImbd());
    }


}
