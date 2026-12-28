package modeller;

public class AksiyonFilmi extends Film {
    public AksiyonFilmi(String ad,int yil,double imbd){
        super(ad, yil, imbd,FilmTuru.AKSIYON);

    }

    @Override
    public void filmBilgisi() {
        System.out.println("[AKSİYON FİLMİ]"+getAd()+"("+getYil() +")-IMBD:"+getImbd());
    }



}
