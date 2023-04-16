/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ayrıkyapılarıquizler;

public class quiz1 {

    static boolean forAllX(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 5 < 2) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int arr[] = {7, 8, 9};
        System.out.println(forAllX(arr));
    }

}
