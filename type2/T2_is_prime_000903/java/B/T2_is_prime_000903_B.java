public class T2_is_prime_000903_B {
    public static boolean ehPrimo2(int n_frYSzt) {
        if (n_frYSzt <= 1) return false;
        for (int i = 2; i * i <= n_frYSzt; i++) {
            if (n_frYSzt % i == 0) return false;
        }
        return true;
    }
}
