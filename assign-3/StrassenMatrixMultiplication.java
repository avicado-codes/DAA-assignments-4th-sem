// perform strassen's matrix multiplication

public class StrassenMatrixMultiplication {
    public static void main(String[] args) {
        int[][] mat1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] mat2 = {{7, 8}, {9, 10}, {11, 12}};

        int[][] res = multiply(mat1, mat2);

        for (int i = 0; i < mat1.length; i++) {
            for (int j = 0; j < mat2[0].length; j++) {
                System.out.print(res[i][j] + " ");
            }
            System.out.println();
        }
    }

    // method to find the next power of two cloase to n
    public static int nextPowerOfTwo(int n){
        return (int)Math.pow(2,Math.ceil(Math.log(n)/Math.log(2)));
    }


    // resize the matrix with new column and new row(fill up the extra spaces of the matrix just created with zeroes)
    public static int[][] resize(int[][] mat, int newR, int newC){
        int[][] newMat = new int[newR][newC];

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                newMat[i][j] = mat[i][j];
            }
        }
        return newMat;
    }

    // addition and subtraction
    static int[][] add(int[][] a, int[][] b, int size, int sign) {
        int[][] res = new int[size][size];
        for (int i = 0; i < size; i++)
            for (int j = 0; j < size; j++)
                res[i][j] = a[i][j] + sign * b[i][j];
        return res;
    }

    // strassen's multiplication algorithm
    public static int[][] strassen(int[][] matA, int[][] matB){
        int n = matA.length;

        int[][] res = new int[n][n];

        // base case
        if(n == 1){
            res[0][0] = matA[0][0] * matB[0][0];
            return res;
        }

        // declaring the submatrices
        int newSize = n/2;
        int[][] a11 = new int[newSize][newSize];
        int[][] a12 = new int[newSize][newSize];
        int[][] a21 = new int[newSize][newSize];
        int[][] a22 = new int[newSize][newSize];
        int[][] b11 = new int[newSize][newSize];
        int[][] b12 = new int[newSize][newSize];
        int[][] b21 = new int[newSize][newSize];
        int[][] b22 = new int[newSize][newSize];

        // fill the submatrices
        for (int i = 0; i < newSize; i++) {
            for (int j = 0; j < newSize; j++) {
                a11[i][j] = matA[i][j];
                a12[i][j] = matA[i][j+newSize];
                a21[i][j] = matA[i+newSize][j];
                a22[i][j] = matA[i+newSize][j+newSize];
                b11[i][j] = matB[i][j];
                b12[i][j] = matB[i][j+newSize];
                b21[i][j] = matB[i+newSize][j];
                b22[i][j] = matB[i+newSize][j+newSize];
            }
        }

        // compute the 7 operations
        int[][] p = strassen(add(a11,a22,newSize,1), add(b11, b22, newSize, 1));
        int[][] q = strassen(add(a21,a22,newSize,1), b11);
        int[][] r = strassen(a11, add(b12, b22, newSize,-1));
        int[][] s = strassen(a22, add(b21, b11, newSize, -1));
        int[][] t = strassen(add(a11, a12, newSize, 1), b22);
        int[][] u = strassen(add(a21, a11, newSize, -1), add(b11, b12, newSize, 1));
        int[][] v = strassen(add(a12, a22, newSize, -1), add(b21, b22, newSize, 1));


        // calculate result quadrants
        int[][] c11 = add(add(p, s, newSize, 1), add(v, t, newSize, -1), newSize, 1);
        int[][] c12 = add(r, t, newSize, 1);
        int[][] c21 = add(q, s, newSize, 1);
        int[][] c22 = add(add(p, r, newSize, 1), add(u, q, newSize, -1), newSize, 1);

        // combine the result quadrant into final matrix
        for (int i = 0; i < newSize; i++) {
            for (int j = 0; j < newSize; j++) {
                res[i][j] = c11[i][j];
                res[i][j + newSize] = c12[i][j];
                res[i + newSize][j] = c21[i][j];
                res[i + newSize][j + newSize] = c22[i][j];
            }
        }

      return res;
    }

    public static int[][] multiply(int[][] matA, int[][] matB){
        // n x m and m x q
        int n = matA.length, m = matA[0].length, q = matB[0].length;
        int size = nextPowerOfTwo(Math.max(n, Math.max(m, q)));

        int[][] padA = resize(matA, size, size);
        int[][] padB = resize(matB, size, size);

        int[][] padC = strassen(padA, padB);

        int[][] res = new int[n][q];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < q; j++) {
                res[i][j] = padC[i][j];
            }
        }
        return res;
    }

}
