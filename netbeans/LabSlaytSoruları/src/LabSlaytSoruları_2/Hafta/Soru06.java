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
public class Soru06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);

        System.out.println("Bir Santigrad Değeri Giriniz: ");
        int deger = s.nextInt();

        // Fahrenhayt bulma formülü=
        double formul = (deger) * (9 / 5.0) + 32;

        System.out.println("Santigrad Cinsinden Bir Değerin Fahrenhayt Karşılığı: " + " " + formul);

    }

}
