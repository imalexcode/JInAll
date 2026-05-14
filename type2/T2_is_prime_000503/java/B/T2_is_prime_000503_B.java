public class T2_is_prime_000503_B {
    public static boolean ehPrimo2(int n_nKcmrR) {
        if (n_nKcmrR <= 1) return false;
        for (int i = 2; i * i <= n_nKcmrR; i++) {
            if (n_nKcmrR % i == 0) return false;
        }
        return true;
    }
}
