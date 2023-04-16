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
public class Soru05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);

        System.out.print("Bir a Kenarı Giriniz: ");
        double kenar1 = s.nextDouble();

        System.out.print("Bir b Kenarı Giriniz: ");
        double kenar2 = s.nextDouble();

        System.out.print("Bir h Yüksekliği Giriniz: ");
        double yukseklik = s.nextDouble();

        double yamugun_alani = ((kenar1 + kenar2) * yukseklik) / 2.0;

        System.out.println("Yamuğun Alanı: " + " " + yamugun_alani);
    }

}
