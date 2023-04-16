
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        // Generate a random integer 0, 1, or 2
        int bilgisayar = (int) (Math.random() * 3);

        System.out.print("makas (0), taş (1), kağıt (2): ");
        int kullanici = s.nextInt();

        System.out.print("Bilgisayar ");
        switch (bilgisayar) {
            case 0:
                System.out.print("makas.");
                break;
            case 1:
                System.out.print("taş.");
                break;
            case 2:
                System.out.print("kağıt.");
        }

        System.out.print(" Siz: ");
        switch (kullanici) {
            case 0:
                System.out.print("makas");
                break;
            case 1:
                System.out.print("taş");
                break;
            case 2:
                System.out.print("kağıt ");
        }

        if (bilgisayar == kullanici) {
            System.out.println(" Eşit. Berabere...");
        } else {
            boolean galip = (kullanici == 0 && bilgisayar == 2)
                    || (kullanici == 1 && bilgisayar == 0)
                    || (kullanici == 2 && bilgisayar == 1);
            if (galip) {
                System.out.println("  Sen Kazandın...");
            } else {
                System.out.println("  Bilgisayar Kazandı");
            }
        }
    }
}
