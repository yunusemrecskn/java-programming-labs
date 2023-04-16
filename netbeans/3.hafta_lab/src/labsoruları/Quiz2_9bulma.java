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
public class Quiz2_9bulma {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.print("Sayi giriniz: ");
        int num = input.nextInt();
        int nine = 0;
        while (num > 0) {
            if (num % 10 == 9) {
                nine++;
            }
            num /= 10;
        }
        System.out.println(nine);
    }

}
