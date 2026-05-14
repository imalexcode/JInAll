public class T2_is_prime_000855_B {
    public static boolean ehPrimo2(int n_NypXFC) {
        if (n_NypXFC <= 1) return false;
        for (int i = 2; i * i <= n_NypXFC; i++) {
            if (n_NypXFC % i == 0) return false;
        }
        return true;
    }
}
