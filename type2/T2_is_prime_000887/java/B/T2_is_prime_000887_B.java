public class T2_is_prime_000887_B {
    public static boolean ehPrimo2(int n_lGpKgR) {
        if (n_lGpKgR <= 1) return false;
        for (int i = 2; i * i <= n_lGpKgR; i++) {
            if (n_lGpKgR % i == 0) return false;
        }
        return true;
    }
}
