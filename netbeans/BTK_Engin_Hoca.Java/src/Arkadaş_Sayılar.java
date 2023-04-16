/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Arkadaş_Sayılar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // 220 ve 284

        int sayi1 = 222;
        int sayi2 = 284;
        int toplam1 = 0;
        int toplam2 = 0;

        for (int i = 1; i < sayi1; i++) {
            if (sayi1 % i == 0) {
                toplam1 = toplam1 + i;

            }
        }
        for (int i = 1; i < sayi2; i++) {
            if (sayi2 % 1 == 0) {
                toplam2 = toplam2 + i;
            }
        }

        if (sayi1 == toplam2 && sayi2 == toplam1) {
            System.out.println("Bu İki Sayı Arkadaştır...");
        } else {
            System.out.println("Bu İki Sayı Arkadaş Değildir...");
        }
    }

}
