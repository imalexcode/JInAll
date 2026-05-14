public class T2_is_prime_000363_B {
    public static boolean ehPrimo2(int n_BOUHUC) {
        if (n_BOUHUC <= 1) return false;
        for (int i = 2; i * i <= n_BOUHUC; i++) {
            if (n_BOUHUC % i == 0) return false;
        }
        return true;
    }
}
