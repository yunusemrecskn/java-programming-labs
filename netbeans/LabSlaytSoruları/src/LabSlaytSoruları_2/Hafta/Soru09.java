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
public class Soru09 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);
        System.out.println("Eski Fiyatı Giriniz: ");
        int eski = s.nextInt();

        System.out.println("Zam Oranını Giriniz: ");
        int zam = s.nextInt();

        double sonuc = ((eski * zam) / 100) + eski;
        System.out.println("Yeni Fiyat: " + " " + sonuc);
    }

}
