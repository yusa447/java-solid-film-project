package modeller;

public class DramFilmi extends Film {
    public DramFilmi(String ad, int yil, double imbd) {
        super(ad, yil, imbd,FilmTuru.DRAM);

    }

    @Override
    public void filmBilgisi() {
        System.out.println("[DRAM FİLMİ]"+getAd()+"("+getYil() +")-IMBD:"+getImbd());
    }

}
