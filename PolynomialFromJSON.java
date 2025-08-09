import org.json.JSONObject;
import java.util.*;

public class PolynomialFromJSON {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        while (sc.hasNextLine()) {
            sb.append(sc.nextLine());
        }
        sc.close();

        JSONObject json = new JSONObject(sb.toString());
        JSONObject keys = json.getJSONObject("keys");
        int n = keys.getInt("n");
        int k = keys.getInt("k"); // degree + 1


        double[] x = new double[k];
        double[] y = new double[k];

        int idx = 0;
        for (String key : json.keySet()) {
            if (key.equals("keys")) continue; // skip meta
            if (idx >= k) break;


            double xi = Double.parseDouble(key);

            
            JSONObject point = json.getJSONObject(key);
            int base = Integer.parseInt(point.getString("base"));
            String encodedValue = point.getString("value");

        
            double yi = Integer.parseInt(encodedValue, base);

            x[idx] = xi;
            y[idx] = yi;
            idx++;
        }

        double c = lagrangeAtZero(x, y, k);

        // Step 4: Print c
        System.out.println(c);
    }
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

