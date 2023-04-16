package ayrıkyapılarıquizler;

public class quiz3 {

    char[] intersection(char[] A, char[] B) {
        int ortakeleman = 0;
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < B.length; j++) {
                if (A[i] == B[j]) {
                    ortakeleman++;
                    break;
                }
            }
        }
        char[] intersection = new char[ortakeleman];
        int index = 0;
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < B.length; j++) {
                if (A[i] == B[j]) {
                    intersection[index++] = A[i];
                    break;
                }
            }
        }
    }
}

public static void main(String[] args) {
        char[] A = {'b', 'd', 'g', 'h'};
        char[] B = {'a', 'b', 'g'};
        char[] inter = intersection(A, B);
        for (int i = 0; i < inter.length; i++) {
            System.out.println(inter[i] + " ");
        }

    }
