package cihaz;

import hata.AsiriYukException;
import java.util.Arrays;

public class EvYoneticisi {
    private Cihaz[] cihazlar;
    private int cihazSayisi;

    public EvYoneticisi() {
        this.cihazlar = new Cihaz[20];
        this.cihazSayisi = 0;
    }

    public void cihazEkle(Cihaz cihaz) {
        if (cihaz == null) {
            throw new IllegalArgumentException("Eklenecek cihaz null olamaz.");
        }
        if (cihazSayisi >= cihazlar.length) {
            throw new IllegalArgumentException("Cihaz kapasitesi (20) dolu, yeni cihaz eklenemez.");
        }
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].equals(cihaz)) {
                throw new IllegalArgumentException(
                        "Ayni seri numarali cihaz zaten mevcut: " + cihaz.getSeriNo()
                );
            }
        }
        cihazlar[cihazSayisi] = cihaz;
        cihazSayisi++;
    }

    public void cihazAc(String seriNo) throws AsiriYukException {
        Cihaz bulunanCihaz = null;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].getSeriNo().equals(seriNo)) {
                bulunanCihaz = cihazlar[indeks];
                break;
            }
        }

        if (bulunanCihaz == null) {
            throw new IllegalArgumentException("Belirtilen seri numarali cihaz bulunamadi: " + seriNo);
        }

        if (bulunanCihaz.acikMi()) {
            return;
        }

        int mevcutToplam = acikCihazlarinToplamGucu();
        if (mevcutToplam + bulunanCihaz.getGucWatt() > Cihaz.AZAMI_TOPLAM_GUC) {
            throw new AsiriYukException(
                    bulunanCihaz.getSeriNo() + " " + bulunanCihaz.getAd() +
                            " acilamadi! Mevcut guc: " + mevcutToplam + " W, cihaz gucu: " +
                            bulunanCihaz.getGucWatt() + " W (Azami sinir: " + Cihaz.AZAMI_TOPLAM_GUC + " W)."
            );
        }

        bulunanCihaz.ac();
    }

    public int acikCihazlarinToplamGucu() {
        int toplam = 0;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].acikMi()) {
                toplam += cihazlar[indeks].getGucWatt();
            }
        }
        return toplam;
    }

    public void gucuneGoreSiraliYazdir() {
        Cihaz[] kopya = Arrays.copyOf(cihazlar, cihazSayisi);
        Arrays.sort(kopya);
        for (Cihaz cihaz : kopya) {
            System.out.println(cihaz);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks] instanceof SicaklikAyarlanabilir) {
                System.out.println(cihazlar[indeks]);
            }
        }
    }
}
