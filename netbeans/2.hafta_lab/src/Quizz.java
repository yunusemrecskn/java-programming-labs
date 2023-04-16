/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Quizz {

    public static int sumLowerTriangle(int[][] array) {
        int a = 3;
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < a; j++) {
                sum += array[i][j];
            }
            a--;
        }
        return sum;
    }

    public static int sumUpperTriangle(int[][] array) {
        int a = 3;
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < a; j++) {
                sum += array[i][j];
            }
            a++;
        }
        return sum;
    }

    public static void main(String[] args) {

        int[][] tablo = new int[][]{
            {1, 3, 5},
            {2, 4, 6},
            {7, 8, 9}
        };

    }

}
