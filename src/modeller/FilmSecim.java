package modeller;

import java.util.List;

public class FilmSecim {
    public static  Film filmSec(List<Film> filmler,int secim){
        if(secim<1 ||secim> filmler.size())return null;
        return filmler.get(secim - 1);

    }
}
