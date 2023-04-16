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
public class Soru07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan = new Scanner(System.in);
        System.out.println("Bir (Tam Sayı) Miktar Giriniz: ");
        int M = scan.nextInt();

        System.out.println("Bir (Tam Sayı) Zaman Giriniz: ");
        int Z = scan.nextInt();

        System.out.println("Bir (Ondalıklı Sayı) Oran Giriniz: ");
        double O = scan.nextDouble();

        double sonuc = (M * Z * O) / 100;

        System.out.println("Faizin Cevabı: " + " " + sonuc);

    }

}
