
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Bir Sayı Giriniz: ");
        int n = scan.nextInt();
    }

    public static void recursive(int n) {
        if (n > 0) {
            return n + recursive(n - 1);
        } else {
            return 0;
        }
    }
}
