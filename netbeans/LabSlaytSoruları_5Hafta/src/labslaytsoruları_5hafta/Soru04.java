
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        String cumle;

        // cümlede boşluklar olabilir diye nextLine() metoduyla okuduk
        System.out.println("Cümle giriniz : ");
        cumle = sc.nextLine();

        // yasaklı karakter içermeyen cümlemizi burada oluşturacağız (karakter karakter)
        String yeniCumle = "";

        char okunanKarakter;
        for (int i = 0; i < cumle.length(); i++) {
            okunanKarakter = cumle.charAt(i);

            if (okunanKarakter != '_' && okunanKarakter != '!') { // ve kontrolleri arttırılabilir
                yeniCumle += okunanKarakter;
            }
        }

        System.out.println(yeniCumle);
    }

}
