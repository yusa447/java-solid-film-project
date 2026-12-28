package modeller;

public class MaceraFilmi extends Film {
    public MaceraFilmi(String ad, int yil, double imbd) {
        // Burada sonunda ; olmamalı, { ile başlamalı
        super(ad, yil, imbd, FilmTuru.MACERA);
    }

    @Override
    public void filmBilgisi() {
        System.out.println("[MACERA FİLMİ] " + getAd() + " (" + getYil() + ") - IMDB: " + getImbd());
    }
}
