package alisverisodev;

public class SepetElemani {
    public Urun urun;
    public int adet;

    public SepetElemani(Urun urun, int adet) {
        this.urun = urun;
        this.adet = adet;
    }

    public double araToplam() {
        return urun.fiyat * adet;
    }
}