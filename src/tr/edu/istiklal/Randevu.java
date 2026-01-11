package tr.edu.istiklal;

public class Randevu {
    private int id;
    private int doktorId, hastaId;
    private String tarih, doktorAd, hastaAd;

    public Randevu(int id, int doktorId, int hastaId, String doktorAd, String hastaAd, String tarih) {
        this.id = id;
        this.doktorId = doktorId;
        this.hastaId = hastaId;
        this.doktorAd = doktorAd;
        this.hastaAd = hastaAd;
        this.tarih = tarih;
    }
}