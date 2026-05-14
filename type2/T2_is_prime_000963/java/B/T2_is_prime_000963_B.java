public class T2_is_prime_000963_B {
    public static boolean ehPrimo2(int n_yvhsqj) {
        if (n_yvhsqj <= 1) return false;
        for (int i = 2; i * i <= n_yvhsqj; i++) {
            if (n_yvhsqj % i == 0) return false;
        }
        return true;
    }
}
