package tr.edu.istiklal;

public class CalismaSaati {
    private int id;
    private int doktorId;
    private String tarih;
    private String saat;
    private String durum; // "aktif" veya "pasif" (randevu alınınca pasif olur)

    public CalismaSaati(int id, int doktorId, String tarih, String saat, String durum) {
        this.id = id;
        this.doktorId = doktorId;
        this.tarih = tarih;
        this.saat = saat;
        this.durum = durum;
    }

    // Getter metotları
    public int getId() { return id; }
    public int getDoktorId() { return doktorId; }
    public String getTarih() { return tarih; }
    public String getSaat() { return saat; }
    public String getDurum() { return durum; }
    public void setDurum(String durum) { this.durum = durum; }
}