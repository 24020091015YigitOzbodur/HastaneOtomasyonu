package tr.edu.istiklal;

import java.util.ArrayList;

public class VeriYonetimi {
    public static ArrayList<Kullanici> kullaniciListesi = new ArrayList<>();
    public static ArrayList<Klinik> klinikListesi = new ArrayList<>();
    public static ArrayList<CalismaSaati> saatListesi = new ArrayList<>();
    public static ArrayList<Randevu> randevuListesi = new ArrayList<>();

    static {
        kullaniciListesi.add(new Kullanici(1, "123", "123", "Yiğit Özbodur", "bashekim"));
        kullaniciListesi.add(new Kullanici(2, "444", "444", "Dr. Ahmet", "doktor"));
        klinikListesi.add(new Klinik(1, "Dahiliye"));
    }

    public static boolean kullaniciEkle(Kullanici k) {
        kullaniciListesi.add(k);
        return true;
    }

    public static boolean kullaniciSil(int id) {
        kullaniciListesi.removeIf(user -> user.getId() == id);
        return true;
    }
}