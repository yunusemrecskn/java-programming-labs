package LabSlaytSoruları_2.Hafta;

import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);
        // 15 ve 1408 sayıları

        System.out.print("Lütfen 2 adet tam sayı değeri giriniz: ");
        int sayi1 = s.nextInt();
        int sayi2 = s.nextInt();

        int s1b1 = sayi1 % 10;
        sayi1 = sayi1 / 10;
        int s1b2 = sayi1 % 10;

        int s2b1 = sayi2 % 10;
        sayi2 = sayi2 / 10;
        int s2b2 = sayi2 % 10;

        int değerlerToplami = s1b1 + s1b2 + s2b1 + s2b2;
        System.out.println("Sayıların son iki basamkları değerleri toplamı: " + değerlerToplami);
    }

}
