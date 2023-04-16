/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class NestedLoops {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int a = 10;
        for (int i = 0; i < 4; i++) {        // i = 0, j = 0, a = 11
            for (int j = 0; j <= 6; j += 2) {  // i = 0, j = 2, a = 12
                a++;                         // i = 0, j = 4, a = 13
            }                                // i = 0, j = 6, a = 14 
            System.out.println("a = " + a);   // i = 1, j = 0, a = 15
        }                                    // i = 1, j = 2, a = 11
        // ............ 
        System.out.println("donguler bitti a = " + a);
        a = 10;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                for (int k = 0; k < 4; k++) {
                    a++;
                }
            }
        }
        System.out.println("triple loops is ended a = " + a);

        /*
        1
        12
        123
        1234
        12345
         */
        for (int i = 1; i < 6; i++) {
            for (int j = 1; j < i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
        /*
        1234
        123
        12
        1
         */
        int k = 1;
        System.out.println("----------------------------------");
        for (int i = 4; i > 0; i--) {
            for (int j = i; j > 0; j--) {
                System.out.print(k);
                k++;
            }
            k = 1;
            System.out.println();
        }
    }
}
