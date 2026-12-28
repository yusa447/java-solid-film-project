package modeller;

public class BelgeselFilmi extends Film{
    public BelgeselFilmi(String ad,int yil,double imbd){
        super(ad, yil, imbd,FilmTuru.BELGESEL);

    }

    @Override
    public void filmBilgisi() {
        System.out.println("[BELGESEL FİLMİ]"+getAd()+"("+getYil() +")-IMBD:"+getImbd());
    }
}
