/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labsoruları;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class mukSayi {

    static boolean mukSayi(int sayi) {
        int top = 0;

        for (int i = 1; i < sayi; i++) {
            if (sayi % i == 0) {
                top += i;
            }
        }
        return (sayi == top);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Bir sayı giriniz: ");
        int sayi = s.nextInt();

        if (mukSayi(sayi)) {
            System.out.println(sayi + " Mükemmel bir sayidir");
        } else {
            System.out.println(sayi + " Mükemmel bir sayi degildir.");
        }
    }

}
