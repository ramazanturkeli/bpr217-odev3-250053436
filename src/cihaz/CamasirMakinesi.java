package cihaz;

import hata.GecersizDegerException;

public class CamasirMakinesi extends Cihaz implements Zamanlanabilir {
    private int kalanDakika;

    public CamasirMakinesi(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
        this.kalanDakika = 0;
    }

    @Override
    public void zamanla(int dakika) {
        if (dakika < 1 || dakika > 180) {
            throw new GecersizDegerException(
                    getSeriNo() + " " + getAd() + ": " + dakika + " dk gecersiz, aralik 1-180 dk olmali."
            );
        }
        this.kalanDakika = dakika;
    }

    @Override
    public int getKalanDakika() {
        return kalanDakika;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + zamanlayiciDurumu();
    }
}
