public class T2_is_prime_000943_B {
    public static boolean ehPrimo2(int n_NjJKwo) {
        if (n_NjJKwo <= 1) return false;
        for (int i = 2; i * i <= n_NjJKwo; i++) {
            if (n_NjJKwo % i == 0) return false;
        }
        return true;
    }
}
