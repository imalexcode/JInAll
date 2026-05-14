public class T2_is_prime_000231_B {
    public static boolean ehPrimo2(int n_ApdYiU) {
        if (n_ApdYiU <= 1) return false;
        for (int i = 2; i * i <= n_ApdYiU; i++) {
            if (n_ApdYiU % i == 0) return false;
        }
        return true;
    }
}
