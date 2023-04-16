/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Palindrome {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        int number = 125521;
        int reverse = 0;
        int temp = number;

        while (number != 0) {
            reverse = reverse * 10 + number % 10;
            number / 10;
        }

        System.out.println("Palindrom mu? " + (yuzler == birler));
    }

}
