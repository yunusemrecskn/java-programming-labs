
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class QuizVizeSonrası {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner klavye = new Scanner(System.in);
        System.out.println("n Değerini Giriniz");
        int n = klavye.nextInt();

        System.out.println("r Değerini Giriniz");
        int r = klavye.nextInt();

        if (n < r) {
            System.out.println("n değeri r değerinden küçük olmaz");
            n = klavye.nextInt();
        } else if (n < 0 && r < 0) {
            System.out.println("Negatif bir değer girilemez");
            KombinasyonHesapla(n, r);
        }
    }

    private static void KombinasyonHesapla(int n, int r) {

        int faktoriyel1 = 1;
        int faktoriyel2 = 1;
        int faktoriyel3 = 1;
        int fark = n - r;

        int carpim = faktoriyel2 * faktoriyel3;
        int kombinasyon = faktoriyel1 / carpim;

        System.out.println(n + " Sayısının " + r + " Kombinasyonu = " + kombinasyon);
    }

}
