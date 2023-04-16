/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class MatrisQuizi {

    public static void main(String[] args) {

        int[][] matrix = {{1, 3, 5}, {2, 4, 6}, {7, 8, 9}};

        int sonuc1 = sumUpperTriangle(matrix);

        int sonuc2 = sumLowerTriangle(matrix);

        System.out.println("Üst Üçgensel = " + sonuc1 + " " + "Alt Üçgensel = " + sonuc2);

        eşitMi(sonuc1, sonuc2);
    }

    public static int sumUpperTriangle(int[][] matrix) {

        int toplam1 = 0;
        for (int satir = 0; satir < matrix.length; satir++) {
            for (int sutun = 0; sutun < matrix[satir].length; sutun++) {
                if (sutun > satir) {
                    toplam1 += matrix[satir][sutun];
                }

            }
        }
        return toplam1;
    }

    public static int sumLowerTriangle(int[][] matrix) {
        int toplam2 = 0;
        for (int satir = 0; satir < matrix.length; satir++) {
            for (int sutun = 0; sutun < matrix[satir].length; sutun++) {
                if (satir > sutun) {
                    toplam2 += matrix[satir][sutun];
                }

            }
        }
        return toplam2;
    }

    public static void eşitMi(int sonuç1, int sonuç2) {

        if (sonuç1 == sonuç2) {
            System.out.println("üst üçgensel toplam ve alt üçgensel toplam eşittir");
        } else {
            System.out.println("üst üçgensel toplam ve alt üçgensel toplam eşit değildir");
        }
    }
}
