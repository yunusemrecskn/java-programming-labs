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
public class eksibir_bulma {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int toplam = 0;

        System.out.print("Lütfen sayı giriniz: ");
        int sayı = s.nextInt();
        while (sayı != -1) {
            toplam += sayı;
            System.out.print("Lütfen sayı giriniz: ");
            sayı = s.nextInt();
            if (sayı == -1) {
                break;
            }

        }
        System.out.println(" sayıların toplamı = " + toplam);
    }
}
