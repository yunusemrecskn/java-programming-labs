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
public class soru09 {

    public static double toplama(double sayi1, double sayi2) {
        return (sayi1 + sayi2);
    }

    public static double cikarma(double sayi1, double sayi2) {
        return (sayi1 - sayi2);
    }

    public static double carpma(double sayi1, double sayi2) {
        return (sayi1 * sayi2);
    }

    public static double bolme(double sayi1, double sayi2) {
        return (sayi1 / sayi2);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Birinci Sayıyı Giriniz: ");
        double sayi1 = s.nextDouble();
        System.out.println("İkinci Sayıyı Giriniz: ");
        double sayi2 = s.nextDouble();

        System.out.println("1-4 Arasında Bir İşlem Seçiniz: ");
        int c = s.nextInt();

        switch (c) {
            case 1:
                System.out.println(toplama(sayi1, sayi2));
                break;
            case 2:
                System.out.println(cikarma(sayi1, sayi2));
                break;
            case 3:
                System.out.println(bolme(sayi1, sayi2));
                break;
            case 4:
                System.out.println(carpma(sayi1, sayi2));
                break;
            default:
                break;
        }
    }
}
//if, else if ile de yapılabilir...
