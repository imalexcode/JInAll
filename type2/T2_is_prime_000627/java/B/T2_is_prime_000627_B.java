public class T2_is_prime_000627_B {
    public static boolean ehPrimo2(int n_pqToWo) {
        if (n_pqToWo <= 1) return false;
        for (int i = 2; i * i <= n_pqToWo; i++) {
            if (n_pqToWo % i == 0) return false;
        }
        return true;
    }
}
