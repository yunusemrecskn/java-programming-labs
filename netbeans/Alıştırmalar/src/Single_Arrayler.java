/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Single_Arrayler {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int[] array = new int[10];
        array[1] = 45675;
        array[8] = -554;
        array[5] = 99999;
        for (int i = 0; i < array.length; i++) { // array.length = 10
            System.out.println("array[" + i + "] = " + array[i]);

        }
}
