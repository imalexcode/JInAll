public class T2_is_prime_000955_B {
    public static boolean ehPrimo2(int n_OiGQfi) {
        if (n_OiGQfi <= 1) return false;
        for (int i = 2; i * i <= n_OiGQfi; i++) {
            if (n_OiGQfi % i == 0) return false;
        }
        return true;
    }
}
