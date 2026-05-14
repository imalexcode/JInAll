public class T2_is_prime_000283_B {
    public static boolean ehPrimo2(int n_cFTMBf) {
        if (n_cFTMBf <= 1) return false;
        for (int i = 2; i * i <= n_cFTMBf; i++) {
            if (n_cFTMBf % i == 0) return false;
        }
        return true;
    }
}
