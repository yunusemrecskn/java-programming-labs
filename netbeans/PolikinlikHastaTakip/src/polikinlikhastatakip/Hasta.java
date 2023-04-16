package polikinlikhastatakip;

public class Hasta {

    private String ad;
    private String id;

    Randevu randevu = new Randevu();
    Tarih tarih = new Tarih();

    private String[][] hastaBilgileri = new String[10][5];
    ArrayMetodlari aMetodlari = new ArrayMetodlari();

    public String[][] getHastaBilgileri() {
        return hastaBilgileri;
    }

    public void setHastaBilgileri(String[][] hastaBilgileri) {
        this.hastaBilgileri = hastaBilgileri;
    }

    public void hastaBilgileriDoldur(String[][] hastaBilgileri, int hastaSirasi, String hastaAd, String hastaID,
            String klinik, String doktor, String tamTarih) {

        hastaBilgileri[hastaSirasi][0] = hastaAd;
        hastaBilgileri[hastaSirasi][1] = hastaID;
        hastaBilgileri[hastaSirasi][2] = klinik;
        hastaBilgileri[hastaSirasi][3] = doktor;
        hastaBilgileri[hastaSirasi][4] = tamTarih;
    }

    public void hastalariYazdir(String[][] hastaBilgileri) {
        for (int k = 0; k < 10; k++) {
            for (int j = 0; j < 1; j++) {
                if (hastaBilgileri[k][0] != null) {
                    System.out.println(k + ". Hasta Adi: " + hastaBilgileri[k][0] + "," + " Hasta ID: "
                            + hastaBilgileri[k][1] + ","
                            + " Klinik: " + hastaBilgileri[k][2] + "," + " Doktor: " + hastaBilgileri[k][3]
                            + "," + " Tarih: " + tarih.getTamTarih());
                }
            }
        }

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

}
