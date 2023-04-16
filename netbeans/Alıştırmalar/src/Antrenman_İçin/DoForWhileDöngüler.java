/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Antrenman_İçin;

/**
 *
 * @author acer
 */
public class DoForWhileDöngüler {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        //FOR için
        for (int i = 2; i < 10; i += 2) {
            System.out.println(i);
        }
        System.out.println("For Döngüsü Bitti...");
        

        //WHİLE için
        int i = 2;
        while (i < 10) {
            System.out.println(i);
            i += 2;
        }
        System.out.println("While Döngüsü Bitti...");
        
        
        //DO-WHİLE için  
        
        //D0-WHİLE ve WHİLE döngüsü arasındaki fark şart sağlanmasa bile 1 kere tekrar eder yani mesela j = 20 olsun sadece 1 kere 20 yazar ve program durur...
        int j = 1;
        do {
            System.out.println(j);
            j += 2;
        } while (j < 10);
        System.out.println("Do-While Döngüsü Bitti...");
    }

}
