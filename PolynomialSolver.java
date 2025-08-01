import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class PolynomialSolver {
    public static void main(String[] args) throws Exception {
        Map<String, Map<String, String>> rawMap = new LinkedHashMap<>();
        int n = 0, k = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("input.json"))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("\"n\"")) {
                    n = Integer.parseInt(line.split(":")[1].replaceAll("[^0-9]", ""));
                } else if (line.startsWith("\"k\"")) {
                    k = Integer.parseInt(line.split(":")[1].replaceAll("[^0-9]", ""));
                } else if (line.matches("^\"\\d+\".*")) {
                    String skey = line.substring(1, line.indexOf("\"", 1));
                    Map<String, String> inner = new HashMap<>();
                    String baseLine = br.readLine().trim();
                    String valLine = br.readLine().trim();
                    String base = baseLine.split(":")[1].replaceAll("[\",]", "").trim();
                    String val = valLine.split(":")[1].replaceAll("[\",]", "").trim();
                    inner.put("base", base);
                    inner.put("value", val);
                    rawMap.put(skey, inner);
                    br.readLine(); // Skip the closing brace
                }
            }
        }

        List<BigInteger[]> data = new ArrayList<>();
        for (String key : rawMap.keySet()) {
            BigInteger x = new BigInteger(key);
            int base = Integer.parseInt(rawMap.get(key).get("base"));
            String value = rawMap.get(key).get("value");
            BigInteger y = new BigInteger(value, base);
            data.add(new BigInteger[]{x, y});
        }

        data.sort(Comparator.comparing(a -> a[0]));

       // Create Vandermonde matrix and result array as BigFraction
BigFraction[][] matrix = new BigFraction[k][k];
BigFraction[] results = new BigFraction[k];

for (int i = 0; i < k; i++) {
    BigInteger x = data.get(i)[0];
    BigInteger y = data.get(i)[1];
    results[i] = new BigFraction(y);
    BigInteger pow = BigInteger.ONE;
    for (int j = 0; j < k; j++) {
        matrix[i][j] = new BigFraction(pow);
        pow = pow.multiply(x);
    }
}

// Fraction-safe solution!
BigFraction[] coeffs = MatrixUtil.solve(matrix, results);
System.out.println(coeffs[0]);

    }
}
