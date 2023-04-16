
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Quiz0666 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner scan = new Scanner(System.in);
        System.out.println("Bir Cumle Giriniz: ");
        String cumle = scan.nextLine();
        System.out.println("Karakter Giriniz: ");
        String ch = scan.nextLine();
        parcala(cumle, ch.charAt(0));

    }

    public static String parcala(String metin, char karakter) {

        for (int i = 0; i < metin.length(); i++) {
            if (metin.charAt(i) == karakter) {
                System.out.println();
            } else {
                System.out.print(metin.charAt(i));
            }
        }
        return null;
    }

}
