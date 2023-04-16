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
public class soru07 {

    static int factorial(int sayi) {
        int factorial = 1;
        for (int i = 1; i <= sayi; i++) {
            factorial *= i;
        }
        return factorial;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Bir sayı giriniz: ");
        int sayi = s.nextInt();
        while (sayi != -1) {
            System.out.println("Faktöriyel: " + factorial(sayi));
            System.out.println("Bir sayı giriniz: ");
            sayi = s.nextInt();
        }
    }

}
