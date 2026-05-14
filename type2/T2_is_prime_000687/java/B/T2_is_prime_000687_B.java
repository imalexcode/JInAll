public class T2_is_prime_000687_B {
    public static boolean ehPrimo2(int n_JUGWuU) {
        if (n_JUGWuU <= 1) return false;
        for (int i = 2; i * i <= n_JUGWuU; i++) {
            if (n_JUGWuU % i == 0) return false;
        }
        return true;
    }
}
