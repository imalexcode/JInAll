public class T2_is_prime_000911_B {
    public static boolean ehPrimo2(int n_JmXqtg) {
        if (n_JmXqtg <= 1) return false;
        for (int i = 2; i * i <= n_JmXqtg; i++) {
            if (n_JmXqtg % i == 0) return false;
        }
        return true;
    }
}
