import java.util.HashMap;
import java.util.Map;

public class FinancialForecastingTest {

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("  Exercise 7: Financial Forecasting Tool");
        System.out.println("==============================================");

        double principal  = 10000.0;
        double growthRate = 0.08;

        System.out.println();
        System.out.println("  Initial Investment : Rs. " + principal);
        System.out.println("  Annual Growth Rate : " + (growthRate * 100) + "%");
        System.out.println();

        System.out.println("----------------------------------------------");
        System.out.printf("  %-6s | %-15s | %-15s | %-15s%n",
                          "Year", "Recursive", "Memoized", "Iterative");
        System.out.println("----------------------------------------------");

        for (int year = 1; year <= 10; year++) {
            Map<Integer, Double> memo = new HashMap<>();

            double recursive  = FinancialForecasting.futureValueRecursive(principal, growthRate, year);
            double memoized   = FinancialForecasting.futureValueMemoized(principal, growthRate, year, memo);
            double iterative  = FinancialForecasting.futureValueIterative(principal, growthRate, year);

            System.out.printf("  %-6d | Rs.%-12.2f | Rs.%-12.2f | Rs.%-12.2f%n",
                              year, recursive, memoized, iterative);
        }

        System.out.println("----------------------------------------------");
        System.out.println();

        System.out.println("--- Memoization Demo (Year 5, reused calls) ---");
        Map<Integer, Double> sharedMemo = new HashMap<>();
        System.out.println("First call  - Year 5:");
        double v1 = FinancialForecasting.futureValueMemoized(principal, growthRate, 5, sharedMemo);
        System.out.printf("  Future Value at Year 5 : Rs. %.2f%n", v1);
        System.out.println("Second call - Year 5 (should use memo cache):");
        double v2 = FinancialForecasting.futureValueMemoized(principal, growthRate, 5, sharedMemo);
        System.out.printf("  Future Value at Year 5 : Rs. %.2f%n", v2);
    }
}
