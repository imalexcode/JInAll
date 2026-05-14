public class T2_is_prime_000351_B {
    public static boolean ehPrimo2(int n_jyGcDi) {
        if (n_jyGcDi <= 1) return false;
        for (int i = 2; i * i <= n_jyGcDi; i++) {
            if (n_jyGcDi % i == 0) return false;
        }
        return true;
    }
}
