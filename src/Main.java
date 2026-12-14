import cihaz.*;
import hata.*;

public class Main {
    public static void main(String[] args) {
        // 1. Ilk satir
        System.out.println("BPR217 Ödev 3 | Ramazan Faruk Türkeli | 250053436");

        EvYoneticisi yonetici = new EvYoneticisi();

        // 2. Her turden en az bir, toplam en az 6 cihaz (kisa yapici en az 1 kez)
        AkilliLamba salonLambasi = new AkilliLamba("AE-1001", "Salon Lambasi", 60);
        AkilliLamba yatakOdasiLambasi = new AkilliLamba("AE-1002", "Gece Lambasi", "Yatak Odasi", 40);
        Klima salonKlimasi = new Klima("AE-2001", "Inverter Klima", "Salon", 1400);
        CamasirMakinesi camasirMakinesi = new CamasirMakinesi("AE-3001", "Camasir Makinesi", "Banyo", 1100);
        Firin ankastreFirin = new Firin("AE-4001", "Ankastre Firin", "Mutfak", 1200);
        Klima calismaOdasiKlimasi = new Klima("AE-2002", "Kompakt Klima", "Calisma Odasi", 900);

        yonetici.cihazEkle(salonLambasi);
        yonetici.cihazEkle(yatakOdasiLambasi);
        yonetici.cihazEkle(salonKlimasi);
        yonetici.cihazEkle(camasirMakinesi);
        yonetici.cihazEkle(ankastreFirin);
        yonetici.cihazEkle(calismaOdasiKlimasi);

        System.out.println("\n--- Olusturulan Cihaz Sayisi ---");
        System.out.println("Toplam cihaz sayisi: " + Cihaz.getOlusturulanCihazSayisi());

        // 3. Ayni seri numarali ikinci cihaz ekleme ve == / equals karsilastirmasi
        System.out.println("\n--- Ayni Seri Numarasi ve Esitlik Kontrolu ---");
        AkilliLamba kopyaLamba = new AkilliLamba("AE-1001", "Yedek Lamba", "Koridor", 50);
        System.out.println("salonLambasi == kopyaLamba: " + (salonLambasi == kopyaLamba));
        System.out.println("salonLambasi.equals(kopyaLamba): " + salonLambasi.equals(kopyaLamba));

        try {
            yonetici.cihazEkle(kopyaLamba);
        } catch (IllegalArgumentException hata) {
            System.out.println("Hata yakalandi: " + hata.getMessage());
        }

        // 4. Cihazlari sirayla acma ve AsiriYukException kontrolu
        System.out.println("\n--- Cihazlari Acma ve Asiri Yuk Kontrolu ---");
        String[] seriNumaralari = {"AE-1001", "AE-1002", "AE-2001", "AE-3001", "AE-4001", "AE-2002"};
        for (String seriNo : seriNumaralari) {
            try {
                yonetici.cihazAc(seriNo);
                System.out.println(seriNo + " acildi. Anlik toplam guc: " + yonetici.acikCihazlarinToplamGucu() + " W");
            } catch (AsiriYukException hata) {
                System.out.println("Asiri yuk hatasi yakalandi: " + hata.getMessage());
            }
        }

        // 5. Klimayi kapatip sicaklik ayarlama ve finally blogu testi
        System.out.println("\n--- Klima Sicaklik ve Finally Blogu Testi ---");
        salonKlimasi.kapat();
        try {
            salonKlimasi.sicaklikAyarla(22);
        } catch (CihazKapaliException hata) {
            System.out.println("Hata yakalandi: " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }

        try {
            yonetici.cihazAc("AE-2001");
            salonKlimasi.sicaklikAyarla(22);
            System.out.println("Klima acildi ve sicaklik ayarlandi: " + salonKlimasi.getSicaklik() + " C");
        } catch (AsiriYukException | CihazKapaliException hata) {
            System.out.println("Hata yakalandi: " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }

        // 6. Gecersiz parlaklik ve GecersizDegerException kontrolu
        System.out.println("\n--- Gecersiz Parlaklik Kontrolu ---");
        try {
            salonLambasi.setParlaklik(150);
        } catch (GecersizDegerException hata) {
            System.out.println("Hata yakalandi: " + hata.getMessage());
        }

        // 7. SicaklikAyarlanabilir dizisi ile dongu icinde ayarlama
        System.out.println("\n--- Sicaklik Ayarlanabilir Cihazlar Dongusu ---");
        SicaklikAyarlanabilir[] sicaklikCihazlari = {salonKlimasi, ankastreFirin};
        int[] hedefSicakliklar = {21, 200};

        for (int indeks = 0; indeks < sicaklikCihazlari.length; indeks++) {
            try {
                sicaklikCihazlari[indeks].sicaklikAyarla(hedefSicakliklar[indeks]);
                System.out.println("Sicaklik guncellendi -> " + sicaklikCihazlari[indeks]);
            } catch (CihazKapaliException hata) {
                System.out.println("Dongu icinde hata yakalandi: " + hata.getMessage());
            }
        }

        // Zamanlayici testi (ek bilgi olarak gorunmesi icin)
        camasirMakinesi.zamanla(45);

        // 8. Cihazlari guce gore sirali yazdirma
        System.out.println("\n--- Cihazlarin Guce Gore Sirali Listesi ---");
        yonetici.gucuneGoreSiraliYazdir();

        System.out.println("\n--- Sicaklik Ayarlanabilen Cihazlar ---");
        yonetici.sicaklikAyarlanabilenleriYazdir();
    }
}
