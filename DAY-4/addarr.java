import java.util.*;

class addarr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows in matrix 1: ");
        int rows1 = sc.nextInt();
        System.out.print("Enter number of columns in matrix 1: ");
        int cols1 = sc.nextInt();

        System.out.print("Enter number of rows in matrix 2: ");
        int rows2 = sc.nextInt();
        System.out.print("Enter number of columns in matrix 2: ");
        int cols2 = sc.nextInt();

        if (cols1 != rows2) {
            System.out.println("Matrix multiplication is not possible: columns of matrix 1 must equal rows of matrix 2.");
            sc.close();
            return;
        }

        int[][] mat1 = new int[rows1][cols1];
        int[][] mat2 = new int[rows2][cols2];
        int[][] product = new int[rows1][cols2];

        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols1; j++) {
                System.out.print("Enter value for mat1(" + i + ", " + j + "): ");
                mat1[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < rows2; i++) {
            for (int j = 0; j < cols2; j++) {
                System.out.print("Enter value for mat2(" + i + ", " + j + "): ");
                mat2[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols2; j++) {
                for (int k = 0; k < cols1; k++) {
                    product[i][j] += mat1[i][k] * mat2[k][j];
                }
            }
        }

        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols2; j++) {
                System.out.print(product[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}