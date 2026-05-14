public class T2_is_prime_000367_B {
    public static boolean ehPrimo2(int n_WTmQDi) {
        if (n_WTmQDi <= 1) return false;
        for (int i = 2; i * i <= n_WTmQDi; i++) {
            if (n_WTmQDi % i == 0) return false;
        }
        return true;
    }
}
