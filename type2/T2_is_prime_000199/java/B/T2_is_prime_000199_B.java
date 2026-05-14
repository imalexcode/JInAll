public class T2_is_prime_000199_B {
    public static boolean ehPrimo(int n_mwBzSD) {
        if (n_mwBzSD <= 1) return false;
        for (int i = 2; i * i <= n_mwBzSD; i++) {
            if (n_mwBzSD % i == 0) return false;
        }
        return true;
    }
}
