package modeller;

public class AnimasyonFilmi extends Film{
    public AnimasyonFilmi(String ad,int yil,double imbd){
        super(ad, yil, imbd,FilmTuru.ANIMASYON);

    }
    @Override
    public void filmBilgisi() {
        System.out.println("[ANİMASYON FİLMİ]"+getAd()+"("+getYil() +")-IMBD:"+getImbd());
    }
}
