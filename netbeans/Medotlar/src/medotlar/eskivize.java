/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package medotlar;

/**
 *
 * @author acer
 */
public class eskivize {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int num = 3;
        int k = 23;
        switch (num) {
            case 1:
                System.out.println((num + 1) + "");
            case 2:
                System.out.println((num + 1) + "");
            case 3:
                System.out.println((num + 1) + "#");
            case 4:
                System.out.println((k % 2 == 0) ? "k is even" : "k is odd");
            case 5:
                System.out.println((num >= 3) ? "num>= 3" : "num < 3" + "&\n");
            case 6:
                System.out.println((num + 1) * (5) + "");
                break;
            case 7:
                System.out.println((num + 1) + "");
            default:

        }
    }
}
