public class T2_is_prime_000191_B {
    public static boolean ehPrimo2(int n_UmLSba) {
        if (n_UmLSba <= 1) return false;
        for (int i = 2; i * i <= n_UmLSba; i++) {
            if (n_UmLSba % i == 0) return false;
        }
        return true;
    }
}
