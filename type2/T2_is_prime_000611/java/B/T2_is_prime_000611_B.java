public class T2_is_prime_000611_B {
    public static boolean ehPrimo2(int n_sjtBWi) {
        if (n_sjtBWi <= 1) return false;
        for (int i = 2; i * i <= n_sjtBWi; i++) {
            if (n_sjtBWi % i == 0) return false;
        }
        return true;
    }
}
