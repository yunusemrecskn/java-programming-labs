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
public class Soru10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);

        System.out.print("Maaş Bilgisi Giriniz: ");
        double maas = s.nextDouble();

        System.out.print("Çalışma Yılı Bilgisi Giriniz: ");
        int yil = s.nextInt();

        double yeniMaas = 0;

        if (yil > 10) {
            yeniMaas = maas + (maas * 0.2);
        } else if (yil > 5) {
            yeniMaas = maas + (maas * 0.15);
        } else {
            yeniMaas = maas + (maas * 0.1);
        }

        if (yil > 10) {
            if (yeniMaas < 10000) {
                yeniMaas = yeniMaas + (yeniMaas * 0.05);
            }
        }

        System.out.println(yeniMaas);
    }

}
