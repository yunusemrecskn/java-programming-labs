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
public class Soru08 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("Eski Fiyatı Giriniz: ");
        int eski = input.nextInt();

        System.out.println("Yeni Fiyatı Giriniz: ");
        int yeni = input.nextInt();

        double zam_orani = ((yeni - eski) / eski) * 100;

        System.out.println("Toplam Zam Oranı: " + " " + zam_orani);
    }

}
