/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labb8;

import java.util.Scanner;

public class soru07 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Dizinin Boyutunu Giriniz: ");
        int boyut = s.nextInt();

        int toplam = 0;

        int[] dizi = new int[boyut];

        for (int i = 0; i < boyut; i++) {
            dizi[i] = (int) (Math.random() * 99 + 1);
            System.out.print(dizi[i] + " ");
        }

        System.out.println("\nİlk İndisi Giriniz: ");
        int ilk = s.nextInt();
        System.out.println("Son İndisi Giriniz: ");
        int son = s.nextInt();

        for (int i = ilk; i <= son; i++) {
            toplam += dizi[i];
        }
        System.out.println("Toplamları: " + toplam);
    }

}
