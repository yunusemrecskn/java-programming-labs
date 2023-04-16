
import java.util.Scanner;

public class Soru08 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Satır Sayısı Giriniz:");
        int satir = s.nextInt();

        for (int i = 1; i <= satir; i++) {

            for (int j = i; j < satir; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }

            System.out.println("");
        }
    }

}
