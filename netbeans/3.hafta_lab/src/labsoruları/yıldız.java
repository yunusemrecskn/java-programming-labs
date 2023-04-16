/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labsoruları;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class yıldız {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner s = new Scanner(System.in);

        System.out.print("Satır Sayısı Giriniz:");
        int satir = s.nextInt();

        for (int i = 1; i <= satir; i++) {

            for (int y = 1; y <= i; y++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
