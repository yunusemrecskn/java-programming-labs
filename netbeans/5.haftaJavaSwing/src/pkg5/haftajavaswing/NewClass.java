/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg5.haftajavaswing;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class NewClass {

    public static void main(String[] args) {

        int ilkSayi = 0, ikinciSayi = 0, kucukOlanSayi;
        boolean sonuc = false;

        Scanner scanner = new Scanner(System.in);
        ilkSayi = scanner.nextInt();
        ikinciSayi = scanner.nextInt();

        kucukOlanSayi = ikinciSayi;

        if (ilkSayi < ikinciSayi) {
            kucukOlanSayi = ikinciSayi;
        }
        for (int i = 2; i <= kucukOlanSayi; i++) {
            if ((ilkSayi % i == 0 && ikinciSayi % i == 0)) {
                sonuc = true;
            }
        }
        if (sonuc) {
            System.out.println("Sayilar aralarinda asal değildir. ilkSayi: " + ilkSayi + " ikinciSayi: " + ikinciSayi);
        } else {
            System.out.println("Sayilar aralarinda asaldir. ilkSayi: " + ilkSayi + " ikinciSayi: " + ikinciSayi);
        }
    }

}
