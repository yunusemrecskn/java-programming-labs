package polikinlikhastatakip;

public class Tarih {

    private int gun;

    String tamTarih = 06 + "/" + 06 + "/" + 2022;

    public void mevcutTarihleriYazdir(int ay, int yil) {
        int gun = 06;

        for (int i = 1; i < 7; i++) {
            System.out.println(i + ". seçenek: " + gun++ + "/0" + ay + "/" + yil);
        }
    }

    public int getGun() {
        return gun;
    }

    public void setGun(int gun) {
        this.gun = gun;
    }

    public String getTamTarih() {
        return tamTarih;
    }

    public void setTamTarih(String tamTarih) {
        this.tamTarih = tamTarih;
    }

}
