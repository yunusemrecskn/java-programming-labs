/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Soru07 {

    public static boolean palindromeSayiMi(int sayi) {
        int temp = sayi;

        int yeniSayi = 0;
        while (sayi > 0) {
            yeniSayi = (yeniSayi * 10) + (sayi % 10);
            sayi /= 10;
        }

        if (yeniSayi == temp) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean asalSayiMi(int sayi) {
        for (int i = 2; i < sayi / 2; i++) {
            if (sayi % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static int tersCevir(int sayi) {
        int yeniSayi = 0;
        while (sayi > 0) {
            yeniSayi = (yeniSayi * 10) + (sayi % 10);
            sayi /= 10;
        }

        return yeniSayi;
    }

    public static void palindromikOlmayanAsalSayilariYazdir() {
        for (int i = 1; i < 400; i++) {
            if (asalSayiMi(i) && asalSayiMi(tersCevir(i)) && !palindromeSayiMi(i)) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        palindromikOlmayanAsalSayilariYazdir();
    }

}
