/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labb8;

import java.util.Scanner;

public class soru09 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Dizinin Boyutunu Giriniz: ");
        int[] sayilar = new int[s.nextInt()];

        for (int sayi : sayilar) {
            sayi = (int) (Math.random() * 100 + 1);
        }
        for (int i = 0; i < sayilar.length; i++) {
            System.out.println("Çift Sayılar: ");
            if (sayilar[i] % 2 == 0) {
                System.out.println(sayilar[i]);
            }
        }

    }
}
