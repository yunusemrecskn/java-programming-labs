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
public class ascii_karakter {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner s = new Scanner(System.in);

        System.out.print("Bir karakter Giriniz: ");
        char ch = s.nextLine().charAt(0);

        System.out.println("Karakter kodu: " + (int) ch);

        if ((ch >= 97 && ch <= 122) || (ch >= 65 && ch <= 90)) {
            System.out.println("Girilen Karakter Alfabetik");
        } else {
            System.out.println("Girilen Karakter Alfabetik Değil...");
        }
    }
}
