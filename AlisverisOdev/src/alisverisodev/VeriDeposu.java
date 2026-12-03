package alisverisodev;

import java.util.ArrayList;

public class VeriDeposu {
    public static ArrayList<Kullanici> kullanicilar = new ArrayList<>();
    public static ArrayList<Urun> urunler = new ArrayList<>();
    public static ArrayList<SepetElemani> sepet = new ArrayList<>();

    static {
        kullanicilar.add(new Kullanici("musteri", "123", "Müşteri Hesabı"));
        kullanicilar.add(new Kullanici("satici", "123", "Satıcı Hesabı"));
    }
}