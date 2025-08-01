// import java.math.BigInteger;

// public class MatrixUtil {
//     public static BigInteger[] solve(BigInteger[][] A, BigInteger[] b) {
//         int n = b.length;
//         BigInteger[][] mat = new BigInteger[n][n + 1];

//         for (int i = 0; i < n; i++) {
//             System.arraycopy(A[i], 0, mat[i], 0, n);
//             mat[i][n] = b[i];
//         }

//         for (int i = 0; i < n; i++) {
//             int maxRow = i;
//             for (int k = i + 1; k < n; k++) {
//                 if (mat[k][i].abs().compareTo(mat[maxRow][i].abs()) > 0) {
//                     maxRow = k;
//                 }
//             }

//             BigInteger[] temp = mat[i];
//             mat[i] = mat[maxRow];
//             mat[maxRow] = temp;

//             BigInteger pivot = mat[i][i];
//             for (int j = i; j <= n; j++) {
//                 mat[i][j] = mat[i][j].divide(pivot);
//             }

//             for (int k = i + 1; k < n; k++) {
//                 BigInteger factor = mat[k][i];
//                 for (int j = i; j <= n; j++) {
//                     mat[k][j] = mat[k][j].subtract(factor.multiply(mat[i][j]));
//                 }
//             }
//         }

//         BigInteger[] x = new BigInteger[n];
//         for (int i = n - 1; i >= 0; i--) {
//             x[i] = mat[i][n];
//             for (int j = i + 1; j < n; j++) {
//                 x[i] = x[i].subtract(mat[i][j].multiply(x[j]));
//             }
//         }

//         return x;
//     }
// }
import java.math.BigInteger;

public class MatrixUtil {
    public static BigFraction[] solve(BigFraction[][] A, BigFraction[] b) {
        int n = b.length;
        BigFraction[][] mat = new BigFraction[n][n+1];
        for (int i = 0; i < n; i++) {
            System.arraycopy(A[i], 0, mat[i], 0, n);
            mat[i][n] = b[i];
        }

        // Gaussian elimination (forward)
        for (int i = 0; i < n; i++) {
            int maxRow = i;
            for (int k = i+1; k < n; k++)
                if (mat[k][i].num.abs().compareTo(mat[maxRow][i].num.abs()) > 0)
                    maxRow = k;
            BigFraction[] tmp = mat[i]; mat[i] = mat[maxRow]; mat[maxRow] = tmp;

            BigFraction pivot = mat[i][i];
            if (pivot.num.equals(BigInteger.ZERO)) throw new ArithmeticException("Singular matrix");
            for (int j = i; j <= n; j++)
                mat[i][j] = mat[i][j].divide(pivot);

            for (int k = i+1; k < n; k++) {
                BigFraction factor = mat[k][i];
                for (int j = i; j <= n; j++)
                    mat[k][j] = mat[k][j].subtract(factor.multiply(mat[i][j]));
            }
        }

        // Back substitution
        BigFraction[] x = new BigFraction[n];
        for (int i = n-1; i >= 0; i--) {
            x[i] = mat[i][n];
            for (int j = i+1; j < n; j++)
                x[i] = x[i].subtract(mat[i][j].multiply(x[j]));
        }
        return x;
    }
}
