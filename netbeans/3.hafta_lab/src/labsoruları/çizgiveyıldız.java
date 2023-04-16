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
public class çizgiveyıldız {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        for (int i = 1; i < 10; i++) {
            for (int j = 9; j > i; i--) {
                System.out.print("");
            }
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
        }
        System.out.println();
    }
}
