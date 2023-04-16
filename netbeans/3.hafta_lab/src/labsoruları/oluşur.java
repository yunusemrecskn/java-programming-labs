/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labsoruları;

/**
 *
 * @author acer
 */
public class oluşur {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int sayi = 1234;
        int count = 0;

        while (sayi != 0) {
            sayi /= 10;
            count++;
        }
        System.out.println("Girilen sayının rakamları: " + count);

    }

}
