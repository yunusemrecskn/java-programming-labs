/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg2.hafta_lab;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class quiz1 {
 
    public static void main(String[] args) {
      
        Scanner s = new Scanner(System.in);

        System.out.println("3 Basamaklı Bir Sayı Giriniz: ");
        int sayi = s.nextInt();

        int a = 0, b = 0, n;
        n = sayi;

        while (sayi > 0) {
            a = sayi % 10;
            b += a;
            sayi /= 10;
        }
        if (n % b == 0) {
            System.out.println(n + "Bir Harshad Sayıdır...");
        } else {
            System.out.println(n + "Bir Harshad Sayı Değildir...");
        }

    }
}
