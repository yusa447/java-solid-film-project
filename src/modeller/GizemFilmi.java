package modeller;

public class GizemFilmi extends Film {
    public GizemFilmi(String ad,int yil,double imbd){
        super(ad, yil, imbd,FilmTuru.GIZEM);

    }

    @Override
    public void filmBilgisi() {
        System.out.println("[GİZEM FİLMİ]"+getAd()+"("+getYil() +")-IMBD:"+getImbd());
    }
}
