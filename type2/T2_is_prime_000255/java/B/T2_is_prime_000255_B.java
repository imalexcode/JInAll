public class T2_is_prime_000255_B {
    public static boolean ehPrimo2(int n_ZWpWoV) {
        if (n_ZWpWoV <= 1) return false;
        for (int i = 2; i * i <= n_ZWpWoV; i++) {
            if (n_ZWpWoV % i == 0) return false;
        }
        return true;
    }
}
