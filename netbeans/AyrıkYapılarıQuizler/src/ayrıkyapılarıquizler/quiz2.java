package ayrıkyapılarıquizler;

public class quiz2 {

    static boolean existsX(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] + 2 > 2 * arr[i]) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        int arr[] = {0, 2, 3, 4};
        System.out.println(existsX(arr));
    }

}
