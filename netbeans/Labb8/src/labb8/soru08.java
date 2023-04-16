/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labb8;

import java.util.Scanner;

public class soru08 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Dizi Boyutunu Giriniz: ");
        int boyut = s.nextInt();

        int[] dizi = new int[boyut];
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < dizi.length; i++) {
            dizi[i] = (int) (Math.random() * 99 + 1);
            System.out.println(dizi[i]);

            if (dizi[i] > max) {
                max = dizi[i];
            }
        }
        System.out.println("Dizideki En Büyük Sayı: " + max);

    }

}
