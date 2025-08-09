import org.json.JSONObject;
import java.util.*;

public class PolynomialFromJSON {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        // Read full JSON input
        while (sc.hasNextLine()) {
            sb.append(sc.nextLine());
        }
        sc.close();

        JSONObject json = new JSONObject(sb.toString());

        // Step 1: Read n and k
        JSONObject keys = json.getJSONObject("keys");
        int n = keys.getInt("n");
        int k = keys.getInt("k"); // degree + 1

        // Step 2: Extract first k points
        double[] x = new double[k];
        double[] y = new double[k];

        int idx = 0;
        for (String key : json.keySet()) {
            if (key.equals("keys")) continue; // skip meta
            if (idx >= k) break;

            // x value from the key
            double xi = Double.parseDouble(key);

            // get base and encoded value
            JSONObject point = json.getJSONObject(key);
            int base = Integer.parseInt(point.getString("base"));
            String encodedValue = point.getString("value");

            // decode y
            double yi = Integer.parseInt(encodedValue, base);

            x[idx] = xi;
            y[idx] = yi;
            idx++;
        }

        // Step 3: Use Lagrange interpolation to get c (f(0))
        double c = lagrangeAtZero(x, y, k);

        // Step 4: Print c
        System.out.println(c);
    }

    // Lagrange interpolation at x = 0
    private static double lagrangeAtZero(double[] x, double[] y, int k) {
        double result = 0.0;
        for (int i = 0; i < k; i++) {
            double term = y[i];
            for (int j = 0; j < k; j++) {
                if (j != i) {
                    term *= (0 - x[j]) / (x[i] - x[j]);
                }
            }
            result += term;
        }
        return result;
    }
}
