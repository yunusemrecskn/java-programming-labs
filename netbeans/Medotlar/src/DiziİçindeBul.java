/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class DiziİçindeBul {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        static boolean varMi(int[] dizi, int sayi) {

        for (int i = 0; i < dizi.length; i++) {
            if (sayi == dizi[i]) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] dizi = {1, 2, 3, 4, 5, 3, 4, 3, 5};
        int sayi = 1;
        System.out.println(varMi(dizi, sayi));

    }

    }
    
}
