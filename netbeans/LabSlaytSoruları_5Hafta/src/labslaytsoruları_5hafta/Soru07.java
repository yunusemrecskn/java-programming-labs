package labslaytsoruları_5hafta;

import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter a letter
        System.out.print("Bir Harf Giriniz: ");
        String word = input.nextLine();
        char ch = word.charAt(0);
        ch = Character.toUpperCase(ch);

        // Display its corresponding number
        int number = 0;
        if (Character.isLetter(ch)) {
            if (ch >= 'W') {
                number = 9;
            } else if (ch >= 'T') {
                number = 8;
            } else if (ch >= 'P') {
                number = 7;
            } else if (ch >= 'M') {
                number = 6;
            } else if (ch >= 'J') {
                number = 5;
            } else if (ch >= 'G') {
                number = 4;
            } else if (ch >= 'D') {
                number = 3;
            } else if (ch >= 'A') {
                number = 2;
            }
            System.out.println("Karşılık gelen rakam: " + number);
        } else {
            System.out.println(ch + " geçersiz giriş");
        }
    }

}
