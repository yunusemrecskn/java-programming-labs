
public class hafta7quiz {

    static int[][] randomMatrisim(int satir, int sutun) {
        int matris[][] = new int[satir][sutun];

        for (int i = 0; i < satir; i++) {
            for (int j = 0; j < sutun; j++) {
                matris[i][j] = (int) (Math.random() * 10);
            }
        }
        return matris;
    }

    static void yazdir(int[][] matris) {
        for (int i = 0; i < matris.length; i++) {
            for (int j = 0; j < matris[i].length; j++) {
                System.out.print(matris[i][j] + "\t");
            }
            System.out.println();
        }
    }

    static int[][] sorting(int[][] matris) {
        int temp = 0;
        for (int i = 0; i < matris.length; i++) {
            int j = 0;
            while (j < matris[0].length - 1) {
                if (matris[i][j] > matris[i][j + 1]) {
                    temp = matris[i][j + 1];
                    matris[i][j + 1] = matris[i][j];
                    matris[i][j] = temp;
                    j = 0;
                } else {
                    j++;
                }
            }
        }
        return matris;
    }

    public static void main(String[] args) {
        int[][] matris = randomMatrisim(5, 5);
        yazdir(matris);
        System.out.println("***********************");
        yazdir(sorting(matris));
    }

}
