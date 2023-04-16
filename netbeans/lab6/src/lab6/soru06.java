/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab6;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class soru06 {

    static boolean mukSayi(int sayi) {

        int toplam = 0;

        for (int i = 1; i < sayi; i++) {
            if (sayi % i == 0) {
                toplam += i;
            }
        }
        return (sayi == toplam);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Bir sayı giriniz: ");
        int sayi = s.nextInt();

        if (mukSayi(sayi)) {
            System.out.println("Girilen sayı mük sayıdır...");
        } else {
            System.out.println("Girilen sayı mük sayı değildir!!!");
        }
    }

}
