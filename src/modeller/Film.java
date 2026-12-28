package modeller;
public abstract class Film implements IFilm ,Izlenebilir {
    protected IzlemeBilgisi izlemeBilgisi=new IzlemeBilgisi();
    private final FilmTuru turu;
    private String ad;
    private int yil;
    private double imdb;



    public Film(String ad, int yil, double imdb,FilmTuru turu) {
        this.ad = ad;
        this.yil = yil;
        this.imdb = imdb;
        this.turu=turu;
    }
    public FilmTuru getTur(){
        return turu;
    }
    @Override
    public String getAd() {
        return ad;
    }
    @Override
    public int getYil() {
        return yil;
    }
    @Override
    public double getImbd() {
        return imdb;
    }
    @Override
    public abstract void filmBilgisi();
    @Override
    public void izlendi(){
        izlemeBilgisi.artir();
    }
    @Override
    public int getIzlenmeSayisi(){
        return izlemeBilgisi.getIzlenmeSayisi();
    }
}

