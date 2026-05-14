public class T2_is_prime_000915_B {
    public static boolean ehPrimo2(int n_wWvEBy) {
        if (n_wWvEBy <= 1) return false;
        for (int i = 2; i * i <= n_wWvEBy; i++) {
            if (n_wWvEBy % i == 0) return false;
        }
        return true;
    }
}
