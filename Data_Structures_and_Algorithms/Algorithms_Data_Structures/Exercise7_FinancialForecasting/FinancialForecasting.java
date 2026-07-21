import java.util.HashMap;
import java.util.Map;

public class FinancialForecasting {

    public static double futureValueRecursive(double principal, double growthRate, int years) {
        if (years == 0) {
            return principal;
        }
        return futureValueRecursive(principal, growthRate, years - 1) * (1 + growthRate);
    }

    public static double futureValueMemoized(double principal, double growthRate, int years, Map<Integer, Double> memo) {
        if (years == 0) {
            return principal;
        }
        if (memo.containsKey(years)) {
            System.out.println("    [Memo HIT] Year " + years + " reused from cache.");
            return memo.get(years);
        }
        double result = futureValueMemoized(principal, growthRate, years - 1, memo) * (1 + growthRate);
        memo.put(years, result);
        return result;
    }

    public static double futureValueIterative(double principal, double growthRate, int years) {
        double value = principal;
        for (int i = 1; i <= years; i++) {
            value *= (1 + growthRate);
        }
        return value;
    }
}
