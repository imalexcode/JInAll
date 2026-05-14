public class T2_is_prime_000607_B {
    public static boolean ehPrimo2(int n_XmROfa) {
        if (n_XmROfa <= 1) return false;
        for (int i = 2; i * i <= n_XmROfa; i++) {
            if (n_XmROfa % i == 0) return false;
        }
        return true;
    }
}
