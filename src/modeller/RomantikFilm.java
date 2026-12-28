package modeller;

public class RomantikFilm extends Film {
    public RomantikFilm(String ad,int yil,double imbd){
        super(ad, yil, imbd,FilmTuru.ROMANTIK);

    }

    @Override
    public void filmBilgisi() {
        System.out.println("[ROMANTİK FİLMİ]"+getAd()+"("+getYil() +")-IMBD:"+getImbd());
    }

}
