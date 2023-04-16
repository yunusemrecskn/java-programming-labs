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
public class Zam_Sorusu {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);
        System.out.println("Çalışma Yılınızı Girin: ");
        int yil = s.nextInt();
        System.out.println("Maaşınızı Giriniz: ");
        int maas = s.nextInt();

        int zam = 0;

        if (yil >= 1 && yil <= 5) {
            zam = maas + (maas / 10);
        } else if (yil >= 6 && yil <= 10) {
            zam = maas + (maas * 16) / 100;
        } else if (yil >= 10) {
            zam = maas + (maas / 4);
        }
        System.out.println("Yeni Maaşınız: " + zam);
    }

}
