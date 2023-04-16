package polikinlikhastatakip;

import java.util.Scanner;

public class Klinik {

    private String[] klinikler = {"Göz Hastaliklari", "Kulak Burun Boğaz", "Dahiliye", "Ortopedi", "Ameliyat"};
    Scanner input = new Scanner(System.in);
    ArrayMetodlari ametodlari = new ArrayMetodlari();

    private String klinikİsim;

    public String getKlinikİsim() {
        return klinikİsim;
    }

    public void setKlinikİsim(String klinikİsim) {
        this.klinikİsim = klinikİsim;
    }

    public String[] getKlinikler() {
        return klinikler;
    }

    public void klinikEkle(String[] klinikler, String klinikİsmi) {
        ametodlari.ElemanEkle(klinikler, klinikİsmi);
    }

    public void klinikSil(String[] klinikler, int klinikİsmi) {
        System.out.println("Silmek istediğiniz kliniğin liste sırası: ");
        ametodlari.Listele(klinikler);
        int klinikSilGiris = input.nextInt();
        ametodlari.ElemanSil(klinikler, klinikSilGiris);
    }

}
