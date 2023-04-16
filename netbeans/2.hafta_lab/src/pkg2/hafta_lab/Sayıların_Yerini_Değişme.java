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
public class Sayıların_Yerini_Değişme {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);
        System.out.println("Bir int sayı giriniz: ");
        int sayi1 = s.nextInt();
        System.out.println("İkinci int sayıyı giriniz: ");
        int sayi2 = s.nextInt();

        int tmp = 0;

        tmp = sayi1;
        sayi1 = sayi2;
        sayi2 = tmp;

        System.out.println("Yeni Yerleri " + sayi1 + sayi2);
    }

}
