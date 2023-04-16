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
public class Soru04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("Bir n Tam Sayısı Giriniz: ");
        double n = input.nextDouble();

        double sonuc = (n) * (n + 1) * (2 * n + 1) / 6;
        System.out.println("n Tam Sayısına Kadar Olan Ardışık Sayıların Kareleri Toplamı: " + sonuc);

    }

}
