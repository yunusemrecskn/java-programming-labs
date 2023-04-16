/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author acer
 */
public class Soru01 {

    /**
     */
    public static String subString(String metin, int baslangicIndex, int bitisIndex){
        
        
        String subStr = "";
        
        for (int i = baslangicIndex; i <= bitisIndex; i++) {
            subStr += metin.charAt(i);
        }
        
        return subStr;
    }


    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.print("Bir Cümle Giriniz:");
        String cumle = s.nextLine();
        System.out.print("Başlangıç Index: ");
        int baslangic = s.nextInt();
        System.out.print("Bitiş Index: ");
        int bitis = s.nextInt();
        
        System.out.println(subString(cumle, baslangic, bitis));
        
    }
    
}
