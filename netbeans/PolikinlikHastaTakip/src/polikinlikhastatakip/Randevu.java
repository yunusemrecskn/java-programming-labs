package polikinlikhastatakip;

public class Randevu {

    private String ad;
    private String id;
    private Klinik klinik;
    private Polikinlik polikinlik;
    private Doktor doktor;

    public void hastaAra(String isim) {

    }

    public void bilgileriGoster(String ad, String id, Klinik klinik, Polikinlik polikinlik, Doktor doktor) {

        System.out.println("----------------------------\nAd: " + ad + "\nID: " + id + "\nKlinik: " + klinik.getKlinikİsim()
                + "\nPolikinlik: " + polikinlik.getIsim() + "\nDoktor: " + doktor.getIsim() + "\n----------------------------");

    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Klinik getKlinik() {
        return klinik;
    }

    public void setKlinik(Klinik klinik) {
        this.klinik = klinik;
    }

    public Polikinlik getPolikinlik() {
        return polikinlik;
    }

    public void setPolikinlik(Polikinlik polikinlik) {
        this.polikinlik = polikinlik;
    }

    public Doktor getDoktor() {
        return doktor;
    }

    public void setDoktor(Doktor doktor) {
        this.doktor = doktor;
    }

}
