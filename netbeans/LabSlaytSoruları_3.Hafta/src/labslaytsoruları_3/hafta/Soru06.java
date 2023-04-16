package labslaytsoruları_3.hafta;

import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);
        System.out.println("Bir Sayı Giriniz: ");

        int sayi = s.nextInt();
        int kalan = sayi % 2;

        if (kalan == 0) {
            System.out.println("Girilen Sayı Çift Sayıdır. ");
        } else {
            System.out.println("Girilen Sayı Tek Sayıdır. ");
        }

    }

}
