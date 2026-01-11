package tr.edu.istiklal;

public class Kullanici {
    private int id;
    private String tcno, sifre, adSoyad, tip;

    public Kullanici() {}

    public Kullanici(int id, String tcno, String sifre, String adSoyad, String tip) {
        this.id = id;
        this.tcno = tcno;
        this.sifre = sifre;
        this.adSoyad = adSoyad;
        this.tip = tip;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTcno() { return tcno; }
    public void setTcno(String tcno) { this.tcno = tcno; }
    public String getSifre() { return sifre; }
    public void setSifre(String sifre) { this.sifre = sifre; }
    public String getAdSoyad() { return adSoyad; }
    public void setAdSoyad(String adSoyad) { this.adSoyad = adSoyad; }
    public String getTip() { return tip; }
    public void setTip(String tip) { this.tip = tip; }
}