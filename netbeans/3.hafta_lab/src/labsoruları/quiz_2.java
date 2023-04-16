package labsoruları;


import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class quiz_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan = new Scanner(System.in);

        System.out.println("Bir sayı giriniz: ");
        int sayi = scan.nextInt();
        
        int count = 0;
        while (sayi != 0) {
            sayi /= 10;
            count++;
        }
        System.out.println(sayi + "9 rakamı var ");

    }
}
