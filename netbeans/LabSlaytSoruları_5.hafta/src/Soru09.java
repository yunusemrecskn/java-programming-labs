
import java.util.Scanner;

public class Soru09 {

  
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.print("Satır Sayısı Giriniz:");
        int satir = s.nextInt();

        for (int i = 1; i <= satir; i++) {

            for (int j = i; j < satir; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println("");
        }
    }

}
