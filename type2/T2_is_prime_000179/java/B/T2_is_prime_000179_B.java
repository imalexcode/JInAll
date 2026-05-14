public class T2_is_prime_000179_B {
    public static boolean ehPrimo2(int n_LTMcwi) {
        if (n_LTMcwi <= 1) return false;
        for (int i = 2; i * i <= n_LTMcwi; i++) {
            if (n_LTMcwi % i == 0) return false;
        }
        return true;
    }
}
