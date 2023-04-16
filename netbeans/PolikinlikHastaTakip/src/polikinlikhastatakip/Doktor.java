package polikinlikhastatakip;

import java.util.Scanner;

public class Doktor {

    private String[] doktorlar = {"Yunus Emre Coskun", "Mert Ergul", "Muhammed Acur", "Ali Kaya"};
    private String isim;
    ArrayMetodlari ametodlari = new ArrayMetodlari();
    Scanner input = new Scanner(System.in);

    public String[] getDoktorlar() {
        return doktorlar;
    }

    public void setDoktorlar(String[] doktorlar) {
        this.doktorlar = doktorlar;
    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }



}
