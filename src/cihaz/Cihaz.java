package cihaz;

import hata.GecersizDegerException;
import java.util.Objects;

public abstract class Cihaz implements Comparable<Cihaz> {
    public static final int AZAMI_TOPLAM_GUC = 3500;
    private static int olusturulanCihazSayisi = 0;

    private final String seriNo;
    private String ad;
    private String oda;
    private int gucWatt;
    private boolean acik;

    public Cihaz(String seriNo, String ad, String oda, int gucWatt) {
        seriNoDogrula(seriNo);
        if (gucWatt < 1 || gucWatt > 3000) {
            throw new GecersizDegerException(
                    seriNo + " " + ad + ": " + gucWatt + " W gecersiz guc degeri, aralik 1-3000 W olmali."
            );
        }

        this.seriNo = seriNo;
        this.ad = ad;
        this.oda = oda;
        this.gucWatt = gucWatt;
        this.acik = false;

        olusturulanCihazSayisi++;
    }

    public Cihaz(String seriNo, String ad, int gucWatt) {
        this(seriNo, ad, "Salon", gucWatt);
    }

    private void seriNoDogrula(String seriNo) {
        if (seriNo == null || seriNo.length() != 7 || !seriNo.startsWith("AE-")) {
            throw new GecersizDegerException(
                    "Gecersiz seri numarasi (" + seriNo + "): AE- ile baslamali ve 4 rakam icermeli."
            );
        }
        for (int indeks = 3; indeks < 7; indeks++) {
            if (!Character.isDigit(seriNo.charAt(indeks))) {
                throw new GecersizDegerException(
                        "Gecersiz seri numarasi (" + seriNo + "): AE- sonrasindaki 4 karakter rakam olmali."
                );
            }
        }
    }

    public static int getOlusturulanCihazSayisi() {
        return olusturulanCihazSayisi;
    }

    public String getSeriNo() {
        return seriNo;
    }

    public String getAd() {
        return ad;
    }

    public String getOda() {
        return oda;
    }

    public int getGucWatt() {
        return gucWatt;
    }

    public boolean acikMi() {
        return acik;
    }

    public void ac() {
        this.acik = true;
    }

    public void kapat() {
        this.acik = false;
    }

    @Override
    public int compareTo(Cihaz digerCihaz) {
        return Integer.compare(this.gucWatt, digerCihaz.gucWatt);
    }

    @Override
    public boolean equals(Object nesne) {
        if (this == nesne) return true;
        if (nesne == null || getClass() != nesne.getClass()) return false;
        Cihaz digerCihaz = (Cihaz) nesne;
        return Objects.equals(this.seriNo, digerCihaz.seriNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(seriNo);
    }

    @Override
    public String toString() {
        String durum = acik ? "Acik" : "Kapali";
        return seriNo + " | " + ad + " (" + oda + ") | " + gucWatt + " W | " + durum;
    }
}
