public class T2_is_prime_000551_B {
    public static boolean ehPrimo2(int n_RzOmme) {
        if (n_RzOmme <= 1) return false;
        for (int i = 2; i * i <= n_RzOmme; i++) {
            if (n_RzOmme % i == 0) return false;
        }
        return true;
    }
}
