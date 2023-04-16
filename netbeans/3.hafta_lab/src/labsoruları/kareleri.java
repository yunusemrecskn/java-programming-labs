/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labsoruları;

/**
 *
 * @author acer
 */
public class kareleri {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        for (int i = 1; i <= 15; i++) {
            if (i % 3 != 0) {
                System.out.println(Math.pow(i, 2));
            }
        }
    }
}
