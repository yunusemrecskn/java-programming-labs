
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Quiz06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner input = new Scanner(System.in);
        System.out.println("Bir metin Giriniz");
        String metin = input.nextLine();
        System.out.println("Karakteri Giriniz");
        char karakter = input.next().charAt(0);

        System.out.println(parcala(metin, karakter));
    }

    public static String parcala(String metin, char karakter) {
        String yeniMetin = "";
        for (int i = 0; i < metin.length(); i++) {
            if (metin.charAt(i) == karakter) {
                yeniMetin += "\n";
            } else {
                yeniMetin += metin.charAt(i);
            }
        }
        return yeniMetin;
    }

}
