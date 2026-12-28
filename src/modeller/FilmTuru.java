package modeller;

public enum FilmTuru {
    KORKU(1," Korku"),
    AKSIYON(2,"Aksiyon"),
    KOMEDI(3,"Komedi"),
    DRAM(4,"Dram"),
    MACERA(5,"Macera"),
    GIZEM(6,"Gizem"),
    BELGESEL(7,"Belgesel"),
    ANIMASYON(8,"Animasyon"),
    ROMANTIK(9,"Romantik"),
    BILIM_KURGU(10,"Bilim Kurgu");

    private  final int secim;
    private final String ad;
    FilmTuru(int secim,String ad){
        this.secim=secim;
        this.ad=ad;
    }
    public int getSecim(){
        return secim;
    }

    public String getAd() {
        return ad;
    }
    public static FilmTuru secimdebull(int sectim){
        for(FilmTuru filmTuru:values()){
            if(filmTuru.secim==sectim){
                return filmTuru;
            }

        }
        return null;
    }
}
