/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labsoruları;

/**
 *
 * @author acer
 */
public class piramitsayilar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        for (int i = 1; i < 10; i++) {
            int sayı = i;
            for (int j = 0; j < 10; j++) {
                if (sayı > 0) {
                    System.out.print(sayı + " ");
                    sayı--;
                }
            }
            System.out.println();
        }
    }
}
