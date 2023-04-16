/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package medotlar;

/**
 *
 * @author acer
 */
public class vizeeski {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int row = 6;
        boolean s;
        int count;
        for (int i = 1; i <= row; i++) {
            s = false;
            count = 1;
            for (int j = row; j >= 1; j--) {
                if (j == i) {
                    s = true;
                }
                if (s) {
                    System.out.print(count + "");
                    count++;
                }
                if (!s) {
                    System.out.print("*");
                }
            }
            System.out.print("\n");
        }
    }
}

}
